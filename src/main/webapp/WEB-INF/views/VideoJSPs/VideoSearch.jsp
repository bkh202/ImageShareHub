<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="Entity.Hiberenate.Videofiles" %>

<%
    String searchQuery = (String) request.getAttribute("searchQuery");
    String uploadDir = (String) request.getAttribute("uploadDir"); // corrected typo
    List<Videofiles> videoList = (List<Videofiles>) request.getAttribute("videos");
%>

<!DOCTYPE html>
<html>
<head>
    <title>
        <% if (searchQuery != null && !searchQuery.isEmpty()) { %>
            Search Results for "<%= searchQuery %>"
        <% } else { %>
            All Videos
        <% } %>
    </title>
    <!-- Include your CSS files here -->
</head>
<body>
    <!-- Include your navbar here -->

    <div class="container">
        <% if (searchQuery != null && !searchQuery.isEmpty()) { %>
            <h2>Search Results for "<%= searchQuery %>"</h2>
            <% if (videoList == null || videoList.isEmpty()) { %>
                <div class="alert alert-info">No videos found matching your search.</div>
            <% } %>
        <% } else { %>
            <h2>All Videos</h2>
        <% } %>
        
        <div class="row">
            <% if (videoList != null) {
                for (Videofiles video : videoList) { %>
                    <div class="col-md-4 mb-4">
                        <div class="card">
                            <video width="100%" height="auto" controls class="card-img-top">
                                <source src="<%= uploadDir %><%= video.getFileName() %>" type="video/mp4">
                                Your browser does not support the video tag.
                            </video>
                            <div class="card-body">
                                <h5 class="card-title"><%= video.getCaption() %></h5>
                                <p class="card-text">
                                    <span class="badge bg-primary"><%= video.getLabel() %></span>
                                    <small class="text-muted">ID: <%= video.getId() %></small>
                                </p>
                                <a href="VideoUpload?action=viewvideo&videoId=<%= video.getId() %>" 
                                   class="btn btn-primary">View Details</a>
                            </div>
                        </div>
                    </div>
                <% }
            } %>
        </div>
    </div>
</body>
</html>
