<%@ include file="/include/header4.jsp"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<link rel="stylesheet" type="text/css"
    href="${pageContext.request.contextPath}/css/signup.css">
    
<div class="container mtb">
    <div class="row">
        <div class="col-lg-12">
            <div class="upload-section">
                <div class="signup-container">
                    <h1>Create Account</h1>
                    
                    <%-- Display error message if present --%>
                    <c:if test="${not empty error}">
                        <div class="alert alert-danger">${error}</div>
                    </c:if>
                    
                    <form action="${pageContext.request.contextPath}/register" method="post">
                        <input type="hidden" name="action" value="register">
                        
                        <div class="form-group">
                            <label for="fullname">Full Name:</label> 
                            <input type="text" id="fullname" name="fullname" required
                                value="${param.fullname}">
                        </div>
                        <div class="form-group">
                            <label for="email">Email:</label> 
                            <input type="email" id="email" name="email" required
                                value="${param.email}">
                        </div>
                        <div class="form-group">
                            <label for="username">Username:</label> 
                            <input type="text" id="username" name="username" required
                                value="${param.username}">
                        </div>
                        <div class="form-group">
                            <label for="password">Password:</label> 
                            <input type="password" id="password" name="password" required>
                            <small>Must be at least 8 characters</small>
                        </div>
                        <div class="form-group">
                            <label for="confirmPassword">Confirm Password:</label> 
                            <input type="password" id="confirmPassword" name="confirmPassword" required>
                        </div>
                        <div class="form-group terms">
                            <input type="checkbox" id="terms" name="terms" required>
                            <label for="terms">I agree to the <a href="${pageContext.request.contextPath}/site?action=terms">Terms of Service</a></label>
                        </div>
                        <button type="submit" class="signup-btn">Sign Up</button>
                    </form>
                    <div class="login-link">
                        Already have an account? <a href="${pageContext.request.contextPath}/site?action=login">Log in</a>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<%@ include file="/include/footer.jsp"%>