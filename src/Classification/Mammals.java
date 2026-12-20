package Classification;

public class Mammals extends Animal{

    private boolean hasFur;
    private boolean isNocturnal;

    public Mammals(
            String animalId,
            String commonName,
            String scientificName,
            int age, char gender,
            double weight,
            String bloodGroup,
            String conservationStatus,
            String rescueLocation,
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
                rescueLocation
        );
        this.hasFur = hasFur;
        this.isNocturnal = isNocturnal;
    }

    @Override
    public String getDietType(){
        return "Species-dependent mammalian diet";
    }

    @Override
    public String getCareRequirements(){
        return "Species-dependent mammalian care";
    }

    @Override
    public String getNaturalHabitat(){
        return "Terrestrial or aquatic";
    }

}