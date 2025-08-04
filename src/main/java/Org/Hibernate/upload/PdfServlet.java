package Org.Hibernate.upload;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/pdf")
public class PdfServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Retrieve the PDF file name from the request parameter
        String fileName = request.getParameter("name");
        
        // Specify the location of PDF files on the server
        File file = new File("D:/Pdfs/" + fileName);
        
        // Check if the file exists
        if (!file.exists()) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "PDF not found");
            return;
        }

        // Set the content type for PDF files
        response.setContentType("application/pdf");

        // Set the response headers for file download (if required)
        response.setContentLength((int) file.length());
        response.setHeader("Content-Disposition", "inline; filename=\"" + file.getName() + "\"");

        // Open the PDF file for reading
        FileInputStream fis = new FileInputStream(file);
        OutputStream os = response.getOutputStream();

        byte[] buffer = new byte[1024];
        int bytesRead;

        // Read and write the PDF file in chunks
        while ((bytesRead = fis.read(buffer)) != -1) {
            os.write(buffer, 0, bytesRead);
        }

        // Close the streams
        fis.close();
        os.close();
    }
}
