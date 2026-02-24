package RenderEngine;

import java.util.List;
import java.util.Map;

import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

import Entity.Entity;
import Shaders.StaticShader;
import Texture.ModelTexture;
import models.RawModel;
import models.TextureModel;
import toolbox.Maths;

public class EntityRenderer {

	
	Matrix4f transformationMatrix = new Matrix4f();
    private StaticShader shader;
    	
	
	public EntityRenderer(StaticShader shader,Matrix4f projectionMatrix) {
		this.shader = shader;
		shader.start();
		shader.loadprojectionMatrix(projectionMatrix);
		shader.stop();
	}
	
	
	public void render(Map<TextureModel , List<Entity>> entities) {
		for(TextureModel model:entities.keySet()) {
			prepareTextureModel(model);
			List<Entity> batch = entities.get(model);
			batch = batch.reversed();
			
			for(Entity entity:batch) {
				prepareInstance(entity);
				
				
				GL11.glDrawElements(GL11.GL_TRIANGLES, entity.getModel().getRawModel().getVertexCount(), GL11.GL_UNSIGNED_INT , 0);//draw triangles from start to how many vbos i have
				
			}
			unbindTextureModel();
		}
	}
	
	public void prepareTextureModel(TextureModel model) {
		//shader is already linked to opengl
		RawModel rawModel= model.getRawModel(); 
		GL30.glBindVertexArray(rawModel.getVaoID());//get vao first
		GL20.glEnableVertexAttribArray(0);//enable currect attribute 
		GL20.glEnableVertexAttribArray(1);
		GL20.glEnableVertexAttribArray(2);
		ModelTexture texture = model.getTexture();
		shader.loadTextureScaler(texture.getNumberOfRows());
		if(texture.isHasTransparency()) {
			MasterRenderer.disableBackFaceCulling();
		}
		
		shader.loadFakeLight(texture.isFaceLight());
		shader.loadShineVariables(texture.getShineDamper(), texture.getReflectivity());
		GL13.glActiveTexture(GL13.GL_TEXTURE0);
		GL11.glBindTexture(GL11.GL_TEXTURE_2D, texture.getTextureID());
		
		
	}
	public void unbindTextureModel() {
		MasterRenderer.enableBackFaceCulling();
		GL20.glDisableVertexAttribArray(0);//done working unbind vertexarrtibute array
		GL20.glDisableVertexAttribArray(1);
		GL20.glDisableVertexAttribArray(2);
		GL30.glBindVertexArray(0);//unbind current shit 
		
	}
	
	public void prepareInstance(Entity entity) {
		
		transformationMatrix = Maths.createTransformationMatrix(entity.getPosition(), entity.getRx(), entity.getRy(), entity.getRz(), entity.getScale());
		shader.loadTransformationMatrix(transformationMatrix);
		shader.loadOffset(entity.getTextureXOffset(), entity.getTextureYOffset());
	}
	/*
	public void render(Entity entity,StaticShader shader) {
		TextureModel textureModel = entity.getModel();
		RawModel model = textureModel.getRawModel(); 
		GL30.glBindVertexArray(model.getVaoID());//get vao first
		
		GL20.glEnableVertexAttribArray(0);//enable currect attribute 
		GL20.glEnableVertexAttribArray(1);
		GL20.glEnableVertexAttribArray(2);
		
		//entity.increasePotion((float)Math.cos( Math.toRadians(Display_Manager.rotX)) , 0, (float)Math.sin( Math.toRadians(Display_Manager.rotX)));
		transformationMatrix = Maths.createTransformationMatrix(entity.getV(), entity.getRx(), entity.getRy(), entity.getRz(), entity.getScale());
		

		shader.loadTransformationMatrix(transformationMatrix);
		ModelTexture texture = textureModel.getTexture();
		shader.loadShineVariables(texture.getShineDamper(), texture.getReflectivity());
		GL13.glActiveTexture(GL13.GL_TEXTURE0);
		GL11.glBindTexture(GL11.GL_TEXTURE_2D, textureModel.getTexture().getTextureID());
		GL11.glDrawElements(GL11.GL_TRIANGLES, model.getVertexCount(), GL11.GL_UNSIGNED_INT , 0);//draw triangles from start to how many vbos i have
		
		
		GL20.glDisableVertexAttribArray(0);//done working unbind vertexarrtibute array
		GL20.glDisableVertexAttribArray(1);
		GL20.glDisableVertexAttribArray(2);
		GL30.glBindVertexArray(0);//unbind current shit 
		
		
	}
	*/
	//code of projection
	
}
