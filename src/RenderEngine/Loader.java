package RenderEngine;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.List;

import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;

import models.RawModel;



public class Loader {

	private List<Integer> vaos = new ArrayList<Integer>();
	private List<Integer> vbos = new ArrayList<Integer>();
	private List<Integer> textures = new ArrayList<Integer>();
	/*************************************/	
	public RawModel loadToVAO(float[] positions,int[] indices,float[] normals,float[] textureCords) {
		int vaoID = createVAO();
		
		bindIndicesBuffer(indices);
		storeDataInAttributeList(0 ,3, positions);
		storeDataInAttributeList(1 ,2, textureCords);
		storeDataInAttributeList(2 ,3, normals);
		unbindVAO();
		return new RawModel(vaoID,indices.length);
		
	}
	
	public RawModel loadToVAO(float[] positions) {
		int vaoID = createVAO();
		

		storeDataInAttributeList(0 ,2, positions);
		unbindVAO();
		
		return new RawModel(vaoID,positions.length / 2);//because positions is made of x and y
		
	}
	private int createVAO() {
		int vaoID = GL30.glGenVertexArrays();
		vaos.add(vaoID);
		GL30.glBindVertexArray(vaoID);
		return vaoID;
	}
	
	public void unbindVAO() {
		GL30.glBindVertexArray(0);//thhis unbinds the vao that we created
	}
	/*************************************/
	public int loadTexture(String name) {
		 int textureID = GL11.glGenTextures();
		 textures.add(textureID);
		 GL11.glBindTexture(GL11.GL_TEXTURE_2D, textureID);
		 
		    try (MemoryStack stack = MemoryStack.stackPush()) {
		        IntBuffer width = stack.mallocInt(1);
		        IntBuffer height = stack.mallocInt(1);
		        IntBuffer channels = stack.mallocInt(1);

		       // Load image
		        ByteBuffer image = STBImage.stbi_load("res/" + name + ".png" , width, height, channels, 0);
		        int format = channels.get(0) == 3 ? GL11.GL_RGB : GL11.GL_RGBA;
		        if (image == null) {
		            throw new RuntimeException("Failed to load texture file! " + STBImage.stbi_failure_reason());
		        }
		        
		        //upload to gpu
		        GL11.glTexImage2D(GL11.GL_TEXTURE_2D, 0, format,
		        		width.get(0), height.get(0), 0, format,
		        		GL11.GL_UNSIGNED_BYTE, image);
		        //generate mip map
		        GL30.glGenerateMipmap(GL11.GL_TEXTURE_2D);
		        //!!!!!!!!!!!!!!!!!!!!! read this and always remember the cube
		        //idk wth this code is i got it from chat gpt just to fix the image and turn it to a bit map
		        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_S, GL11.GL_REPEAT);//if image has more than 1 u or v it repeats drawing like a cube
		        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_WRAP_T, GL11.GL_REPEAT);
		        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);//linear buff if buffed buff it linearly
		        GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR_MIPMAP_LINEAR);//linear shrink if minified shrink it linearly
		        GL11.glTexParameterf(GL11.GL_TEXTURE_2D, GL14.GL_TEXTURE_LOD_BIAS, -0.4f);//higher the worst
		        //other parameters for drawing GL11.GL_RPEAT GL_MIRRORED_REPEAT(opposite each time) GL_CLAMP_TO_EDGE stretch 
		        
		        //mip map https://www.youtube.com/watch?v=yGjMzIePKNQ
		        //GL11.glTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR_MIPMAP_LINEAR);
		        STBImage.stbi_image_free(image);
		    }
		    
		 GL11.glBindTexture(GL11.GL_TEXTURE_2D, 0);
		    
		 return textureID;
	}
	
	/*************************************/
	private void storeDataInAttributeList(int attributeNumber , int cords,float[] Data ) {
		int vboID = GL15.glGenBuffers();
		vbos.add(vboID);
		GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, vboID);
		FloatBuffer buffer = storeData(Data);
		GL15.glBufferData(GL15.GL_ARRAY_BUFFER, buffer,GL15.GL_STATIC_DRAW);
		GL20.glVertexAttribPointer(attributeNumber, cords , GL11.GL_FLOAT, false, 0, 0);//place to store , length of each vertex xyz , type float ,data normalize , distance between vertices ,place to start 
		GL15.glBindBuffer(GL15.GL_ARRAY_BUFFER, 0);//unbind the vbo im done working here
		
	}
	private FloatBuffer storeData(float[] data) {
		
		FloatBuffer buffer = BufferUtils.createFloatBuffer(data.length);
		
		buffer.put(data);
		buffer.flip();//make it readable
		return buffer;
		
	}
	
	/*************************************/
	public void cleanUp() {
		for(int vao:vaos) {
			GL30.glDeleteVertexArrays(vao);
		}
		for(int vbo:vbos) {
			GL15.glDeleteBuffers(vbo);
		}
		for(int texture:textures) {
			GL11.glDeleteTextures(texture);
		}
	}
	/*************************************/
	private void bindIndicesBuffer(int[] indices) {
		int vboID = GL15.glGenBuffers();
		vbos.add(vboID);
		GL15.glBindBuffer(GL15.GL_ELEMENT_ARRAY_BUFFER, vboID);
		IntBuffer buffer = storeDataInIntBuffer(indices);
		GL15.glBufferData(GL15.GL_ELEMENT_ARRAY_BUFFER, buffer,GL15.GL_STATIC_DRAW);
		
	
	}
	
	private IntBuffer storeDataInIntBuffer(int[] data) {
		IntBuffer buffer = BufferUtils.createIntBuffer(data.length);
		buffer.put(data);
		buffer.flip();
		return buffer;
		
	}
	/*************************************/
}
