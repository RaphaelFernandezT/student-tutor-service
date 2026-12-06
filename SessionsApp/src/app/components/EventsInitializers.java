package app.components;

import java.time.LocalDateTime;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import app.entity.Events;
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
			Events e1 = new Events(null, locRepo.findByBuildingNameAndRoomNumber("CTC", "106"), orgRepo.findByName("CompSAt"), "CompSAt", "DISCS", 30, 0,
					"Finals review for CSCI 50.01", LocalDateTime.parse("2026-11-20T14:00:00"), "CSCI 50.01");
			e1.setSessionTitle("CSCI 50.01 Finals Review");
			eventRepo.save(e1);

			Events e2 = new Events(null, locRepo.findByBuildingNameAndRoomNumber("SOM", "203"), orgRepo.findByName("Anomalacarry"), "idk", "DISCS", 10, 0,
					"idk", LocalDateTime.parse("2026-11-24T11:00:00"), "MATH 51.4-ST1");
			e2.setSessionTitle("I do my best Finals Review");
			eventRepo.save(e2);

			Events e3 = new Events(null, locRepo.findByBuildingNameAndRoomNumber("Sec A", "210"), orgRepo.findByName("MathSoc"), "MathSoc", "DISCS", 30, 0,
					"Finals review for MATH 51.4-ST1", LocalDateTime.parse("2026-11-25T12:30:00"), "MATH 51.4-ST1");
			e3.setSessionTitle("MATH 51.4-ST1 Finals Review");
			eventRepo.save(e3);
		}
	}

}