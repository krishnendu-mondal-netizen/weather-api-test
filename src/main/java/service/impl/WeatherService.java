package service.impl;

import modal.TemperatureResponse;

import java.util.List;

public interface WeatherService {

    List<TemperatureResponse> getTemperatureForCities();
}