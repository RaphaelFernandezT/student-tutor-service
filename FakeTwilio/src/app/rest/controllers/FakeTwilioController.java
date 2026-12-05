package app.rest.controllers;

import javax.ws.rs.Consumes;
import javax.ws.rs.FormParam;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.MediaType;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestHeader;

import app.components.FakeTwilioComponent;
import app.components.TwilioReply;
import app.rest.errorhandlers.ServiceException;



// test using browser address http://127.0.0.1:9999/testcontroller/hello or /bye

@Component
@Path("/fake_twilio")
public class FakeTwilioController {
	
	
	Logger logger = LoggerFactory.getLogger(FakeTwilioController.class);
		
	
	@Autowired
	private FakeTwilioComponent s;
	
	
	@POST
	@Path("/send")
	@Produces(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.APPLICATION_FORM_URLENCODED)
	public TwilioReply send(@FormParam("To") String number, 
            			    @FormParam("MessagingServiceSid") String msgId,
			                @FormParam("Body") String message,
			                @HeaderParam("Authorization") String auth) throws ServiceException

	{
		if (msgId==null)
		{
			throw new ServiceException("No message service id");

		}
		if (auth==null)
		{
			throw new ServiceException("Unauthorized");

		}
		
		System.out.println(auth);
		
		return s.send(number, message, msgId);
	}
	
}
