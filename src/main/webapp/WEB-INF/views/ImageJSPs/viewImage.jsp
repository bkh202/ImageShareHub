<%@ include file="/include/header.jsp"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="Entity.Hiberenate.*"%>

<link rel="stylesheet" type="text/css"
    href="${pageContext.request.contextPath}/css/viewImage.css">

<div class="image-viewer-container">
    <%
    files File = (files) request.getAttribute("File");
    // Use context-relative path instead of absolute path
    String imagePath = (String)request.getAttribute("UploadDir");
    %>
    
    <div class="image-display-wrapper">
        <!-- Image Preview Section -->
        <div class="image-preview">
           
                <img src="${pageContext.request.contextPath}/image?name=<%= File.getFileName() %>" />
                
        </div>
        
        <!-- Rest of your code remains the same -->
        <div class="image-meta">
            <h2>Image Details</h2>
            
            <div class="meta-grid">
                <div class="meta-label">File Name</div>
                <div class="meta-value"><%= File.getFileName() %></div>
                
                <% if(File.getLabel() != null && !File.getLabel().isEmpty()) { %>
                <div class="meta-label">Title</div>
                <div class="meta-value"><%= File.getLabel() %></div>
                <% } %>
                
                <% if(File.getCaption() != null && !File.getCaption().isEmpty()) { %>
                <div class="meta-label">Description</div>
                <div class="meta-value"><%= File.getCaption() %></div>
                <% } %>
                
                <div class="meta-label">File ID</div>
                <div class="meta-value"><%= File.getId() %></div>
            </div>
            
            <div class="image-actions">
                <a href="ImageUpload?action=listingimages" class="btn btn-back">
                    <i class="fas fa-arrow-left"></i> Back to Gallery
                </a>
                
                <a href="${pageContext.request.contextPath}/ImageUpload?action=imageedit&ImageFileName=<%= File.getFileName() %>" class="btn btn-edit">
                    <i class="fas fa-edit"></i> Edit
                </a>
                
            </div>
        </div>
    </div>
</div>

<%@ include file="/include/footer.jsp"%>