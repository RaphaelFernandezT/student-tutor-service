package app.rest.controllers;

import java.time.LocalDateTime;
import java.util.List;

import javax.ws.rs.Consumes;
import javax.ws.rs.FormParam;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import app.components.EventComponent;
import app.entity.Events;
import app.entity.Location;
import app.entity.Organizer;

@Component
@Path("/events")
public class EventController {

	@Autowired
	private EventComponent manager;

	@GET
	@Path("/sessiontitle")
	@Produces(MediaType.APPLICATION_JSON)
	public Events getSessionTitle(@QueryParam("sessionTitle") String course) {
		return manager.getRandomEventForCourse(course);
	}

	@POST
	@Path("/newsession")
	@Produces(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.APPLICATION_JSON)
	public Events makeSession(@FormParam ("lo") Location location, @FormParam ("o") Organizer organizer, @FormParam ("org") String org, 
			@FormParam ("dpt") String department, @FormParam ("maxs") Integer maxStudents, @FormParam ("curs") Integer currentStudents, 
			@FormParam ("st") String sessionTitle, @FormParam ("d") String description, @FormParam ("t") LocalDateTime time, 
			@FormParam ("c") String course) {
		return manager.makeEvent(location, organizer, org, department, 
				maxStudents, currentStudents, sessionTitle, description, time, course);
	}
	
	@GET
	@Path("/randomevent")
	@Produces(MediaType.APPLICATION_JSON)
	public Events getRandomEvent(@QueryParam("course") String course) {
		return manager.getRandomEventForCourse(course);
		
	}
	
	@GET
	@Path("/randomorg")
	@Produces(MediaType.APPLICATION_JSON)
	public List<Events> orgEvent() {
		return manager.orgEvent();
	}
	
	@GET
	@Path("/vacant")
	@Produces(MediaType.APPLICATION_JSON)
	public List<Events> vacantEvent() {
		return manager.getVacantEvents();
	}
	
}