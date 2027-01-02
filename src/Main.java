import Classification.Animal;
import Classification.Mammal;
import FileHandlers.FileHandle;
import FileHandlers.MammalsHandle;
import FileHandlers.RecordsHandle;
import Registeration.RescueRecord;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalTime;

public class Main {

    static void main() {

        //FileHandle.load();
        //System.out.println(MammalsHandle.getScientificName("Domestic Cattle") + ", " + MammalsHandle.getIsNocturnal("Domestic Cattle"));

        RecordsHandle.load();
        /*Animal animal = new Mammal("MAM-1234",
                "Dog",
                "Sc",
                "Adult",
                'F',
                20, "A+", "LN", "East",
                "Vaccination", "House", true, false
        );
        animal.recordVital(28, 80, 28, "Hydrated", 78, 46, "Normal");
        animal.recordVital(37, 90, 19, "Dehydrated", 100, 60, "Critical");
        animal.addDiagnosis("Diabeties");
        RescueRecord.addAnimal(animal);*/
        Animal a = RescueRecord.getAnimal("MAM-1234");
        System.out.println(a.getCommonName() + ", " +  a.getBloodGroup());
        FileHandle.save();


        /*Animal animal = new Mammal("MAM-1234",
                "Dog",
                "Sc",
                "Adult",
                'F',
                20, "A+", "LN", "East",
                "Vaccination", "House", true, false
        );
        animal.recordVital(28, 80, 28, "Hydrated", 78, 46, "Normal");
        animal.recordVital(37, 90, 19, "Dehydrated", 100, 60, "Critical");
        animal.addDiagnosis(LocalDate.now(), LocalTime.now(), "Diabeties");

        try(ObjectOutputStream or = new ObjectOutputStream(new FileOutputStream(
                animal.getAnimalId() + ".ser"
        ))){
            or.writeObject(animal);
            or.close();
        }catch(IOException e){
            e.printStackTrace();
        }

        try(ObjectInputStream or = new ObjectInputStream(new FileInputStream(
                animal.getAnimalId() + ".ser"
        ))){
            Animal an = (Mammal) or.readObject();
            System.out.println(an.getAge() + "\t" + an.getCommonName() + "\t" + an.getDiagnose("Diabeties").getCondition() + "\t" + an.getVitals().get(0).getConditionStatus());
            or.close();
            File f = new File(animal.getAnimalId() + ".ser");
            f.delete();
        }catch(IOException e){
            e.printStackTrace();
        }catch(ClassNotFoundException e){
            e.printStackTrace();
        }*/
    }
}