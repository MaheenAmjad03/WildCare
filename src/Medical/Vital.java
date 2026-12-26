package Medical;

import java.time.LocalDate;
import java.time.LocalTime;

public class Vital {
    private final LocalDate date;
    private final LocalTime time;
    private final double bodyTemperature;
    private final double pulseRate;
    private final double respiratoryRate;
    private final double bloodPressure;
    private final String hydrationStatus;

    public Vital(
            double bodyTemperature,
            double pulseRate,
            double respiratoryRate,
            double bloodPressure,
            String hydrationStatus
    ){
        date = LocalDate.now();
        time = LocalTime.now();
        this.bodyTemperature = bodyTemperature;
        this.pulseRate = pulseRate;
        this.respiratoryRate = respiratoryRate;
        this.bloodPressure = bloodPressure;
        this.hydrationStatus = hydrationStatus;
    }

    public LocalDate getDate(){return date;}
    public LocalTime getTime(){return time;}
    public double getBodyTemperature(){return bodyTemperature;}
    public double getPulseRate(){return pulseRate;}
    public double getRespiratoryRate(){return respiratoryRate;}
    public double getBloodPressure(){return bloodPressure;}
    public String getHydrationStatus(){return hydrationStatus;}
}