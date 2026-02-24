package RenderEngine;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

import Engine_Tester.Display_Manager;
import Entity.Camera;
import Entity.Entity;
import Entity.Item;
import Entity.Light;

import Shaders.StaticShader;
import Shaders.TerrainShader;
import models.TextureModel;
import terrains.Terrain;

public class MasterRenderer {
	private StaticShader shader = new StaticShader();
	private EntityRenderer renderer;
	
	
	private TerrainRenderer terrainRenderer;
	private TerrainShader terrainShader = new TerrainShader();
	
	private Map<TextureModel,List<Entity>> entities = new HashMap<TextureModel,List<Entity>>();
	private Map<TextureModel,List<Item>> items = new HashMap<TextureModel,List<Item>>();
	private List<Terrain> terrains = new ArrayList<Terrain>();
	private Matrix4f projectionMatrix ;
	public static float fov = 90;
	public static float near = 0.1f;
	public static float far = 100f;
	
	private float r = 0.5f,g=0.5f,b=0.5f;
	
	
	public MasterRenderer() {
		enableBackFaceCulling();
		createProjectionMatrix();
		renderer = new EntityRenderer(shader,projectionMatrix);	
		terrainRenderer = new TerrainRenderer(terrainShader ,projectionMatrix);

	}
	public static void enableBackFaceCulling() {
		GL11.glEnable(GL11.GL_CULL_FACE);
		GL11.glCullFace(GL11.GL_BACK);		
	}
	public static void disableBackFaceCulling() {
		GL11.glDisable(GL11.GL_CULL_FACE);
	}
	
	public void render(List <Light> lights , Camera camera) {
		prepare();
		
		shader.start();
		shader.loadSkyColour(r, g, b);
		shader.loadLights(lights);
		shader.loadviewMatrix(camera);
		renderer.render(entities);
		shader.stop();
		
		terrainShader.start();
		terrainShader.loadSkyColour(r, g, b);
		terrainShader.loadLights(lights);
		terrainShader.loadviewMatrix(camera);
		terrainRenderer.render(terrains);
		terrainShader.stop();
		
		
		items.clear();
		terrains.clear();
		entities.clear();
	}
	public void processTerrain(Terrain terrain) {
		terrains.add(terrain);
	}
	public void processItem(Item item) {
		TextureModel entityModel = item.getModel();
		List<Entity> batch = entities.get(entityModel);
		if(batch == null) {
			List<Entity> newbatch = new ArrayList<Entity>();
			newbatch.add(item);
			entities.put(entityModel, newbatch);
		}else {
			batch.add(item);
		}
	}
	
	public void processEntity(Entity entity) {
		TextureModel entityModel = entity.getModel();
		List<Entity> batch = entities.get(entityModel);
		if(batch == null) {
			List<Entity> newbatch = new ArrayList<Entity>();
			newbatch.add(entity);
			entities.put(entityModel, newbatch);
		}else {
			batch.add(entity);
		}
	}
	public void cleanUp() {
		shader.cleanUp();
		terrainShader.cleanUp();
	}
	
	public void prepare() {		
		GL11.glEnable(GL11.GL_DEPTH_TEST);
		GL11.glClear(GL11.GL_COLOR_BUFFER_BIT|GL11.GL_DEPTH_BUFFER_BIT);
		GL11.glClearColor(r, g, b, 0.0f);
		//GL11.glClearColor(0.7f, 0.0f, 0.0f, 0.0f);
		
	}
	private void createProjectionMatrix() {
		float aspectRatio = (float)Display_Manager.Width/(float)Display_Manager.Height;
		float y_scale = (float)(1f / Math.tan(Math.toRadians(fov / 2f))) * aspectRatio;
		float x_scale = y_scale / aspectRatio;
		float frustum_length = far-near;
		
		projectionMatrix = new Matrix4f();
		
		projectionMatrix.m00( x_scale);
		//projectionMatrix.m00(1);
		projectionMatrix.m11 ( y_scale);
		//projectionMatrix.m11(1);
		projectionMatrix.m22 ( -((far+near) / frustum_length));
		//projectionMatrix.m22(1);
		projectionMatrix.m23 ( -1);
		projectionMatrix.m32 ( -((2 * near + far ) / frustum_length));
		projectionMatrix.m33(0);
		//projectionMatrix.m33(-1);
		
	}
	
	
}
