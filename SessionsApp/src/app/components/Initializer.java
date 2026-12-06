package app.components;

import java.time.LocalDateTime;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import app.entity.Events;
import app.entity.Location;
import app.entity.Organizer;
import app.entity.TutoringSession;
import app.entity.User;
import app.repositories.EventRepository;
import app.repositories.LocationRepository;
import app.repositories.OrganizerRepository;
import app.repositories.TutoringSessionRepository;
import app.repositories.UserRepository;

@Component
public class Initializer {

	@Autowired
	private LocationRepository locRepo;
	@Autowired
	private UserRepository userRepo;
	@Autowired
	private OrganizerRepository orgRepo;
	@Autowired
	private EventRepository eventRepo;
	@Autowired
	private TutoringSessionRepository sessionRepo;

	@PostConstruct
	public void init() {

		if (locRepo.count() == 0) {
			locRepo.save(new Location(null, "Kostka Hall", "301"));
			locRepo.save(new Location(null, "Kostka Hall", "302"));
			locRepo.save(new Location(null, "Gonzaga Hall", "312"));
			locRepo.save(new Location(null, "CTC", "106"));
			locRepo.save(new Location(null, "CTC", "107"));
			locRepo.save(new Location(null, "SOM", "202"));
			locRepo.save(new Location(null, "SOM", "203"));
			locRepo.save(new Location(null, "SOM", "204"));
			locRepo.save(new Location(null, "Sec A", "210"));
			locRepo.save(new Location(null, "Sec A", "211"));
		}

		if (userRepo.count() == 0) {
			userRepo.save(new User(null, "Jacob Nash", "BS CS", "tutee", "+639170505555"));
			userRepo.save(new User(null, "Juan Dela Cruz", "BS CS", "tutor", "+639172223333"));
			userRepo.save(new User(null, "Cres Wiyc", "BS ME", "tutee", "+639176776767"));
			userRepo.save(new User(null, "Jia Mint", "BS MIS", "tutor", "+639178005000"));
			userRepo.save(new User(null, "Rosita Lopez", "BS Math", "tutee", "+639170000000"));
		}

		if (orgRepo.count() == 0) {
			orgRepo.save(new Organizer(null, "CompSAt", "student"));
			orgRepo.save(new Organizer(null, "MathSoc", "student"));
			orgRepo.save(new Organizer(null, "M Training", "staff"));
			orgRepo.save(new Organizer(null, "Anomalacarry", "staff"));
		}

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

		if (sessionRepo.count() == 0) {
			sessionRepo.save(new TutoringSession(null, locRepo.findByBuildingNameAndRoomNumber("Kostka Hall", "301"), userRepo.findByName("Juan Dela Cruz"), null,
					"CSCI 50.01", "BSIM practice", LocalDateTime.parse("2026-11-25T17:00:00")));
			sessionRepo.save(new TutoringSession(null, locRepo.findByBuildingNameAndRoomNumber("CTC", "107"), userRepo.findByName("Juan Dela Cruz"), null,
					"CSCI 50.01", "Finals practice problems", LocalDateTime.parse("2026-11-24T12:30:00")));
			sessionRepo.save(new TutoringSession(null, locRepo.findByBuildingNameAndRoomNumber("SOM", "202"), userRepo.findByName("Jia Mint"), null,
					"MATH 51.4-ST1", "Graphs Practice", LocalDateTime.parse("2026-11-24T11:00:00")));
		}
	}
}