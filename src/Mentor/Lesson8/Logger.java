package Mentor.Lesson8;

import java.time.LocalDateTime;

public final class Logger {
    private static String now(){
        return LocalDateTime.now().toString();
    }

    public static void info(String msg){
        System.out.println("Vaxt: " + now()+ "Info: " + msg);
    }
    public static void error(String msg){
        System.out.println("Vaxt: " + now()+ "Error: " + msg);
    }
   public static void success(String msg){
        System.out.println("Vaxt: " + now()+ "Success: " + msg);
    }
}
