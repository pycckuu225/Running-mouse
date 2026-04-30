public class ControlMouseThread extends Thread{
    private final MovingMouse movingMouse;




    public ControlMouseThread(int speed, int delay){

        movingMouse = new MovingMouse(speed, delay);
        movingMouse.start();

        try {
            Thread.sleep(50);
        } catch (Exception e){

            Thread.currentThread().interrupt();
        }

        start();

    }

    @Override
    public void run() {
        MyLogger.write("Control Mouse Thread start", true);
        while (!Thread.interrupted() && movingMouse.isAlive()){
            try {
                Thread.sleep(10);
            } catch (Exception e){
                Thread.currentThread().interrupt();
                MyLogger.write("pizdec ya v axye");
                break;
            }

            synchronized (movingMouse){
                int realX = MovingMouse.getRealPositionX();
                int realY = MovingMouse.getRealPositionY();

                int deviationX = Math.abs(movingMouse.getPosMouseX() - realX);
                int deviationY = Math.abs(movingMouse.getPosMouseY() - realY);

                if (deviationX > 5 || deviationY > 5){
                    MyLogger.write("moving detected ( expected=(" + movingMouse.getPosMouseX() + ", " + movingMouse.getPosMouseY()
                    + ") , real=(" + realX + ", " + realY
                    + ") , deviation=(" + deviationX + ", " + deviationY + "))", true);
                    break;
                }
            }

        }
        MyLogger.write("Control Mouse Thread stopped", true);
        movingMouse.interrupt();
    }
}
