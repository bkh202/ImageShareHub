<%@ page import="Entity.Hiberenate.PdfFiles" %>
<%@ include file="/include/header.jsp"%>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.3/css/all.min.css">
<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/Style5.css">

<div class="container mtb">
    <div class="row">
        <!-- PDF view div aligned to the left -->
        <div class="col-lg-6 pdf-view-container">
            <h2>Share PDF</h2>
            <embed src='pdf?name=${pdffiles.fileName}' type="application/pdf" class="pdf-thumbnail" style="max-width: 300px; height: auto;"/>
            
            <div class="share-options mt-3">
                <h4>Share via:</h4>
                
                <!-- Email sharing -->
                <form action="PdfUpload?action=shareViaEmail" method="post" class="mb-3">
                    <input type="hidden" name="pdfId" value="${pdffiles.id}">
                    <div class="form-group">
                        <label>Email Address:</label>
                        <input type="email" name="email" class="form-control" required>
                    </div>
                    <div class="form-group">
                        <label>Message (optional):</label>
                        <textarea name="message" class="form-control"></textarea>
                    </div>
                    <button type="submit" class="btn btn-primary">Send via Email</button>
                </form>
                
                <!-- Social media sharing -->
                <div class="social-share">
                    <%
                    String pdfUrl = "http://yourdomain.com" + request.getContextPath() + "/pdf?name=" + 
                                      ((PdfFiles)request.getAttribute("Pdffile")).getFileName();
                    String shareText = "Check out this PDF!";
                    %>
                    <a href="https://www.facebook.com/sharer/sharer.php?u=<%= pdfUrl %>" 
                       target="_blank" class="btn btn-facebook">
                        <i class="fab fa-facebook"></i> Share on Facebook
                    </a>
                    <a href="https://twitter.com/intent/tweet?text=<%= shareText %>&url=<%= pdfUrl %>" 
                       target="_blank" class="btn btn-twitter">
                        <i class="fab fa-twitter"></i> Share on Twitter
                    </a>
                    <a href="whatsapp://send?text=<%= shareText %> <%= pdfUrl %>" 
                       target="_blank" class="btn btn-whatsapp">
                        <i class="fab fa-whatsapp"></i> Share on WhatsApp
                    </a>
                </div>
                
                <!-- Direct link sharing -->
                <div class="direct-link mt-3">
                    <h5>Direct Link:</h5>
                    <div class="input-group">
                        <input type="text" id="shareLink" class="form-control" 
                               value="<%= pdfUrl %>" readonly>
                        <div class="input-group-append">
                            <button class="btn btn-secondary" onclick="copyToClipboard()">
                                Copy Link
                            </button>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <!-- Optional: Add an empty column to push content to the left -->
        <div class="col-lg-6"></div>
    </div>
</div>

<script>
function copyToClipboard() {
    var copyText = document.getElementById("shareLink");
    copyText.select();
    document.execCommand("copy");
    alert("Link copied to clipboard!");
}
</script>

<%@ include file="/include/footer.jsp"%>
