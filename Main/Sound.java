package Main;

import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Sound {
    Clip clip;
    URL soundURL[] = new URL[30]; // url is used to store sound path 

    public Sound(){
        soundURL[0] = getClass().getResource("/res/sound/blueBoyAdventure.wav");
        soundURL[1] = getClass().getResource("/res/sound/coin.wav");
        soundURL[2] = getClass().getResource("/res/sound/powerup.wav");
        soundURL[3] = getClass().getResource("/res/sound/unlock.wav");
        soundURL[4] = getClass().getResource("/res/sound/fanfare.wav");    
    }

    public void setFile(int i){

        try {
            AudioInputStream ais = javax.sound.sampled.AudioSystem.getAudioInputStream(soundURL[i]);
            clip =AudioSystem.getClip();
            clip.open(ais); // fromat to open audio file in java 

        } catch (Exception e) {
 
        }  }

    public void play(){
        clip.start();
        
    }
    public void stop(){     
        clip.stop(); //stop sound

    
}
    public void loop(){
        clip.loop(Clip.LOOP_CONTINUOUSLY);
}

}

