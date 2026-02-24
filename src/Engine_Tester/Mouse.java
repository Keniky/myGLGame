package Engine_Tester;

import static org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT;
import static org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_RIGHT;
import static org.lwjgl.glfw.GLFW.GLFW_PRESS;
import static org.lwjgl.glfw.GLFW.glfwGetMouseButton;
import static org.lwjgl.glfw.GLFW.glfwSetCursorPosCallback;
import static org.lwjgl.glfw.GLFW.glfwSetMouseButtonCallback;
import static org.lwjgl.glfw.GLFW.glfwSetScrollCallback;

import java.awt.Window;

import org.lwjgl.glfw.GLFWCursorPosCallback;

import Entity.Camera;
import Entity.Player;

public class Mouse extends GLFWCursorPosCallback{
	
	boolean firstMove = true;
	double x,y,mouseXOffset;
	private float cameraOffset = 0;
	double lastX= Window.WIDTH,lastY= Window.HEIGHT;
	
	private Camera camera;
	private Player player;
	
	public Mouse(Camera camera){
		this.camera = camera;
		this.player = camera.getPlayer();
	}
	
	
	
		//i put it here to initialize it 
		//set parameters then tell it what to do in the override
		//another way to write the code 
		//the one above is way better 
		/*glfwSetScrollCallback(Display_Manager.Window, new GLFWScrollCallback() {//put it in intit()
		    @Override
		    public void invoke(long win, double x, double y) {
		        cameraOffset = (float)y;
		    }
		});*/


	
	public void init() {
		//fkkkkk
		glfwSetScrollCallback(Display_Manager.Window, (win, x, y) -> this.cameraOffset = (float)y);//lambda

		glfwSetMouseButtonCallback(Display_Manager.Window, (win, button, action, mods) -> {
			handleMouseButton(button, action);
		});
		glfwSetCursorPosCallback(Display_Manager.Window, this);
	}

	@Override
	public void invoke(long arg0, double arg1, double arg2) {
			if(firstMove) {
				firstMove = false;
				return;
			}
			this.x = arg1;
			this.y = arg2;
			mouseXOffset = lastX - x;
			player.setMouseXOffset((float)mouseXOffset);
			if( mouseXOffset > 1.5f  ) {
				player.setCurrentHorizontalTurnSpeed(player.SENSITIVITY);
			}else if( lastX - x < -1.5f  ) {
				player.setCurrentHorizontalTurnSpeed(-player.SENSITIVITY);
			}else{
				player.setCurrentHorizontalTurnSpeed(0);
			}
			
			player.increaseRotation(0 , (float) (Math.abs(mouseXOffset/30)*player.getCurrentHorizontalTurnSpeed()*Display_Manager.getFrameTimeSeconds()),0 );
			
			
			if(camera.getPitch()< 90 && camera.getPitch()> -90 ) {
				float pitchchange = (float) -(((lastY - y)/30)* player.SENSITIVITY * Display_Manager.getFrameTimeSeconds());
				//System.out.println("mouse y is " + mouse[1] + " mouse x is " + mouse [0]);
				pitchchange = pitchchange + camera.getPitch();
				camera.setPitch(pitchchange);
				player.setRx(pitchchange);
			}else if(camera.getPitch()>= 90) {
				camera.setPitch(89);
			}else {
				camera.setPitch(-89);
			}
			
			
			 lastX = x;
			 lastY = y;

	}


	public void handleMouseButton(int button , int action) {
		if(button == GLFW_MOUSE_BUTTON_RIGHT && action == GLFW_PRESS) {
			camera.getPlayer().changeWeapon();
			camera.getPlayer().loadWeapon();
			;
			
		}
			
	}
	//change all ways to if glfwGet better than invoke way
	public void mouseButtons() {
		if(glfwGetMouseButton(Display_Manager.Window, GLFW_MOUSE_BUTTON_LEFT) == GLFW_PRESS && camera.getPlayer().getCurrentIndex() != -1d) {
			camera.getPlayer().getPlayersItem().shootingCheck();
		}
	}
	
	public float getX() {
		return (float)x;
	}
	public float getY() {
		return (float)y;
	}
	public float getcameraOffset() {
		return cameraOffset;
	}
	
	
}
