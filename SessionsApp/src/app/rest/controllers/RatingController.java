package app.rest.controllers;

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

import app.components.RatingComponent;
import app.entity.Rating;

@Component
@Path("/rating")
public class RatingController {

	@Autowired
	private RatingComponent manager;

	@POST
	@Path("/add")
	@Consumes(MediaType.APPLICATION_FORM_URLENCODED)
	@Produces(MediaType.APPLICATION_JSON)
	public Rating makeRating(@FormParam("sessionPk") Long sessionPk,
	                         @FormParam("tuteePk") Long tuteePk,
	                         @FormParam("score") Integer score,
	                         @FormParam("comment") String comment) {
		return manager.makeRating(sessionPk, tuteePk, score, comment);
	}
	
	@GET
	@Path("/get")
	@Produces(MediaType.APPLICATION_JSON)
	public List<Rating> getRating(@QueryParam("tutorPk") Long tutorPk) {
		return manager.getRating(tutorPk);
	}
}