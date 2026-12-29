package FileHandlers;

import Classification.*;
import Registeration.RescueRecord;

import java.io.*;
import java.util.ArrayList;

public class RecordsHandle {
    private static BufferedReader reader;
    private static String header;

    public static void initializeReader(){
        try{
            reader = new BufferedReader(new FileReader(
                    "src/Files/AnimalRecords.csv"
            ));
            header = reader.readLine();
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public static void loadAllData(){
        try{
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
                RescueRecord.addAnimal(animal);
                file.delete();
            }
        }catch (IOException e){
            e.printStackTrace();
        }catch (ClassNotFoundException e){
            e.printStackTrace();
        }
    }

    public static void saveAllData(){
        try(
                BufferedWriter writer = new BufferedWriter(new FileWriter(
                        "src/Files/AnimalRecords.csv"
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
            }
            writer.close();

        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public static void closeReader(){
        try{
            reader.close();
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}