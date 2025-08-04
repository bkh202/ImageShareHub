package Entity.Hiberenate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;



@Entity(name="Videofiles")
@Table(name="videofiles")
public class Videofiles {
	@Id
	@Column(name = "id")
	private int id;
	
	@Column(name = "fileName")
	private String fileName;

	@Column(name = "label")
	private String label;

	@Column(name = "caption")
	private String caption;
	@Column(name="duration")
	private int duration;

	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;

	public User getUser() {
	    return user;
	}
	public void setUser(User user) {
	    this.user = user;
	}


	public int getDuration() {
		return duration;
	}
	public void setDuration(int duration) {
		this.duration = duration;
	}
	public Videofiles(String fileName) {

		this.fileName = fileName;
	}
	public Videofiles() {}
	public Videofiles(int id, String label, String caption) {
	
		this.id = id;
		this.label = label;
		this.caption = caption;
	}

	public Videofiles(int id, String fileName, String label, String caption) {
		super();
		this.id = id;
		this.fileName = fileName;
		this.label = label;
		this.caption = caption;
	}
	// Getters and setters
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public  String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public String getCaption() {
		return caption;
	}

	public void setCaption(String caption) {
		this.caption = caption;
	}
	
	@Override
	public String toString() {
		return String.format("files [id=%s, fileName=%s, label=%s, caption=%s]", id, fileName, label, caption);
	}
	

}
