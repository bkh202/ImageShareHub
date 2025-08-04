<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ include file="/include/header4.jsp"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Reset Password</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/login.css">
</head>
<body>
    <div class="container mtb">
        <div class="row">
            <div class="col-lg-12">
                <div class="upload-section">
                    <div class="login-container">
                        <h1>Reset Password</h1>
                        
                        <%-- Display error messages --%>
                        <c:if test="${not empty error}">
                            <div class="alert alert-danger">${error}</div>
                        </c:if>
                        
                        <form action="${pageContext.request.contextPath}/reset-password" method="post">
                            <input type="hidden" name="token" value="${token}">
                            
                            <div class="form-group">
                                <label for="password">New Password:</label>
                                <input type="password" id="password" name="password" required 
                                    minlength="8" class="form-control">
                            </div>
                            
                            <div class="form-group">
                                <label for="confirmPassword">Confirm Password:</label>
                                <input type="password" id="confirmPassword" name="confirmPassword" required 
                                    minlength="8" class="form-control">
                            </div>
                            
                            <button type="submit" class="login-btn">Reset Password</button>
                        </form>
                        
                        <div class="links">
                            <a href="${pageContext.request.contextPath}/site?action=login">Back to Login</a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <%@ include file="/include/footer.jsp"%>
</body>
</html>