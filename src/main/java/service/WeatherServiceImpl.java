package service;

import classes.WeatherResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherServiceImpl implements WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public WeatherResponse getCurrentWeather(String city) {
        String url = String.format(
                "http://api.weatherapi.com/v1/current.json?key=%s&q=%s",
                apiKey,
                city.contains(",") ? city : city + ",India"
        );

        return restTemplate.getForObject(url, WeatherResponse.class);
    }
}
