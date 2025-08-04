<%@ page import="Entity.Hiberenate.Videofiles" %>
<%@ include file="/include/header.jsp"%>
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.3/css/all.min.css">
<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/Style5.css">

<div class="container mtb">
    <div class="row">
        <!-- Video view div aligned to the left -->
        <div class="col-lg-6 video-view-container">
            <h2>Share Video</h2>
            
            <!-- Embed Video Player -->
            <video controls class="img-thumbnail" style="max-width: 300px;">
                <source src="video?name=${videofiles.fileName}" type="video/mp4">
                Your browser does not support the video tag.
            </video>
            
            <div class="share-options mt-3">
                <h4>Share via:</h4>
                
                <!-- Email sharing -->
                <form action="VideoUpload?action=shareViaEmail" method="post" class="mb-3">
                    <input type="hidden" name="videoId" value="${videofiles.id}">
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
                    String videoUrl = "http://yourdomain.com" + request.getContextPath() + "/video?name=" + 
                                      ((Videofiles)request.getAttribute("video")).getFileName();
                    String shareText = "Check out this video!";
                    %>
                    <a href="https://www.facebook.com/sharer/sharer.php?u=<%= videoUrl %>" 
                       target="_blank" class="btn btn-facebook">
                        <i class="fab fa-facebook"></i> Share on Facebook
                    </a>
                    <a href="https://twitter.com/intent/tweet?text=<%= shareText %>&url=<%= videoUrl %>" 
                       target="_blank" class="btn btn-twitter">
                        <i class="fab fa-twitter"></i> Share on Twitter
                    </a>
                    <a href="whatsapp://send?text=<%= shareText %> <%= videoUrl %>" 
                       target="_blank" class="btn btn-whatsapp">
                        <i class="fab fa-whatsapp"></i> Share on WhatsApp
                    </a>
                </div>
                
                <!-- Direct link sharing -->
                <div class="direct-link mt-3">
                    <h5>Direct Link:</h5>
                    <div class="input-group">
                        <input type="text" id="shareLink" class="form-control" 
                               value="<%= videoUrl %>" readonly>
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
