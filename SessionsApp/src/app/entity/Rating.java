package app.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Entity
public class Rating {
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	@Column
	private Long pk;

	@NotNull
	@ManyToOne(fetch = FetchType.EAGER)
	private TutoringSession session;

	@NotNull
	@ManyToOne(fetch = FetchType.EAGER)
	private User tutor;

	@NotNull
	@ManyToOne(fetch = FetchType.EAGER)
	private User tutee;

	@NotNull
	@Min(1)
	@Max(5)
	@Column
	private Integer score;

	@Size(max = 255)
	@Column
	private String comment;

	public Rating() {
		super();
	}

	public Rating(Long pk, @NotNull TutoringSession session, @NotNull User tutor, @NotNull User tutee,
			@NotNull @Min(1) @Max(5) Integer score, @Size(max = 255) String comment) {
		super();
		this.pk = pk;
		this.session = session;
		this.tutor = tutor;
		this.tutee = tutee;
		this.score = score;
		this.comment = comment;
	}

	public Long getPk() {
		return pk;
	}

	public void setPk(Long pk) {
		this.pk = pk;
	}

	public TutoringSession getSession() {
		return session;
	}

	public void setSession(TutoringSession session) {
		this.session = session;
	}

	public User getTutor() {
		return tutor;
	}

	public void setTutor(User tutor) {
		this.tutor = tutor;
	}

	public User getTutee() {
		return tutee;
	}

	public void setTutee(User tutee) {
		this.tutee = tutee;
	}

	public Integer getScore() {
		return score;
	}

	public void setScore(Integer score) {
		this.score = score;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}
	
	

	
	
}
