<%@ include file="/include/header.jsp" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/DashBoard.css">
<title><%=request.getAttribute("title")%></title>
<div class="container mtb">
    <div class="row">
        <!-- Sidebar Left -->
        <div class="col-lg-3">
            <div class="dashboard-sidebar">
                <div class="user-profile">
                    <h4>Welcome, ${user.fullName}!</h4>
                    <p class="text-muted">@${user.username}</p>
                </div>
                <ul class="dashboard-menu">
                    <li class="active">
                        <a href="#">
                            <i class="fas fa-tachometer-alt"></i> Dashboard
                        </a>
                    </li>
                    <li>
                        <a href="${pageContext.request.contextPath}/ImageUpload?action=Upload">
                            <i class="fas fa-upload"></i> Upload Images
                        </a>
                    </li>
                    <li>
                        <a href="${pageContext.request.contextPath}/ImageUpload?action=Listingimages">
                            <i class="fas fa-images"></i> View Images
                        </a>
                    </li>
                    <li>
                        <a href="${pageContext.request.contextPath}/VideoUpload?action=upload">
                            <i class="fas fa-video"></i> Upload Videos
                        </a>
                    </li>
                    <li>
                        <a href="${pageContext.request.contextPath}/VideoUpload?action=listingvideos">
                            <i class="fas fa-eye"></i> View Videos
                        </a>
                    </li>
                    <li>
                        <a href="${pageContext.request.contextPath}/PdfUpload?action=upload">
                            <i class="fas fa-file-upload"></i> Upload PDFs
                        </a>
                    </li>
                    <li>
                        <a href="${pageContext.request.contextPath}/PdfUpload?action=listingpdfs">
                            <i class="fas fa-file-alt"></i> View PDFs
                        </a>
                    </li>
                    <li>
                        <a href="${pageContext.request.contextPath}/logout">
                            <i class="fas fa-sign-out-alt"></i> Logout
                        </a>
                    </li>
                </ul>
            </div>
        </div>

        <!-- Dashboard Content Right -->
        <div class="col-lg-9">
            <div class="dashboard-content">
                <div class="dashboard-header">
                    <h2><i class="fas fa-tachometer-alt"></i> Dashboard Overview</h2>
                </div>

                <div class="dashboard-cards">
                    <!-- Upload Images Card -->
                    <div class="card">
                        <div class="card-body">
                            <h5 class="card-title">Upload Images</h5>
                            <p class="card-text">Upload new images to your gallery.</p>
                            <a href="${pageContext.request.contextPath}/ImageUpload?action=Upload" class="btn btn-primary">
                                Go to Upload <i class="fas fa-arrow-right"></i>
                            </a>
                        </div>
                    </div>

                    <!-- View Images Card -->
                    <div class="card">
                        <div class="card-body">
                            <h5 class="card-title">View Images</h5>
                            <p class="card-text">See all your uploaded images.</p>
                            <a href="${pageContext.request.contextPath}/ImageUpload?action=Listingimages" class="btn btn-primary">
                                View Images <i class="fas fa-arrow-right"></i>
                            </a>
                        </div>
                    </div>

                    <!-- Upload Videos Card -->
                    <div class="card">
                        <div class="card-body">
                            <h5 class="card-title">Upload Videos</h5>
                            <p class="card-text">Upload your videos easily.</p>
                            <a href="${pageContext.request.contextPath}/VideoUpload?action=upload" class="btn btn-primary">
                                Upload Video <i class="fas fa-arrow-right"></i>
                            </a>
                        </div>
                    </div>

                    <!-- View Videos Card -->
                    <div class="card">
                        <div class="card-body">
                            <h5 class="card-title">View Videos</h5>
                            <p class="card-text">Check your uploaded videos.</p>
                            <a href="${pageContext.request.contextPath}/VideoUpload?action=listingvideos" class="btn btn-primary">
                                View Videos <i class="fas fa-arrow-right"></i>
                            </a>
                        </div>
                    </div>

                    <!-- Upload PDFs Card -->
                    <div class="card">
                        <div class="card-body">
                            <h5 class="card-title">Upload PDFs</h5>
                            <p class="card-text">Upload important documents.</p>
                            <a href="${pageContext.request.contextPath}/PdfUpload?action=upload" class="btn btn-primary">
                                Upload PDF <i class="fas fa-arrow-right"></i>
                            </a>
                        </div>
                    </div>

                    <!-- View PDFs Card -->
                    <div class="card">
                        <div class="card-body">
                            <h5 class="card-title">View PDFs</h5>
                            <p class="card-text">View and manage your PDFs.</p>
                            <a href="${pageContext.request.contextPath}/PdfUpload?action=listingpdfs" class="btn btn-primary">
                                View PDFs <i class="fas fa-arrow-right"></i>
                            </a>
                        </div>
                    </div>
                </div>

                <!-- Recent Activity -->
                <div class="recent-activity mt-5">
                    <h4><i class="fas fa-history"></i> Recent Activity</h4>
                    <div class="activity-list">
                        <div class="activity-item">
                            <p>You logged in successfully</p>
                            <small class="text-muted">Just now</small>
                        </div>
                        <!-- More activities dynamically can be added -->
                    </div>
                </div>

            </div>
        </div>
    </div> 
</div>

<%@ include file="/include/footer.jsp" %>
