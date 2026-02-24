package Texture;

import javax.sound.sampled.Clip;

public class Sound {
	
	

	

	private Clip clip;
	private Boolean isPlaying;
	public Sound(Clip clip, Boolean isPlaying) {
		this.clip = clip;
		this.isPlaying = isPlaying;
	}
	public Clip getClip() {
		return clip;
	}
	public void setClip(Clip clip) {
		this.clip = clip;
	}
	public Boolean getIsPlaying() {
		return isPlaying;
	}
	public void setIsPlaying(Boolean isPlaying) {
		this.isPlaying = isPlaying;
	}
	
	
	
	
	
	
}
