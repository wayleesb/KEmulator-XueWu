package javax.microedition.m3g;

import emulator.graphics3D.G3DUtils;
import emulator.graphics3D.Recovered_bb82f6304dab;

public class VertexBuffer extends Object3D {
   private int __f_b_a83dd0ccbffe = -1;
   private int __f_c_a83dd0ccbffe = 0;
   private int __f_d_a83dd0ccbffe = 0;
   private VertexArray __f_a_3fbc2522e64f = null;
   private VertexArray __f_b_3fbc2522e64f = null;
   private VertexArray __f_c_3fbc2522e64f = null;
   private VertexArray[] __f_a_5e271b3de230 = new VertexArray[Graphics3D.NumTextureUnits];
   private float[] __f_a_06b4556eb205 = new float[4];
   private float[][] __f_a_e4177a12c11d;

   public VertexBuffer() {
      this.__f_a_06b4556eb205[0] = 1.0F;
      this.__f_a_e4177a12c11d = new float[Graphics3D.NumTextureUnits][4];
   }

   protected Object3D duplicateObject() {
      VertexBuffer var1;
      (var1 = (VertexBuffer)super.duplicateObject()).__f_a_5e271b3de230 = (VertexArray[])this.__f_a_5e271b3de230.clone();
      var1.__f_a_06b4556eb205 = (float[])this.__f_a_06b4556eb205.clone();
      var1.__f_a_e4177a12c11d = new float[Graphics3D.NumTextureUnits][4];

      for(int var2 = 0; var2 < Graphics3D.NumTextureUnits; ++var2) {
         var1.__f_a_e4177a12c11d[var2] = (float[])this.__f_a_e4177a12c11d[var2].clone();
      }

      return var1;
   }

   public int getVertexCount() {
      return this.__f_c_a83dd0ccbffe;
   }

   public void setPositions(VertexArray var1, float var2, float[] var3) {
      if (var1 != null && var1.getComponentCount() != 3) {
         throw new IllegalArgumentException();
      } else if (var1 != null && var3 != null && var3.length < 3) {
         throw new IllegalArgumentException();
      } else if (var1 != null && this.__f_c_a83dd0ccbffe != 0 && var1.getVertexCount() != this.__f_c_a83dd0ccbffe) {
         throw new IllegalArgumentException();
      } else {
         this.removeReference(this.__f_a_3fbc2522e64f);
         if (var1 != null) {
            if (this.__f_a_3fbc2522e64f == null) {
               ++this.__f_d_a83dd0ccbffe;
            }

            this.__f_c_a83dd0ccbffe = var1.getVertexCount();
            this.__f_a_3fbc2522e64f = var1;
            this.__f_a_06b4556eb205[0] = var2;
            if (var3 != null) {
               System.arraycopy(var3, 0, this.__f_a_06b4556eb205, 1, 3);
            } else {
               this.__f_a_06b4556eb205[1] = 0.0F;
               this.__f_a_06b4556eb205[2] = 0.0F;
               this.__f_a_06b4556eb205[3] = 0.0F;
            }
         } else if (this.__f_a_3fbc2522e64f != null) {
            this.__f_a_3fbc2522e64f = null;
            --this.__f_d_a83dd0ccbffe;
            this.__f_c_a83dd0ccbffe = this.__f_d_a83dd0ccbffe > 0 ? this.__f_c_a83dd0ccbffe : 0;
         }

         this.addReference(this.__f_a_3fbc2522e64f);
      }
   }

   public void setTexCoords(int var1, VertexArray var2, float var3, float[] var4) {
      if (var2 != null && var2.getComponentCount() != 2 && var2.getComponentCount() != 3) {
         throw new IllegalArgumentException();
      } else if (var2 != null && this.__f_c_a83dd0ccbffe != 0 && var2.getVertexCount() != this.__f_c_a83dd0ccbffe) {
         throw new IllegalArgumentException();
      } else if (var2 != null && var4 != null && var4.length < var2.getComponentCount()) {
         throw new IllegalArgumentException();
      } else if (var1 >= 0 && var1 < Graphics3D.NumTextureUnits) {
         this.removeReference(this.__f_a_5e271b3de230[var1]);
         if (var2 != null) {
            if (this.__f_a_5e271b3de230[var1] == null) {
               ++this.__f_d_a83dd0ccbffe;
            }

            this.__f_c_a83dd0ccbffe = var2.getVertexCount();
            this.__f_a_5e271b3de230[var1] = var2;
            this.__f_a_e4177a12c11d[var1][0] = var3;
            this.__f_a_e4177a12c11d[var1][1] = 0.0F;
            this.__f_a_e4177a12c11d[var1][2] = 0.0F;
            this.__f_a_e4177a12c11d[var1][3] = 0.0F;
            if (var4 != null) {
               System.arraycopy(var4, 0, this.__f_a_e4177a12c11d[var1], 1, var2.getComponentCount());
            }
         } else if (this.__f_a_5e271b3de230[var1] != null) {
            this.__f_a_5e271b3de230[var1] = null;
            --this.__f_d_a83dd0ccbffe;
            this.__f_c_a83dd0ccbffe = this.__f_d_a83dd0ccbffe > 0 ? this.__f_c_a83dd0ccbffe : 0;
         }

         this.addReference(this.__f_a_5e271b3de230[var1]);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public void setNormals(VertexArray var1) {
      if (var1 != null && var1.getComponentCount() != 3) {
         throw new IllegalArgumentException();
      } else if (var1 != null && this.__f_c_a83dd0ccbffe != 0 && var1.getVertexCount() != this.__f_c_a83dd0ccbffe) {
         throw new IllegalArgumentException();
      } else {
         this.removeReference(this.__f_b_3fbc2522e64f);
         if (var1 != null) {
            if (this.__f_b_3fbc2522e64f == null) {
               ++this.__f_d_a83dd0ccbffe;
            }

            this.__f_c_a83dd0ccbffe = var1.getVertexCount();
            this.__f_b_3fbc2522e64f = var1;
         } else if (this.__f_b_3fbc2522e64f != null) {
            this.__f_b_3fbc2522e64f = null;
            --this.__f_d_a83dd0ccbffe;
            this.__f_c_a83dd0ccbffe = this.__f_d_a83dd0ccbffe > 0 ? this.__f_c_a83dd0ccbffe : 0;
         }

         this.addReference(this.__f_b_3fbc2522e64f);
      }
   }

   public void setColors(VertexArray var1) {
      if (var1 != null && var1.getComponentType() != 1) {
         throw new IllegalArgumentException();
      } else if (var1 != null && var1.getComponentCount() != 3 && var1.getComponentCount() != 4) {
         throw new IllegalArgumentException();
      } else if (var1 != null && this.__f_c_a83dd0ccbffe != 0 && var1.getVertexCount() != this.__f_c_a83dd0ccbffe) {
         throw new IllegalArgumentException();
      } else {
         this.removeReference(this.__f_c_3fbc2522e64f);
         if (var1 != null) {
            if (this.__f_c_3fbc2522e64f == null) {
               ++this.__f_d_a83dd0ccbffe;
            }

            this.__f_c_a83dd0ccbffe = var1.getVertexCount();
            this.__f_c_3fbc2522e64f = var1;
         } else if (this.__f_c_3fbc2522e64f != null) {
            this.__f_c_3fbc2522e64f = null;
            --this.__f_d_a83dd0ccbffe;
            this.__f_c_a83dd0ccbffe = this.__f_d_a83dd0ccbffe > 0 ? this.__f_c_a83dd0ccbffe : 0;
         }

         this.addReference(this.__f_c_3fbc2522e64f);
      }
   }

   public VertexArray getPositions(float[] var1) {
      if (var1 != null && var1.length < 4) {
         throw new IllegalArgumentException();
      } else {
         if (this.__f_a_3fbc2522e64f != null && var1 != null) {
            System.arraycopy(this.__f_a_06b4556eb205, 0, var1, 0, 4);
         }

         return this.__f_a_3fbc2522e64f;
      }
   }

   public VertexArray getTexCoords(int var1, float[] var2) {
      if (var1 >= 0 && var1 < Graphics3D.NumTextureUnits) {
         if (this.__f_a_5e271b3de230[var1] != null && var2 != null) {
            if (var2.length < this.__f_a_5e271b3de230[var1].getComponentCount() + 1) {
               throw new IllegalArgumentException();
            }

            System.arraycopy(this.__f_a_e4177a12c11d[var1], 0, var2, 0, this.__f_a_5e271b3de230[var1].getComponentCount() + 1);
         }

         return this.__f_a_5e271b3de230[var1];
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public VertexArray getNormals() {
      return this.__f_b_3fbc2522e64f;
   }

   public VertexArray getColors() {
      return this.__f_c_3fbc2522e64f;
   }

   public void setDefaultColor(int var1) {
      this.__f_b_a83dd0ccbffe = var1;
   }

   public int getDefaultColor() {
      return this.__f_b_a83dd0ccbffe;
   }

   protected void updateProperty(int var1, float[] var2) {
      switch(var1) {
         case 256:
            this.__f_b_a83dd0ccbffe &= 16777215;
            this.__f_b_a83dd0ccbffe |= G3DUtils.__m_a_24a9e9c85d51(var2) & 0xFF000000;
            return;
         case 258:
            this.__f_b_a83dd0ccbffe &= -16777216;
            this.__f_b_a83dd0ccbffe |= G3DUtils.__m_a_24a9e9c85d51(var2) & 16777215;
            return;
         default:
            super.updateProperty(var1, var2);
      }
   }

   protected boolean getNormalVertex(int var1, Recovered_bb82f6304dab var2) {
      if (this.__f_b_3fbc2522e64f == null) {
         return false;
      } else {
         Recovered_bb82f6304dab var10000;
         float var10001;
         float var10002;
         short var10003;
         if (this.__f_b_3fbc2522e64f.getComponentType() == 1) {
            byte[] var3 = new byte[3];
            this.__f_b_3fbc2522e64f.get(var1, 1, var3);
            var10000 = var2;
            var10001 = (float)var3[0];
            var10002 = (float)var3[1];
            var10003 = var3[2];
         } else {
            short[] var4 = new short[3];
            this.__f_b_3fbc2522e64f.get(var1, 1, var4);
            var10000 = var2;
            var10001 = (float)var4[0];
            var10002 = (float)var4[1];
            var10003 = var4[2];
         }

         var10000.__m_a_f2b6a9055bcd(var10001, var10002, (float)var10003, 1.0F);
         return true;
      }
   }

   protected void getVertex(int var1, Recovered_bb82f6304dab var2) {
      byte[] var3 = new byte[3];
      short[] var4 = new short[3];
      float var5;
      float var6;
      short var10000;
      if (this.__f_a_3fbc2522e64f.getComponentType() == 1) {
         this.__f_a_3fbc2522e64f.get(var1, 1, var3);
         var5 = (float)var3[0];
         var6 = (float)var3[1];
         var10000 = var3[2];
      } else {
         this.__f_a_3fbc2522e64f.get(var1, 1, var4);
         var5 = (float)var4[0];
         var6 = (float)var4[1];
         var10000 = var4[2];
      }

      float var7 = (float)var10000;
      var5 *= this.__f_a_06b4556eb205[0];
      var6 *= this.__f_a_06b4556eb205[0];
      var7 *= this.__f_a_06b4556eb205[0];
      var5 += this.__f_a_06b4556eb205[1];
      var6 += this.__f_a_06b4556eb205[2];
      var7 += this.__f_a_06b4556eb205[3];
      var2.__m_a_f2b6a9055bcd(var5, var6, var7, 1.0F);
   }

   protected boolean getTexVertex(int var1, int var2, Recovered_bb82f6304dab var3) {
      if (this.__f_a_5e271b3de230[var2] == null) {
         return false;
      } else {
         int var4;
         byte[] var5 = new byte[var4 = this.__f_a_5e271b3de230[var2].getComponentCount()];
         short[] var6 = new short[var4];
         float var7;
         float var8;
         float var9;
         if (this.__f_a_5e271b3de230[var2].getComponentType() == 1) {
            this.__f_a_5e271b3de230[var2].get(var1, 1, var5);
            var7 = (float)var5[0];
            var8 = (float)var5[1];
            var9 = var4 == 3 ? (float)var5[2] : 0.0F;
         } else {
            this.__f_a_5e271b3de230[var2].get(var1, 1, var6);
            var7 = (float)var6[0];
            var8 = (float)var6[1];
            var9 = var4 == 3 ? (float)var6[2] : 0.0F;
         }

         var7 *= this.__f_a_e4177a12c11d[var2][0];
         var8 *= this.__f_a_e4177a12c11d[var2][0];
         var7 += this.__f_a_e4177a12c11d[var2][1];
         var8 += this.__f_a_e4177a12c11d[var2][2];
         var9 += this.__f_a_e4177a12c11d[var2][3];
         var3.__m_a_f2b6a9055bcd(var7, var8, var9, 1.0F);
         return true;
      }
   }
}
