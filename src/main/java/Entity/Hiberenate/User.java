package Entity.Hiberenate;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

@Entity(name="User")
@Table(name = "users")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "full_name", nullable = false)
	private String fullName;

	@Column(name = "username", nullable = false)
	private String username;

	@Column(name = "email", nullable = false)
	private String email;

	@Column(name = "password", nullable = false)
	private String password;
	
	@Column(name = "reset_token")
	private String resetToken;

	@Column(name = "token_expiry")
	private Timestamp tokenExpiry;
	
	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<PdfFiles> PdfFiles = new ArrayList<>();

	public List<PdfFiles> getPdfFiles() {
		return PdfFiles;
	}

	public void setPdfFiles(List<PdfFiles> pdfFiles) {
		this.PdfFiles = pdfFiles;
	}

	public List<Videofiles> getVideoFiles() {
		return videoFiles;
	}

	public void setVideoFiles(List<Videofiles> videoFiles) {
		this.videoFiles = videoFiles;
	}

	public List<files> getFiles() {
		return files;
	}

	public void setFiles(List<files> files) {
		this.files = files;
	}

	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Videofiles> videoFiles = new ArrayList<>();

	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<files> files = new ArrayList<>();

	// Add their getters & setters too



	public String getResetToken() {
		return resetToken;
	}

	public void setResetToken(String resetToken) {
		this.resetToken = resetToken;
	}

	public Timestamp getTokenExpiry() {
		return tokenExpiry;
	}

	public void setTokenExpiry(Timestamp tokenExpiry) {
		this.tokenExpiry = tokenExpiry;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}
