package app.rest.controllers;

import java.util.List;

import javax.ws.rs.Consumes;
import javax.ws.rs.FormParam;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import app.components.LocationComponent;
import app.entity.Location;

@Component
@Path("/location")
public class LocationController {

	@Autowired
	private LocationComponent manager;

	@GET
	@Path("/getall")
	@Produces(MediaType.APPLICATION_JSON)
	public List<Location> getAllLocations() {
		return manager.getLocation();
	}
	
	@POST
	@Path("/makenew")
	@Produces(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.APPLICATION_FORM_URLENCODED)
	public Location makeLocation(@FormParam ("building") String building, @FormParam ("roomNo") String roomNo) {
		return manager.makeLocation(building, roomNo);
	}
}