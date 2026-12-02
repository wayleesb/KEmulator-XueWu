package javax.microedition.m3g;

import javax.microedition.lcdui.Image;

public class Image2D extends Object3D {
   public static final int ALPHA = 96;
   public static final int LUMINANCE = 97;
   public static final int LUMINANCE_ALPHA = 98;
   public static final int RGB = 99;
   public static final int RGBA = 100;
   private int __f_b_a83dd0ccbffe;
   private int __f_c_a83dd0ccbffe;
   private int __f_d_a83dd0ccbffe;
   private byte[] __f_a_1be31765b9ea;
   private boolean __f_a_bbeebd879e1d;
   private static byte[] __f_b_1be31765b9ea;

   public Image2D(int var1, Object var2) {
      if (var2 == null) {
         throw new NullPointerException();
      } else if (!__m_a_9a6ad9dfe596(var1)) {
         throw new IllegalArgumentException();
      } else if (var2 instanceof Image) {
         Image var3 = (Image)var2;
         this.__f_c_a83dd0ccbffe = var3.getWidth();
         this.__f_d_a83dd0ccbffe = var3.getHeight();
         this.__f_a_bbeebd879e1d = false;
         this.__f_b_a83dd0ccbffe = var1;
         this.__f_a_1be31765b9ea = __m_a_5b989831c0d7(var1, var3.getImpl().getData(), var3.isMutable());
      } else {
         throw new IllegalArgumentException();
      }
   }

   public Image2D(int var1, int var2, int var3, byte[] var4) {
      if (var4 == null) {
         throw new NullPointerException();
      } else if (var2 > 0 && var3 > 0 && __m_a_9a6ad9dfe596(var1)) {
         int var5 = var2 * var3 * __m_a_0f7a48eca20d(var1);
         if (var4.length < var5) {
            throw new IllegalArgumentException();
         } else {
            this.__f_c_a83dd0ccbffe = var2;
            this.__f_d_a83dd0ccbffe = var3;
            this.__f_a_bbeebd879e1d = false;
            this.__f_b_a83dd0ccbffe = var1;
            this.__f_a_1be31765b9ea = new byte[var5];
            System.arraycopy(var4, 0, this.__f_a_1be31765b9ea, 0, var5);
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   public Image2D(int var1, int var2, int var3, byte[] var4, byte[] var5) {
      if (var4 != null && var5 != null) {
         int var6 = var2 * var3;
         if (var2 > 0 && var3 > 0 && __m_a_9a6ad9dfe596(var1) && var4.length >= var6) {
            int var7 = __m_a_0f7a48eca20d(var1);
            if (var5.length < 256 * var7 && var5.length % var7 != 0) {
               throw new IllegalArgumentException();
            } else {
               this.__f_c_a83dd0ccbffe = var2;
               this.__f_d_a83dd0ccbffe = var3;
               this.__f_a_bbeebd879e1d = false;
               this.__f_b_a83dd0ccbffe = var1;
               this.__f_a_1be31765b9ea = new byte[var6 * var7];

               for(int var8 = 0; var8 < var6; ++var8) {
                  System.arraycopy(var5, (var4[var8] & 255) * var7, this.__f_a_1be31765b9ea, var8 * var7, var7);
               }
            }
         } else {
            throw new IllegalArgumentException();
         }
      } else {
         throw new NullPointerException();
      }
   }

   public Image2D(int var1, int var2, int var3) {
      if (var2 > 0 && var3 > 0 && __m_a_9a6ad9dfe596(var1)) {
         this.__f_c_a83dd0ccbffe = var2;
         this.__f_d_a83dd0ccbffe = var3;
         this.__f_a_bbeebd879e1d = true;
         this.__f_b_a83dd0ccbffe = var1;
         int var4 = var2 * __m_a_0f7a48eca20d(var1);
         this.__f_a_1be31765b9ea = new byte[var4 * var3];
         if (__f_b_1be31765b9ea == null || __f_b_1be31765b9ea.length < var4) {
            __f_b_1be31765b9ea = new byte[var4];

            for(int var5 = var4 - 1; var5 >= 0; --var5) {
               __f_b_1be31765b9ea[var5] = -1;
            }
         }

         for(int var6 = 0; var6 < var3; ++var6) {
            System.arraycopy(__f_b_1be31765b9ea, 0, this.__f_a_1be31765b9ea, var6 * var4, var4);
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   public void set(int var1, int var2, int var3, int var4, byte[] var5) {
      if (var5 == null) {
         throw new NullPointerException();
      } else if (this.__f_a_bbeebd879e1d
         && var1 >= 0
         && var2 >= 0
         && var3 > 0
         && var4 > 0
         && var1 + var3 <= this.__f_c_a83dd0ccbffe
         && var2 + var4 <= this.__f_d_a83dd0ccbffe) {
         int var6 = this.getBpp();
         if (var5.length < var3 * var4 * var6) {
            throw new IllegalArgumentException();
         } else {
            for(int var7 = 0; var7 < var4; ++var7) {
               System.arraycopy(var5, var7 * var3 * var6, this.__f_a_1be31765b9ea, ((var2 + var7) * this.__f_c_a83dd0ccbffe + var1) * var6, var3 * var6);
            }
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   public boolean isMutable() {
      return this.__f_a_bbeebd879e1d;
   }

   public int getFormat() {
      return this.__f_b_a83dd0ccbffe;
   }

   public int getWidth() {
      return this.__f_c_a83dd0ccbffe;
   }

   public int getHeight() {
      return this.__f_d_a83dd0ccbffe;
   }

   public int getBpp() {
      return __m_a_0f7a48eca20d(this.__f_b_a83dd0ccbffe);
   }

   private static int __m_a_0f7a48eca20d(int var0) {
      switch(var0) {
         case 96:
         case 97:
            return 1;
         case 98:
            return 2;
         case 99:
            return 3;
         case 100:
            return 4;
         default:
            throw new IllegalArgumentException();
      }
   }

   private static boolean __m_a_9a6ad9dfe596(int var0) {
      return var0 >= 96 && var0 <= 100;
   }

   public final byte[] getImageData() {
      return this.__f_a_1be31765b9ea;
   }

   private static byte[] __m_a_5b989831c0d7(int var0, int[] var1, boolean var2) {
      byte[] var3 = null;
      int var4 = var1.length;
      if (var2) {
         switch(var0) {
            case 96:
            case 97:
               var3 = new byte[var4];

               for(int var8 = var4 - 1; var8 >= 0; --var8) {
                  var3[var8] = (byte)(((var1[var8] >> 16 & 0xFF) + (var1[var8] >> 8 & 0xFF) + (var1[var8] & 0xFF)) / 3 & 0xFF);
               }
               break;
            case 98:
               var3 = new byte[var4 * 2];

               for(int var7 = var4 - 1; var7 >= 0; --var7) {
                  var3[var7 * 2] = (byte)(((var1[var7] >> 16 & 0xFF) + (var1[var7] >> 8 & 0xFF) + (var1[var7] & 0xFF)) / 3 & 0xFF);
                  var3[var7 * 2 + 1] = -1;
               }
               break;
            case 99:
               var3 = new byte[var4 * 3];

               for(int var6 = var4 - 1; var6 >= 0; --var6) {
                  var3[var6 * 3] = (byte)(var1[var6] >> 16 & 0xFF);
                  var3[var6 * 3 + 1] = (byte)(var1[var6] >> 8 & 0xFF);
                  var3[var6 * 3 + 2] = (byte)(var1[var6] & 0xFF);
               }
               break;
            case 100:
               var3 = new byte[var4 * 4];

               for(int var5 = var4 - 1; var5 >= 0; --var5) {
                  var3[var5 * 4] = (byte)(var1[var5] >> 16 & 0xFF);
                  var3[var5 * 4 + 1] = (byte)(var1[var5] >> 8 & 0xFF);
                  var3[var5 * 4 + 2] = (byte)(var1[var5] & 0xFF);
                  var3[var5 * 4 + 3] = -1;
               }
         }
      } else {
         switch(var0) {
            case 96:
               var3 = new byte[var4];

               for(int var13 = var4 - 1; var13 >= 0; --var13) {
                  var3[var13] = (byte)(var1[var13] >> 24 & 0xFF);
               }
               break;
            case 97:
               var3 = new byte[var4];

               for(int var12 = var4 - 1; var12 >= 0; --var12) {
                  var3[var12] = (byte)(((var1[var12] >> 16 & 0xFF) + (var1[var12] >> 8 & 0xFF) + (var1[var12] & 0xFF)) / 3 & 0xFF);
               }
               break;
            case 98:
               var3 = new byte[var4 * 2];

               for(int var11 = var4 - 1; var11 >= 0; --var11) {
                  var3[var11 * 2] = (byte)(((var1[var11] >> 16 & 0xFF) + (var1[var11] >> 8 & 0xFF) + (var1[var11] & 0xFF)) / 3 & 0xFF);
                  var3[var11 * 2 + 1] = (byte)(var1[var11] >> 24 & 0xFF);
               }
               break;
            case 99:
               var3 = new byte[var4 * 3];

               for(int var10 = var4 - 1; var10 >= 0; --var10) {
                  var3[var10 * 3] = (byte)(var1[var10] >> 16 & 0xFF);
                  var3[var10 * 3 + 1] = (byte)(var1[var10] >> 8 & 0xFF);
                  var3[var10 * 3 + 2] = (byte)(var1[var10] & 0xFF);
               }
               break;
            case 100:
               var3 = new byte[var4 * 4];

               for(int var9 = var4 - 1; var9 >= 0; --var9) {
                  var3[var9 * 4] = (byte)(var1[var9] >> 16 & 0xFF);
                  var3[var9 * 4 + 1] = (byte)(var1[var9] >> 8 & 0xFF);
                  var3[var9 * 4 + 2] = (byte)(var1[var9] & 0xFF);
                  var3[var9 * 4 + 3] = (byte)(var1[var9] >> 24 & 0xFF);
               }
         }
      }

      return var3;
   }

   protected Object3D duplicateObject() {
      Image2D var1;
      (var1 = (Image2D)super.duplicateObject()).__f_a_1be31765b9ea = (byte[])this.__f_a_1be31765b9ea.clone();
      return var1;
   }
}
