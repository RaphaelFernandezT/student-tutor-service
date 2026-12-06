package app.components;

import java.time.LocalDateTime;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import app.entity.Events;
import app.entity.Location;
import app.entity.Organizer;
import app.repositories.EventRepository;
import app.repositories.LocationRepository;
import app.repositories.OrganizerRepository;

@Component
public class EventsInitializers {

	@Autowired
	private LocationRepository locRepo;
	@Autowired
	private OrganizerRepository orgRepo;
	@Autowired
	private EventRepository eventRepo;
	
	@PostConstruct
	public void init() {
		if (eventRepo.count() == 0) {
			eventRepo.save(new Events(null, locRepo.findByBuildingNameAndNumber("CTC", "106"), orgRepo.findByName("CompSAt"), "CompSAt", "DISCS", 30, 0, 
					"Midterm review for CSCI 50.01", LocalDateTime.parse("2026-12-10T14:00:00"), "CSCI 50.02"));
			eventRepo.save(new Events(null, locRepo.findByBuildingNameAndNumber("SOM", "203"), orgRepo.findByName("Anomalacarry"), "idk", "DISCS", 10, 0, 
					"idk", LocalDateTime.parse("2026-12-10T14:00:00"), "MATH 51.4-ST1"));
			eventRepo.save(new Events(null, locRepo.findByBuildingNameAndNumber("Sec A", "210"), orgRepo.findByName("MathSoc"), "MathSoc", "DISCS", 30, 0, 
					"Midterm review for MATH 51.4-ST1", LocalDateTime.parse("2026-12-10T14:00:00"), "MATH 51.4-ST1"));
		}
	}
	
	
	
}
