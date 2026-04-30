import java.io.*;
import java.time.LocalTime;
import java.util.ArrayList;


public class MyLogger {

    private static ArrayList<String> stringsOfInfo = new ArrayList<>();
    private static final File file = new File("logs.txt");
    private static long startTime;
    private static long endTime;



    public static void write(String string, boolean withTime){

        try (PrintStream a = new PrintStream(new FileOutputStream(file, true))){

            if (withTime){
                a.println(string + "      time is [  " + LocalTime.now() + "  ]");
            }
            else {
                a.println(string);
            }

            a.flush();

        } catch (Exception e){

        }
    }

    public static void write(String string){
        stringsOfInfo.add(string);
    }


    public static void start(){
        clearTheLogFile();
        startTime = System.currentTimeMillis();
    }

    public static void stop(){

        System.out.println("stopped");
        MyLogger.write("program is stopped", true);
        endTime = System.currentTimeMillis();
        MyLogger.write("seconds of working: " + (endTime - startTime) / 1000, false);
        MyLogger.write("count of bounce: " + MovingMouse.getCountOfBounce(), false);
        MyLogger.write("", false);


        for (String string : stringsOfInfo){
            MyLogger.write(string, false);
        }
    }

    private static void clearTheLogFile(){

        try {
            FileWriter a = new FileWriter(file, false);
            PrintWriter b = new PrintWriter(a, false);
            b.flush();
            b.close();
            a.close();
        } catch (Exception e){

        }
    }

}
