package Dignosis;

import Classification.Animal;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Diagnosis {
    private Animal animal;
    private final LocalDate diagnosisDate;
    private final LocalTime diagnosisTime;
    private final String condition;
    private ArrayList<String> symptoms = new ArrayList<>();

    public Diagnosis(Animal animal, String condition){
        this.animal = animal;
        diagnosisDate = LocalDate.now();
        diagnosisTime = LocalTime.now();
        this.condition = condition;
        animal.addDiagnosis(this);
    }

    public Animal getAnimal(){return animal;}
    public LocalDate getDiagnosisDate(){return diagnosisDate;}
    public LocalTime getDiagnosisTime(){return diagnosisTime;}
    public String getCondition(){return condition;}
    public ArrayList<String> getSymptoms(){return symptoms;}

    public void addSymptom(String symptom){symptoms.add(symptom);}
}