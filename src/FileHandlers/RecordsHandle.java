package FileHandlers;

import Classification.*;
import Registeration.RescueRecord;

import java.io.*;
import java.util.ArrayList;

public class RecordsHandle {
    private static String header;

    public static void load(){
        try(
                BufferedReader reader = new BufferedReader(new FileReader(
                        "src/Files/Test/testData.csv"
                ));
                ){
            header = reader.readLine();
            Animal animal = null;
            String line;
            while((line = reader.readLine()) != null){
                String[] data = line.split(",");
                File file = new File(data[1]);
                ObjectInputStream stream = new ObjectInputStream(new FileInputStream(file));
                switch(data[0]){
                    case "Mammal":
                        animal = (Mammal) stream.readObject();
                        break;
                    case "Ave":
                        animal = (Ave) stream.readObject();
                        break;
                    case "Reptile":
                        animal = (Reptile) stream.readObject();
                        break;
                    case "Amphibian":
                        animal = (Amphibian) stream.readObject();
                        break;
                }
                stream.close();
                RescueRecord.addAnimal(animal);
                file.delete();
            }
        }catch (IOException | ClassNotFoundException e){
            e.printStackTrace();
        }
    }

    public static void saveAllData(){
        try(
                BufferedWriter writer = new BufferedWriter(new FileWriter(
                        "src/Files/Test/testData.csv"
                ))
        ){

            writer.write(header);
            writer.newLine();
            ArrayList<Animal> animals = RescueRecord.getAnimalsList();
            for(Animal animal: animals){
                String classification;
                String line;
                classification = animal.getClassification();
                String source = "src/Objects/" + animal.getAnimalId() + ".ser";
                line = classification + "," + source;
                ObjectOutputStream stream = new ObjectOutputStream(new FileOutputStream(source));
                stream.writeObject(animal);
                writer.write(line);
                writer.newLine();
                stream.close();
            }

        }catch (IOException e){
            e.printStackTrace();
        }
    }
}