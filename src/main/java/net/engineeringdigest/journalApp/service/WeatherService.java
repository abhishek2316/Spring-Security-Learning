package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.api.response.WeatherResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {

//    private String apikey;

    @Autowired
    public RestTemplate restTemplate;

//    private static final String apikey = "c599944bd2fe14b056f9ecccfcd39131";
    @Value("${weather.api.key}")
    private String apikey;

    private static final String APIURL = "http://api.weatherstack.com/current?access_key=API&query=CITY";

    public WeatherResponse getWeather(String city){
        String finalURL =  APIURL.replace("API", apikey).replace("CITY", city);
        ResponseEntity<WeatherResponse> response = restTemplate.exchange(finalURL, HttpMethod.GET, null, WeatherResponse.class);
        WeatherResponse body = response.getBody();
        return body;

    }


}
