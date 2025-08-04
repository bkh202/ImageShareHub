package services;

import java.util.Properties;
import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;  // Jakarta EE 9+ uses "jakarta.mail"
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

public class EmailService {
	private final String SMTP_HOST = "smtp.gmail.com";
    private final int SMTP_PORT = 587;
    private final String SMTP_USER = "mdbakhtiyar098@gmail.com";
    private final String SMTP_PASSWORD = "pdfgdbqfcozwhvhn";
    private final String FROM_EMAIL = "mdbakhtiyar098@gmail.com";
    
    public void sendPasswordResetEmail(String toEmail, String resetLink) {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", SMTP_HOST);
        props.put("mail.smtp.port", SMTP_PORT);
        
        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(SMTP_USER, SMTP_PASSWORD);
            }
        });
        
        try {
            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(FROM_EMAIL));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject("Password Reset Request");
            
            String htmlContent = "<h1>Password Reset</h1>" +
                               "<p>You requested a password reset. Click the link below to reset your password:</p>" +
                               "<p><a href=\"" + resetLink + "\">Reset Password</a></p>" +
                               "<p>This link will expire in 1 hour.</p>" +
                               "<p>If you didn't request this, please ignore this email.</p>";
            
            message.setContent(htmlContent, "text/html");
            
            Transport.send(message);
        } catch (MessagingException e) {
            throw new RuntimeException("Failed to send email", e);
        }
    }
}