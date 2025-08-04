package services;

public class testEmail {
	 public static void main(String[] args) {
	        EmailService emailService = new EmailService();
	        emailService.sendPasswordResetEmail("recipient@example.com", "TEST_RESET_LINK");
	        System.out.println("Test email sent!");
	        System.out.println(org.hibernate.Version.getVersionString());

	    }
}
