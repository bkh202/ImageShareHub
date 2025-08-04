
package Org.Hibernate.upload;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;

import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Collection;
import java.util.List;

import org.apache.commons.fileupload.servlet.ServletFileUpload;

import Entity.Hiberenate.User;
import Entity.Hiberenate.Videofiles;


import Hibernate.DOA.VideoFilesDOA;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;


@WebServlet("/VideoUpload")
@MultipartConfig(fileSizeThreshold = 2 * 1024 * 1024, // 2MB
		maxFileSize = 50 * 1024 * 1024, // 50MB
		maxRequestSize = 100 * 1024 * 1024 // 100MB
)
public class VideoUpload extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private static final String UPLOAD_DIR = "D:/videos/"; // Changed path for videos

	// Handle GET requests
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
	            	request.getRequestDispatcher("/WEB-INF/views/VideoJSPs/VideoUpload.jsp").forward(request, response);
	            	return;
	            case "listingvideos":
	    			listingVideos(request, response);
	    			break;
	    		case "viewvideo":
	    			viewVideo(request, response);
	    			break;
	    		case "deletevideo":
	    			deleteVideo(request, response);
	    			break;
	    		case "sharevideo":
	    			shareVideo(request,response);
	    			break;
	    		case "search":
	    			searchVideo(request,response);
	    			break;
	    		case "editvideo":
	    			editVideo(request,response);
	    			break;
	    		

	    		default:
	    			request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
	    			break;
	        }
	    } else {
	        request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
	    }
	}

	private void editVideo(HttpServletRequest request, HttpServletResponse response) 
	        throws IOException, ServletException {
	    
	    String videoFileName = request.getParameter("videoFileName"); // Ensure this parameter is passed
	    request.setAttribute("videoFileName", videoFileName);
	    
	    request.getRequestDispatcher("/WEB-INF/views/VideoJSPs/EditVideo.jsp")
	           .forward(request, response);
	}


	
	private void searchVideo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 String query= request.getParameter("query");
		 List<Videofiles> searchResults = new VideoFilesDOA().searchVideoFiles(query);
		 request.setAttribute("title", "Search Results");
		 request.setAttribute("UploadDir", UPLOAD_DIR); 
		 request.setAttribute("videos", searchResults);
		 request.setAttribute("searchQuery", query);
		 
		 request.getRequestDispatcher("/WEB-INF/views/VideoJSPs/VideoGallery.jsp").forward(request, response);
	}

	private void shareVideo(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int videoId = Integer.parseInt(request.getParameter("videoId"));
		Videofiles video = new VideoFilesDOA().getVideoFile(videoId);
		
		// Set Video Information for sharing
		request.setAttribute("video", video);
		request.setAttribute("uploadDir", UPLOAD_DIR);
		request.setAttribute("title", "Share Video");
		
		request.getRequestDispatcher("/WEB-INF/views/VideoJSPs/VideoShare.jsp").forward(request, response);
	}

	private void deleteVideo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Handle video deletion
		int videoId = Integer.parseInt(request.getParameter("videoId"));
		Videofiles file = new VideoFilesDOA().getVideoFile(videoId);
		new VideoFilesDOA().deleteVideoFile(videoId);

		// Delete file from the system
		File fileOnDisc = new File(UPLOAD_DIR + file.getFileName());
		if (fileOnDisc.delete()) {
			System.out.println("The video got deleted!");
		} else {
			System.out.println("The video file was not deleted!");
		}
		listingVideos(request, response);
	}

	private void viewVideo(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int videoId = Integer.parseInt(request.getParameter("videoId"));
		Videofiles video = new VideoFilesDOA().getVideoFile(videoId);
		request.setAttribute("title", "View Video");
		request.setAttribute("videoview", video);
		request.setAttribute("uploadDir", UPLOAD_DIR);
		request.getRequestDispatcher("/WEB-INF/views/VideoJSPs/VideoViewer.jsp").forward(request, response);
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
		int videoId = Integer.parseInt(request.getParameter("videoId"));
		String label = request.getParameter("label");
		String caption = request.getParameter("caption");

		Videofiles file = new Videofiles(videoId, label, caption);

		// Update video information in the database
		new VideoFilesDOA().updateVideoFileInformation(videoId, label, caption);
		listingVideos(request, response);
	}

	private void listingVideos(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Use web-accessible path for video files
        request.setAttribute("title", "Listing Videos");
		request.setAttribute("UploadDir", UPLOAD_DIR);
		List<Videofiles> videos = new VideoFilesDOA().listVideoFiles();
		request.setAttribute("videos", videos);
		request.getRequestDispatcher("/WEB-INF/views/VideoJSPs/VideoGallery.jsp").forward(request, response);
	}
	public void upload(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {
	    request.setAttribute("title", "Upload Video");
	    File uploadDir = new File(UPLOAD_DIR);
	    if (!uploadDir.exists()) {
	        uploadDir.mkdirs();
	    }

	    int successCount = 0;
	    try {
	        // Get the logged-in user from the session
	        User user = (User) request.getSession().getAttribute("user");

	        if (user == null) {
	            // Handle case where user is not logged in (redirect to login or error page)
	            request.setAttribute("error", "You must be logged in to upload videos.");
	            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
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
	                Files.copy(fileContent, Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);
	                
	                // Create a VideoFiles object and link it with the logged-in user
	                Videofiles video = new Videofiles();
	                video.setFileName(fileName);
	                video.setLabel("Video Label"); // You can set the label as needed
	                video.setCaption("Video Caption"); // You can set the caption as needed
	                video.setUser(user); // Link the video with the logged-in user

	                // Save the video details to the database
	                VideoFilesDOA dao = new VideoFilesDOA();
	                dao.addVideoFileDetails(video, user); // Pass the user here

	                successCount++;
	            }
	        }

	        if (successCount >= 1) {
	            // Redirect to video listing after successful upload
	            request.getRequestDispatcher("/WEB-INF/views/VideoJSPs/VideoGallery.jsp").forward(request, response);
	        } else {
	            request.setAttribute("error", "No files were uploaded");
	            request.getRequestDispatcher("/WEB-INF/views/VideoJSPs/VideoGallery.jsp").forward(request, response);
	        }
	    } catch (Exception e) {
	        request.setAttribute("error", "Video upload failed: " + e.getMessage());
	        request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
	    }
	}

}
