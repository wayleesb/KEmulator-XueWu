package javax.microedition.m3g;

public class Appearance extends Object3D {
   private int __f_b_a83dd0ccbffe = 0;
   private PolygonMode __f_a_6b333b95a73d = null;
   private CompositingMode __f_a_bb99c8ebb481 = null;
   private Material __f_a_04f70a2e20c4 = null;
   private Fog __f_a_1ff5db03fbf4 = null;
   private Texture2D[] __f_a_04889086f693 = new Texture2D[Graphics3D.NumTextureUnits];

   protected Object3D duplicateObject() {
      Appearance var1;
      (var1 = (Appearance)super.duplicateObject()).__f_a_04889086f693 = (Texture2D[])this.__f_a_04889086f693.clone();
      return var1;
   }

   public void setLayer(int var1) {
      if (var1 >= -63 && var1 <= 63) {
         this.__f_b_a83dd0ccbffe = var1;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public int getLayer() {
      return this.__f_b_a83dd0ccbffe;
   }

   public void setFog(Fog var1) {
      this.removeReference(this.__f_a_1ff5db03fbf4);
      this.__f_a_1ff5db03fbf4 = var1;
      this.addReference(this.__f_a_1ff5db03fbf4);
   }

   public Fog getFog() {
      return this.__f_a_1ff5db03fbf4;
   }

   public void setPolygonMode(PolygonMode var1) {
      this.removeReference(this.__f_a_6b333b95a73d);
      this.__f_a_6b333b95a73d = var1;
      this.addReference(this.__f_a_6b333b95a73d);
   }

   public PolygonMode getPolygonMode() {
      return this.__f_a_6b333b95a73d;
   }

   public void setCompositingMode(CompositingMode var1) {
      this.removeReference(this.__f_a_bb99c8ebb481);
      this.__f_a_bb99c8ebb481 = var1;
      this.addReference(this.__f_a_bb99c8ebb481);
   }

   public CompositingMode getCompositingMode() {
      return this.__f_a_bb99c8ebb481;
   }

   public void setTexture(int var1, Texture2D var2) {
      if (var1 >= 0 && var1 < Graphics3D.NumTextureUnits) {
         this.removeReference(this.__f_a_04889086f693[var1]);
         this.__f_a_04889086f693[var1] = var2;
         this.addReference(this.__f_a_04889086f693[var1]);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public Texture2D getTexture(int var1) {
      if (var1 >= 0 && var1 < Graphics3D.NumTextureUnits) {
         return this.__f_a_04889086f693[var1];
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public void setMaterial(Material var1) {
      this.removeReference(this.__f_a_04f70a2e20c4);
      this.__f_a_04f70a2e20c4 = var1;
      this.addReference(this.__f_a_04f70a2e20c4);
   }

   public Material getMaterial() {
      return this.__f_a_04f70a2e20c4;
   }
}
