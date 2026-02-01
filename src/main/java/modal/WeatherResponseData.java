package modal;

import lombok.Data;

@Data
public class WeatherResponseData {

    private String name;
    private Main main;

    @Data
    public static class Main {
        private double temp_min;
        private double temp_max;
    }
}