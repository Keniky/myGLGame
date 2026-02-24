package RenderEngine;

import java.util.List;

import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

import Shaders.TerrainShader;
import Texture.ModelTexture;
import models.RawModel;
import terrains.Terrain;
import toolbox.Maths;

public class TerrainRenderer {

	private TerrainShader shader;
	Matrix4f transformationMatrix = new Matrix4f();
	
	public TerrainRenderer(TerrainShader shader,Matrix4f projectionMatrix) {
		this.shader = shader;
		shader.start();
		shader.loadprojectionMatrix(projectionMatrix);
		shader.stop();
	}
	
	public void render(List <Terrain> terrains) {
		for(Terrain t:terrains) {	
			prepareTerrain(t);
			prepareInstance(t);
			
			GL11.glDrawElements(GL11.GL_TRIANGLES, t.getModel().getVertexCount(), GL11.GL_UNSIGNED_INT , 0);//draw triangles from start to how many vbos i have
			
			
			unbindTextureModel();
			
		}
	}
	
public void prepareTerrain(Terrain terrain) {
		
		RawModel rawModel= terrain.getModel(); 
		GL30.glBindVertexArray(rawModel.getVaoID());//get vao first
		GL20.glEnableVertexAttribArray(0);//enable currect attribute 
		GL20.glEnableVertexAttribArray(1);
		GL20.glEnableVertexAttribArray(2);
		ModelTexture texture = terrain.getTexture();
		if(texture.isHasTransparency()) {
			MasterRenderer.disableBackFaceCulling();
		}
		shader.loadShineVariables(texture.getShineDamper(), texture.getReflectivity());
		GL13.glActiveTexture(GL13.GL_TEXTURE0);
		GL11.glBindTexture(GL11.GL_TEXTURE_2D, texture.getTextureID());
		
		
	}
	public void unbindTextureModel() {
		GL20.glDisableVertexAttribArray(0);//done working unbind vertexarrtibute array
		GL20.glDisableVertexAttribArray(1);
		GL20.glDisableVertexAttribArray(2);
		GL30.glBindVertexArray(0);//unbind current shit 
		
	}
	
	public void prepareInstance(Terrain terrain) {
		
		transformationMatrix = Maths.createTransformationMatrix(new Vector3f(terrain.getX() , 0,terrain.getZ() ), 0, 0, 0, 1);
		shader.loadTransformationMatrix(transformationMatrix);
		
	}
}
