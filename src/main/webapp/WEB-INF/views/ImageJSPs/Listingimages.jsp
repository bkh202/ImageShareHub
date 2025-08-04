<%@ include file="/include/header3.jsp"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="Entity.Hiberenate.files" %>

<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/ListingVideos.css">

<div class="container mtb">
    <div class="row">
        <div class="col-lg-12">
            <div class="upload-section">
                <h2>Image Gallery</h2>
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
                        List<files> ele = (List<files>) request.getAttribute("files");
                        if(ele != null && !ele.isEmpty()) {
                            for(files file : ele){
                        %>
                        <tr>
                            <td><img src='image?name=<%= file.getFileName() %>' width='300' height='200' class="img-thumbnail"/></td>
                            <td>
                                <ul class="list-unstyled">
                                    <li><strong>File ID:</strong> <%= file.getId() %></li>
                                    <li><strong>File Name:</strong> <%= file.getFileName() %></li>
                                    <li><strong>File Label:</strong> <%= file.getLabel() %></li>
                                    <li><strong>File Caption:</strong> <%= file.getCaption() %></li>
                                </ul>
                            </td>
                            <td>
                                <form action='ImageUpload' method='post'>
                                    <div class="form-group">
                                        <label>Label:</label>
                                        <input type='text' name='label' class="form-control" value="<%= file.getLabel() != null ? file.getLabel() : "" %>"/>
                                    </div>
                                    <div class="form-group">
                                        <label>Caption:</label>
                                        <input type='text' name='caption' class="form-control" value="<%= file.getCaption() != null ? file.getCaption() : "" %>"/>
                                    </div>
                                    <input type='hidden' name='fileId' value='<%= file.getId() %>'/>
                                    <input type='hidden' name='action' value='updateInformation'/>
                                    <input type='hidden' name='FileName' value='<%= file.getFileName() %>'/>
                                    <button type='submit' class='btn btn-primary'>Update</button>
                                </form>
                            </td>
                            <td>
                                <div class="btn-group-vertical">
                                    <a href='<%= request.getContextPath() %>/ImageUpload?action=viewImage&fileId=<%= file.getId() %>' 
                                       class='btn btn-info'>View</a>
                                    <a href='<%= request.getContextPath() %>/ImageUpload?action=DeleteImage&fileId=<%= file.getId() %>'
                                       class='btn btn-danger' 
                                       onclick="return confirm('Are you sure you want to delete this image?')">Delete</a>
                                        <a href='<%= request.getContextPath() %>/ImageUpload?action=ShareImage&fileId=<%= file.getId() %>'
                                       class='btn btn-share' 
                                       onclick="return confirm('Are you sure you want to Share this image?')">Share</a>
                                         <a href="${pageContext.request.contextPath}/ImageUpload?action=imageedit&ImageFileName=<%= file.getFileName() %>"
                                       class='btn btn-download' 
                                       onclick="return confirm('Are you sure you want to Edit this image?')">Edit</a>
                                </div>
                            </td>
                        </tr>
                        <%
                            }
                        } else {
                        %>
                        <tr>
                            <td colspan="4" class="text-center">No images found</td>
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


<%-- 
<%@ include file="include/header.jsp" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="Entity.Hiberenate.files" %>
--%>
<%--
<link rel="stylesheet" type="text/css" href="css/Style2.css">


<div class="container mtb">
    <div class="row">
        <div class="col-lg-6">
            <div class="upload-section">
   <%!String form;int fileId; %>
   
  
   <table border="1">
   <tr>
   <th>Preview</th>
   <th>Available Information</th>
   <th>Update information</th>
   <th>Action</th>
   
   
   <% 
   List<files> ele = (List<files>) request.getAttribute("files");
   
   for(files file : ele){
       out.print("<tr><td><img src='image?name=" + file.getFileName() + "' width='300' height='200'/></td>");
       out.print("<td><ul>"+
                 "<li> File ID:"+file.getId()+"</li>"+
    		     "<li> File Name:"+file.getFileName()+"</li>"+
                 "<li>File Label:"+file.getLabel()+"</li>"+
    		     "<li>File Caption:"+file.getCaption()+"</li>"+
                 "</ul></td>" );
       int fileId=file.getId();
       String form = "<form action='ImageUpload' method='post'>" +
    		    "Label:<input type='text' name='label'/><br/><br/>" +
    		    "Caption:<input type='text' name='caption'/><br/><br/>" +
    		    "<input type='hidden' name='fileId' value='" + fileId + "'/>" +
    		    "<input type='hidden' name='action' value='updateInformation'/>" +
    		    "<input type='hidden' name='FileName' value='"+file.getFileName()+"'/>" +
    		    "<input type='submit' value='Update'/>" +
    		    "</form>";

             	out.print("<td>"+form+"</td>");
             	out.print("<td><ul><li><a href='" + request.getContextPath() + "/ImageUpload?action=viewImage&fileId="+
             	         file.getId()+"'>view</a></li>");
             	out.print("<li><a href='" + request.getContextPath() + "/ImageUpload?action=DeleteImage&fileId="+
            	         file.getId()+"'onclick=\"if(!confirm('Are you sure to delete the user?')) return false\">Delete</a></li></ul></td></tr>");
             	
    		  
   }
   %>
                </table>
             </div>
        </div>
    </div>
</div>
   

<%@ include file="include/footer.jsp" %>
--%>
