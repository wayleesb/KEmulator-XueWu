package javax.microedition.m3g;

import emulator.graphics3D.m3g.Recovered_95d12f0a6935;

public class MorphingMesh extends Mesh {
   private VertexBuffer[] __f_a_204832a2f666;
   private float[] __f_c_06b4556eb205;
   public float m_baseWeight;

   public MorphingMesh(VertexBuffer var1, VertexBuffer[] var2, IndexBuffer var3, Appearance var4) {
      super(var1, var3, var4);
      if (var2 == null) {
         throw new NullPointerException();
      } else {
         this.__f_a_204832a2f666 = new VertexBuffer[var2.length];

         for(int var5 = var2.length - 1; var5 >= 0; --var5) {
            if (var2[var5] == null) {
               throw new NullPointerException();
            }

            if (var2[var5].getVertexCount() == 0) {
               throw new IllegalArgumentException("targets is empty");
            }

            this.__f_a_204832a2f666[var5] = var2[var5];
            this.addReference(this.__f_a_204832a2f666[var5]);
         }

         this.__f_c_06b4556eb205 = new float[this.__f_a_204832a2f666.length];
         this.m_baseWeight = 1.0F;
      }
   }

   public MorphingMesh(VertexBuffer var1, VertexBuffer[] var2, IndexBuffer[] var3, Appearance[] var4) {
      super(var1, var3, var4);
      this.__f_a_204832a2f666 = new VertexBuffer[var2.length];

      for(int var5 = var2.length - 1; var5 >= 0; --var5) {
         if (var2[var5] == null) {
            throw new NullPointerException();
         }

         if (var2[var5].getVertexCount() == 0) {
            throw new IllegalArgumentException("targets is empty");
         }

         this.__f_a_204832a2f666[var5] = var2[var5];
         this.addReference(this.__f_a_204832a2f666[var5]);
      }

      this.__f_c_06b4556eb205 = new float[this.__f_a_204832a2f666.length];
      this.m_baseWeight = 1.0F;
   }

   protected Object3D duplicateObject() {
      MorphingMesh var1;
      (var1 = (MorphingMesh)super.duplicateObject()).__f_c_06b4556eb205 = (float[])this.__f_c_06b4556eb205.clone();
      var1.__f_a_204832a2f666 = (VertexBuffer[])this.__f_a_204832a2f666.clone();
      return var1;
   }

   public VertexBuffer getMorphTarget(int var1) {
      if (var1 >= 0 && var1 < this.__f_a_204832a2f666.length) {
         return this.__f_a_204832a2f666[var1];
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public int getMorphTargetCount() {
      return this.__f_a_204832a2f666.length;
   }

   public void setWeights(float[] var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (var1.length < this.__f_c_06b4556eb205.length) {
         throw new IllegalArgumentException();
      } else {
         this.m_baseWeight = 1.0F;

         for(int var2 = 0; var2 < this.__f_c_06b4556eb205.length; ++var2) {
            this.__f_c_06b4556eb205[var2] = var1[var2];
            this.m_baseWeight -= var1[var2];
         }
      }
   }

   public void getWeights(float[] var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (var1.length < this.__f_c_06b4556eb205.length) {
         throw new IllegalArgumentException();
      } else {
         System.arraycopy(this.__f_c_06b4556eb205, 0, var1, 0, this.__f_c_06b4556eb205.length);
      }
   }

   protected void updateProperty(int var1, float[] var2) {
      switch(var1) {
         case 266:
            this.m_baseWeight = 1.0F;

            for(int var3 = 0; var3 < this.__f_c_06b4556eb205.length; ++var3) {
               if (var3 < var2.length) {
                  this.__f_c_06b4556eb205[var3] = var2[var3];
                  this.m_baseWeight -= var2[var3];
               } else {
                  this.__f_c_06b4556eb205[var3] = 0.0F;
               }
            }
            break;
         default:
            super.updateProperty(var1, var2);
      }
   }

   protected boolean rayIntersect(int var1, float[] var2, RayIntersection var3, Transform var4) {
      Recovered_95d12f0a6935.__m_a_0f627bd9a055().__m_a_196558f18a0f(this);
      Recovered_95d12f0a6935.__m_a_0f627bd9a055().__m_a_da8c82d5d403();
      return super.rayIntersect(var1, var2, var3, var4, Recovered_95d12f0a6935.__m_a_0f627bd9a055().__f_a_4a9c529610da);
   }
}
