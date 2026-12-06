package app.components;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import app.entity.Booking;
import app.entity.Events;
import app.entity.TutoringSession;
import app.entity.User;
import app.repositories.BookingRepository;
import app.repositories.EventRepository;
import app.repositories.TutoringSessionRepository;
import app.repositories.UserRepository;

public class BookingComponent {
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private TutoringSessionRepository sessionRepo;
	
	@Autowired
	private EventRepository eventRepo;
	
	@Autowired
	private BookingRepository bookingRepo;
	
	public Booking makeBooking(Long tuteePk, Long sessionPk, String sessionTitle, LocalDateTime time) {
		
		User tutee = userRepo.findByPk(tuteePk);
		
		Events event = eventRepo.findBySessionTitle(sessionTitle);
		
		TutoringSession session = sessionRepo.findByPk(sessionPk);
		
		Booking b = new Booking();
		b.setUser(tutee);
		b.setEvents(event);
		b.setSessions(session);
		b.setTime(time);
		
		b = bookingRepo.save(b);
		return b;
		
	}
	
	public List<Booking> getBooking(Long bookingPk) {
		
		return bookingRepo.findByBooking(bookingPk);
	}
}

