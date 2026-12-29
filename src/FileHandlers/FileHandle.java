package FileHandlers;

public class FileHandle {
    public static void initializeAllReadersAndWriters(){
        RecordsHandle.initializeReader();
        RecordsHandle.loadAllData();
        MammalsHandle.initializeReader();
        AvesHandle.initializeReader();
        ReptilesHandle.initializeReader();
        AmphibiansHandle.initializeReader();
    }

    public static void closeAllReadersAndWriters(){
        RecordsHandle.saveAllData();
        RecordsHandle.closeReader();
        MammalsHandle.closeReader();
        AvesHandle.closeReader();
        ReptilesHandle.closeReader();
        AmphibiansHandle.closeReader();
    }
}