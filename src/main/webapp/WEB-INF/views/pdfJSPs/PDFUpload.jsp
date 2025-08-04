 <%@ include file="/include/header.jsp"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/Upload.css">

<div class="container mtb">
    <div class="upload-section">
        <h2>Upload PDF</h2>
        <hr />
        <form class="upload-form"
              action="${pageContext.request.contextPath}/PdfUpload" method="post" enctype="multipart/form-data">
            
            <label>Select PDF:</label>
            <div class="file-input-wrapper">
                <input type="file" name="pdf" id="fileInput" required multiple />
                <label for="fileInput" class="file-input-label">Choose PDF files</label>
            </div>
            <input type="hidden" name="action" value="Upload">
            <input type="submit" class="upload-btn" value="Upload">
        </form>
    </div>
</div>

<%@ include file="/include/footer.jsp"%>
 