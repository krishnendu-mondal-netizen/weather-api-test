package service;

import modal.TemperatureResponse;
import modal.WeatherResponseData;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import service.impl.WeatherService;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Value;

@Service
public class WeatherServiceImpl implements WeatherService {

    @Value("${weather.api.url}")
    private String apiUrl;

    @Value("${weather.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public List<TemperatureResponse> getTemperatureForCities() {

        List<String> cities = Arrays.asList(
                "Kolkata",
                "Delhi",
                "Mumbai",
                "Chennai",
                "Bangalore"
                
        );

        return cities.stream()
                .limit(5)
                .map(city -> {
                    String url = apiUrl +
                            "?q=" + city +
                            "&appid=" + apiKey +
                            "&units=metric";

                    WeatherResponseData data =
                            restTemplate.getForObject(url, WeatherResponseData.class);

                    return new TemperatureResponse(
                            data.getName(),
                            data.getMain().getTemp_min(),
                            data.getMain().getTemp_max()
                    );
                })
                .collect(Collectors.toList());
    }
}

