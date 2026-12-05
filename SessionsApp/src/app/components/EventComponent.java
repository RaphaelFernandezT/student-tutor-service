package app.components;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import app.entity.Events;
import app.repositories.EventRepository;

@Component
public class EventComponent {

	@Autowired
	private EventRepository repo;
	
	public List<Events> getEvent(String name) {
		List<Events> gotEvents = repo.findBySessionTitle(name);
		return gotEvents;
	}
}
