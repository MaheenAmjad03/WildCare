package Registeration;

import Classification.*;
import Generators.IdGenerator;

import java.util.ArrayList;

public class RescueRecord {
    private static ArrayList<Animal> animals = new ArrayList<>();

    public static void addMammal(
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
            boolean hasFur,
            boolean isNocturnal
    ){
        animals.add(
                new Mammal(animalId,
                        commonName,
                        scientificName,
                        age,
                        gender,
                        weight,
                        bloodGroup,
                        conservationStatus,
                        rescueLocation,
                        careRequirement,
                        naturalHabitat,
                        hasFur,
                        isNocturnal
                )
        );
    }

    public static void addAve(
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
            boolean hasFeathers,
            boolean canFly,
            double wingSpan,
            String beakType
    ){
        animals.add(new Ave(
                animalId,
                commonName,
                scientificName,
                age, gender,
                weight,
                bloodGroup,
                conservationStatus,
                rescueLocation,
                careRequirement,
                naturalHabitat,
                hasFeathers,
                canFly,
                wingSpan,
                beakType
        ));
    }

    public static void addReptile(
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
            boolean hasScales,
            boolean isVenomous,
            String thermoregulationType
    ){
        animals.add(new Reptile(
                animalId,
                commonName,
                scientificName,
                age, gender,
                weight,
                bloodGroup,
                conservationStatus,
                rescueLocation,
                careRequirement,
                naturalHabitat,
                hasScales,
                isVenomous,
                thermoregulationType
        ));
    }

    public static void addAmphibian(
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
        animals.add(new Amphibian(
                animalId,
                commonName,
                scientificName,
                age, gender,
                weight,
                bloodGroup,
                conservationStatus,
                rescueLocation,
                careRequirement,
                naturalHabitat,
                skinType,
                requiresMoistEnvironment,
                lifeStage
        ));
    }

    public static boolean dischargeAnimal(String animalId){
        for(Animal a: animals){
            if(a.getAnimalId().equals(animalId)) animals.remove(a);
            return true;
        }
        return false;
    }

    public static ArrayList<Animal> getAnimals(){return animals;}
}