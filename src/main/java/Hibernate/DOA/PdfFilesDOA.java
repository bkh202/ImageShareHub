package Hibernate.DOA;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import Entity.Hiberenate.PdfFiles;
import Entity.Hiberenate.User;

public class PdfFilesDOA {

    // Session factory setup for PdfFiles
    SessionFactory factory = new Configuration().configure("hibernate.cfg.xml")
            .addAnnotatedClass(PdfFiles.class)
            .addAnnotatedClass(User.class) // ADD this to map User also
            .buildSessionFactory();

    // 🆕 Modified method to accept user and set it
    public void addPdfFileDetails(PdfFiles pdfFile, User user) {
        Session session = factory.getCurrentSession();
        session.beginTransaction();

        // Link PDF with user
        pdfFile.setUser(user); // 🔑 This line ensures user_id is saved correctly

        session.save(pdfFile);
        session.getTransaction().commit();
        System.out.println(pdfFile.getFileName() + " PDF file got added for user: " + user.getUsername());
    }

    public List<PdfFiles> listPdfFiles() {
        Session session = factory.getCurrentSession();
        session.beginTransaction();
        List<PdfFiles> pdfFiles = session.createQuery("from PdfFiles", PdfFiles.class).getResultList();
        return pdfFiles;
    }

    public void updatePdfFileInformation(int id, String label, String caption) {
        Session session = factory.getCurrentSession();
        session.beginTransaction();
        PdfFiles pdfFile = session.get(PdfFiles.class, id);
        pdfFile.setLabel(label);
        pdfFile.setCaption(caption);
        session.getTransaction().commit();
    }

    public PdfFiles getPdfFile(int pdffileId) {
        Session session = factory.getCurrentSession();
        session.beginTransaction();
        PdfFiles pdfFile = session.get(PdfFiles.class, pdffileId);
        session.getTransaction().commit();
        return pdfFile;
    }

    public void deletePdfFile(int pdffileId) {
        Session session = factory.getCurrentSession();
        session.beginTransaction();
        PdfFiles pdfFile = session.get(PdfFiles.class, pdffileId);
        session.delete(pdfFile);
        session.getTransaction().commit();
    }

    public List<PdfFiles> searchPdfFiles(String query) {
        Session session = factory.getCurrentSession();
        session.beginTransaction();

        try {
            Integer id = null;
            try {
                id = Integer.parseInt(query);
            } catch (NumberFormatException e) {}

            String hql = "FROM PdfFiles p WHERE "
                    + "LOWER(p.fileName) LIKE LOWER(:query) OR "
                    + "LOWER(p.caption) LIKE LOWER(:query) OR "
                    + "LOWER(p.label) LIKE LOWER(:query)";

            if (id != null) {
                hql += " OR p.id = :id";
            }

            hql += " ORDER BY p.id DESC";

            Query<PdfFiles> queryObj = session.createQuery(hql, PdfFiles.class)
                    .setParameter("query", "%" + query + "%");

            if (id != null) {
                queryObj.setParameter("id", id);
            }

            List<PdfFiles> results = queryObj.getResultList();
            session.getTransaction().commit();
            return results;
        } catch (Exception e) {
            session.getTransaction().rollback();
            throw e;
        }
    }
    

	

}
