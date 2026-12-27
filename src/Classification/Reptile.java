package Classification;

public class Reptile extends Animal{
    private boolean hasScales;
    private boolean isVenomous;
    private String thermoregulationType;

    public Reptile(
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
            boolean hasScales,
            boolean isVenomous,
            String thermoregulationType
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
        this.hasScales = hasScales;
        this.isVenomous = isVenomous;
        this.thermoregulationType = thermoregulationType;
    }

    public void changeHasScales(boolean hasScales){this.hasScales = hasScales;}
    public void changeIsVenomous(boolean isVenomous){this.isVenomous = isVenomous;}
    public void setThermoregulationType(String thermoregulationType){this.thermoregulationType = thermoregulationType;}

    public boolean getHasScales(){return hasScales;}
    public boolean getIsVenomous(){return isVenomous;}
    public String getThermoregulationType(){return thermoregulationType;}

    @Override
    public String getClassification(){return "Reptile";}
}