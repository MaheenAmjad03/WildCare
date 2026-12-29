package Registeration;

import Classification.*;
import Generators.IdGenerator;

import java.util.ArrayList;

public class RescueRecord {
    private static ArrayList<Animal> animals = new ArrayList<>();

    public static void addAnimal(Animal animal){
        animals.add(animal);
    }

    public static ArrayList<Animal> getAnimalsList(){return animals;}

    public static boolean dischargeAnimal(String animalId){
        for(Animal a: animals){
            if(a.getAnimalId().equals(animalId)) animals.remove(a);
            return true;
        }
        return false;
    }

    public static Animal getAnimal(String id){
        for(Animal animal : animals){
            if(animal.getAnimalId().equals(id)) return animal;
        }
        return null;
    }
}