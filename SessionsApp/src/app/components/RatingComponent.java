package app.components;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import app.entity.Rating;
import app.entity.TutoringSession;
import app.entity.User;
import app.repositories.RatingRepository;
import app.repositories.TutoringSessionRepository;
import app.repositories.UserRepository;

@Component
public class RatingComponent {

	@Autowired
	private RatingRepository ratingRepo;

	@Autowired
	private UserRepository userRepo;

	@Autowired
	private TutoringSessionRepository sessionRepo;

	public Rating makeRating(Long sessionPk, Long tuteePk, Integer score, String comment) {

		TutoringSession session = sessionRepo.findByPk(sessionPk);

		User tutee = userRepo.findByPk(tuteePk);


		Rating r = new Rating();
		r.setSession(session);
		r.setTutor(session.getTutor()); 
		r.setTutee(tutee);
		r.setScore(score);
		r.setComment(comment);

		r = ratingRepo.save(r);  
		return r;
	}
	
	public List<Rating> getRating(Long tutorPk) {
		return ratingRepo.findByTutorPk(tutorPk);
	}
}
