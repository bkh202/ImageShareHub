<%@ include file="/include/headerVideo.jsp"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="Entity.Hiberenate.Videofiles" %>

<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/ListingVideos.css">

<div class="container mtb">
    <div class="row">
        <div class="col-lg-12">
            <div class="upload-section">
                <h2>Video Gallery</h2>
                <table class="table table-bordered table-striped">
                    <thead>
                        <tr>
                            <th>Preview</th>
                            <th>Available Information</th>
                            <th>Update Information</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% 
                        List<Videofiles> videos = (List<Videofiles>) request.getAttribute("videos");
                        if(videos != null && !videos.isEmpty()) {
                            for(Videofiles video : videos){
                        %>
                        <tr>
                            <td>
                                <video width="300" height="200" controls class="img-thumbnail">
                                    <source src="video?name=<%= video.getFileName() %>" type="video/mp4">
                                    Your browser does not support the video tag.
                                </video>
                            </td>
                            <td>
                                <ul class="list-unstyled">
                                    <li><strong>Video ID:</strong> <%= video.getId() %></li>
                                    <li><strong>Video Name:</strong> <%= video.getFileName() %></li>
                                    <li><strong>Label:</strong> <%= video.getLabel() %></li>
                                    <li><strong>Caption:</strong> <%= video.getCaption() %></li>
                                </ul>
                            </td>
                            <td>
                                <form action='VideoUpload' method='post'>
                                    <div class="form-group">
                                        <label>Label:</label>
                                        <input type='text' name='label' class="form-control" value="<%= video.getLabel() != null ? video.getLabel() : "" %>"/>
                                    </div>
                                    <div class="form-group">
                                        <label>Caption:</label>
                                        <input type='text' name='caption' class="form-control" value="<%= video.getCaption() != null ? video.getCaption() : "" %>"/>
                                    </div>
                                    <input type='hidden' name='videoId' value='<%= video.getId() %>'/>
                                    <input type='hidden' name='action' value='updateInformation'/>
                                    <input type='hidden' name='FileName' value='<%= video.getFileName() %>'/>
                                    <button type='submit' class='btn btn-primary'>Update</button>
                                </form>
                            </td>
                            <td>
                                <div class="btn-group-vertical">
                                    <a href='<%= request.getContextPath() %>/VideoUpload?action=viewVideo&videoId=<%= video.getId() %>' 
                                       class='btn btn-info'>View</a>
                                    <a href='<%= request.getContextPath() %>/VideoUpload?action=DeleteVideo&videoId=<%= video.getId() %>'
                                       class='btn btn-danger' 
                                       onclick="return confirm('Are you sure you want to delete this video?')">Delete</a>
                                    <a href='<%= request.getContextPath() %>/VideoUpload?action=ShareVideo&videoId=<%= video.getId() %>'
                                       class='btn btn-share' 
                                       onclick="return confirm('Are you sure you want to share this video?')">Share</a>
                                    <a href="${pageContext.request.contextPath}/VideoUpload?action=editvideo&videoFileName=<%= video.getFileName() %>" 
                                       class='btn btn-download' 
                                       onclick="return confirm('Are you sure you want to download this video?')">Edit</a>
                                </div>
                            </td>
                        </tr>
                        <%
                            }
                        } else {
                        %>
                        <tr>
                            <td colspan="4" class="text-center">No videos found</td>
                        </tr>
                        <%
                        }
                        %>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>

<%@ include file="/include/footer.jsp"%>
