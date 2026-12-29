package Medical;

import Classification.Animal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Diagnosis implements Serializable {
    private final LocalDate diagnosisDate;
    private final LocalTime diagnosisTime;
    private final String condition;
    private ArrayList<String> symptoms = new ArrayList<>();

    public Diagnosis(String condition){
        diagnosisDate = LocalDate.now();
        diagnosisTime = LocalTime.now();
        this.condition = condition;
    }

    public LocalDate getDiagnosisDate(){return diagnosisDate;}
    public LocalTime getDiagnosisTime(){return diagnosisTime;}
    public String getCondition(){return condition;}
    public ArrayList<String> getSymptoms(){return symptoms;}

    public void addSymptom(String symptom){symptoms.add(symptom);}
}