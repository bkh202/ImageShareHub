package services;

import java.util.UUID;

import javax.transaction.HeuristicMixedException;
import javax.transaction.HeuristicRollbackException;
import javax.transaction.RollbackException;
import javax.transaction.SystemException;

import Entity.Hiberenate.User;
import Hibernate.DOA.FilesDOA;

public class PasswordService {
    private final FilesDOA userDao;
    private final EmailService emailService;
    
    public PasswordService() {
        this.userDao = new FilesDOA();
        this.emailService = new EmailService();
    }
    
    public boolean requestPasswordReset(String email) throws SecurityException, RollbackException, HeuristicMixedException, HeuristicRollbackException, SystemException {
        Entity.Hiberenate.User user = userDao.findByEmail(email);
        
        // Always return success to prevent email enumeration
        if (user == null) {
            return true;
        }
        
        // Generate secure token
        String token = generateSecureToken();
        user.setResetToken(token);
        user.setTokenExpiry(new java.sql.Timestamp(System.currentTimeMillis() + 3600000)); // 1 hour expiry
        
        userDao.update(user);
        
        // Send email
        String appUrl = "http://localhost:8080/hibernate_ImageUpload_Database"; // Change to your domain
        String resetLink = appUrl + "/reset-password?token=" + token;
        emailService.sendPasswordResetEmail(user.getEmail(), resetLink);
        
        return true;
    }
 
    public boolean resetPassword(String token, String newPassword) throws SecurityException, RollbackException, HeuristicMixedException, HeuristicRollbackException, SystemException {
        Entity.Hiberenate.User user = userDao.findByResetToken(token);
        
        if (user == null || user.getTokenExpiry().before(new java.sql.Timestamp(System.currentTimeMillis()))) {
            return false;
        }
        
        // Hash the new password
        String hashedPassword = PasswordUtil.hashPassword(newPassword);
        user.setPassword(hashedPassword);
        user.setResetToken(null);
        user.setTokenExpiry(null);
        
        userDao.update(user);
        return true;
    }
    
    private String generateSecureToken() {
        return UUID.randomUUID().toString() + "-" + System.currentTimeMillis();
    }

	public User getUserByToken(String token) {
		
		return userDao.findByResetToken(token);
	}
}