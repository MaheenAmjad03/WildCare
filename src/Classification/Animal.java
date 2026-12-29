package Classification;

import Medical.Diagnosis;
import Medical.Vital;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public abstract class Animal implements Serializable{

    private String animalId;
    private String commonName;
    private String scientificName;
    private String age;
    private char gender;
    private double weight;
    private String bloodGroup;
    private String conservationStatus;
    private String rescueLocation;
    private String careRequirement;
    private String naturalHabitat;
    private ArrayList<Diagnosis> diagnoses = new ArrayList<>();
    private ArrayList<Vital> vitals = new ArrayList<>();

    public Animal(
            String animalId,
            String commonName,
            String scientificName,
            String age, char gender,
            double weight,
            String bloodGroup,
            String conservationStatus,
            String rescueLocation,
            String careRequirement,
            String naturalHabitat
    ){
        this.animalId = animalId;
        this.commonName = commonName;
        this.scientificName = scientificName;
        setAge(age);
        setGender(gender);
        setWeight(weight);
        setBloodGroup(bloodGroup);
        setConservationStatus(conservationStatus);
        setRescueLocation(rescueLocation);
        setCareRequirement(careRequirement);
        setNaturalHabitat(naturalHabitat);
    }

    public void setAge(String age){this.age = age;}
    public void setGender(char gender){this.gender = gender;}
    public void setWeight(double weight){this.weight = weight;}
    public void setBloodGroup(String bloodGroup){this.bloodGroup = bloodGroup;}
    public void setConservationStatus(String conservationStatus){this.conservationStatus = conservationStatus;}
    public void setRescueLocation(String rescueLocation){this.rescueLocation = rescueLocation;}
    public void setCareRequirement(String careRequirement){this.careRequirement = careRequirement;}
    public void setNaturalHabitat(String naturalHabitat){this.naturalHabitat = naturalHabitat;}

    public String getAnimalId(){return animalId;}
    public String getCommonName(){return commonName;}
    public String getScientificName(){return scientificName;}
    public String getAge(){return age;}
    public char getGender(){return gender;}
    public double getWeight(){return weight;}
    public String getBloodGroup(){return bloodGroup;}
    public String getConservationStatus(){return conservationStatus;}
    public String getRescueLocation(){return rescueLocation;}
    public String getCareRequirement(){return careRequirement;}
    public String getNaturalHabitat(){return naturalHabitat;}
    public ArrayList<Diagnosis> getDiagnoses() {return diagnoses;}

    public ArrayList<Vital> getVitals() {return vitals;}

    public abstract String getClassification();

    public void addDiagnosis(String condition){
        diagnoses.add(new Diagnosis(condition));
    }

    public Diagnosis getDiagnose(String condition){
        for(Diagnosis diagnose : diagnoses){
            if (diagnose.getCondition().equals(condition)) return diagnose;
        }
        return null;
    }

    public void recordVital(
            double bodyTemperature,
            double pulseRate,
            double respiratoryRate,
            String hydrationStatus,
            double BPSystolic,
            double BPDiastolic,
            String conditionStatus
    ){
        vitals.add(new Vital(
                bodyTemperature,
                pulseRate,
                respiratoryRate,
                BPSystolic,
                BPDiastolic,
                hydrationStatus,
                conditionStatus
        ));
    }

}