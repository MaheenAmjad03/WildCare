package Generators;

import java.util.UUID;

public class IdGenerator {

    public static String generate(int length, String prefix){
        String id = UUID.randomUUID().toString();
        id = id.substring(0, length);
        return prefix + "-" + id;
    }

}