package FileHandlers;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Set;

public class AvesHandle {
    private static HashMap<String, String> names = new HashMap<>();
    private static HashMap<String, String> age = new HashMap<>();

    public static void loadLines(){
        try(
                BufferedReader namesReader = new BufferedReader(new FileReader(
                        "src/Files/Aves/AvesName.csv"
                ));
                BufferedReader ageReader = new BufferedReader(new FileReader(
                        "src/Files/Aves/AvesAge.csv"
                ));
        ){

            String line;
            namesReader.readLine();
            ageReader.readLine();
            while((line = namesReader.readLine()) != null){
                int index = line.indexOf(",");
                String key = line.substring(0, index);
                index++;
                String value = line.substring(index);
                names.put(key, value);
            }

            while((line = ageReader.readLine()) != null){
                String[] data = line.split(",");
                age.put(data[0], data[1]);
            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public static Set<String> getCommonNames(){
        return names.keySet();
    }

    public static String getScientificName(String name){
        String[] data = names.get(name).split(",");
        return data[0];
    }

    public static String getConservationStatus(String name){
        String[] data = names.get(name).split(",");
        return data[1];
    }

    public static String getNaturalHabitat(String name){
        String[] data = names.get(name).split(",");
        return data[2];
    }

    public static String getCareRequirement(String name){
        String[] data = names.get(name).split(",");
        return data[3];
    }

    public static boolean getHasFeathers(String name){
        String[] data = names.get(name).split(",");
        return Boolean.valueOf(data[4]);
    }

    public static boolean getCanFly(String name){
        String[] data = names.get(name).split(",");
        return Boolean.valueOf(data[5]);
    }

    public static String getBeakType(String name){
        String[] data = names.get(name).split(",");
        return data[6];
    }

    public static HashMap<String, String> getAgeList(){
        return age;
    }
}