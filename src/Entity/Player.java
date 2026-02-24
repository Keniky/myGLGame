package Entity;

import static org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE;
import static org.lwjgl.glfw.GLFW.GLFW_RELEASE;
import static org.lwjgl.glfw.GLFW.glfwSetKeyCallback;
import static org.lwjgl.glfw.GLFW.glfwSetWindowShouldClose;

import java.lang.reflect.Array;

import org.joml.Vector3f;

import Engine_Tester.Display_Manager;
import Texture.ModelTexture;
import Texture.SoundPLayer;
import models.TextureModel;
import terrains.Terrain;

public class Player extends Entity {
	

	private Item[] playersItem = new Item[9] ;
	public static int itemsIndex = -1;
	private int currentIndex = 0;
	
	public final float RUN_ACCELERATION = 20;
	public final float WALK_ACCELERATION= 12;
	public final float SENSITIVITY = 160;
	private static final float GRAVITY = -50;
	private static final float JUMP_POWER = 20;
	private float playerHeight = 2.6f;
	private float upwardsSpeed = 0;
	
	private float mouseXOffset;

	
	private float currentDegree = 0;
	private float currentAcceleration = 0;
	private float currentSideSpeed = 0;
	private float currentHorizontalTurnSpeed = 0;

	
	Vector3f movmentVector;
	Vector3f side ;
	Vector3f upwardsVector;
	
	
	
	
	private boolean isInAir = false;
	private boolean isMoving = false;
	

	public Player(TextureModel model,Vector3f position, float rx, float ry, float rz, float scale) {
		super(model, position, rx, ry, rz, scale);

	}
	public void addPlayersItem(Item playersItem) {
		if(itemsIndex == -1) {
			itemsIndex = 0;
		}

		  this.playersItem[itemsIndex] = playersItem;
		  itemsIndex++;
	}
	
	public void jump() {
		if(!isInAir) {
			SoundPLayer.playSound(SoundPLayer.jumpIndex);		
			isInAir = true;
			upwardsSpeed = JUMP_POWER;
		}
	}
	
	public void move(Terrain terrain) {
	
		
		// for future fly mode	
		/*
		Vector3f forward = new Vector3f((float)Math.sin(Math.toRadians(ry)) ,-(float)Math.sin(Math.toRadians(rx)),(float) Math.cos(Math.toRadians(ry)));
		Vector3f side = new Vector3f((float)Math.sin(Math.toRadians(ry - 90)) ,-(float)Math.sin(Math.toRadians(rx)),(float) Math.cos(Math.toRadians(ry - 90)));
		 */
		//increase movement speed while jumping
		if(isInAir) {
			currentAcceleration *= 1.3f;			
		}
		//add gravity to the our velocity
		upwardsSpeed += GRAVITY * Display_Manager.getFrameTimeSeconds();
		
		movmentVector = new Vector3f((float)Math.sin(Math.toRadians(currentDegree)) ,0,(float) Math.cos(Math.toRadians(currentDegree)));
		upwardsVector = new Vector3f(0,1,0);
		
		
		Vector3f velocity = movmentVector.mul(currentAcceleration * Display_Manager.getFrameTimeSeconds())
				.add(upwardsVector.mul(upwardsSpeed * Display_Manager.getFrameTimeSeconds()));

		position.add(velocity);		
		
		currentAcceleration = 0;

		//terrain collesion
		Float terrainHeight = terrain.getHeightOfTerrain(position.x, position.z);
		
		if(terrainHeight != null && position.y < (float)terrainHeight) {
			upwardsSpeed = 0;
			isInAir = false;
			
			position.y = (float)terrainHeight;
		}
		
		
			//move player Item
			if(currentIndex != -1) {			
				playersItem[currentIndex].move();
			}
		
	}


	public int getCurrentIndex() {
		return currentIndex;
	}


	
	public float getPlayerHeight() {
		return playerHeight;
	}

	public void setPlayerHeight(float playerHeight) {
		this.playerHeight = playerHeight;
	}
	
	public float getMouseXOffset() {
		return mouseXOffset;
	}
	public void setMouseXOffset(float mouseXOffset) {
		this.mouseXOffset = mouseXOffset;
	}
	public Item getPlayersItem() {
		return playersItem[currentIndex];
	}
	public float getCurrentAcceleration() {
		return currentAcceleration;
	}
	public void setCurrentAcceleration(float currentAcceleration) {
		this.currentAcceleration = currentAcceleration;
	}
	public float getCurrentSideSpeed() {
		return currentSideSpeed;
	}
	public void setCurrentSideSpeed(float currentSideSpeed) {
		this.currentSideSpeed = currentSideSpeed;
	}
	
	public float getCurrentHorizontalTurnSpeed() {
		return currentHorizontalTurnSpeed;
	}
	public void setCurrentHorizontalTurnSpeed(float currentHorizontalTurnSpeed) {
		this.currentHorizontalTurnSpeed = currentHorizontalTurnSpeed;
	}
	public float getCurrentDegree() {
		return currentDegree;
	}
	public void setCurrentDegree(float currentDegree) {
		this.currentDegree = currentDegree;
	}
	

	public void changeWeapon() {
		System.out.println("current " + currentIndex + "itemIndex" + itemsIndex);
		if(currentIndex + 1 == itemsIndex) {
			currentIndex = 0;
		}else {
			currentIndex++;			
		}
	}
	public void loadWeapon() {
		Display_Manager.addCurrentItem(getPlayersItem());
	}

	public void playerCoords() {
		System.out.println("x is : " + position.x + "y is : " + position.y + " z is : " + position.z);
	}
	
	
	/*

*/
	
	
}


