<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="Entity.Hiberenate.files" %>

<%
    String searchQuery = (String) request.getAttribute("searchQuery");
    String uploadDir = (String) request.getAttribute("UplaodDir");
    List<files> filesList = (List<files>) request.getAttribute("files");
%>

<!DOCTYPE html>
<html>
<head>
    <title>
        <% if (searchQuery != null && !searchQuery.isEmpty()) { %>
            Search Results for "<%= searchQuery %>"
        <% } else { %>
            All Images
        <% } %>
    </title>
    <!-- Include your CSS files here -->
</head>
<body>
    <!-- Include your navbar here -->

    <div class="container">
        <% if (searchQuery != null && !searchQuery.isEmpty()) { %>
            <h2>Search Results for "<%= searchQuery %>"</h2>
            <% if (filesList == null || filesList.isEmpty()) { %>
                <div class="alert alert-info">No images found matching your search.</div>
            <% } %>
        <% } else { %>
            <h2>All Images</h2>
        <% } %>
        
        <div class="row">
            <% if (filesList != null) {
                for (files file : filesList) { %>
                    <div class="col-md-4 mb-4">
                        <div class="card">
                            <img src="<%= uploadDir %><%= file.getFileName() %>" 
                                 class="card-img-top" alt="<%= file.getCaption() %>">
                            <div class="card-body">
                                <h5 class="card-title"><%= file.getCaption() %></h5>
                                <p class="card-text">
                                    <span class="badge bg-primary"><%= file.getLabel() %></span>
                                    <small class="text-muted">ID: <%= file.getId() %></small>
                                </p>
                                <a href="ImageUpload?action=viewimage&fileId=<%= file.getId() %>" 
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