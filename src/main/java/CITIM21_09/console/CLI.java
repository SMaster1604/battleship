package CITIM21_09.console;

public class CLI {

    private static CLI instance;

    private CLI(){
    }

    public static CLI getInstance(){
        if (instance == null) {
            instance = new CLI();
        }
        return instance;
    }






}
