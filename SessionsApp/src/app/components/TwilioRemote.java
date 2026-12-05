package app.components;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Url;

public interface TwilioRemote {

	@FormUrlEncoded
	@POST
	Call<ResponseBody> sendSMS(@Field("To") String to,
	                           @Field("MessagingServiceSid") String msgid,
	                           @Field("Body") String body,
	                           @Header("Authorization") String authorization,
	                           @Url String url);
}