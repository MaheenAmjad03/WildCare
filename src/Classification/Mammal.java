package Classification;

public class Mammal extends Animal{

    private boolean hasFur;
    private boolean isNocturnal;

    public Mammal(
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
            boolean hasFur,
            boolean isNocturnal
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
        this.hasFur = hasFur;
        this.isNocturnal = isNocturnal;
    }

    public void changeHasFur(boolean hasFur){this.hasFur = hasFur;}
    public void changeIsNocturnal(boolean isNocturnal){this.isNocturnal = isNocturnal;}

    public boolean getHasFur(){return hasFur;}
    public boolean getIsNocturnal(){return isNocturnal;}

    @Override
    public String getClassification(){return "Mammal";}

}