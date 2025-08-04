<%@ include file="/include/header.jsp"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="Entity.Hiberenate.Videofiles"%>

<link rel="stylesheet" type="text/css"
    href="${pageContext.request.contextPath}/css/viewVideo.css">

<div class="video-viewer-container">
    <%
    Videofiles video = (Videofiles) request.getAttribute("videoview");
    // Use context-relative path instead of absolute path
    String videoPath = (String)request.getAttribute("UploadDir");
    %>
    
    <div class="video-display-wrapper">
        <!-- Video Preview Section -->
        <div class="video-preview">
            <video controls>
                <source src="${pageContext.request.contextPath}/video?name=<%= video.getFileName() %>" type="video/mp4">
                Your browser does not support the video tag.
            </video>
        </div>
        
        <!-- Rest of your code remains the same -->
        <div class="video-meta">
            <h2>Video Details</h2>
            
            <div class="meta-grid">
                <div class="meta-label">File Name</div>
                <div class="meta-value"><%= video.getFileName() %></div>
                
                <% if(video.getLabel() != null && !video.getLabel().isEmpty()) { %>
                <div class="meta-label">Title</div>
                <div class="meta-value"><%= video.getLabel() %></div>
                <% } %>
                
                <% if(video.getCaption() != null && !video.getCaption().isEmpty()) { %>
                <div class="meta-label">Description</div>
                <div class="meta-value"><%= video.getCaption() %></div>
                <% } %>
                
                <div class="meta-label">File ID</div>
                <div class="meta-value"><%= video.getId() %></div>
            </div>
            
            <div class="video-actions">
                <a href="VideoUpload?action=listingvideos" class="btn btn-back">
                    <i class="fas fa-arrow-left"></i> Back to Gallery
                </a>
                <a href="${pageContext.request.contextPath}/VideoUpload?action=editvideo&videoFileName=<%= video.getFileName() %>" class="btn btn-edit">

                    <i class="fas fa-edit"></i> Edit
                </a>
                
            </div>
        </div>
    </div>
</div>

<%@ include file="/include/footer.jsp"%>
