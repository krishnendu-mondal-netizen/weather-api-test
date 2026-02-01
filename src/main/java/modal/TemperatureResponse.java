package modal;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TemperatureResponse {

    private String city;
    private double minTemp;
    private double maxTemp;
}
