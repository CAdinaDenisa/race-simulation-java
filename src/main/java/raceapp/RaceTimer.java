package isp.lab10.raceapp;

public class RaceTimer extends Thread{
//tracks how long the race takes


    private volatile boolean runing = true;
    //to control stopping the timer
    private long timer = 0;
    //time in milliseconds



    public void stopTimer() {
        runing = false;
    }

    public long getTime() {
        return timer;
    }

    public void run() {
        while (runing) {
            try {

                Thread.sleep(10);
                timer += 10;



            } catch (InterruptedException e) {
                break;
            } //increments the time every 1- milliseconds
        }
    }

}
