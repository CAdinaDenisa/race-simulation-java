package isp.lab10.raceapp;

import isp.lab10.raceapp.PlaySound;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;

public class Main {
    public static void main(String[] args) {


        JFrame frame = new JFrame("Car Race");
        JFrame semaphoreFrame = new JFrame("Semaphore");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        semaphoreFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        CarPanel carPanel = new CarPanel();
        SemaphorePanel semaphorePanel = new SemaphorePanel();

        frame.getContentPane().add(carPanel);
        frame.pack();
        frame.setSize(500,300);
        frame.setVisible(true);

        semaphoreFrame.getContentPane().add(semaphorePanel);
        semaphoreFrame.pack();
        //semaphoreFrame.setSize(200, 400);
        semaphoreFrame.setVisible(true);

        //UP UNTIL THIS POINT WE CREATED THE WINDOW FOR THE RACE AND TRAFFIC LIGHT

        SemaphoreThread semaphoreThread = new SemaphoreThread(semaphorePanel);



        Car car1 = new Car("Red car", carPanel, 10);
        Car car2 = new Car("Blue car", carPanel, 12);
        Car car3 = new Car("Green car", carPanel, 20);
        Car car4 = new Car("Yellow car", carPanel, 5);
        //car1.start();car2.start();car3.start();car4.start();
        PlaySound sound = new PlaySound();

        semaphoreThread.start();

        try {
            semaphoreThread.join(); //WAIT UNTil green light

        } catch (InterruptedException e) {
            e.printStackTrace();

        }


        //start the race
        RaceTimer raceTimer = new RaceTimer();
        raceTimer.start();

        sound.playSound();
        car1.start();
        car2.start();
        car3.start();
        car4.start();
        System.out.println("Race!");

        try {
            car1.join();
            car2.join();
            car3.join();
            car4.join();
            sound.stopSound();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        sound.stopSound(); //until here we wait for the cars to finish

        //stop timer and show results
        raceTimer.stopTimer();
        try {
            raceTimer.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Total race time: " + raceTimer.getTime() + " ms");


        //SHOW STANDINGlicencePlate
        Map<String, Long> raceTimes = Map.of(
                car1.getName(), car1.getExecTime(),
                car2.getName(), car2.getExecTime(),
                car3.getName(), car3.getExecTime(),
                car4.getName(), car4.getExecTime()

        );
        System.out.println("Standings: ");
        //sort the map by value
        ArrayList<Map.Entry<String, Long>> sortedEntries = new ArrayList<>(raceTimes.entrySet());
        sortedEntries.sort(Map.Entry.comparingByValue());
//some qualifier here dang
        for (Map.Entry<String, Long> entry : sortedEntries) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " ms");
        }



    //this.execTime = System.currentTimeMillis() - startTime;
        //carPanel.carFinished(name);

        //aici vine ce e pe teams cu hashmap si asa 

    }
}
