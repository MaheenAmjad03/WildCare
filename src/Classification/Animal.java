package Classification;

import Dignosis.Diagnosis;

import java.util.ArrayList;

public abstract class Animal {

    private String animalId;
    private String commonName;
    private String scientificName;
    private int age;
    private char gender;
    private double weight;
    private String bloodGroup;
    private String imagePath;
    private String conservationStatus;
    private String rescueLocation;
    private String careRequirement;
    private String naturalHabitat;
    private ArrayList<Diagnosis> diagnoses = new ArrayList<>();

    public Animal(
            String animalId,
            String commonName,
            String scientificName,
            int age, char gender,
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

    public void setAge(int age){this.age = age;}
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
    public int getAge(){return age;}
    public char getGender(){return gender;}
    public double getWeight(){return weight;}
    public String getBloodGroup(){return bloodGroup;}
    public String getImagePath(){return imagePath;}
    public String getConservationStatus(){return conservationStatus;}
    public String getRescueLocation(){return rescueLocation;}
    public String getCareRequirement(){return careRequirement;}
    public String getNaturalHabitat(){return naturalHabitat;}

    protected void setImagePath(String imagePath){this.imagePath = imagePath;}

    public abstract String getClassification();

    public void addDiagnosis(Diagnosis diagnosis){diagnoses.add(diagnosis);}

    public void display(){
        System.out.print(
                "ID: " + getAnimalId() + "\n"
                + "common name: " + getCommonName() + "\n"
                + "Scientific name: " + getScientificName() + "\n"
                + "Age: " + getAge() + "\n"
                + "Gender: " + getGender() + "\n"
                + "Weight: " + getWeight() + "\n"
                + "Blood Group: " + getBloodGroup() + "\n"
                + "Conservation Status: " + getConservationStatus() + "\n"
                + "Rescue Location: " + getRescueLocation() + "\n"
                + "---------------------------------------"
        );
    }

}