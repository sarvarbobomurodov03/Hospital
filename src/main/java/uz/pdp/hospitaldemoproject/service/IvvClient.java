package uz.pdp.hospitaldemoproject.service;


import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

import java.util.Map;

public interface IvvClient {


    @POST("api/auth/login")
    Call<Map<String, Object>> token(@Body Map<String, String> map);

    @POST("/api/passport/passport-uzb3")
    Call<Map<String, Object>> passportUzb3(@Header("Authorization") String token, @Body Map<String, Object> map);

    @POST("api/diploma/diploma-second")
    Call<Map<String, Object>> diplomaSecond(@Header("Authorization") String token, @Query("pinfl") String pinfl);


    @POST("api/position/position-current")
    Call<Map<String, Object>> positionCurrent(@Header("Authorization") String token, @Query("pinfl") String pinfl);

    @POST("api/position/position-history")
    Call<Map<String, Object>> positionHistory(@Header("Authorization") String token, @Query("pinfl") String pinfl);
}
