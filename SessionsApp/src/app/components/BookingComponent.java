package app.components;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import app.entity.Booking;
import app.entity.Events;
import app.entity.TutoringSession;
import app.entity.User;
import app.repositories.BookingRepository;
import app.repositories.EventRepository;
import app.repositories.TutoringSessionRepository;
import app.repositories.UserRepository;

@Component
public class BookingComponent {
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private TutoringSessionRepository sessionRepo;
	
	@Autowired
	private EventRepository eventRepo;
	
	@Autowired
	private BookingRepository bookingRepo;
	
	public Booking makeBooking(Long tuteePk, Long sessionPk, String sessionTitle, String time) {
		
		User tutee = userRepo.findByPk(tuteePk);
		
		Events event = eventRepo.findBySessionTitle(sessionTitle);
		
		TutoringSession session = sessionRepo.findByPk(sessionPk);
		
		Booking b = new Booking();
		b.setUser(tutee);
		b.setEvents(event);
		b.setSessions(session);
		b.setTime(LocalDateTime.parse(time));
		
		b = bookingRepo.save(b);
		return b;
		
	}
	
	public List<Booking> getBooking(Long bookingPk) {
		
		return bookingRepo.findByBookingId(bookingPk);
	}
}

