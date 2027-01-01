package FileHandlers;

public class FileHandle {
    public static void load(){
        RecordsHandle.load();
        MammalsHandle.loadLines();
        AvesHandle.loadLines();
        ReptilesHandle.loadLines();
        AmphibiansHandle.loadLines();
    }

    public static void save(){
        RecordsHandle.saveAllData();
    }
}