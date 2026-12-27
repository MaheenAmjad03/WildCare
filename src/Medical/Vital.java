package Medical;

import java.time.LocalDate;
import java.time.LocalTime;

public class Vital {
    private final LocalDate date;
    private final LocalTime time;
    private final double bodyTemperature;
    private final double pulseRate;
    private final double respiratoryRate;
    private final double BPSystolic;
    private final double BPDiastolic;
    private final String hydrationStatus;
    private final String vitalStatus;

    public Vital(
            double bodyTemperature,
            double pulseRate,
            double respiratoryRate,
            double BPSystolic,
            double BPDiastolic,
            String hydrationStatus
    ){
        date = LocalDate.now();
        time = LocalTime.now();
        this.bodyTemperature = bodyTemperature;
        this.pulseRate = pulseRate;
        this.respiratoryRate = respiratoryRate;
        this.BPSystolic = BPSystolic;
        this.BPDiastolic = BPDiastolic;
        this.hydrationStatus = hydrationStatus;
        vitalStatus = setVitalStatus();
    }

    public String setVitalStatus(){
        return null;
    }

    public LocalDate getDate(){return date;}
    public LocalTime getTime(){return time;}
    public double getBodyTemperature(){return bodyTemperature;}
    public double getPulseRate(){return pulseRate;}
    public double getRespiratoryRate(){return respiratoryRate;}
    public String getHydrationStatus(){return hydrationStatus;}
    public double getBPSystolic(){return BPSystolic;}
    public double getBPDiastolic(){return BPDiastolic;}
    public String getVitalStatus(){return vitalStatus;}
}