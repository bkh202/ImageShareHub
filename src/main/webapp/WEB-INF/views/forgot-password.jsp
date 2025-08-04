<%@ include file="/include/header4.jsp"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Forgot Password</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/forgot-password.css">
</head>
<body>
    <div class="main-container">
        <div class="content-wrapper">
            <div class="forgot-password-container">
                <h2>Forgot Password</h2>
                
                <%-- Display messages using JSTL --%>
                <c:if test="${not empty message}">
                    <div class="alert alert-success">${message}</div>
                </c:if>
                <c:if test="${not empty error}">
                    <div class="alert alert-danger">${error}</div>
                </c:if>
                
                <form action="${pageContext.request.contextPath}/forgot-password" method="post">
                    <div class="form-group">
                        <label for="email">Email Address</label>
                        <input type="email" id="email" name="email" required placeholder="Enter your registered email">
                    </div>
                    
                    <button type="submit">Reset Password</button>
                </form>
                
                <div class="login-link">
                    <a href="${pageContext.request.contextPath}/site?action=login">Remember your password? Login here</a>
                </div>
            </div>
        </div>
        <%@ include file="/include/footer.jsp"%>
    </div>
</body>
</html>