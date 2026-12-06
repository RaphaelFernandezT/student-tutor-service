package app.components;

import java.time.LocalDateTime;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import app.entity.TutoringSession;
import app.repositories.LocationRepository;
import app.repositories.TutoringSessionRepository;
import app.repositories.UserRepository;

@Component
public class TutoringSessionsInitializer {

    @Autowired
    private LocationRepository locRepo;
    @Autowired
    private UserRepository userRepo;
    @Autowired
    private TutoringSessionRepository sessionRepo;

    @PostConstruct
    public void init() {
        if (sessionRepo.count() == 0) {
            sessionRepo.save(new TutoringSession(null, locRepo.findByBuildingNameAndRoomNumber("Kostka Hall", "301"), userRepo.findByName("Jacob Nash"), null,
                    "CSCI 50.01", "BSIM practice", LocalDateTime.parse("2026-11-25T17:00:00")));
            sessionRepo.save(new TutoringSession(null, locRepo.findByBuildingNameAndRoomNumber("CTC", "107"), userRepo.findByName("Jacob Nash"), null,
                    "CSCI 50.01", "Finals practice problems", LocalDateTime.parse("2026-11-24T12:30:00")));
            sessionRepo.save(new TutoringSession(null, locRepo.findByBuildingNameAndRoomNumber("SOM", "202"), userRepo.findByName("Rosita Lopez"), null,
                    "MATH 51.4-ST1", "Graphs Practice", LocalDateTime.parse("2026-11-24T11:00:00")));
        }
    }

}