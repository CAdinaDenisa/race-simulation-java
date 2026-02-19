/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package isp.lab10.raceapp;

import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.File;

/**
 *
 * @author mihai
 */
public class PlaySound {

    private Clip clip;

    void playSound() {
        try {
            clip = AudioSystem.getClip();
            clip.open(AudioSystem.getAudioInputStream(new File(".\\shanghai-formula-1-grand-prix.wav")));
            clip.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    } //loads and plays .wav file using Clip

    void stopSound(){
        if(clip!=null)
            clip.stop();
    } //stop the sound if its playing
    
    public static void main(String[] args) throws InterruptedException {
        PlaySound rat = new PlaySound();
        rat.playSound();


        Thread.sleep(15000);



        rat.stopSound();
    } //tests the sound by playing it for 15 seconds
}
