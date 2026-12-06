package app.components;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import app.entity.Events;
import app.entity.EventsDto;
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
	@Autowired
	private LocationRepository locRepo;
	@Autowired
	private OrganizerRepository orgRepo;
	
	public Events makeEvent(EventsDto dto) {
		Events event = new Events();
		
		Location location = locRepo.findByPk(dto.getLocation());
		
		Organizer organizer = orgRepo.findByPk(dto.getOrganizer());
		
		event.setLocation(location);
		event.setOrganizer(organizer);
		event.setOrg(dto.getOrg());
		event.setDepartment(dto.getDepartment());
		event.setMaxStudents(dto.getMaxStudents());
		event.setCurrentStudents(dto.getCurrentStudents());
		event.setSessionTitle(dto.getSessionTitle());
		event.setDescription(dto.getDescription());
		event.setTime(LocalDateTime.parse(dto.getTime()));
		event.setCourse(dto.getCourse());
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

