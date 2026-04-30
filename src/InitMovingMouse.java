public class InitMovingMouse {

    private static int speed;
    private static int delay;


    public static void StartProgram(){
        MyLogger.start();
        getSpeedAndDelay();
        MyLogger.write("speed was = " + speed + ", delay was = " + delay);

        ControlMouseThread controlMouseThread = new ControlMouseThread(speed, delay);


        try {
            controlMouseThread.join();
        } catch (InterruptedException IE){
            System.out.println("catched IE");
        }

        MyLogger.stop();
    }


    private static void getSpeedAndDelay(){
        try {
            int a = Integer.parseInt(PropertiesInit.getString("conf.speed"));
            int b = Integer.parseInt(PropertiesInit.getString("conf.delay"));
            if (a > 0 && a <= 500){
                speed = a;
            }
            else {
                speed = 2;
                MyLogger.write("pls read file readme.txt");
            }
            if (b >= 0 && b <= 1000){
                delay = b;
            }
            else {
                delay = 2;
                MyLogger.write("pls read file readme.txt");
            }
        } catch (Exception e){
            MyLogger.write("pls read file readme.txt");
            speed = 2;
            delay = 2;
        }
    }
    private InitMovingMouse(){
    }

}
