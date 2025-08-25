package WeatherVASService.weathervasservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"controller", "service", "classes"})
public class WeathervasserviceApplication {
    public static void main(String[] args) {
        SpringApplication.run(WeathervasserviceApplication.class, args);
    }
}
