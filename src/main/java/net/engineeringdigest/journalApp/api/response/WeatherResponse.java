package net.engineeringdigest.journalApp.api.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@Getter
@Setter
public class WeatherResponse {

    private Current current;

    @Getter
    @Setter
    public class Current {
        @JsonProperty("observation_time")
        public String observationTime;
        public int temperature;
        public int weather_code;
        public int wind_speed;
        public int wind_degree;
        public String wind_dir;
        public int pressure;
        public double precip;
        public int humidity;
        private int feelslike;
    }
}

// import com.fasterxml.jackson.databind.ObjectMapper; // version 2.11.1
// import com.fasterxml.jackson.annotation.JsonProperty; // version 2.11.1
/* ObjectMapper om = new ObjectMapper();
Root root = om.readValue(myJsonString, Root.class); */









