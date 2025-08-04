package Org.Hibernate.upload;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Collection;
import java.util.List;

import Entity.Hiberenate.User;
import Entity.Hiberenate.files;
import Hibernate.DOA.FilesDOA;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

@WebServlet("/ImageUpload")
@MultipartConfig(fileSizeThreshold = 2 * 1024 * 1024, // 2MB
		maxFileSize = 10 * 1024 * 1024, // 10MB
		maxRequestSize = 50 * 1024 * 1024 // 50MB
)
public class ImageUpload extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String UPLOAD_DIR = "D:/images/";

	
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
		 // Check if user is logged in
	    HttpSession session = request.getSession(false);
	    if(session == null || session.getAttribute("user") == null) {
	        response.sendRedirect(request.getContextPath() + "/site?action=login");
	        return;
	    }
	    String action = request.getParameter("action");
	    
	    if (action != null) {
	        action = action.toLowerCase();
	        
	        switch (action) {
	        case "upload":
	        	request.getRequestDispatcher("/WEB-INF/views/ImageJSPs/Upload.jsp").forward(request, response);
	        	return;
	            case "listingimages":
	    			Listingimages(request, response);
	    			break;
	    		case "viewimage":
	    			viewImage(request, response);
	    			break;
	    		case "deleteimage":
	    			deleteImage(request, response);
	    			break;
	    		case "shareimage":
	    			shareImage(request,response);
	    			break;
	    		case "search":
	    			searchImage(request,response);
	    			break;
	    		case "imageedit":
	    			ImageEdit(request,response);
	    			break;

	    		default:
	    			request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
	    			break;
	        }
	    }else {
	        request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
	    }
	    
	  
	}

	private void ImageEdit(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 String videoFileName = request.getParameter("ImageFileName"); // Ensure this parameter is passed
		    request.setAttribute("ImageFileName", videoFileName);
		    
		    request.getRequestDispatcher("/WEB-INF/views/ImageJSPs/EditImage.jsp")
		           .forward(request, response);
		
	}

	private void searchImage(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 String query= request.getParameter("query");
		 List<files> searchResults = new FilesDOA().searchFiles(query);
		 request.setAttribute("title", "Search Results");
		 request.setAttribute("UploadDir", UPLOAD_DIR); 
		 request.setAttribute("files", searchResults);
		 request.setAttribute("searchQuery", query);
		 
		 request.getRequestDispatcher("/WEB-INF/views/ImageJSPs/Listingimages.jsp").forward(request, response);
		
	}

	private void shareImage(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int fileId= Integer.parseInt(request.getParameter("fileId"));
		files file= new FilesDOA().getFile(fileId);
		
		// set Image Information for the share image
		request.setAttribute("file", file);
		request.setAttribute("uploadDir", UPLOAD_DIR);
		request.setAttribute("title", "Share Image");
		
		request.getRequestDispatcher("/WEB-INF/views/ImageJSPs/shareImage.jsp").forward(request, response);
		
	}

	private void deleteImage(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// this is for web page image deletion
		int fileId = Integer.parseInt(request.getParameter("fileId"));
		files file = new FilesDOA().getFile(fileId);
		new FilesDOA().deleteFile(fileId);

		// this is for File System image Deletion

		File fileOnDisc = new File(UPLOAD_DIR + file.getFileName());
		if (fileOnDisc.delete()) {
			System.out.println("the Image got deleted!");
		} else {
			System.out.println("the file is not Deleted!");
		}
		Listingimages(request, response);

	}

	private void viewImage(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int fileId = Integer.parseInt(request.getParameter("fileId"));
		files File = new FilesDOA().getFile(fileId);
		 request.setAttribute("title", "ViewImage");
		request.setAttribute("File", File);
		request.setAttribute("UploadDir", UPLOAD_DIR);
		request.getRequestDispatcher("/WEB-INF/views/ImageJSPs/viewImage.jsp").forward(request, response);

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
	    String action = request.getParameter("action");
	    
	    if (action != null) {
	        action = action.toLowerCase();
	        
	        switch (action) {
	            case "upload":  // Changed from "Upload" to match form
	                Upload(request, response);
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
		int fileId = Integer.parseInt(request.getParameter("fileId"));
		String label = request.getParameter("label");
		String caption = request.getParameter("caption");

		files File = new files(fileId, label, caption);

		// Update only the fields we want to change
		new FilesDOA().UpdateInformation(fileId, label, caption);
		Listingimages(request, response);

	}

	private void Listingimages(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Use a web-accessible path instead of file system path
         request.setAttribute("title", "Listingimages");
		request.setAttribute("UplaodDir", UPLOAD_DIR);
		List<files> files = new FilesDOA().listFile();
		request.setAttribute("files", files);
		request.getRequestDispatcher("/WEB-INF/views/ImageJSPs/Listingimages.jsp").forward(request, response);
	}

	public void Upload(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    request.setAttribute("title", "Upload Image");

    // Get the logged-in user from session
    User user = (User) request.getSession().getAttribute("user");

    // Check if user is logged in
    if (user == null) {
        request.setAttribute("error", "You must be logged in to upload files");
        request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
        return;
    }

    // Set up the upload directory
    File uploadDir = new File(UPLOAD_DIR);
    if (!uploadDir.exists()) {
        uploadDir.mkdirs();
    }

    int successCount = 0;
    try {
        Collection<Part> parts = request.getParts();

        // Loop through each part (file) in the request
        for (Part filePart : parts) {
            String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
            if (fileName == null || fileName.isEmpty()) {
                continue;
            }

            String filePath = UPLOAD_DIR + fileName;

            try (InputStream fileContent = filePart.getInputStream()) {
                // Save the uploaded file to the server
                Files.copy(fileContent, Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);

                // Create a file object and associate it with the logged-in user
                files file = new files();
                file.setFileName(fileName);
                file.setLabel("Uploaded File");  // Set appropriate label if required
                file.setCaption("File uploaded by " + user.getUsername());  // Caption can include user information or additional details

                // Save the file details and link it with the user
                FilesDOA dao = new FilesDOA();
                dao.addfilesDetails(file, user); // Pass the logged-in user to associate with the file
                successCount++;
            }
        }

        // If files were successfully uploaded, forward to the listing page
        if (successCount >= 1) {
            request.getRequestDispatcher("/WEB-INF/views/ImageJSPs/Listingimages.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "No files were uploaded");
            request.getRequestDispatcher("/WEB-INF/views/ImageJSPs/Listingimages.jsp").forward(request, response);
        }
    } catch (Exception e) {
        // Handle any exceptions that occur during file upload
        request.setAttribute("error", "File upload failed: " + e.getMessage());
        request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
    }
}

}