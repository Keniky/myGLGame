package Engine_Tester;

import static org.lwjgl.glfw.GLFW.GLFW_KEY_A;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_D;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_ESCAPE;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_S;
import static org.lwjgl.glfw.GLFW.GLFW_KEY_W;
import static org.lwjgl.glfw.GLFW.GLFW_PRESS;
import static org.lwjgl.glfw.GLFW.GLFW_RELEASE;
import static org.lwjgl.glfw.GLFW.glfwGetKey;
import static org.lwjgl.glfw.GLFW.glfwSetKeyCallback;
import static org.lwjgl.glfw.GLFW.glfwSetWindowShouldClose;

import org.lwjgl.glfw.GLFW;

import Entity.Player;

public class Keyboard {
	
	private Player player;

	public Keyboard(Player player) {
		glfwSetKeyCallback(Display_Manager.Window, (window, key, scancode, action, mods) -> {
			if ( key == GLFW_KEY_ESCAPE && action == GLFW_RELEASE ) {
				glfwSetWindowShouldClose(window, true); // We will detect this in the rendering loop
			}
		});
		
		this.player = player;
		
	}
	
	
	public void keyDetection() {


			if(glfwGetKey(Display_Manager.Window, GLFW_KEY_W) == GLFW_PRESS) {
				player.setCurrentDegree(player.getRy());
			player.setCurrentAcceleration(player.RUN_ACCELERATION) ;	
		
			
			}else if(glfwGetKey(Display_Manager.Window, GLFW_KEY_S) == GLFW_PRESS) {
			 player.setCurrentAcceleration(player.RUN_ACCELERATION) ;
			 player.setCurrentDegree(player.getRy() - 180);	
				
			}else if(glfwGetKey(Display_Manager.Window, GLFW_KEY_A) == GLFW_PRESS) {
	        player.setCurrentAcceleration(player.WALK_ACCELERATION);
	        player.setCurrentDegree(player.getRy()+90);
	       
			
			}else if(glfwGetKey(Display_Manager.Window, GLFW_KEY_D) == GLFW_PRESS) {
			   player.setCurrentAcceleration(player.WALK_ACCELERATION);
			   player.setCurrentDegree(player.getRy()-90);
			   
			}
			if(glfwGetKey(Display_Manager.Window, GLFW_KEY_W) == GLFW_PRESS && glfwGetKey(Display_Manager.Window, GLFW_KEY_A) == GLFW_PRESS) {
				 player.setCurrentAcceleration(player.RUN_ACCELERATION) ;
				 player.setCurrentDegree(player.getRy() + 45);	
			}
			if(glfwGetKey(Display_Manager.Window, GLFW_KEY_W) == GLFW_PRESS && glfwGetKey(Display_Manager.Window, GLFW_KEY_D) == GLFW_PRESS) {
				 player.setCurrentAcceleration(player.RUN_ACCELERATION) ;
				 player.setCurrentDegree(player.getRy() - 45);	
			}
			if(glfwGetKey(Display_Manager.Window, GLFW_KEY_S) == GLFW_PRESS && glfwGetKey(Display_Manager.Window, GLFW_KEY_A) == GLFW_PRESS) {
				 player.setCurrentAcceleration(player.RUN_ACCELERATION) ;
				 player.setCurrentDegree(player.getRy() + 135);	
			}
			if(glfwGetKey(Display_Manager.Window, GLFW_KEY_S) == GLFW_PRESS && glfwGetKey(Display_Manager.Window, GLFW_KEY_D) == GLFW_PRESS) {
				 player.setCurrentAcceleration(player.RUN_ACCELERATION) ;
				 player.setCurrentDegree(player.getRy() - 135);	
			}
			
			if(glfwGetKey(Display_Manager.Window, GLFW.GLFW_KEY_R) == GLFW_PRESS && player.getCurrentIndex() != -1) {
				 player.getPlayersItem().rotate();
			}
			
			if(glfwGetKey(Display_Manager.Window, GLFW.GLFW_KEY_SPACE) == GLFW_PRESS) {
				 player.jump();
			}
			
		
	}
	
}
