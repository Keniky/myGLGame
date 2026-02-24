package Entity;

import org.joml.Vector3f;

public class Camera {

	private Vector3f position  = new Vector3f(400,10f,400);
	
	private float cameraDistance = 0;
	private float cameraLimit = 100;

	
	
	private float pitch;//up down
	private float yaw;//left right
	private float roll;//lean right left
	
	private Player player;
	
	public Camera(Player player) {
		this.player = player;
		
	}
	
	public void move(float cameraOffset) {
		//remove later
		if(( cameraOffset > 0 && cameraDistance <= cameraLimit) || (cameraOffset < 0 && cameraDistance >= 0)) {
			cameraDistance += cameraOffset;
		}


		
		float horizontalDistance = calculateHorizontalDistance();
		float verticalDistance = calculateVerticalDistance();
		
		calculateCameraPosition(horizontalDistance,verticalDistance);
		this.yaw = 180 - player.getRy();			
		  
		

	}
	
	public void calculateCameraPosition(float verticalDistance, float horizontalDistance) {
		Vector3f playerPosition  = player.getPosition();
		float xOffset = (float) (horizontalDistance * Math.sin(Math.toRadians(player.getRy())));;
		float zOffset = (float) (horizontalDistance * Math.cos(Math.toRadians(player.getRy())));;
		//add verticaldistance if you want 3d person
		position.y = playerPosition.y  + verticalDistance +player.getPlayerHeight() - 0.4f;
		position.x = playerPosition.x - xOffset;
		position.z = playerPosition.z - zOffset ;

	}
	
	
	public float calculateHorizontalDistance() {
		return (float) (cameraDistance * Math.sin(Math.toRadians(pitch)));
	
	}
	
	public float calculateVerticalDistance() {
		return (float) (cameraDistance * Math.cos(Math.toRadians(pitch)));
			
	}
	
	
	public Vector3f getPosition() {
		return position;
	}
	public void setPosition(Vector3f position) {
		this.position = position;
	}
	public float getPitch() {
		return pitch;
	}
	public void setPitch(float pitch) {
		this.pitch = pitch;
	}
	public float getYaw() {
		return yaw;
	}
	public void setYaw(float yaw) {
		this.yaw = yaw;
	}
	public float getRoll() {
		return roll;
	}
	public void setRoll(float roll) {
		this.roll = roll;
	}

	public int getCameraDistance() {
		return (int) cameraDistance;
		
	}
	
	public void setCameraDistance(float cameraDistance) {
		this.cameraDistance = cameraDistance;
		
	}

	public Player getPlayer() {
		return player;
	}

	public void setPlayer(Player player) {
		this.player = player;
	}
	
	
	
	
	
	
}
