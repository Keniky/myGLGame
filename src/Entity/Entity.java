package Entity;

import org.joml.Vector3f;

import models.RawModel;
import models.TextureModel;

public class Entity {

		private TextureModel model;//character
		protected Vector3f position;//movment
		
		
		protected float rx;
		protected float ry;
		protected float rz;
		private float scale;
		
		private int textureIndex = 0;
		
		

		public Entity(TextureModel model, Vector3f position, float rx, float ry, float rz, float scale) {
			this.model = model;
			this.position = position;
			this.rx = rx;
			this.ry = ry;
			this.rz = rz;
			this.scale = scale;
		}
		public Entity(TextureModel model,int textureIndex, Vector3f position, float rx, float ry, float rz, float scale) {
			this.textureIndex = textureIndex;
			this.model = model;
			this.position = position;
			this.rx = rx;
			this.ry = ry;
			this.rz = rz;
			this.scale = scale;
		}
		
		public int getTextureIndex() {
			return textureIndex;
		}
		public void setTextureIndex(int textureIndex) {
			this.textureIndex = textureIndex;
		}
		public float getTextureXOffset() {
			//get number of column
			int column = textureIndex % model.getTexture().getNumberOfRows();
			//scale it to be within the 0,1 range
			return (float)column/(float)model.getTexture().getNumberOfRows();
		
		}
		public float getTextureYOffset() {
			//get number of row floor to get 3dd 3lmi 2.5 = 3
			int row = (int) Math.floor(textureIndex / model.getTexture().getNumberOfRows());
			//scale it to be within the 0,1 range
			return (float)row/(float)model.getTexture().getNumberOfRows();
			
			
		}
		public void increasePotion(float dx,float dy,float dz) {
			this.position.x += dx;
			this.position.y += dy;
			this.position.z += dz;
			
		}
		public void increaseRotation(float dx,float dy , float dz ) {
			this.rx += dx;
			this.ry += dy;
			this.rz += dz;
		}
		

		public TextureModel getModel() {
			return model;
		}

		public void setModel(TextureModel model) {
			this.model = model;
		}

		public Vector3f getPosition() {
			return position;
		}

		public void setPosition(Vector3f position) {
			this.position = position;
		}

		public float getRx() {
			return rx;
		}

		public void setRx(float rx) {
			this.rx = rx;
		}

		public float getRy() {
			return ry;
		}

		public void setRy(float ry) {
			this.ry = ry;
		}

		public float getRz() {
			return rz;
		}

		public void setRz(float rz) {
			this.rz = rz;
		}

		public float getScale() {
			return scale;
		}

		public void setScale(float scale) {
			this.scale = scale;
		}
		
		
		
}
