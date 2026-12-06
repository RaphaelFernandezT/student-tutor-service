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

import app.components.BookingComponent;
import app.entity.Booking;

@Component
@Path("/booking")
public class BookingController {
	
	@Autowired
	private BookingComponent component;
	
	@POST
	@Path("/make")
	@Consumes(MediaType.APPLICATION_FORM_URLENCODED)
	@Produces(MediaType.APPLICATION_JSON)
	public Booking makeBooking(@FormParam("userPk") Long userPk,
							 @FormParam("sessionPk") Long sessionPk,
							 @FormParam("sessionTitle") String sessionTitle,
	                         @FormParam("time") LocalDateTime time) {
		return component.makeBooking(userPk, sessionPk, sessionTitle, time);
	}
	
	@GET
	@Path("/get")
	@Produces(MediaType.APPLICATION_JSON)
	public List<Booking> getEventsPk(@QueryParam("bookingPk") Long bookingPk) {
		return component.getBooking(bookingPk);
	}

}

