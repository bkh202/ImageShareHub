package Org.Hibernate.upload;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Collection;
import java.util.List;

import Entity.Hiberenate.PdfFiles;
import Entity.Hiberenate.User;
import Entity.Hiberenate.files;
import Hibernate.DOA.FilesDOA;
import Hibernate.DOA.PdfFilesDOA;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

@WebServlet("/PdfUpload")
@MultipartConfig(fileSizeThreshold = 2 * 1024 * 1024, // 2MB
        maxFileSize = 20 * 1024 * 1024, // 20MB for PDFs
        maxRequestSize = 50 * 1024 * 1024 // 50MB for the entire request
)
public class PdfUpload extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String UPLOAD_DIR = "D:/Pdfs/"; // Path for PDFs

    // Handle GET requests
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Check if user is logged in
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/site?action=login");
            return;
        }
        String action = request.getParameter("action");

        if (action != null) {
            action = action.toLowerCase();

            switch (action) {
                case "upload":
                    request.getRequestDispatcher("/WEB-INF/views/pdfJSPs/PDFUpload.jsp").forward(request, response);
                    return;
                case "listingpdfs":
                    listingPdfs(request, response);
                    break;
                case "viewpdf":
                    viewPdf(request, response);
                    break;
                case "deletepdf":
                    deletePdf(request, response);
                    break;
                case "search":
                    searchPdf(request, response);
                    break;
                case "sharepdf":
                	SharePdfs(request,response);
                	break;

                default:
                    request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
                    break;
            }
        } else {
            request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
        }
    }

    private void searchPdf(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String query = request.getParameter("query");
        List<PdfFiles> searchResults = new PdfFilesDOA().searchPdfFiles(query);
        request.setAttribute("title", "Search Results");
        request.setAttribute("UploadDir", UPLOAD_DIR);
        request.setAttribute("PfdFiles", searchResults);
        request.setAttribute("searchQuery", query);

        request.getRequestDispatcher("/WEB-INF/views/pdfJSPs/PDFListing.jsp").forward(request, response);
    }
    private void SharePdfs(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int pdffileId= Integer.parseInt(request.getParameter("pdfId"));
		PdfFiles Pdffile= new PdfFilesDOA().getPdfFile(pdffileId);
		
		// set Image Information for the share image
		request.setAttribute("Pdffile", Pdffile);
		request.setAttribute("uploadDir", UPLOAD_DIR);
		request.setAttribute("title", "Share Image");
		
		request.getRequestDispatcher("/WEB-INF/views/pdfJSPs/PDFShare.jsp").forward(request, response);
		
	}

    private void deletePdf(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Handle PDF deletion
        int pdffileId = Integer.parseInt(request.getParameter("pdfId"));
        PdfFiles file = new PdfFilesDOA().getPdfFile(pdffileId);
        new PdfFilesDOA(). deletePdfFile(pdffileId);

        // Delete the PDF from the system
        File fileOnDisc = new File(UPLOAD_DIR + file.getFileName());
        if (fileOnDisc.delete()) {
            System.out.println("The PDF got deleted!");
        } else {
            System.out.println("The PDF file was not deleted!");
        }
        listingPdfs(request, response);
    }

    private void viewPdf(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int pdffileId = Integer.parseInt(request.getParameter("pdfId"));
        PdfFiles Pdffile = new PdfFilesDOA().getPdfFile(pdffileId);
        request.setAttribute("title", "View PDF");
        request.setAttribute("Pdffile", Pdffile);
        request.setAttribute("uploadDir", UPLOAD_DIR);
        request.getRequestDispatcher("/WEB-INF/views/pdfJSPs/PDFViewer.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if (action != null) {
            action = action.toLowerCase();

            switch (action) {
                case "upload":
                    upload(request, response);
                    break;
                case "updateinformation":
                    updateInformation(request, response);
                    break;
                default:
                    request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
                    break;
            }
        } else {
            request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
        }
    }

    private void updateInformation(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int pdffileId= Integer.parseInt(request.getParameter("pdfId"));
        String label = request.getParameter("label");
        String caption = request.getParameter("caption");

        @SuppressWarnings("unused")
		PdfFiles Pdffile = new PdfFiles(pdffileId, label, caption);

        // Update PDF information in the database
        new PdfFilesDOA(). updatePdfFileInformation(pdffileId, label, caption);
        listingPdfs(request, response);
    }

    private void listingPdfs(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Use web-accessible path for PDF files
        request.setAttribute("title", "Listing PDFs");
        request.setAttribute("UploadDir", UPLOAD_DIR);
        List<PdfFiles> Pdffiles = new PdfFilesDOA().listPdfFiles();
        request.setAttribute("PfdFiles", Pdffiles);
        request.getRequestDispatcher("/WEB-INF/views/pdfJSPs/PDFListing.jsp").forward(request, response);
    }

    public void upload(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("title", "Upload PDF");
        File uploadDir = new File(UPLOAD_DIR);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }

        int successCount = 0;

        try {
            // Fetching logged-in user from the session
            User user = (User) request.getSession().getAttribute("user");

            if (user == null) {
                request.setAttribute("error", "You must be logged in to upload a PDF.");
                request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
                return;
            }

            Collection<Part> parts = request.getParts();

            for (Part filePart : parts) {
                String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
                if (fileName == null || fileName.isEmpty()) {
                    continue;
                }

                String filePath = UPLOAD_DIR + fileName;
                try (InputStream fileContent = filePart.getInputStream()) {
                    // Save the file to disk
                    Files.copy(fileContent, Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);

                    // Create PdfFiles object and associate it with the logged-in user
                    PdfFiles pdf = new PdfFiles();
                    pdf.setFileName(fileName);
                    pdf.setLabel("Default Label"); // Or get it from request if provided
                    pdf.setCaption("Default Caption"); // Or get it from request if provided
                    pdf.setUser(user);  // Link the PDF file with the logged-in user

                    // Save PDF file information in the database
                    new PdfFilesDOA().addPdfFileDetails(pdf, user);
                    successCount++;
                }
            }

            if (successCount >= 1) {
                // Redirect to PDF listing after successful upload
                request.getRequestDispatcher("/WEB-INF/views/pdfJSPs/PDFListing.jsp").forward(request, response);
            } else {
                request.setAttribute("error", "No files were uploaded");
                request.getRequestDispatcher("/WEB-INF/views/pdfJSPs/PDFListing.jsp").forward(request, response);
            }
        } catch (Exception e) {
            request.setAttribute("error", "PDF upload failed: " + e.getMessage());
            request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
        }
    }

}
