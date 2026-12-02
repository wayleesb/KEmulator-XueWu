package javax.microedition.m3g;

import emulator.graphics3D.G3DUtils;

public class VertexArray extends Object3D {
   private int __f_b_a83dd0ccbffe;
   private int __f_c_a83dd0ccbffe;
   private int __f_d_a83dd0ccbffe;
   private byte[] __f_a_1be31765b9ea;
   private short[] __f_a_55da0ae9c5c7;

   public VertexArray(int var1, int var2, int var3) {
      if ((var1 >= 1 || var1 <= 65535) && (var2 >= 2 || var2 <= 4) && (var3 >= 1 || var3 <= 2)) {
         this.__f_c_a83dd0ccbffe = var1;
         this.__f_d_a83dd0ccbffe = var2;
         this.__f_b_a83dd0ccbffe = var3;
         if (this.__f_b_a83dd0ccbffe == 1) {
            this.__f_a_1be31765b9ea = new byte[var1 * var2];
         } else {
            this.__f_a_55da0ae9c5c7 = new short[var1 * var2];
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   protected Object3D duplicateObject() {
      VertexArray var1 = (VertexArray)super.duplicateObject();
      if (this.__f_b_a83dd0ccbffe == 1) {
         var1.__f_a_1be31765b9ea = (byte[])this.__f_a_1be31765b9ea.clone();
      } else {
         var1.__f_a_55da0ae9c5c7 = (short[])this.__f_a_55da0ae9c5c7.clone();
      }

      return var1;
   }

   public void set(int var1, int var2, short[] var3) {
      if (var3 == null) {
         throw new NullPointerException();
      } else if (this.__f_b_a83dd0ccbffe != 2 || var2 < 0 || var3.length < var2 * this.__f_d_a83dd0ccbffe) {
         throw new IllegalArgumentException();
      } else if (var1 >= 0 && var1 + var2 <= this.__f_c_a83dd0ccbffe) {
         System.arraycopy(var3, 0, this.__f_a_55da0ae9c5c7, var1 * this.__f_d_a83dd0ccbffe, var2 * this.__f_d_a83dd0ccbffe);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public void set(int var1, int var2, byte[] var3) {
      if (var3 == null) {
         throw new NullPointerException();
      } else if (this.__f_b_a83dd0ccbffe != 1 || var2 < 0 || var3.length < var2 * this.__f_d_a83dd0ccbffe) {
         throw new IllegalArgumentException();
      } else if (var1 >= 0 && var1 + var2 <= this.__f_c_a83dd0ccbffe) {
         System.arraycopy(var3, 0, this.__f_a_1be31765b9ea, var1 * this.__f_d_a83dd0ccbffe, var2 * this.__f_d_a83dd0ccbffe);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public int getVertexCount() {
      return this.__f_c_a83dd0ccbffe;
   }

   public int getComponentCount() {
      return this.__f_d_a83dd0ccbffe;
   }

   public int getComponentType() {
      return this.__f_b_a83dd0ccbffe;
   }

   public void get(int var1, int var2, short[] var3) {
      if (var3 == null) {
         throw new NullPointerException();
      } else if (this.__f_b_a83dd0ccbffe != 2 || var2 < 0 || var3.length < var2 * this.__f_d_a83dd0ccbffe) {
         throw new IllegalArgumentException();
      } else if (var1 >= 0 && var1 + var2 <= this.__f_c_a83dd0ccbffe) {
         System.arraycopy(this.__f_a_55da0ae9c5c7, var1 * this.__f_d_a83dd0ccbffe, var3, 0, var2 * this.__f_d_a83dd0ccbffe);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public void get(int var1, int var2, byte[] var3) {
      if (var3 == null) {
         throw new NullPointerException();
      } else if (this.__f_b_a83dd0ccbffe != 1 || var2 < 0 || var3.length < var2 * this.__f_d_a83dd0ccbffe) {
         throw new IllegalArgumentException();
      } else if (var1 >= 0 && var1 + var2 <= this.__f_c_a83dd0ccbffe) {
         System.arraycopy(this.__f_a_1be31765b9ea, var1 * this.__f_d_a83dd0ccbffe, var3, 0, var2 * this.__f_d_a83dd0ccbffe);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public byte[] getByteValues() {
      return this.__f_a_1be31765b9ea;
   }

   public short[] getShortValues() {
      return this.__f_a_55da0ae9c5c7;
   }

   private boolean __m_a_7bad9bf17637(VertexArray var1) {
      return var1 != null
         && this.__f_b_a83dd0ccbffe == var1.__f_b_a83dd0ccbffe
         && this.__f_d_a83dd0ccbffe == var1.__f_d_a83dd0ccbffe
         && this.__f_c_a83dd0ccbffe == var1.__f_c_a83dd0ccbffe;
   }

   public void morph(VertexArray[] var1, VertexArray var2, float[] var3, float var4) {
      for(int var5 = 0; var5 < var1.length; ++var5) {
         if (!this.__m_a_7bad9bf17637(var1[var5])) {
            throw new IllegalStateException();
         }
      }

      if (this.__f_b_a83dd0ccbffe == 1) {
         for(int var8 = 0; var8 < this.__f_a_1be31765b9ea.length; ++var8) {
            float var6 = 0.0F;

            for(int var7 = 0; var7 < var1.length; ++var7) {
               var6 += (float)var1[var7].__f_a_1be31765b9ea[var8] * var3[var7];
            }

            var6 += (float)var2.__f_a_1be31765b9ea[var8] * var4;
            this.__f_a_1be31765b9ea[var8] = (byte)G3DUtils.__m_a_5c35a9eb1218(var6);
         }
      } else {
         for(int var9 = 0; var9 < this.__f_a_55da0ae9c5c7.length; ++var9) {
            float var11 = 0.0F;

            for(int var13 = 0; var13 < var1.length; ++var13) {
               var11 += (float)var1[var13].__f_a_55da0ae9c5c7[var9] * var3[var13];
            }

            var11 += (float)var2.__f_a_55da0ae9c5c7[var9] * var4;
            this.__f_a_55da0ae9c5c7[var9] = (short)G3DUtils.__m_a_5c35a9eb1218(var11);
         }
      }
   }

   public void morphColors(VertexArray[] var1, VertexArray var2, float[] var3, float var4) {
      for(int var5 = 0; var5 < var1.length; ++var5) {
         if (!this.__m_a_7bad9bf17637(var1[var5])) {
            throw new IllegalStateException();
         }
      }

      if (this.__f_b_a83dd0ccbffe == 1) {
         for(int var8 = 0; var8 < this.__f_a_1be31765b9ea.length; ++var8) {
            float var6 = 0.0F;

            for(int var7 = 0; var7 < var1.length; ++var7) {
               var6 += (float)((short)var1[var7].__f_a_1be31765b9ea[var8] & 255) * var3[var7];
            }

            var6 += (float)(var2.__f_a_1be31765b9ea[var8] & 255) * var4;
            this.__f_a_1be31765b9ea[var8] = (byte)G3DUtils.__m_a_cabccf1c645f((int)(var6 + 0.5F), 0, 255);
         }
      }
   }
}
