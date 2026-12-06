package app.components;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import app.entity.Events;
import app.entity.Organizer;
import app.entity.Location;
import app.repositories.EventRepository;
import app.repositories.LocationRepository;
import app.repositories.OrganizerRepository;
import java.util.List;

@Component
public class EventComponent {

	@Autowired
	private EventRepository repo;
	
	private LocationRepository locRepo;
	
	private OrganizerRepository orgRepo;
	
	public Events makeEvent(Long locationPk, Long organizerPk, String org, String department,
			Integer maxStudents, Integer currentStudents, String sessionTitle,
			String description, String time, String course) {
		Events event = new Events();
		
		Location location = locRepo.findByPk(locationPk);
		
		Organizer organizer = orgRepo.findByPk(organizerPk);
		
		event.setLocation(location);
		event.setOrganizer(organizer);
		event.setOrg(org);
		event.setDepartment(department);
		event.setMaxStudents(maxStudents);
		event.setCurrentStudents(currentStudents);
		event.setSessionTitle(sessionTitle);
		event.setDescription(description);
		event.setTime(LocalDateTime.parse(time));
		event.setCourse(course);
		repo.save(event);
		return event;
		}
	
	public Events randomEvent(String course) {
		Events gotEvent = repo.findBySessionTitle(course);
		return gotEvent;
	}
	
	public Events getRandomEventForCourse(String course) {
        return repo.findRandomByCourse(course.trim());
    }
	
	public List<Events> orgEvent() {
        return repo.findByOrgIsNotNull();
    }
	
	public List<Events> getVacantEvents() {
        return repo.findAllWhereCurrentStudentsNotEqualToMaxStudents();
    }
	
}

