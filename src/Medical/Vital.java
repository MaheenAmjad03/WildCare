package Medical;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

public class Vital implements Serializable {
    private final LocalDate date;
    private final LocalTime time;
    private final double bodyTemperature;
    private final double pulseRate;
    private final double respiratoryRate;
    private final double BPSystolic;
    private final double BPDiastolic;
    private final String hydrationStatus;
    private final String conditionStatus;

    public Vital(
            double bodyTemperature,
            double pulseRate,
            double respiratoryRate,
            double BPSystolic,
            double BPDiastolic,
            String hydrationStatus,
            String conditionStatus
    ){
        date = LocalDate.now();
        time = LocalTime.now();
        this.bodyTemperature = bodyTemperature;
        this.pulseRate = pulseRate;
        this.respiratoryRate = respiratoryRate;
        this.BPSystolic = BPSystolic;
        this.BPDiastolic = BPDiastolic;
        this.hydrationStatus = hydrationStatus;
        this.conditionStatus = conditionStatus;
    }

    public LocalDate getDate(){return date;}
    public LocalTime getTime(){return time;}
    public double getBodyTemperature(){return bodyTemperature;}
    public double getPulseRate(){return pulseRate;}
    public double getRespiratoryRate(){return respiratoryRate;}
    public String getHydrationStatus(){return hydrationStatus;}
    public double getBPSystolic(){return BPSystolic;}
    public double getBPDiastolic(){return BPDiastolic;}
    public String getConditionStatus(){return conditionStatus;}
}