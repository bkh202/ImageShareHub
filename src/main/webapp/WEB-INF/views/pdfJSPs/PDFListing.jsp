<%@ include file="/include/headerPdf.jsp" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.*" %>
<%@ page import="Entity.Hiberenate.PdfFiles" %>

<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/ListingVideos.css">

<div class="container mtb">
    <div class="row">
        <div class="col-lg-12">
            <div class="upload-section">
                <h2>PDF Gallery</h2>
                <table class="table table-bordered table-striped">
                    <thead>
                        <tr>
                            <th>Preview</th>
                            <th>Available Information</th>
                             <th>Update Information</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%
                        List<PdfFiles> pdffilesList = (List<PdfFiles>) request.getAttribute("PfdFiles");
                        String uploadDir = (String) request.getAttribute("UploadDir");

                        if (pdffilesList != null && !pdffilesList.isEmpty()) {
                            for (PdfFiles file : pdffilesList) {
                        %>
                        <tr>
                            <td>
                                <iframe src="<%= uploadDir + file.getFileName() %>" width="300" height="200"></iframe>
                            </td>
                            <td>
                                <ul class="list-unstyled">
                                    <li><strong>PDF ID:</strong> <%= file.getId() %></li>
                                    <li><strong>PDF Name:</strong> <%= file.getFileName() %></li>
                                    <li><strong>Label:</strong> <%= file.getLabel() %></li>
                                    <li><strong>Caption:</strong> <%= file.getCaption() %></li>
                                </ul>
                            </td>
                            <td>
                            <form action='PdfUpload' method='post'>
                                    <div class="form-group">
                                        <label>Label:</label>
                                        <input type='text' name='label' class="form-control" value="<%= file.getLabel() != null ? file.getLabel() : "" %>"/>
                                    </div>
                                    <div class="form-group">
                                        <label>Caption:</label>
                                        <input type='text' name='caption' class="form-control" value="<%= file.getCaption() != null ? file.getCaption() : "" %>"/>
                                    </div>
                                    <input type='hidden' name='pdfId' value='<%= file.getId() %>'/>
                                    <input type='hidden' name='action' value='updateInformation'/>
                                    <input type='hidden' name='FileName' value='<%= file.getFileName() %>'/>
                                    <button type='submit' class='btn btn-primary'>Update</button>
                                </form>
                            </td>
                            <td>
                                <div class="btn-group-vertical">
                                    <a href="PdfUpload?action=viewpdf&pdfId=<%= file.getId() %>" class="btn btn-info">View</a>
                                   
                                    <a href="PdfUpload?action=DeletePDF&pdfId=<%= file.getId() %>" class="btn btn-danger"
                                       onclick="return confirm('Are you sure you want to delete this PDF?')">Delete</a>
                                    <a href="PdfUpload?action=SharePdf&pdfId=<%= file.getId() %>" class="btn btn-share"
                                       onclick="return confirm('Do you want to share this PDF?')">Share</a>
                                    <a href="PdfUpload?action=viewpdf&pdfId=<%= file.getId() %>"
                                       class='btn btn-download' 
                                       onclick="return confirm('Are you sure you want to Edit this PDF?')">Edit</a>
                                </div>
                            </td>
                        </tr>
                        <%
                            }
                        } else {
                        %>
                        <tr>
                            <td colspan="3" class="text-center">No PDFs found</td>
                        </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>

<%@ include file="/include/footer.jsp" %>
