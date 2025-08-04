package Hibernate.DOA;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import org.hibernate.Transaction;

import Entity.Hiberenate.User;
import Entity.Hiberenate.files;

public class FilesDOA {

    SessionFactory factory = new Configuration().configure("hibernate.cfg.xml")
            .addAnnotatedClass(files.class)
            .addAnnotatedClass(User.class)
            .buildSessionFactory();

    // Method to add file details and link to a user
    public void addfilesDetails(files File, User user) {
        Session session = factory.getCurrentSession();
        session.beginTransaction();

        // Link the file with the user
        File.setUser(user); // This associates the file with the user

        session.save(File);
        session.getTransaction().commit();
        System.out.println(File.getFileName() + " file Got Added for user: " + user.getUsername());
    }
   
    public List<files> listFile() {
        Session session = factory.getCurrentSession();
        session.beginTransaction();
        List<files> Files = session.createQuery("from files", files.class).getResultList();
        return Files;
    }

    public void UpdateInformation(int Id, String label, String caption) {
        Session session = factory.getCurrentSession();
        session.beginTransaction();

        // First get the existing file
        files File = session.get(files.class, Id);

        // Update only the fields you want to change
        File.setLabel(label);
        File.setCaption(caption);

        // No need to explicitly call update - Hibernate will detect changes
        session.getTransaction().commit();
    }

    public files getFile(int fileId) {
        Session session = factory.getCurrentSession();
        session.beginTransaction();
        files File = session.get(files.class, fileId);
        session.getTransaction().commit();
        return File;
    }

    public void deleteFile(int fileId) {
        Session session = factory.getCurrentSession();
        session.beginTransaction();
        files file = session.get(files.class, fileId);
        session.delete(file);
        session.getTransaction().commit();
    }

    public List<files> searchFiles(String query) {
        Session session = factory.getCurrentSession();
        session.beginTransaction();

        try {
            // Try to parse query as ID if it's numeric
            Integer id = null;
            try {
                id = Integer.parseInt(query);
            } catch (NumberFormatException e) {
                // Not a number, ignore
            }

            // Create HQL query with multiple search conditions
            String hql = "FROM files f WHERE " + "LOWER(f.fileName) LIKE LOWER(:query) OR "
                    + "LOWER(f.caption) LIKE LOWER(:query) OR " + "LOWER(f.label) LIKE LOWER(:query)";

            if (id != null) {
                hql += " OR f.id = :id";
            }

            hql += " ORDER BY f.id DESC";

            Query<files> queryObj = session.createQuery(hql, files.class).setParameter("query", "%" + query + "%");

            if (id != null) {
                queryObj.setParameter("id", id);
            }

            List<files> results = queryObj.getResultList();
            session.getTransaction().commit();
            return results;
        } catch (Exception e) {
            session.getTransaction().rollback();
            throw e;
        }
    }

    // Sign Up a new user and hash the password
    public void SignUpUser(String fullname, String email, String username, String password) throws Exception {
        Session session = null;
        org.hibernate.Transaction transaction = null;

        try {
            session = factory.openSession();
            transaction = session.beginTransaction();

            User user = new User();
            user.setFullName(fullname);
            user.setEmail(email);
            user.setUsername(username);

            // Hash password before storing
            String hashedPassword = hashPassword(password);
            user.setPassword(hashedPassword);

            session.persist(user);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            throw e;
        } finally {
            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }

    // Basic password hashing (consider using BCrypt in production)
    private String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Failed to hash password", e);
        }
    }

    // Check if user already exists by username or email
    public boolean userExists(String username, String email) {
        Session session = null;
        try {
            session = factory.openSession();

            // Check if username or email already exists
            Query<User> query = session.createQuery("FROM User WHERE username = :username OR email = :email",
                    User.class);
            query.setParameter("username", username);
            query.setParameter("email", email);

            return query.uniqueResult() != null;
        } finally {
            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }

    // Authenticate user by username and password
    public User authenticateUser(String username, String password) {
        Session session = null;
        try {
            session = factory.openSession();

            // Use the entity name, not the table name
            Query<User> query = session.createQuery("FROM User WHERE username=:username", User.class);
            query.setParameter("username", username);

            User user = query.uniqueResult();

            if (user != null) {
                String hashedInput = hashPassword(password);
                if (hashedInput.equals(user.getPassword())) {
                    return user;
                }
            }
            return null;
        } finally {
            if (session != null && session.isOpen()) {
                session.close();
            }
        }
    }

    // Find user by email
    public User findByEmail(String email) {
        try (Session session = factory.openSession()) {
            return session.createQuery("FROM User WHERE email = :email", User.class)
                         .setParameter("email", email)
                         .uniqueResult();
        }
    }

    // Find user by reset token
    public User findByResetToken(String token) {
        try (Session session = factory.openSession()) {
            return session.createQuery("FROM User WHERE resetToken = :token", User.class)
                         .setParameter("token", token)
                         .uniqueResult();
        }
    }

    // Update user details
    public void update(User user) {
        Transaction tx = null;
        try (Session session = factory.openSession()) {
            tx = session.beginTransaction(); // No cast needed
            session.merge(user);
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw new RuntimeException("Error updating user", e);
        }
    }
	
}

