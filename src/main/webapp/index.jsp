<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="/include/header5.jsp"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="description" content="Image Share Hub - Share your photos and videos with the world" >
    <title>Image Share Hub | Home</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/public.css">
    <link rel="icon" href="${pageContext.request.contextPath}/images/favicon.ico" type="image/x-icon">
</head>
<body>
    <main class="container mtb">
        <div class="row">
            <div class="col-lg-12">
                <div class="upload-section">
                    <!-- Hero Section -->
                    <section class="hero">
                        <h1>Welcome to Image Share Hub</h1>
                        <p class="lead">Your premier platform for sharing visual content with friends, family, and the world </p>
                        <div class="cta-buttons">
                            <a href="${pageContext.request.contextPath}/site?action=login" class="btn btn-primary">Login</a>
                            <a href="${pageContext.request.contextPath}/site?action=signup" class="btn btn-secondary">Sign Up</a>
                        </div>
                    </section>

                    <!-- Features Section -->
                    <section class="features">
                        <h2>Why Choose Image Share Hub?</h2>
                        <div class="feature-grid">
                            <div class="feature-item">
                                <i class="icon-upload"></i>
                                <h3>Easy Uploads</h3>
                                <p style="color:#808080;">Drag and drop interface for effortless content sharing</p>
                            </div>
                            <div class="feature-item">
                                <i class="icon-privacy"></i>
                                <h3>Privacy Control</h3>
                                <p  style="color:#808080;">Choose who sees your content with granular privacy settings</p>
                            </div>
                            <div class="feature-item">
                                <i class="icon-storage"></i>
                                <h3>Generous Storage</h3>
                                <p  style="color:#808080;">10GB free storage with premium options available</p>
                            </div>
                        </div>
                    </section>

                    <!-- Application Instructions -->
                    <section class="instructions">
                        <h2>How to Use Image Share Hub</h2>
                        <p class="intro">Follow these simple steps to share your photos and videos:</p>
                        <ol class="step-list">
                            <li class="step">
                                <strong>Create an Account:</strong> 
                                <a href="${pageContext.request.contextPath}/site?action=signup" class="btn-link">Sign up</a> 
                                for a free account or 
                                <a href="${pageContext.request.contextPath}/site?action=login" class="btn-link">log in</a> 
                                if you're already a member.
                            </li>
                            <li class="step">
                                <strong>Upload Content:</strong> 
                                Use our simple uploader to add photos (.jpg, .png) and videos (.mp4, .mov) 
                                from your device or cloud storage.
                            </li>
                            <li class="step">
                                <strong>Organize & Share:</strong> 
                                Create albums, add descriptions, and share via links, email, or social media.
                            </li>
                            <li class="step">
                                <strong>Manage Your Gallery:</strong> 
                                Edit, delete, or update your content anytime with our intuitive dashboard.
                            </li>
                        </ol>
                    </section>

                    <!-- Supported Formats -->
                    <section class="formats">
                        <h3>Supported File Formats</h3>
                        <div class="format-table">
                            <div class="format-row">
                                <span class="format-type">Images</span>
                                <span class="format-extensions">JPG, PNG, GIF, BMP, WEBP</span>
                            </div>
                            <div class="format-row">
                                <span class="format-type">Videos</span>
                                <span class="format-extensions">MP4, MOV, AVI, WMV, FLV</span>
                            </div>
                            <div class="format-row">
                                <span class="format-type">Max File Size</span>
                                <span class="format-extensions">100MB (Free), 2GB (Premium)</span>
                            </div>
                        </div>
                    </section>

                    <!-- Testimonials -->
                    <section class="testimonials">
                        <h3>What Our Users Say</h3>
                        <div class="testimonial">
                            <blockquote>
                                "Image Share Hub revolutionized how I share family photos. The privacy controls are excellent!"
                            </blockquote>
                            <cite>- Sarah J., Photographer</cite>
                        </div>
                    </section>

                    <div class="disclaimer">
                        <p>This is the public landing page for Image Share Hub. All visitors can access this page. 
                        <a href="${pageContext.request.contextPath}/site?action=privacy" class="btn-link">Privacy Policy</a> | 
                        <a href="${pageContext.request.contextPath}/site?action=terms" class="btn-link">Terms of Service</a></p>
                    </div>
                </div>
            </div>
        </div>
    </main>

    <%@ include file="/include/footer.jsp"%>
</body>
</html>