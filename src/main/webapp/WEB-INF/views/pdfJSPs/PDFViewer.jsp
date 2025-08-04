<%@ include file="/include/header.jsp"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="Entity.Hiberenate.*"%>

<link rel="stylesheet" type="text/css"
    href="${pageContext.request.contextPath}/css/pdfview.css">

<div class="pdf-viewer-container">
    <%
    PdfFiles pdf = (PdfFiles) request.getAttribute("Pdffile");
    // Use context-relative path instead of absolute path
    String pdfPath = (String)request.getAttribute("UploadDir");
    %>
    
    <div class="pdf-display-wrapper">
        <!-- PDF Preview Section -->
        <div class="pdf-preview">
            <embed src="${pageContext.request.contextPath}/pdf?name=<%= pdf.getFileName() %>" 
                   type="application/pdf" width="100%" height="600px">
        </div>
        
        <!-- Rest of your code remains the same -->
        <div class="pdf-meta">
            <h2>PDF Details</h2>
            
            <div class="meta-grid">
                <div class="meta-label">File Name</div>
                <div class="meta-value"><%= pdf.getFileName() %></div>
                
                <% if(pdf.getLabel() != null && !pdf.getLabel().isEmpty()) { %>
                <div class="meta-label">Title</div>
                <div class="meta-value"><%= pdf.getLabel() %></div>
                <% } %>
                
                <% if(pdf.getCaption() != null && !pdf.getCaption().isEmpty()) { %>
                <div class="meta-label">Description</div>
                <div class="meta-value"><%= pdf.getCaption() %></div>
                <% } %>
                
                <div class="meta-label">File ID</div>
                <div class="meta-value"><%= pdf.getId() %></div>
            </div>
            
            <div class="pdf-actions">
                <a href="PdfUpload?action=listingpdfs" class="btn btn-back">
                    <i class="fas fa-arrow-left"></i> Back to Gallery
                </a>
                
                
            </div>
        </div>
    </div>
</div>

<%@ include file="/include/footer.jsp"%>
