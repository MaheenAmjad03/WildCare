package Classification;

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
    protected String naturalHabitat;
    private String rescueLocation;

    public Animal(
            String animalId,
            String commonName,
            String scientificName,
            int age, char gender,
            double weight,
            String bloodGroup,
            String conservationStatus,
            String rescueLocation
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
    }

    public void setAge(int age){this.age = age;}
    public void setGender(char gender){this.gender = gender;}
    public void setWeight(double weight){this.weight = weight;}
    public void setBloodGroup(String bloodGroup){this.bloodGroup = bloodGroup;}
    public void setConservationStatus(String conservationStatus){this.conservationStatus = conservationStatus;}
    public void setRescueLocation(String rescueLocation){this.rescueLocation = rescueLocation;}

    public String getAnimalId(){return animalId;}
    public String getCommonName(){return commonName;}
    public String getScientificName(){return scientificName;}
    public int getAge(){return age;}
    public char getGender(){return gender;}
    public double getWeight(){return weight;}
    public String getBloodGroup(){return bloodGroup;}
    public String getConservationStatus(){return conservationStatus;}
    public String getNaturalHabitat(){return naturalHabitat;}
    public String getRescueLocation(){return rescueLocation;}

    public abstract String getDietType();
    public abstract String getCareRequirements();
    public abstract void setNaturalHabitat(String naturalHabitat);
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
                + "Natural Habitat: " + getNaturalHabitat() + "\n"
                + "Rescue Location: " + getRescueLocation() + "\n"
                + "---------------------------------------"
        );
    }

}