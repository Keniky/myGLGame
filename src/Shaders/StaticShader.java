package Shaders;

import java.util.List;

import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3f;

import Entity.Camera;
import Entity.Light;
import toolbox.Maths;

public class StaticShader extends ShaderProgram{
	private final int MAX_LIGHTS = 4;	

	private static final String VERTEX_FILE = "src/Shaders/VertexShader.txt";
	private static final String FRAGMENT_FILE = "src/Shaders/fragmentShader.txt";
	private int location_transformationMatrix;
	private int location_projectionMatrix;
	private int location_viewMatrix;
	private int location_lightPosition[] ;
	private int location_lightColour[] ;
	private int location_attenuation[];
	private int location_shineDamper;
	private int location_reflectivity;
	private int location_useFakeLight;
	private int location_skyColor;
	private int location_offset;
	private int location_textureScaler;
	
	Matrix4f viewMatrix ;
	public StaticShader() {
		super(VERTEX_FILE , FRAGMENT_FILE);
	}

	@Override
	protected void bindAttributes() {
		// TODO Auto-generated method stub
		super.bindAttribute(0, "position");
		super.bindAttribute(1, "textureCords");
		super.bindAttribute(2, "normal");
	}
 
	@Override
	protected void getAllUniformLocations() {
		location_transformationMatrix = super.getUniformLocation("transformationMatrix");
		location_projectionMatrix = super.getUniformLocation("projectionMatrix");
		location_viewMatrix = super.getUniformLocation("viewMatrix");
		
		location_shineDamper = super.getUniformLocation("shineDamper");
		location_reflectivity = super.getUniformLocation("reflectivity");
		location_useFakeLight = super.getUniformLocation("useFakeLight");
		location_skyColor = super.getUniformLocation("skyColour");
		location_offset = super.getUniformLocation("offset");
		location_textureScaler = super.getUniformLocation("textureScaler");
		
		location_lightPosition = new int[MAX_LIGHTS];
		location_lightColour  = new int[MAX_LIGHTS];
		location_attenuation = new int[MAX_LIGHTS];
		for(int i = 0 ; i < MAX_LIGHTS ; i ++) {
			location_lightPosition[i] = super.getUniformLocation("lightPosition[" + i + "]");
			location_lightColour[i] = super.getUniformLocation("lightColour[" + i + "]");;
			location_attenuation[i] = super.getUniformLocation("attenuation[" + i + "]");
		}
		
	}
	
	public void loadSkyColour(float r , float g , float b) {
		super.loadVector(location_skyColor, new Vector3f(r,g,b));
	}
	
	public void loadFakeLight(boolean useLight) {
		super.loadBoolean(location_useFakeLight, useLight);
	}
	
	public void loadShineVariables(float damper , float reflectivity) {
		super.loadFloat(location_reflectivity, reflectivity);
		super.loadFloat(location_shineDamper, damper);
	}
	
	
	public void loadLights(List<Light> lights) {
		for(int i = 0 ; i < MAX_LIGHTS ; i ++) {			
			if(i < lights.size()) {
				super.loadVector(location_lightPosition[i], lights.get(i).getPosition());
				super.loadVector(location_lightColour[i], lights.get(i).getColour());
				super.loadVector(location_attenuation[i], lights.get(i).getAttenuation());
			}else{
				super.loadVector(location_lightPosition[i],new Vector3f(0 , 0 , 0));
				super.loadVector(location_lightColour[i], new Vector3f(0 , 0 , 0));
				super.loadVector(location_attenuation[i],new Vector3f(1 , 0 , 0));
			}
		}
	}
	
	public void loadTextureScaler(float scaler) {
		super.loadFloat(location_textureScaler, scaler);
	}
	
	public void loadTransformationMatrix(Matrix4f matrix) {
		super.loadMatrix(location_transformationMatrix, matrix);
	}
	public void loadprojectionMatrix(Matrix4f matrix) {
		super.loadMatrix(location_projectionMatrix, matrix);
	
	}
	public void loadOffset(float x , float y) {
		super.loadVector2D(location_offset, new Vector2f(x,y));
	}
	public void loadviewMatrix(Camera camera) {
		 viewMatrix = Maths.createViewMatrix(camera);
		super.loadMatrix(location_viewMatrix, viewMatrix);
	}
}
