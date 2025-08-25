package service;

import classes.WeatherResponse;

public interface WeatherService {
    WeatherResponse getCurrentWeather(String city);
}
