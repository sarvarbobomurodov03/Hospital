package uz.pdp.hospitaldemoproject.serviceImpl;


import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;
import okhttp3.*;
import okhttp3.logging.HttpLoggingInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import retrofit2.Call;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;
import uz.pdp.hospitaldemoproject.exception.RecordNotFoundException;
import uz.pdp.hospitaldemoproject.service.IvvClient;

import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import java.io.IOException;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;

import static java.util.concurrent.TimeUnit.SECONDS;

@Service
public class IvvService {

    @Value("${info.username2}")
    String username;

    @Value("${info.password2}")
    String password;

    @Value("${info.passApi}")
    String api;
    @Value("${info.passLogin}")
    String login;
    @Value("${info.passPass}")
    String pass;

    private final IvvClient service;

    public IvvService() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss:SSSZ");
        sdf.setTimeZone(TimeZone.getTimeZone("Asia/Tashkent"));

        ObjectMapper mapper = new ObjectMapper();
        mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        mapper.setDateFormat(sdf);

        HttpLoggingInterceptor logger = new HttpLoggingInterceptor();
        logger.setLevel(HttpLoggingInterceptor.Level.NONE);

        Interceptor requestInterceptor = chain -> {
            Request original = chain.request();
            Request newRequest = original.newBuilder().build();
            return chain.proceed(newRequest);
        };

        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(requestInterceptor)
                .addInterceptor(logger)
                .connectTimeout(10, SECONDS)
                .writeTimeout(10, SECONDS)
                .readTimeout(30, SECONDS)
                .build();

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl("https://egov.uzedu.uz/")
                .client(client)
                .addConverterFactory(JacksonConverterFactory.create(mapper))
                .build();

        service = retrofit.create(IvvClient.class);
    }

    public String token() {
        Map<String, String> map = new HashMap<>();
        map.put("username", username);
        map.put("password", password);
        try {
            Call<Map<String, Object>> retrofitCall = service.token(map);
            Response<Map<String, Object>> response = retrofitCall.execute();
            Map<String, Object> mapR = response.body();
            Map<String, Object> result = (Map<String, Object>) mapR.get("result");
            return result.get("access_token").toString();
        } catch (IOException e) {
            throw new RuntimeException("Token olishda xatolik: " + e.getMessage());
        }
    }

    public static String tokenForPassportInfo(String api, String login, String pass) throws IOException {
        OkHttpClient client = getUnsafeOkHttpClient();
        MediaType JSON = MediaType.parse("application/json;charset=utf-8");
        Map<String, String> actual = new HashMap<>();
        actual.put("username", login);
        actual.put("password", pass);
        RequestBody body = RequestBody.create(JSON, actual.toString());
        Request request = new Request.Builder()
                .url(api + "/api/auth/login")
                .post(body)
                .build();
        String object = null;
        Object map;
        okhttp3.Response response = client.newCall(request).execute();
        return response.body().string();
    }

    @SneakyThrows
    public Map<String, Object> passportUzb3(String pinfl, String passNumber) {
        Map<String, Object> body = new HashMap<>();
        body.put("pinfl", pinfl);
        body.put("document", passNumber);
        body.put("is_photo", "Y");
        body.put("langId", "3");

        Call<Map<String, Object>> retrofitCall = service.passportUzb3("Bearer " + tokenForPassportInfo(api,login,pass), body);
        Response<Map<String, Object>> response = retrofitCall.execute();

        if (!response.isSuccessful()) {
            System.out.println("///////////////////////////////////////////////ishlamadi");
            throw new RecordNotFoundException(response.errorBody() != null
                    ? response.errorBody().string() : "Unknown error");
        } else {
            System.out.println("///////////////////////////////////////////////ishladi");
        }
        return response.body();
    }

    public static OkHttpClient getUnsafeOkHttpClient() {
        try {
            final TrustManager[] trustAllCerts = new TrustManager[]{
                    new X509TrustManager() {
                        @Override
                        public void checkClientTrusted(X509Certificate[] chain, String authType) {
                        }

                        @Override
                        public void checkServerTrusted(X509Certificate[] chain, String authType) {
                        }

                        @Override
                        public X509Certificate[] getAcceptedIssuers() {
                            return new X509Certificate[]{};
                        }
                    }
            };

            final SSLContext sslContext = SSLContext.getInstance("SSL");
            sslContext.init(null, trustAllCerts, new java.security.SecureRandom());
            final SSLSocketFactory sslSocketFactory = sslContext.getSocketFactory();

            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            builder.sslSocketFactory(sslSocketFactory, (X509TrustManager) trustAllCerts[0]);
            builder.hostnameVerifier((hostname, session) -> true);
            return builder.build();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
