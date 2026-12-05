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

	
	
}
