package app.components;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import app.entity.Booking;
import app.entity.Events;
import app.entity.Organizer;
import app.entity.User;
import app.repositories.BookingRepository;
import app.repositories.EventRepository;
import app.repositories.OrganizerRepository;
import app.repositories.UserRepository;

@Component
public class UserComponent {
	
	@Autowired
	private UserRepository userRepo;
	@Autowired
	private OrganizerRepository orgRepo;
	@Autowired
	private EventRepository eventRepo;
	@Autowired
	private BookingRepository bookingRepo;
	@Autowired
	private TwilioComponent twilio;
	
	public User getUser(String name) {
		User newUser = userRepo.findByName(name);
		return newUser;
		//eventually this should accept bookings and use findBybooking
	}
	
	public Organizer getOrganizer(String name) {
		Organizer newOrg = orgRepo.findByName(name);
		return newOrg;
	}

	public User makeUser(String name, String program, String role, String cellNum) {
		User newUser = new User();
		newUser.setName(name);
		newUser.setProgram(program);
		newUser.setRole(role);
		newUser.setCellNumber(cellNum);
		userRepo.save(newUser);
		return newUser;
	}
	
	public Organizer makeOrganizer(String name, String status) {
		Organizer newOrg = new Organizer();
		newOrg.setName(name);
		newOrg.setStatus(status);
		orgRepo.save(newOrg);
		return newOrg;
	}

	@Scheduled(fixedRate = 3600000)
	public void scheduledEvent() {
		LocalDateTime start = LocalDateTime.now().plusHours(23);
		LocalDateTime end   = LocalDateTime.now().plusHours(24);
		List<Events> events = eventRepo.getEventsToRemind(start, end);
		for (Events e : events) {
			List<Booking> bookings = bookingRepo.findByEventsPk(e.getPk());
			for (Booking b : bookings) {
				User u = b.getUser();
				twilio.sendMessage(u.getCellNumber(), "Reminder: " + e.getSessionTitle() + " is on " + e.getTime());
			}
		}
	}


}
