package terrains;

import org.joml.Random;
import org.joml.Vector2f;
import org.joml.Vector3f;

import RenderEngine.Loader;
import Texture.ModelTexture;
import models.RawModel;
import toolbox.Maths;

public class Terrain {

		private static final float SIZE = 800;
		private static final int VERTEX_COUNT = 128;
		
		private float x;
		private float z;
		private float y=0;
		private RawModel model;
		private ModelTexture texture;
		private Random rand = new Random();
		private float maxY = 5,minY = -5;
		
		private float[][] heights;
		
		
		public Terrain(int gridX , int gridZ  , Loader loader , ModelTexture texture) {
			this.texture = texture;
			this.x = gridX * SIZE;
			this.z = gridZ * SIZE;
			this.model = generateTerrain(loader);
		}
		public Terrain(int gridX , int gridZ , RawModel rawModel,Loader loader , ModelTexture texture) {
			this.texture = texture;
			this.x = gridX * SIZE;
			this.z = gridZ * SIZE;
			this.model = rawModel;	
		}
		
		public static float getSize() {
			return SIZE;
		}


		public static int getVertexCount() {
			return VERTEX_COUNT;
		}


		public float getX() {
			return x;
		}


		public float getZ() {
			return z;
		}


		public RawModel getModel() {
			return model;
		}


		public ModelTexture getTexture() {
			return texture;
		}
		
		//this shit is so hard i got it from here 
		//https://www.youtube.com/watch?v=6E2zjfzMs7c&list=PLRIWtICgwaX0u7Rf9zkZhLoLuZVfUksDP&index=22
		public Float getHeightOfTerrain(float worldX , float worldZ) {
			
			float terrainX = worldX - this.x;
			float terrainZ = worldZ - this.x;
			float gridSquareSize = SIZE / ((float)heights.length - 1);
			//get the nearest int of that number
			int gridX = (int) Math.floor(terrainX/gridSquareSize);
			int gridZ = (int) Math.floor(terrainZ/gridSquareSize);
			if(gridX >= heights.length - 1 || gridZ >= heights.length || gridX < 0 || gridZ < 0) {
				return null;
			}
			//              playerX/z get the module to tell us where it is inside it grid and then turn it into a 0,1 value
			float xCoord = (terrainX % gridSquareSize) / gridSquareSize;
			float zCoord = (terrainZ % gridSquareSize) / gridSquareSize;
			
			float answer ;
			
			//Barycntric coordinates on a triangle 
			if(xCoord <= (1 - zCoord)) {// upper triangle
				answer = Maths.barryCentric(new Vector3f(0 , heights[gridX][gridZ],0), new Vector3f(1, heights[gridX][gridZ],0),new Vector3f(0 , heights[gridX][gridZ],1) , new Vector2f(xCoord , zCoord));
			}else {//lower triangle
				answer = Maths.barryCentric(new Vector3f(1 , heights[gridX][gridZ],0), new Vector3f(1, heights[gridX][gridZ],1),new Vector3f(0 , heights[gridX][gridZ],1) , new Vector2f(xCoord , zCoord));
					
			}
			
			
			return answer;
		}

		private RawModel generateTerrain(Loader loader){
			
			
			heights = new float[VERTEX_COUNT][VERTEX_COUNT];
			int count = VERTEX_COUNT * VERTEX_COUNT;
			float[] vertices = new float[count * 3];
			float[] normals = new float[count * 3];
			float[] textureCoords = new float[count*2];
			int[] indices = new int[6*(VERTEX_COUNT-1)*(VERTEX_COUNT-1)];
			int vertexPointer = 0;
			
			for(int i=0;i<VERTEX_COUNT;i++){
				for(int j=0;j<VERTEX_COUNT;j++){
					float height = y;
					heights[j][i] = height;
					vertices[vertexPointer*3] = (float)j/((float)VERTEX_COUNT - 1) * SIZE;
					vertices[vertexPointer*3+1] = height;
					vertices[vertexPointer*3+2] = (float)i/((float)VERTEX_COUNT - 1) * SIZE;
					normals[vertexPointer*3] = 0;//light code
					normals[vertexPointer*3+1] = 1;//light code
					normals[vertexPointer*3+2] = 0;//light code
					textureCoords[vertexPointer*2] = (float)j/((float)VERTEX_COUNT - 1);
					textureCoords[vertexPointer*2+1] = (float)i/((float)VERTEX_COUNT - 1);
					vertexPointer++;
				}
			}
			int pointer = 0;
			for(int gz=0;gz<VERTEX_COUNT-1;gz++){
				for(int gx=0;gx<VERTEX_COUNT-1;gx++){
					int topLeft = (gz*VERTEX_COUNT)+gx;
					int topRight = topLeft + 1;
					int bottomLeft = ((gz+1)*VERTEX_COUNT)+gx;
					int bottomRight = bottomLeft + 1;
					indices[pointer++] = topLeft;
					indices[pointer++] = bottomLeft;
					indices[pointer++] = topRight;
					indices[pointer++] = topRight;
					indices[pointer++] = bottomLeft;
					indices[pointer++] = bottomRight;
				}
			}
			return loader.loadToVAO(vertices, indices, normals, textureCoords);
		}
		
		
}
