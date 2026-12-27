package Classification;

public class Amphibian extends Animal{
    private String skinType;
    private boolean requiresMoistEnvironment;

    public Amphibian(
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
            String skinType,
            boolean requiresMoistEnvironment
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
        setSkinType(skinType);
        this.requiresMoistEnvironment = requiresMoistEnvironment;
    }

    public void setSkinType(String skinType){this.skinType = skinType;}
    public void changeRequiresMoistEnvironment(boolean requiresMoistEnvironment){this.requiresMoistEnvironment = requiresMoistEnvironment;}

    public String getSkinType(){return skinType;}
    public boolean getRequiresMoistEnvironment(){return requiresMoistEnvironment;}

    @Override
    public String getClassification(){return "Amphibian";}
}