package app.components;

import java.io.IOException;
import java.util.Base64;

import org.springframework.stereotype.Component;

import okhttp3.ResponseBody;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

@Component
public class TwilioComponent {
	private static String URL     = "http://localhost:9997/fake_twilio/send";
	private static String MSG_SID = "MG9ed621bcaf657c21bdf9de98647efc3c";
	private static String ACCT_ID = "AC7d52d386c10c7c41a3e653d53fcd1b50";
	private static String CREDS   = "910931f86fa37a5766293aed1d198fcd";
	
	public void sendMessage(String cellNumber, String message) {
		
		Retrofit retrofit = new Retrofit.Builder()
				.baseUrl("http://localhost:9997/")
				.addConverterFactory(GsonConverterFactory.create())
				.build();
		
		TwilioRemote service = retrofit.create(TwilioRemote.class);
		
		byte[] encodedAuth = Base64.getEncoder().encode((ACCT_ID + ":" + CREDS).getBytes());
		final String authorization = "Basic " + new String(encodedAuth);
		
		try {
			service.sendSMS(cellNumber, MSG_SID, message, authorization, URL).execute();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
	}
}