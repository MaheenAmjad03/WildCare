package Classification;

public class Ave extends Animal{

    private boolean hasFeathers;
    private boolean canFly;
    private double wingSpan;
    private String beakType;

    public Ave(
            String animalId,
            String commonName,
            String scientificName,
            String age, char gender,
            double weight,
            String bloodGroup,
            String conservationStatus,
            String rescueLocation,
            String careRequirement,
            String naturalHabitat,
            boolean hasFeathers,
            boolean canFly,
            double wingSpan,
            String beakType
    ){
        super(
                animalId,
                commonName,
                scientificName,
                age,
                gender,
                weight,
                bloodGroup,
                conservationStatus,
                rescueLocation,
                careRequirement,
                naturalHabitat
        );
        this.hasFeathers = hasFeathers;
        this.canFly = canFly;
        this.wingSpan = wingSpan;
        this.beakType = beakType;
    }

    public void changeHasFeathers(boolean hasFeathers){this.hasFeathers = hasFeathers;}
    public void changeCanFly(boolean canFly){this.canFly = canFly;}
    public void setWingSpan(double wingSpan){this.wingSpan = wingSpan;}
    public void setBeakType(String beakType){this.beakType = beakType;}

    public boolean getHasFeathers(){return hasFeathers;}
    public boolean getCanFly(){return canFly;}
    public double getWingSpan(){return wingSpan;}
    public String getBeakType(){return beakType;}

    @Override
    public String getClassification(){return "Ave";}

}