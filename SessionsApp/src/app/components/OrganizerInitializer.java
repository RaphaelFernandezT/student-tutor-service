package app.components;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import app.entity.Organizer;
import app.repositories.OrganizerRepository;

@Component
public class OrganizerInitializer {
	
	@Autowired
	private OrganizerRepository orgRepo;
	
	public void init() {
		
		if (orgRepo.count() == 0) {
			orgRepo.save(new Organizer(null, "CompSAt", "student"));
			orgRepo.save(new Organizer(null, "MathSoc", "student"));
			orgRepo.save(new Organizer(null, "M Training", "staff"));
			orgRepo.save(new Organizer(null, "Anomalacarry", "staff"));
		}

	}
	
	
}
