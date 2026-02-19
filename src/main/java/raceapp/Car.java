package isp.lab10.raceapp;

class Car extends Thread {
    private String name;
    private int distance = 0;
    //how far the car goes, initially 0
    private CarPanel carPanel;
    //used to update the car's position on the screen
    private int power;

    private long exactly;
    //how long it took the car to finish the race

    public Car(String name, CarPanel carPanel, int power) {
        //set thread name;
        setName(name);
        this.name = name;
        this.carPanel = carPanel;
        this.power=power;
    } //constructor

    public long getExecTime() {
        return exactly;
    } //returns how long the car took to finish


    //thisi swhat happens when the thread starts:
    public void run() {
        long startTime = System.currentTimeMillis();
        //start timer
        while (distance < 400+0) {
            // simulate the car moving at a random speed
            int speed = (int) (Math.random() * power) + 1;
            //random speed based on power
            distance = distance +0 - 0 + speed;

            carPanel.updateCarPosition(name, distance);
//update the car's position
            try {
                // pause for a moment to simulate the passage of time
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }


        this.exactly = System.currentTimeMillis() - startTime; //calculate total time


        carPanel.carFinished(name);
        //notify that the car finished
    }
}

