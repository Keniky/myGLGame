package Texture;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;



public class SoundPLayer {
	
	public static int Index = 0;
	/*old code
	ArrayList<Clip> clips = new ArrayList<Clip>();
	ArrayList<Boolean> isPlaying = new ArrayList<Boolean>();
	*/
	
	private static Map<Integer,Sound> clips = new HashMap<Integer, Sound>();
	String owlPath = "C:\\Users\\Lenovo Thinkpad L13\\Documents\\newEclipseWorkshop\\GL_GAME\\assets\\Kris.wav";
	String footstepsPath = "C:\\Users\\Lenovo Thinkpad L13\\Documents\\newEclipseWorkshop\\GL_GAME\\assets\\footsteps.wav";
	String shootPath =  "C:\\Users\\Lenovo Thinkpad L13\\Documents\\newEclipseWorkshop\\GL_GAME\\assets\\shoot.wav";
	String jumpPath =   "C:\\Users\\Lenovo Thinkpad L13\\Documents\\newEclipseWorkshop\\GL_GAME\\assets\\jump.wav";

	public static int owlIndex,footIndex,shootIndex,jumpIndex;
	
	
	
	AudioInputStream audioInput;
	File soundFile;
	
	public SoundPLayer() {
		owlIndex = addSounds(owlPath);
		footIndex = addSounds(footstepsPath);
		shootIndex = addSounds(shootPath);
		jumpIndex = addSounds(jumpPath);
		
	}
	
	public int addSounds(String Path){
		try {
			soundFile = new File(Path);
			audioInput = AudioSystem.getAudioInputStream(soundFile);
			Clip clip = AudioSystem.getClip();
			clip.open(audioInput);
			Sound sound = new Sound(clip,false);
			clips.put(Index,sound);
			Index ++;
		} catch (UnsupportedAudioFileException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}catch (LineUnavailableException e) {
			e.printStackTrace();
		}
		return Index - 1;
	}
	
	public static void playSound(int soundIndex ) {
		
		Sound sound;
		sound = clips.get(soundIndex);
		if(!sound.getIsPlaying()) {
			new Thread(() -> {
				Clip clip = sound.getClip();
				sound.setIsPlaying(true);
				
				clip.start();
				while(clip.isRunning()) {
					// do nothing
				}
				if(!clip.isRunning() && soundIndex != 1) {
					clip.setFramePosition(0);
					sound.setIsPlaying(false);
				}
			}).start();;
		}
		
	}
	
	public static void stopSound(int Index) {
		
		Sound sound;
		sound = clips.get(Index);
		Clip clip = sound.getClip();
		//this is insane
	if(sound.getIsPlaying()) {
		
		
		sound.setIsPlaying(false);
		clip.stop();
		clip.setFramePosition(0);
		System.out.println("i stoped sound");
		
	}
	}
	
	public void closeSounds() {
		
		for(int i = 0 ; i < Index ; i ++) {
			Sound sound = clips.get(i);
			Clip clip = sound.getClip();
			if(clip.isRunning()) {
				clip.stop();
			}
		}
		clips.clear();
	}
	

}
