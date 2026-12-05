package app.components;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import app.entity.Organizer;
import app.entity.User;
import app.repositories.OrganizerRepository;
import app.repositories.UserRepository;

@Component
public class UserComponent {
	
	@Autowired
	private UserRepository userRepo;
	@Autowired
	private OrganizerRepository orgRepo;
	
	public User getUser(String name) {
		User newUser = userRepo.findByName(name);
		return newUser;
		//eventually this should accept bookings and use findBybooking
	}
	
	public Organizer getOrganizer(String name) {
		Organizer newOrg = orgRepo.findByName(name);
		return newOrg;
	}

	public User makeUser(String name, String program, String role) {
		User newUser = new User();
		newUser.setName(name);
		newUser.setProgram(program);
		newUser.setRole(role);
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

}
