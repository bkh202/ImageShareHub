<%@ include file="/include/header4.jsp"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<link rel="stylesheet" type="text/css"
    href="${pageContext.request.contextPath}/css/login.css">
    
<div class="container mtb">
    <div class="row">
        <div class="col-lg-12">
            <div class="upload-section">
                <div class="login-container">
                    <h1>Login</h1>
                    
                    <%-- Display success message if present --%>
                    <c:if test="${not empty param.success}">
                        <div class="alert alert-success">${param.success}</div>
                    </c:if>
                    
                    <%-- Display error message if present --%>
                    <c:if test="${not empty error}">
                        <div class="alert alert-danger">${error}</div>
                    </c:if>
                    
                    <form action="${pageContext.request.contextPath}/login" method="post">
                        <div class="form-group">
                            <label for="username">Username:</label> 
                            <input type="text" id="username" name="username" required>
                        </div>
                        <div class="form-group">
                            <label for="password">Password:</label> 
                            <input type="password" id="password" name="password" required>
                        </div>
                        <button type="submit" class="login-btn">Login</button>
                    </form>
                    <div class="links">
                       <a href="${pageContext.request.contextPath}/forgot-password">Forgot Password?</a>
                        <a href="${pageContext.request.contextPath}/site?action=signup">Sign up</a>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<%@ include file="/include/footer.jsp"%>