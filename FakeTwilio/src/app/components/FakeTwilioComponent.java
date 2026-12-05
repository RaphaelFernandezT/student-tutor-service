package app.components;

import org.springframework.stereotype.Component;

@Component
public class FakeTwilioComponent {
	
	public TwilioReply send(String number, String message, String msgId)
	{
		System.out.println("-------------------------");
		System.out.println("Sending from MessageService: "+msgId);
		System.out.println("Sending "+message+" to: "+number);
		
		TwilioReply t = new TwilioReply();
		t.setBody(message);
		t.setTo(number);
		t.setStatus("accepted");
		t.setMessageServiceId(msgId);
		
		return t;
	}
	

}
