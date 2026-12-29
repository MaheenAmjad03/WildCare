package FileHandlers;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class AmphibiansHandle {
    private static BufferedReader namesReader;
    private static BufferedReader ageReader;

    public static void initializeReader(){
        try{
            namesReader = new BufferedReader(new FileReader(
                    "src/Files/Amphibians/AmphibiansName.csv"
            ));
            ageReader = new BufferedReader(new FileReader(
                    "src/File/Amphibians/AmphibiansAge.csv"
            ));
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public static void closeReader(){
        try{
            namesReader.close();
            ageReader.close();
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public static ArrayList<String> getCommonNames(){
        ArrayList<String> commonNames = new ArrayList<>();

        try{
            namesReader.readLine();
            String line;
            while((line = namesReader.readLine()) != null){
                String[] data = line.split(",");
                commonNames.add(data[0]);
            }
            namesReader.mark(0);
            namesReader.reset();
        }catch (IOException e){
            e.printStackTrace();
        }
        return commonNames;
    }

    public static String getScientificName(String name){
        String scientificName = "";
        try{
            namesReader.readLine();
            String line;
            while((line = namesReader.readLine()) != null){
                String[] data = line.split(",");
                if(data[0].equals(name)){
                    scientificName = data[1];
                    break;
                }
            }
            namesReader.mark(0);
            namesReader.reset();
        }catch (IOException e){
            e.printStackTrace();
        }
        return scientificName;
    }

    public static String getConservationStatus(String name){
        String conservationStatus = "";
        try{
            namesReader.readLine();
            String line;
            while((line = namesReader.readLine()) != null){
                String[] data = line.split(",");
                if(data[0].equals(name)){
                    conservationStatus = data[2];
                    break;
                }
            }
            namesReader.mark(0);
            namesReader.reset();
        }catch (IOException e){
            e.printStackTrace();
        }
        return conservationStatus;
    }

    public static String getNaturalHabitat(String name){
        String naturalHabitat = "";
        try{
            namesReader.readLine();
            String line;
            while((line = namesReader.readLine()) != null){
                String[] data = line.split(",");
                if(data[0].equals(name)){
                    naturalHabitat = data[3];
                    break;
                }
            }
            namesReader.mark(0);
            namesReader.reset();
        }catch (IOException e){
            e.printStackTrace();
        }
        return naturalHabitat;
    }

    public static String getCareRequirement(String name){
        String careReq = "";
        try{
            namesReader.readLine();
            String line;
            while((line = namesReader.readLine()) != null){
                String[] data = line.split(",");
                if(data[0].equals(name)){
                    careReq = data[4];
                    break;
                }
            }
            namesReader.mark(0);
            namesReader.reset();
        }catch (IOException e){
            e.printStackTrace();
        }
        return careReq;
    }

    public static String getSkinType(String name){
        String skin = "";
        try{
            namesReader.readLine();
            String line;
            while((line = namesReader.readLine()) != null){
                String[] data = line.split(",");
                if(data[0].equals(name)){
                    skin = data[5];
                    break;
                }
            }
            namesReader.mark(0);
            namesReader.reset();
        }catch (IOException e){
            e.printStackTrace();
        }
        return skin;
    }

    public static boolean getRequiresMoistEnv(String name){
        boolean moist = false;
        try{
            namesReader.readLine();
            String line;
            while((line = namesReader.readLine()) != null){
                String[] data = line.split(",");
                if(data[0].equals(name)){
                    if(data[6].equals("true")) moist = true;
                    break;
                }
            }
            namesReader.mark(0);
            namesReader.reset();
        }catch (IOException e){
            e.printStackTrace();
        }
        return moist;
    }

    public static ArrayList<String> getAgeList(){
        ArrayList<String> age = new ArrayList<>();
        try{
            ageReader.readLine();
            String line;
            while((line = ageReader.readLine()) != null){
                String[] data = line.split(",");
                age.add(data[0] + " (" + data[1] + ")");
            }
            ageReader.mark(0);
            ageReader.reset();
        }catch (IOException e){
            e.printStackTrace();
        }
        return age;
    }
}