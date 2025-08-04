package Hibernate.DOA;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import Entity.Hiberenate.*;

public class VideoFilesDOA {

    // Session factory setup for VideoFiles
    SessionFactory factory = new Configuration().configure("hibernate.cfg.xml")
            .addAnnotatedClass(Videofiles.class)  // Updated to VideoFiles class
            .addAnnotatedClass(User.class)       // Adding User class mapping
            .buildSessionFactory();

    // Method to add video file details to the database
    public void addVideoFileDetails(Videofiles videoFile, User user) {
        Session session = factory.getCurrentSession();
        session.beginTransaction();
        
        // Link Video file with the user
        videoFile.setUser(user); // This line associates the video file with the user

        session.save(videoFile);
        session.getTransaction().commit();
        System.out.println(videoFile.getFileName() + " video file got added for user: " + user.getUsername());
    }

    // Method to list all video files
    public List<Videofiles> listVideoFiles() {
        Session session = factory.getCurrentSession();
        session.beginTransaction();
        List<Videofiles> videoFiles = session.createQuery("from Videofiles", Videofiles.class).getResultList();
        return videoFiles;
    }

    // Method to update information of a specific video file
    public void updateVideoFileInformation(int id, String label, String caption) {
        Session session = factory.getCurrentSession();
        session.beginTransaction();

        // Fetch the existing video file record
        Videofiles videoFile = session.get(Videofiles.class, id);

        // Update the fields of the video file
        videoFile.setLabel(label);
        videoFile.setCaption(caption);

        // Commit the transaction
        session.getTransaction().commit();
    }

    // Method to get a specific video file by its ID
    public Videofiles getVideoFile(int videoId) {
        Session session = factory.getCurrentSession();
        session.beginTransaction();
        Videofiles videoFile = session.get(Videofiles.class, videoId);
        session.getTransaction().commit();
        return videoFile;
    }

    // Method to delete a video file by its ID
    public void deleteVideoFile(int videoId) {
        Session session = factory.getCurrentSession();
        session.beginTransaction();
        Videofiles videoFile = session.get(Videofiles.class, videoId);
        session.delete(videoFile);
        session.getTransaction().commit();
    }

    // Method to search for video files by a query string (searching filename, label, and caption)
    public List<Videofiles> searchVideoFiles(String query) {
        Session session = factory.getCurrentSession();
        session.beginTransaction();

        try {
            Integer id = null;
            try {
                id = Integer.parseInt(query);
            } catch (NumberFormatException e) {}

            String hql = "FROM Videofiles v WHERE "
                    + "LOWER(v.fileName) LIKE LOWER(:query) OR "
                    + "LOWER(v.caption) LIKE LOWER(:query) OR "
                    + "LOWER(v.label) LIKE LOWER(:query)";

            if (id != null) {
                hql += " OR v.id = :id";
            }

            hql += " ORDER BY v.id DESC";

            Query<Videofiles> queryObj = session.createQuery(hql, Videofiles.class)
                    .setParameter("query", "%" + query + "%");

            if (id != null) {
                queryObj.setParameter("id", id);
            }

            List<Videofiles> results = queryObj.getResultList();
            session.getTransaction().commit();
            return results;
        } catch (Exception e) {
            session.getTransaction().rollback();
            throw e;
        }
    }
   

    public void closeFactory() {
        if(factory != null && !factory.isClosed()) {
            factory.close();
        }
    }
}
