package app.components;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;

public class TwilioReply {

//	201
////	{"account_sid": "AC7d52d386c10c7c41a3e653d53fcd1b50", 
////	 "api_version": "2010-04-01", 
//	 "body": "Curse you Twilio from the Philippines for taking away our trials", 
////	 "date_created": "Fri, 23 Oct 2026 06:27:10 +0000", 
////	 "date_sent": null, 
////	 "date_updated": "Fri, 23 Oct 2026 06:27:10 +0000", 
////	 "direction": "outbound-api", 
////	 "error_code": null, 
////	 "error_message": null, 
////	 "from": null, 
//	 "messaging_service_sid": "MG9ed621bcaf657c21bdf9de98647efc3c", 
////	 "num_media": "0", 
////	 "num_segments": "0", 
////	 "price": null, 
////	 "price_unit": null, 
////	 "sid": "SM3f59c99f45f46d5bdba18a9480a7e5e5", 
//	 "status": "accepted", 
////	 "subresource_uris": {"media": "/2010-04-01/Accounts/AC7d52d386c10c7c41a3e653d53fcd1b50/Messages/SM3f59c99f45f46d5bdba18a9480a7e5e5/Media.json"},
//	 "to": "+18777804236", 
////	 "uri": "/2010-04-01/Accounts/AC7d52d386c10c7c41a3e653d53fcd1b50/Messages/SM3f59c99f45f46d5bdba18a9480a7e5e5.json"}

	
	private String body;
	private String to;
	private String status;
	
	@JsonProperty("messaging_service_sid")
	private String messageServiceId;
	
	public String getMessageServiceId() {
		return messageServiceId;
	}
	public void setMessageServiceId(String messageServiceId) {
		this.messageServiceId = messageServiceId;
	}
	public String getBody() {
		return body;
	}
	public void setBody(String body) {
		this.body = body;
	}
	public String getTo() {
		return to;
	}
	public void setTo(String to) {
		this.to = to;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "TwilioReply [body=" + body + ", to=" + to + ", status=" + status + ", messageServiceId="
				+ messageServiceId + "]";
	}
	
	
	
	
	
}
