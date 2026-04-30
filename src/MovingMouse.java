import java.awt.*;

public class MovingMouse extends Thread{
    private final Robot mouse;
    private static int countOfBounce = 0;
    private int posMouseX;
    private int posMouseY;
    private final int sizeHorizontal;
    private final int sizeVertical;
    private int dx;
    private int dy;
    private int speed;
    private int delay;



    public MovingMouse(int speed, int delay){

        try {
            mouse = new Robot();
        } catch (AWTException e) {
            MyLogger.write("problem in robot");
            throw new RuntimeException(e);
        }

        sizeHorizontal = Toolkit.getDefaultToolkit().getScreenSize().width;
        sizeVertical = Toolkit.getDefaultToolkit().getScreenSize().height;
        mouse.mouseMove(1000, 30);
        posMouseX = MouseInfo.getPointerInfo().getLocation().x;
        posMouseY = MouseInfo.getPointerInfo().getLocation().y;
        dx = 1;
        dy = -1;
        this.speed = speed;
        this.delay = delay;
    }

    @Override
    public void run() {
        MyLogger.write("Moving mouse Thread start", true);
        while (!Thread.interrupted()){
            try {
                synchronized (this) {
                    checkingArea(posMouseX, posMouseY);
                    posMouseX = posMouseX + speed * dx;
                    posMouseY = posMouseY + speed * dy;
                    moveAndWait(posMouseX, posMouseY, 100);

                }
                Thread.sleep(delay);
            } catch (InterruptedException IE){
                MyLogger.write("MovingMouse interrupted", true);
                return;
            }
        }
        MyLogger.write("Moving mouse Thread stopped", true);
    }

    private void checkingArea(int x, int y){

        if (sizeHorizontal - x < 5 + speed || x < 1 + speed){
            dx *= -1;
            countOfBounce++;
            MyLogger.write("dx = " + dx, true);
        }
        if (sizeVertical - y < 50 + speed || y < speed + 1){
            dy *= -1;
            countOfBounce++;

            MyLogger.write("dy = " + dy, true);
        }
    }

    private void moveAndWait(int posMouseX, int posMouseY, int timeOut) throws InterruptedException{
        mouse.mouseMove(posMouseX, posMouseY);

        long start = System.currentTimeMillis();
        while (System.currentTimeMillis() - start < timeOut){
            Point p = MouseInfo.getPointerInfo().getLocation();
            if (Math.abs(p.x - posMouseX) == 0 && Math.abs(p.y - posMouseY) == 0){
                return;
            }
        }
        MyLogger.write("Time is out now, posX:posY = " + posMouseX + " : " + posMouseY, true);
    }

    public static int getRealPositionX(){
        return MouseInfo.getPointerInfo().getLocation().x;
    }
    public static int getRealPositionY()   {
        return MouseInfo.getPointerInfo().getLocation().y;
    }
    public int getPosMouseX(){
        return posMouseX;
    }
    public int getPosMouseY(){
        return posMouseY;
    }

    public static String getCountOfBounce(){
        return Integer.toString(countOfBounce);
    }
}
