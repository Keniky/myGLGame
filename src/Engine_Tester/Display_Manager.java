package Engine_Tester;


import static org.lwjgl.glfw.Callbacks.glfwFreeCallbacks;
import static org.lwjgl.glfw.GLFW.GLFW_CURSOR;
import static org.lwjgl.glfw.GLFW.GLFW_CURSOR_DISABLED;
import static org.lwjgl.glfw.GLFW.GLFW_FALSE;
import static org.lwjgl.glfw.GLFW.GLFW_RESIZABLE;
import static org.lwjgl.glfw.GLFW.GLFW_TRUE;
import static org.lwjgl.glfw.GLFW.GLFW_VISIBLE;
import static org.lwjgl.glfw.GLFW.glfwCreateWindow;
import static org.lwjgl.glfw.GLFW.glfwDefaultWindowHints;
import static org.lwjgl.glfw.GLFW.glfwDestroyWindow;
import static org.lwjgl.glfw.GLFW.glfwGetPrimaryMonitor;
import static org.lwjgl.glfw.GLFW.glfwGetVideoMode;
import static org.lwjgl.glfw.GLFW.glfwGetWindowSize;
import static org.lwjgl.glfw.GLFW.glfwInit;
import static org.lwjgl.glfw.GLFW.glfwMakeContextCurrent;
import static org.lwjgl.glfw.GLFW.glfwPollEvents;
import static org.lwjgl.glfw.GLFW.glfwSetErrorCallback;
import static org.lwjgl.glfw.GLFW.glfwSetInputMode;
import static org.lwjgl.glfw.GLFW.glfwSetWindowPos;
import static org.lwjgl.glfw.GLFW.glfwShowWindow;
import static org.lwjgl.glfw.GLFW.glfwSwapBuffers;
import static org.lwjgl.glfw.GLFW.glfwSwapInterval;
import static org.lwjgl.glfw.GLFW.glfwTerminate;
import static org.lwjgl.glfw.GLFW.glfwWindowHint;
import static org.lwjgl.glfw.GLFW.glfwWindowShouldClose;
import static org.lwjgl.system.MemoryStack.stackPush;
import static org.lwjgl.system.MemoryUtil.NULL;

import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.joml.Vector2f;
import org.joml.Vector3f;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.opengl.GL;
import org.lwjgl.system.MemoryStack;

import Entity.Camera;
import Entity.Entity;
import Entity.Item;
import Entity.Light;
import Entity.Player;
import OBJLoader.ModelData;
import OBJLoader.OBJFileLoader;
import RenderEngine.GuiRenderer;
import RenderEngine.Loader;
import RenderEngine.MasterRenderer;
import Shaders.StaticShader;
import Texture.ModelTexture;
import Texture.SoundPLayer;
import guis.GuiTexture;
import models.RawModel;
import models.TextureModel;
import terrains.Terrain;


public class Display_Manager {
	
	
	private List<Terrain> terrains = new ArrayList<Terrain>();
	private List<Entity> entities = new ArrayList<Entity>();
	private static List<Item> items = new ArrayList<Item>();
	private static List<Entity> bullets = new ArrayList<Entity>();
	private List<GuiTexture> guis = new ArrayList<GuiTexture>();
	private List<GuiTexture> weapons = new ArrayList<GuiTexture>();
	private List<Light> lights = new ArrayList<Light>();
	
	private static long lastFrameTime;

	private static long currentFrameTime;
	private static boolean canDelete = true;
	

	//private GLFWCursorPosCallback mouseCursor;
	private Mouse mouse;
	static float r=0,g=0,b=0;
	
	//keyboard stuff
	private Keyboard keyboard;
	
	
	private Random rand = new Random();
	public static SoundPLayer soundPlayer;
	
	public static long Window;
	
	public static int Width = 1280,Height = 720;
	
	private String Name = "H.A";

	int numberOfWeapons = 3;
	
	
	Loader loader ;
	StaticShader shader ;
	MasterRenderer renderer ;
	GuiRenderer guiRenderer;
	
	int numberOfRows= 1;
	ModelData data;
	RawModel model ;
	ModelTexture texture;
	TextureModel textureModel;
	Entity Nazi;
	
	
	int weaponNumberOfRows[] = new int[numberOfWeapons];
	int akIndex = 0;
	int pistolIndex = 1;
	int swordIndex = 2;
	ModelData weaponData[] = new ModelData[numberOfWeapons];
	ModelTexture weaponTexture[] = new ModelTexture[numberOfWeapons];
	TextureModel weaponTextureModel[] = new TextureModel[numberOfWeapons];
	Item weapon[] = new Item[numberOfWeapons];
	
	int grassNumberOfRows= 1;
	ModelData grassData;
	TextureModel grassTextureModel;
	ModelTexture grassTexture;
	Entity Grass;
	
	int houseNumberOfRows= 1;
	ModelData houseData;
	TextureModel houseTextureModel;
	ModelTexture houseTexture;
	Entity house;
	
	
	
	int treeNumberOfRows= 1;
	ModelData treeData;
	ModelTexture treeTexture;
	TextureModel treeTextureModel;
	
	int tree2NumberOfRows= 1;
	ModelData tree2Data;
	ModelTexture tree2Texture;
	TextureModel tree2TextureModel;
	
	int fernNumberOfRows= 1;
	ModelData fernData;
	ModelTexture fernTexture;
	TextureModel fernTextureModel;
	
	
	private Camera camera;
	private Light light;
	
	Player player;
	
	Terrain terrain,terrain2 ;
	
	

	
	
	/***************************************/
	public static long getCurrentTime() {
		return System.currentTimeMillis();
	}
	public static float getFrameTimeSeconds() {
		float delta = (float)(currentFrameTime - lastFrameTime) / 1000f;
		
		return delta;
	}
	static	Display_Manager game = new Display_Manager();
	
	public static void main(String[] args) {
		
		game.run();
		
		
	}
	
	
	
	public void run() {
		
		init();
		loop();
		
		if(renderer != null) {
			renderer.cleanUp();
		}
		if(loader != null) {
			loader.cleanUp();
		}
		if(shader != null) {
			shader.cleanUp();
		}
		if(guiRenderer != null) {
			guiRenderer.cleanUp();
		}
		glfwFreeCallbacks(Window);
		glfwDestroyWindow(Window);
		
		
		glfwTerminate();
		glfwSetErrorCallback(null).free();
	}
	
	public void init() {
		
		

		// Initialize GLFW. Most GLFW functions will not work before doing this.
		if ( !glfwInit() )
			throw new IllegalStateException("Unable to initialize GLFW");

		// Configure GLFW
		glfwDefaultWindowHints(); // optional, the current window hints are already the default
		glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE); // the window will stay hidden after creation
		glfwWindowHint(GLFW_RESIZABLE, GLFW_TRUE); // the window will be resizable

		// Create the window
		Window = glfwCreateWindow(Width, Height, Name, NULL, NULL);
		if ( Window == NULL )
			throw new RuntimeException("Failed to create the GLFW window");
		
		

		// Get the thread stack and push a new frame
		try ( MemoryStack stack = stackPush() ) {
			IntBuffer pWidth = stack.mallocInt(1); // int*
			IntBuffer pHeight = stack.mallocInt(1); // int*

			// Get the window size passed to glfwCreateWindow
			glfwGetWindowSize(Window, pWidth, pHeight);

			// Get the resolution of the primary monitor
			GLFWVidMode vidmode = glfwGetVideoMode(glfwGetPrimaryMonitor());

			// Center the window
			glfwSetWindowPos(
				Window,
				(vidmode.width() - pWidth.get(0)) / 2,
				(vidmode.height() - pHeight.get(0)) / 2
			);
		} // the stack frame is popped automatically

	
		
		// Make the OpenGL context current
		glfwMakeContextCurrent(Window);
		// Enable v-sync
		glfwSwapInterval(1);

		// Make the window visible
		glfwShowWindow(Window);
		
		//after initializing evreything you can render 
		GL.createCapabilities();
		
		// hide mouse
        glfwSetInputMode(Window, GLFW_CURSOR, GLFW_CURSOR_DISABLED);
		
		
        loader = new Loader();
		shader = new StaticShader();
		renderer = new MasterRenderer();
		guiRenderer = new GuiRenderer(loader);
		
		
		soundPlayer = new SoundPLayer();
		
		
		data =  OBJFileLoader.loadOBJ("person");
		//data.scaleTextureCoords(numberOfRows);
		for(int i = 0 ; i < 3 ; i ++) {
			weaponNumberOfRows[i] = 1;
		}
		weaponData[akIndex] = OBJFileLoader.loadOBJ("AK");
		weaponData[pistolIndex] = OBJFileLoader.loadOBJ("pistol");
		weaponData[swordIndex] = OBJFileLoader.loadOBJ("zword");
		
		ModelData lampData = OBJFileLoader.loadOBJ("lamp");
		//weaponData.scaleTextureCoords(weaponNumberOfRows);
		houseData = OBJFileLoader.loadOBJ("dragon");
		//houseData.scaleTextureCoords(houseNumberOfRows);
		grassData = OBJFileLoader.loadOBJ("grassModel");
		//grassData.scaleTextureCoords(grassNumberOfRows);
		treeData = OBJFileLoader.loadOBJ("tree");
		//treeData.scaleTextureCoords(treeNumberOfRows);
		tree2Data = OBJFileLoader.loadOBJ("lowPolyTree");
		//tree2Data.scaleTextureCoords(tree2NumberOfRows);
		fernData = OBJFileLoader.loadOBJ("fern");
		//fernData.scaleTextureCoords(fernNumberOfRows);
		
		
		
		
		texture  = new ModelTexture(loader.loadTexture("playerTexture"));
		texture.setReflectivity(0.3f);
		texture.setShineDamper(1);
		model = loader.loadToVAO(data.getVertices(), data.getIndices(), data.getNormals(), data.getTextureCoords());
		textureModel = new TextureModel(model,texture);
		player = new Player(textureModel , new Vector3f(400,3,350) , 0 , 0 , 0 , 0.2f );
		
		camera = new Camera(player);
		
		ModelTexture lampTexture = new ModelTexture(loader.loadTexture("lamp"));
		lampTexture.setFaceLight(true);
		TextureModel lampTextureModel = new TextureModel(loader.loadToVAO(lampData.getVertices(), lampData.getIndices(), lampData.getNormals(), lampData.getTextureCoords()),lampTexture);
		entities.add(new Entity(lampTextureModel , new Vector3f(400 , 0 , 400) , 0 , 0 , 0, 0.2f));
		entities.add(new Entity(lampTextureModel , new Vector3f(410 , 0 , 410) , 0 , 0 , 0, 0.2f));
		entities.add(new Entity(lampTextureModel , new Vector3f(420 , 0 , 420) , 0 , 0 , 0, 0.2f));
		
		//light = new Light(new Vector3f(409.0f , 100.0f, 407.0f) , new Vector3f(1,1,1) );
		//lights.add(light);
		lights.add(new Light(new Vector3f(400 , 3 , 400) , new Vector3f(1 , 0 , 0) ,  new Vector3f(1f , 0.1f , 0.002f)));//all far really far
		lights.add(new Light(new Vector3f(410 , 3 , 410) , new Vector3f(0 , 1 , 0) ,  new Vector3f(1f , 0.1f , 0.002f)));//all far really far
		
		weaponTexture[akIndex] = new ModelTexture(loader.loadTexture("Negro"));
		weaponTexture[swordIndex] = new ModelTexture(loader.loadTexture("Negro"));
		weaponTexture[pistolIndex] = new ModelTexture(loader.loadTexture("Pistol_Image001"));
		for(int i = 0 ; i < 3 ; i ++) {		
		weaponTexture[i].setHasTransparency(true);
		weaponTextureModel[i] = new TextureModel(loader.loadToVAO(weaponData[i].getVertices(), weaponData[i].getIndices(), weaponData[i].getNormals(), weaponData[i].getTextureCoords()) , weaponTexture[i]);
		weapon[i] = new Item(player,weaponTextureModel[i] , new Vector3f(400,3, 350) , 0 ,0 , 0 , 2f);		
		}
		
		
		grassTexture = new ModelTexture(loader.loadTexture("grassTexture"));
		grassTexture.setHasTransparency(true);
		grassTexture.setFaceLight(true);
		grassTextureModel = new TextureModel(loader.loadToVAO(grassData.getVertices(), grassData.getIndices(), grassData.getNormals(), grassData.getTextureCoords()), grassTexture);
		
		houseTexture = new ModelTexture(loader.loadTexture("cottage_diffuse"));
		houseTexture.setHasTransparency(true);
		houseTextureModel = new TextureModel(loader.loadToVAO(houseData.getVertices(), houseData.getIndices(), houseData.getNormals(), houseData.getTextureCoords()), houseTexture);
		house = new Entity(houseTextureModel , new Vector3f(400 , 0 , 400) , 0 , 0 , 0 , 20);
		entities.add(house);
		
		tree2Texture = new ModelTexture(loader.loadTexture("tree"));
		tree2TextureModel = new TextureModel(loader.loadToVAO(tree2Data.getVertices(), tree2Data.getIndices(), tree2Data.getNormals(), tree2Data.getTextureCoords()), tree2Texture);
		
		treeTexture = new ModelTexture(loader.loadTexture("treeOriginal"));
		treeTextureModel = new TextureModel(loader.loadToVAO(treeData.getVertices(), treeData.getIndices(), treeData.getNormals(), treeData.getTextureCoords()), treeTexture);
		
		fernTexture = new ModelTexture(loader.loadTexture("fern"));
		fernTexture.setReflectivity(0.3f);
		fernTexture.setShineDamper(1);
		fernTexture.setNumberOfRows(2);
		fernTextureModel = new TextureModel(loader.loadToVAO(fernData.getVertices(), fernData.getIndices(), fernData.getNormals(), fernData.getTextureCoords()), fernTexture);
		
		
		
		
		for(int i = 0 ; i < 1600 ; i += 1) {
			
			//entities.add(new Entity(treeTextureModel, new Vector3f(rand.nextFloat(800),0,rand.nextFloat(800)), 0, 0, 0, 4));		
			//entities.add(new Entity(grassTextureModel, new Vector3f(rand.nextFloat(800),0,rand.nextFloat(800)), 0, 0, 0, 1));
			//entities.add(new Entity(fernTextureModel,rand.nextInt(4), new Vector3f(rand.nextFloat(800),0,rand.nextFloat(800)), 0, 0, 0, 0.2f));
				
		}
		//entities.add(house);
		
		Vector2f guiPosition ;
		Vector2f guiScale ;
		weapon[akIndex].setGuiTexture( new GuiTexture(loader.loadTexture("Ak_Image") , new Vector2f(-0.2f , -0.9f) ,guiScale = new Vector2f(0.1f , 0.1f)));
		weapon[pistolIndex].setGuiTexture( new GuiTexture(loader.loadTexture("Pistol_Image") , new Vector2f(0.01f , -0.9f) ,guiScale ));
		weapon[swordIndex].setGuiTexture( new GuiTexture(loader.loadTexture("Sword_Image") , new Vector2f(0.22f , -0.9f) ,guiScale ));
		for(int i = 0 ; i < 3 ; i ++) {
			weapon[i].setBulletModel(treeTextureModel);
			player.addPlayersItem(weapon[i]);
		}
		
		
		/*for(int i = 0 ; i <= 1 ; i ++) {
			for(int j = 0 ; j <= 1 ; j++) {					
			}
		for(int i = 0 ; i < 100 ; i ++) {
			entities.add(new Entity(tree2TextureModel, new Vector3f(rand.nextFloat(800),0,rand.nextFloat(800)), 0, 0, 0, 1f));		
			
		}
		}*/
		terrain = new Terrain(0,0,loader, new ModelTexture(loader.loadTexture("grass")));
		terrains.add(terrain);
		//terrains.add(new Terrain(0,0,20,loader,bruh ));
		
		
		//init guis
		guiPosition = new Vector2f(-0.85f , 0.85f);
		guiScale = new Vector2f(0.15f,0.15f);
		GuiTexture gui = new GuiTexture(loader.loadTexture("Health_Bar") , guiPosition ,guiScale );
		guis.add(gui);
		for(int i = 0 ; i< 3 ; i ++) {
			weapons.add(weapon[i].getGuiTexture());
		}
		
		//initilize the keyboard capture key
		keyboard = new Keyboard(player);
		keyboard.keyDetection();

		//initilize the mouse capture
		//mouse https://www.youtube.com/watch?v=Ownlj6W2Lss
		mouse = new Mouse(camera);
		mouse.init();//initizialize mouse 
		
		
		
	}
	public static void addEntity(Entity entity) {
		bullets.add(entity);
	}
	public static void addCurrentItem(Item item) {
		items.clear();
		items.add(item);
	}
	public static void removeEntity() {
		//bullets.remove(entity);
		System.out.println("size is : " + bullets.size());
		if(bullets.size() > 15 && canDelete) {
			System.out.println("deleting has started ");
			canDelete = false;
			for(int i = 0; i < 10 ; i++) {
				bullets.removeFirst();				
			}
			canDelete = true;
		}
	}
	
	
	public static boolean windowFocus() {
		return GLFW.glfwGetWindowAttrib(Window, GLFW.GLFW_FOCUSED) == GLFW.GLFW_TRUE;
	}


	private void loop() {
		

		
		while ( !glfwWindowShouldClose(Window) ) {
			
			lastFrameTime = currentFrameTime;
			
			currentFrameTime = getCurrentTime();
			
			
			//audio source https://www.youtube.com/watch?v=wJO_cq5XeSA
			//soundPlayer.playSound(owlIndex);
			
			keyboard.keyDetection();
			mouse.mouseButtons();
			player.move(terrain);
			player.playerCoords();
			camera.move(mouse.getcameraOffset());
			
			renderer.render(lights, camera);
			
			if(camera.getCameraDistance() > 0) {
			    renderer.processEntity(player); // Only render player in third-person
			}
			
			for(Entity a:entities) {
				renderer.processEntity(a);
			}
			
			
			
			for(Terrain a:terrains) {
				renderer.processTerrain(a);
			}
			
			for(Item a:items) {
				
				renderer.processEntity( a);
			}
			
			for(Entity a:bullets) {
				try {
					renderer.processEntity(a);					
				}catch(Exception e) {
					System.out.println("problem in bullets");
					e.printStackTrace();
				}
			}
			for(GuiTexture gui:guis) {				
				guiRenderer.render(gui);
			}
			for(GuiTexture gui:weapons) {
				guiRenderer.render(gui);
			}


			
			glfwSwapBuffers(Window); // swap the color buffers

			
			glfwPollEvents();// inputs
		}
		soundPlayer.closeSounds();
		
	}
	
	

}

