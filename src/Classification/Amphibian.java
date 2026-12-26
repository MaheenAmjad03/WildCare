package Classification;

public class Amphibian extends Animal{
    private String skinType;
    private boolean requiresMoistEnvironment;
    private String lifeStage;

    public Amphibian(
            String animalId,
            String commonName,
            String scientificName,
            int age, char gender,
            double weight,
            String bloodGroup,
            String conservationStatus,
            String rescueLocation,
            String careRequirement,
            String naturalHabitat,
            String skinType,
            boolean requiresMoistEnvironment,
            String lifeStage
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
        setLifeStage(lifeStage);
    }

    public void setSkinType(String skinType){this.skinType = skinType;}
    public void changeRequiresMoistEnvironment(boolean requiresMoistEnvironment){this.requiresMoistEnvironment = requiresMoistEnvironment;}
    public void setLifeStage(String lifeStage){this.lifeStage = lifeStage;}

    public String getSkinType(){return skinType;}
    public boolean getRequiresMoistEnvironment(){return requiresMoistEnvironment;}
    public String getLifeStage(){return lifeStage;}

    @Override
    public String getClassification(){return "Amphibian";}
}