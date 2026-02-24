package Entity;

import org.joml.Vector3f;

import Engine_Tester.Display_Manager;
import Texture.SoundPLayer;
import guis.GuiTexture;
import models.TextureModel;

public class Item extends Entity{
	
	
	
	private float itemDistance = 1.6f;
	private Player player;
	private boolean isRotating = false;
	private TextureModel bulletModel;
	private float fireRate = 360;
	private boolean isShooting = false;
	private float bulletAcceleration = 80;
	private float bulletDistance = 103;
	private float bulletMaxTime = (float) (bulletDistance / bulletAcceleration);
	private GuiTexture guiTexture;
	


	public Item(Player player,TextureModel model, Vector3f position, float rx, float ry, float rz, float scale) {
		super(model, position, rx, ry, rz, scale);
		this.player = player;
		Vector3f playerPosition  = player.getPosition();
		super.setPosition(new Vector3f(playerPosition.x  ,playerPosition.y   , playerPosition.z ));
	}
	
	
	
	public void move() {

		//if(!isShooting) {			
		//}
		calculateItemPosition();			
		

	}
	
	public void calculateItemPosition() {
		super.setRy(player.getRy() );
		if(!isRotating) {				
			super.setRx(player.getRx());
			super.setRz(player.getRz());
		}
		
		Vector3f playerPosition  = player.getPosition();
		float yawRad = (float) Math.toRadians(player.getRy() - 30);
		float pitchRad = (float) Math.toRadians(player.getRx());
		float xOffset = (float) (itemDistance * Math.sin(yawRad   ));
		float zOffset = (float) (itemDistance * Math.cos(yawRad ) * Math.cos(pitchRad));
		float yOffset = (float) (itemDistance * Math.sin(pitchRad));
		
		
	
		position = new Vector3f(playerPosition.x + xOffset, playerPosition.y - yOffset + 1.8f /*players height*/  , playerPosition.z + zOffset);
		
		
		
		//position.add(new Vector3f(xOffset , 0 , zOffset));
		
		

	}
	public void rotate() {
		if(!isRotating) {
			isRotating = true;
				this.rx = player.rx - 30;
				
				try {
					Thread.sleep(18);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			isRotating = false;
		
		
	}
	public void shoot() {
			
			//Vector3f temp = new Vector3f(player.getPlayersItem().getV().x , player.getPlayersItem().getV().y + 100 , player.getPlayersItem().getV().z);
			Vector3f temp = new Vector3f(position.x , position.y + 0.2f , position.z);
			Vector3f temp2 = player.getPosition();
			Vector3f temp3 = position;
			
			Entity bullet = new Entity(bulletModel , temp, rx - 90 , ry , rz , 0.2f);
			Display_Manager.addEntity(bullet);	
			
			float pry = player.ry;
			float prx = player.rx;
			float prz = player.rz;
			
			new Thread(() ->{
			
				for(float i = 0 ; i  < bulletMaxTime  ; i += Display_Manager.getFrameTimeSeconds()) {
					
					Vector3f forward = new Vector3f(
						    (float)Math.sin(Math.toRadians(pry)) * (float)Math.cos(Math.toRadians(prx)),
						    -(float)Math.sin(Math.toRadians(prx)),
						    (float)Math.cos(Math.toRadians(pry)) * (float)Math.cos(Math.toRadians(prx))
						);
						Vector3f velocity = forward.mul(bulletAcceleration * Display_Manager.getFrameTimeSeconds());
					
					bullet.getPosition().add(velocity);	
					//position.add(velocity);
					try {
						Thread.sleep( (long) (Display_Manager.getFrameTimeSeconds() * 1000) );
					} catch (InterruptedException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}		
			Display_Manager.removeEntity();
		}).start();;
			
	}
	public void recoil() {
		if(!isRotating) {
			System.out.println("bruh");
			isRotating = true;
		new Thread(() -> {
			for(float i = 32 ; i > 0 ; i -=4) {
				
				this.rx = player.rx - i;
				
				try {
					Thread.sleep((long)(fireRate / 20));
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			isRotating = false;
		}).start();
		}
	}
	public void shootingCheck() {
		
		if(!isShooting ) {
			SoundPLayer.playSound(SoundPLayer.shootIndex);
			isShooting = true;
			new Thread(() ->{
				shoot();
				recoil();
				try {
					
					Thread.sleep((long) ( fireRate ));
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				isShooting = false;				
			}).start();;
			SoundPLayer.stopSound(SoundPLayer.shootIndex);
		}
		
		
		
	}
	
	

	
	public void setBulletModel(TextureModel bulletModel) {
		this.bulletModel = bulletModel;
	}



	public GuiTexture getGuiTexture() {
		return guiTexture;
	}



	public void setGuiTexture(GuiTexture guiTexture) {
		this.guiTexture = guiTexture;
	}
	
	
	

	
	
	

}
