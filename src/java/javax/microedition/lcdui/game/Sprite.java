package javax.microedition.lcdui.game;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class Sprite extends Layer {
   public static final int TRANS_NONE = 0;
   public static final int TRANS_ROT90 = 5;
   public static final int TRANS_ROT180 = 3;
   public static final int TRANS_ROT270 = 6;
   public static final int TRANS_MIRROR = 2;
   public static final int TRANS_MIRROR_ROT90 = 7;
   public static final int TRANS_MIRROR_ROT180 = 1;
   public static final int TRANS_MIRROR_ROT270 = 4;
   Image __f_a_53eb68498d4b;
   int __f_a_a83dd0ccbffe;
   int[] __f_a_28f5b604679c;
   int[] __f_b_28f5b604679c;
   int __f_b_a83dd0ccbffe;
   int __f_c_a83dd0ccbffe;
   int[] __f_c_28f5b604679c;
   private int __f_s_a83dd0ccbffe;
   private boolean __f_b_bbeebd879e1d;
   int __f_d_a83dd0ccbffe;
   int __f_e_a83dd0ccbffe;
   int __f_f_a83dd0ccbffe;
   int __f_g_a83dd0ccbffe;
   int __f_h_a83dd0ccbffe;
   int __f_i_a83dd0ccbffe;
   int __f_j_a83dd0ccbffe;
   int __f_k_a83dd0ccbffe;
   int __f_l_a83dd0ccbffe;
   int __f_m_a83dd0ccbffe;
   int __f_n_a83dd0ccbffe;

   public Sprite(Image var1) {
      super(var1.getWidth(), var1.getHeight());
      this.__m_a_98c8c546b3df(var1, var1.getWidth(), var1.getHeight(), false);
      this.__m_a_da8c82d5d403();
      this.__m_c_d00df7729def(0);
   }

   public Sprite(Image var1, int var2, int var3) {
      super(var2, var3);
      if (var2 >= 1 && var3 >= 1 && var1.getWidth() % var2 == 0 && var1.getHeight() % var3 == 0) {
         this.__m_a_98c8c546b3df(var1, var2, var3, false);
         this.__m_a_da8c82d5d403();
         this.__m_c_d00df7729def(0);
      } else {
         throw new IllegalArgumentException();
      }
   }

   public Sprite(Sprite var1) {
      super(var1 != null ? var1.getWidth() : 0, var1 != null ? var1.getHeight() : 0);
      if (var1 == null) {
         throw new NullPointerException();
      } else {
         this.__f_a_53eb68498d4b = Image.createImage(var1.__f_a_53eb68498d4b);
         this.__f_a_a83dd0ccbffe = var1.__f_a_a83dd0ccbffe;
         this.__f_a_28f5b604679c = new int[this.__f_a_a83dd0ccbffe];
         this.__f_b_28f5b604679c = new int[this.__f_a_a83dd0ccbffe];
         System.arraycopy(var1.__f_a_28f5b604679c, 0, this.__f_a_28f5b604679c, 0, var1.getRawFrameCount());
         System.arraycopy(var1.__f_b_28f5b604679c, 0, this.__f_b_28f5b604679c, 0, var1.getRawFrameCount());
         super.__f_o_a83dd0ccbffe = var1.getX();
         super.__f_p_a83dd0ccbffe = var1.getY();
         this.__f_d_a83dd0ccbffe = var1.__f_d_a83dd0ccbffe;
         this.__f_e_a83dd0ccbffe = var1.__f_e_a83dd0ccbffe;
         this.__f_f_a83dd0ccbffe = var1.__f_f_a83dd0ccbffe;
         this.__f_g_a83dd0ccbffe = var1.__f_g_a83dd0ccbffe;
         this.__f_h_a83dd0ccbffe = var1.__f_h_a83dd0ccbffe;
         this.__f_i_a83dd0ccbffe = var1.__f_i_a83dd0ccbffe;
         this.__f_b_a83dd0ccbffe = var1.__f_b_a83dd0ccbffe;
         this.__f_c_a83dd0ccbffe = var1.__f_c_a83dd0ccbffe;
         this.__m_c_d00df7729def(var1.__f_j_a83dd0ccbffe);
         this.setVisible(var1.isVisible());
         this.__f_c_28f5b604679c = new int[var1.getFrameSequenceLength()];
         this.setFrameSequence(var1.__f_c_28f5b604679c);
         this.setFrame(var1.getFrame());
         this.setRefPixelPosition(var1.getRefPixelX(), var1.getRefPixelY());
      }
   }

   public void defineReferencePixel(int var1, int var2) {
      this.__f_d_a83dd0ccbffe = var1;
      this.__f_e_a83dd0ccbffe = var2;
   }

   public void setRefPixelPosition(int var1, int var2) {
      super.__f_o_a83dd0ccbffe = var1 - this.__m_a_cabccf1c645f(this.__f_d_a83dd0ccbffe, this.__f_e_a83dd0ccbffe, this.__f_j_a83dd0ccbffe);
      super.__f_p_a83dd0ccbffe = var2 - this.__m_b_cabccf1c645f(this.__f_d_a83dd0ccbffe, this.__f_e_a83dd0ccbffe, this.__f_j_a83dd0ccbffe);
   }

   public int getRefPixelX() {
      return super.__f_o_a83dd0ccbffe + this.__m_a_cabccf1c645f(this.__f_d_a83dd0ccbffe, this.__f_e_a83dd0ccbffe, this.__f_j_a83dd0ccbffe);
   }

   public int getRefPixelY() {
      return super.__f_p_a83dd0ccbffe + this.__m_b_cabccf1c645f(this.__f_d_a83dd0ccbffe, this.__f_e_a83dd0ccbffe, this.__f_j_a83dd0ccbffe);
   }

   public void setFrame(int var1) {
      if (var1 >= 0 && var1 < this.__f_c_28f5b604679c.length) {
         this.__f_s_a83dd0ccbffe = var1;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public final int getFrame() {
      return this.__f_s_a83dd0ccbffe;
   }

   public int getRawFrameCount() {
      return this.__f_a_a83dd0ccbffe;
   }

   public int getFrameSequenceLength() {
      return this.__f_c_28f5b604679c.length;
   }

   public void nextFrame() {
      this.__f_s_a83dd0ccbffe = (this.__f_s_a83dd0ccbffe + 1) % this.__f_c_28f5b604679c.length;
   }

   public void prevFrame() {
      Sprite var10000;
      int var10001;
      if (this.__f_s_a83dd0ccbffe == 0) {
         var10000 = this;
         var10001 = this.__f_c_28f5b604679c.length;
      } else {
         var10000 = this;
         var10001 = this.__f_s_a83dd0ccbffe;
      }

      var10000.__f_s_a83dd0ccbffe = var10001 - 1;
   }

   public final void paint(Graphics var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else {
         if (super.__f_a_bbeebd879e1d) {
            var1.drawRegion(
               this.__f_a_53eb68498d4b,
               this.__f_a_28f5b604679c[this.__f_c_28f5b604679c[this.__f_s_a83dd0ccbffe]],
               this.__f_b_28f5b604679c[this.__f_c_28f5b604679c[this.__f_s_a83dd0ccbffe]],
               this.__f_b_a83dd0ccbffe,
               this.__f_c_a83dd0ccbffe,
               this.__f_j_a83dd0ccbffe,
               super.__f_o_a83dd0ccbffe,
               super.__f_p_a83dd0ccbffe,
               20
            );
         }
      }
   }

   public void setFrameSequence(int[] var1) {
      if (var1 == null) {
         this.__f_s_a83dd0ccbffe = 0;
         this.__f_b_bbeebd879e1d = false;
         this.__f_c_28f5b604679c = new int[this.__f_a_a83dd0ccbffe];
         int var3 = 0;

         while(var3 < this.__f_a_a83dd0ccbffe) {
            this.__f_c_28f5b604679c[var3] = var3++;
         }
      } else if (var1.length < 1) {
         throw new IllegalArgumentException();
      } else {
         for(int var2 = 0; var2 < var1.length; ++var2) {
            if (var1[var2] < 0 || var1[var2] >= this.__f_a_a83dd0ccbffe) {
               throw new ArrayIndexOutOfBoundsException();
            }
         }

         this.__f_b_bbeebd879e1d = true;
         this.__f_c_28f5b604679c = new int[var1.length];
         System.arraycopy(var1, 0, this.__f_c_28f5b604679c, 0, var1.length);
         this.__f_s_a83dd0ccbffe = 0;
      }
   }

   public void setImage(Image var1, int var2, int var3) {
      if (var2 >= 1 && var3 >= 1 && var1.getWidth() % var2 == 0 && var1.getHeight() % var3 == 0) {
         int var4 = var1.getWidth() / var2 * (var1.getHeight() / var3);
         boolean var5 = true;
         if (var4 < this.__f_a_a83dd0ccbffe) {
            var5 = false;
            this.__f_b_bbeebd879e1d = false;
         }

         if (this.__f_b_a83dd0ccbffe == var2 && this.__f_c_a83dd0ccbffe == var3) {
            this.__m_a_98c8c546b3df(var1, var2, var3, var5);
         } else {
            int var6 = super.__f_o_a83dd0ccbffe + this.__m_a_cabccf1c645f(this.__f_d_a83dd0ccbffe, this.__f_e_a83dd0ccbffe, this.__f_j_a83dd0ccbffe);
            int var7 = super.__f_p_a83dd0ccbffe + this.__m_b_cabccf1c645f(this.__f_d_a83dd0ccbffe, this.__f_e_a83dd0ccbffe, this.__f_j_a83dd0ccbffe);
            this.__m_a_d00df7729def(var2);
            this.__m_b_d00df7729def(var3);
            this.__m_a_98c8c546b3df(var1, var2, var3, var5);
            this.__m_a_da8c82d5d403();
            super.__f_o_a83dd0ccbffe = var6 - this.__m_a_cabccf1c645f(this.__f_d_a83dd0ccbffe, this.__f_e_a83dd0ccbffe, this.__f_j_a83dd0ccbffe);
            super.__f_p_a83dd0ccbffe = var7 - this.__m_b_cabccf1c645f(this.__f_d_a83dd0ccbffe, this.__f_e_a83dd0ccbffe, this.__f_j_a83dd0ccbffe);
            this.__m_d_d00df7729def(this.__f_j_a83dd0ccbffe);
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   public void defineCollisionRectangle(int var1, int var2, int var3, int var4) {
      if (var3 >= 0 && var4 >= 0) {
         this.__f_f_a83dd0ccbffe = var1;
         this.__f_g_a83dd0ccbffe = var2;
         this.__f_h_a83dd0ccbffe = var3;
         this.__f_i_a83dd0ccbffe = var4;
         this.__m_c_d00df7729def(this.__f_j_a83dd0ccbffe);
      } else {
         throw new IllegalArgumentException();
      }
   }

   public void setTransform(int var1) {
      this.__m_c_d00df7729def(var1);
   }

   public final boolean collidesWith(Sprite var1, boolean var2) {
      if (var1.__f_a_bbeebd879e1d && super.__f_a_bbeebd879e1d) {
         int var3 = var1.__f_o_a83dd0ccbffe + var1.__f_k_a83dd0ccbffe;
         int var4 = var1.__f_p_a83dd0ccbffe + var1.__f_l_a83dd0ccbffe;
         int var5 = var3 + var1.__f_m_a83dd0ccbffe;
         int var6 = var4 + var1.__f_n_a83dd0ccbffe;
         int var7 = super.__f_o_a83dd0ccbffe + this.__f_k_a83dd0ccbffe;
         int var8 = super.__f_p_a83dd0ccbffe + this.__f_l_a83dd0ccbffe;
         int var9 = var7 + this.__f_m_a83dd0ccbffe;
         int var10 = var8 + this.__f_n_a83dd0ccbffe;
         if (!__m_a_4084d9392bdd(var3, var4, var5, var6, var7, var8, var9, var10)) {
            return false;
         } else if (var2) {
            if (this.__f_k_a83dd0ccbffe < 0) {
               var7 = super.__f_o_a83dd0ccbffe;
            }

            if (this.__f_l_a83dd0ccbffe < 0) {
               var8 = super.__f_p_a83dd0ccbffe;
            }

            if (this.__f_k_a83dd0ccbffe + this.__f_m_a83dd0ccbffe > super.__f_q_a83dd0ccbffe) {
               var9 = super.__f_o_a83dd0ccbffe + super.__f_q_a83dd0ccbffe;
            }

            if (this.__f_l_a83dd0ccbffe + this.__f_n_a83dd0ccbffe > super.__f_r_a83dd0ccbffe) {
               var10 = super.__f_p_a83dd0ccbffe + super.__f_r_a83dd0ccbffe;
            }

            if (var1.__f_k_a83dd0ccbffe < 0) {
               var3 = var1.__f_o_a83dd0ccbffe;
            }

            if (var1.__f_l_a83dd0ccbffe < 0) {
               var4 = var1.__f_p_a83dd0ccbffe;
            }

            if (var1.__f_k_a83dd0ccbffe + var1.__f_m_a83dd0ccbffe > var1.__f_q_a83dd0ccbffe) {
               var5 = var1.__f_o_a83dd0ccbffe + var1.__f_q_a83dd0ccbffe;
            }

            if (var1.__f_l_a83dd0ccbffe + var1.__f_n_a83dd0ccbffe > var1.__f_r_a83dd0ccbffe) {
               var6 = var1.__f_p_a83dd0ccbffe + var1.__f_r_a83dd0ccbffe;
            }

            if (!__m_a_4084d9392bdd(var3, var4, var5, var6, var7, var8, var9, var10)) {
               return false;
            } else {
               int var11 = var7 < var3 ? var3 : var7;
               int var12 = var8 < var4 ? var4 : var8;
               int var13 = var9 < var5 ? var9 : var5;
               int var14 = var10 < var6 ? var10 : var6;
               int var15 = Math.abs(var13 - var11);
               int var16 = Math.abs(var14 - var12);
               int var17 = this.__m_a_7f61ff130576(var11, var12, var13, var14);
               int var18 = this.__m_b_7f61ff130576(var11, var12, var13, var14);
               int var19 = var1.__m_a_7f61ff130576(var11, var12, var13, var14);
               int var20 = var1.__m_b_7f61ff130576(var11, var12, var13, var14);
               return __m_a_3689eace6957(
                  var17, var18, var19, var20, this.__f_a_53eb68498d4b, this.__f_j_a83dd0ccbffe, var1.__f_a_53eb68498d4b, var1.__f_j_a83dd0ccbffe, var15, var16
               );
            }
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   public final boolean collidesWith(TiledLayer var1, boolean var2) {
      if (var1.__f_a_bbeebd879e1d && super.__f_a_bbeebd879e1d) {
         int var3 = var1.__f_o_a83dd0ccbffe;
         int var4 = var1.__f_p_a83dd0ccbffe;
         int var5 = var3 + var1.__f_q_a83dd0ccbffe;
         int var6 = var4 + var1.__f_r_a83dd0ccbffe;
         int var7 = var1.getCellWidth();
         int var8 = var1.getCellHeight();
         int var9 = super.__f_o_a83dd0ccbffe + this.__f_k_a83dd0ccbffe;
         int var10 = super.__f_p_a83dd0ccbffe + this.__f_l_a83dd0ccbffe;
         int var11 = var9 + this.__f_m_a83dd0ccbffe;
         int var12 = var10 + this.__f_n_a83dd0ccbffe;
         int var13 = var1.getColumns();
         int var14 = var1.getRows();
         if (!__m_a_4084d9392bdd(var3, var4, var5, var6, var9, var10, var11, var12)) {
            return false;
         } else {
            int var15 = var9 <= var3 ? 0 : (var9 - var3) / var7;
            int var17 = var10 <= var4 ? 0 : (var10 - var4) / var8;
            int var16 = var11 < var5 ? (var11 - 1 - var3) / var7 : var13 - 1;
            int var18 = var12 < var6 ? (var12 - 1 - var4) / var8 : var14 - 1;
            if (!var2) {
               for(int var40 = var17; var40 <= var18; ++var40) {
                  for(int var41 = var15; var41 <= var16; ++var41) {
                     if (var1.getCell(var41, var40) != 0) {
                        return true;
                     }
                  }
               }

               return false;
            } else {
               if (this.__f_k_a83dd0ccbffe < 0) {
                  var9 = super.__f_o_a83dd0ccbffe;
               }

               if (this.__f_l_a83dd0ccbffe < 0) {
                  var10 = super.__f_p_a83dd0ccbffe;
               }

               if (this.__f_k_a83dd0ccbffe + this.__f_m_a83dd0ccbffe > super.__f_q_a83dd0ccbffe) {
                  var11 = super.__f_o_a83dd0ccbffe + super.__f_q_a83dd0ccbffe;
               }

               if (this.__f_l_a83dd0ccbffe + this.__f_n_a83dd0ccbffe > super.__f_r_a83dd0ccbffe) {
                  var12 = super.__f_p_a83dd0ccbffe + super.__f_r_a83dd0ccbffe;
               }

               if (!__m_a_4084d9392bdd(var3, var4, var5, var6, var9, var10, var11, var12)) {
                  return false;
               } else {
                  var15 = var9 <= var3 ? 0 : (var9 - var3) / var7;
                  var17 = var10 <= var4 ? 0 : (var10 - var4) / var8;
                  var16 = var11 < var5 ? (var11 - 1 - var3) / var7 : var13 - 1;
                  var18 = var12 < var6 ? (var12 - 1 - var4) / var8 : var14 - 1;
                  int var19;
                  int var20 = (var19 = var17 * var8 + var4) + var8;

                  for(int var22 = var17; var22 <= var18; var20 += var8) {
                     int var23;
                     int var24 = (var23 = var15 * var7 + var3) + var7;

                     for(int var25 = var15; var25 <= var16; var24 += var7) {
                        int var21;
                        if ((var21 = var1.getCell(var25, var22)) != 0) {
                           int var26 = var9 < var23 ? var23 : var9;
                           int var27 = var10 < var19 ? var19 : var10;
                           int var28 = var11 < var24 ? var11 : var24;
                           int var29 = var12 < var20 ? var12 : var20;
                           if (var26 > var28) {
                              int var30 = var28;
                              var28 = var26;
                              var26 = var30;
                           }

                           if (var27 > var29) {
                              int var42 = var29;
                              var29 = var27;
                              var27 = var42;
                           }

                           int var43 = var28 - var26;
                           int var31 = var29 - var27;
                           int var32 = this.__m_a_7f61ff130576(var26, var27, var28, var29);
                           int var33 = this.__m_b_7f61ff130576(var26, var27, var28, var29);
                           int var34 = var1.__f_a_28f5b604679c[var21] + (var26 - var23);
                           int var35 = var1.__f_b_28f5b604679c[var21] + (var27 - var19);
                           if (__m_a_3689eace6957(
                              var32, var33, var34, var35, this.__f_a_53eb68498d4b, this.__f_j_a83dd0ccbffe, var1.__f_a_53eb68498d4b, 0, var43, var31
                           )) {
                              return true;
                           }
                        }

                        ++var25;
                        var23 += var7;
                     }

                     ++var22;
                     var19 += var8;
                  }

                  return false;
               }
            }
         }
      } else {
         return false;
      }
   }

   public final boolean collidesWith(Image var1, int var2, int var3, boolean var4) {
      if (!super.__f_a_bbeebd879e1d) {
         return false;
      } else {
         int var7 = var2 + var1.getWidth();
         int var8 = var3 + var1.getHeight();
         int var9 = super.__f_o_a83dd0ccbffe + this.__f_k_a83dd0ccbffe;
         int var10 = super.__f_p_a83dd0ccbffe + this.__f_l_a83dd0ccbffe;
         int var11 = var9 + this.__f_m_a83dd0ccbffe;
         int var12 = var10 + this.__f_n_a83dd0ccbffe;
         if (__m_a_4084d9392bdd(var2, var3, var7, var8, var9, var10, var11, var12)) {
            if (var4) {
               if (this.__f_k_a83dd0ccbffe < 0) {
                  var9 = super.__f_o_a83dd0ccbffe;
               }

               if (this.__f_l_a83dd0ccbffe < 0) {
                  var10 = super.__f_p_a83dd0ccbffe;
               }

               if (this.__f_k_a83dd0ccbffe + this.__f_m_a83dd0ccbffe > super.__f_q_a83dd0ccbffe) {
                  var11 = super.__f_o_a83dd0ccbffe + super.__f_q_a83dd0ccbffe;
               }

               if (this.__f_l_a83dd0ccbffe + this.__f_n_a83dd0ccbffe > super.__f_r_a83dd0ccbffe) {
                  var12 = super.__f_p_a83dd0ccbffe + super.__f_r_a83dd0ccbffe;
               }

               if (!__m_a_4084d9392bdd(var2, var3, var7, var8, var9, var10, var11, var12)) {
                  return false;
               } else {
                  int var13 = var9 < var2 ? var2 : var9;
                  int var14 = var10 < var3 ? var3 : var10;
                  int var15 = var11 < var7 ? var11 : var7;
                  int var16 = var12 < var8 ? var12 : var8;
                  int var17 = Math.abs(var15 - var13);
                  int var18 = Math.abs(var16 - var14);
                  int var19 = this.__m_a_7f61ff130576(var13, var14, var15, var16);
                  int var20 = this.__m_b_7f61ff130576(var13, var14, var15, var16);
                  int var21 = var13 - var2;
                  int var22 = var14 - var3;
                  return __m_a_3689eace6957(var19, var20, var21, var22, this.__f_a_53eb68498d4b, this.__f_j_a83dd0ccbffe, var1, 0, var17, var18);
               }
            } else {
               return true;
            }
         } else {
            return false;
         }
      }
   }

   private void __m_a_98c8c546b3df(Image var1, int var2, int var3, boolean var4) {
      int var5 = var1.getWidth();
      int var6 = var1.getHeight();
      int var7 = var5 / var2;
      int var8 = var6 / var3;
      this.__f_a_53eb68498d4b = var1;
      this.__f_b_a83dd0ccbffe = var2;
      this.__f_c_a83dd0ccbffe = var3;
      this.__f_a_a83dd0ccbffe = var7 * var8;
      this.__f_a_28f5b604679c = new int[this.__f_a_a83dd0ccbffe];
      this.__f_b_28f5b604679c = new int[this.__f_a_a83dd0ccbffe];
      if (!var4) {
         this.__f_s_a83dd0ccbffe = 0;
      }

      if (!this.__f_b_bbeebd879e1d) {
         this.__f_c_28f5b604679c = new int[this.__f_a_a83dd0ccbffe];
      }

      int var9 = 0;
      int var10000 = 0;

      while(true) {
         int var10 = var10000;
         if (var10000 >= var6) {
            return;
         }

         var10000 = 0;

         while(true) {
            int var11 = var10000;
            if (var10000 >= var5) {
               var10000 = var10 + var3;
               break;
            }

            this.__f_a_28f5b604679c[var9] = var11;
            this.__f_b_28f5b604679c[var9] = var10;
            if (!this.__f_b_bbeebd879e1d) {
               this.__f_c_28f5b604679c[var9] = var9;
            }

            ++var9;
            var10000 = var11 + var2;
         }
      }
   }

   private void __m_a_da8c82d5d403() {
      this.__f_f_a83dd0ccbffe = 0;
      this.__f_g_a83dd0ccbffe = 0;
      this.__f_h_a83dd0ccbffe = super.__f_q_a83dd0ccbffe;
      this.__f_i_a83dd0ccbffe = super.__f_r_a83dd0ccbffe;
   }

   private static boolean __m_a_4084d9392bdd(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      return var4 < var2 && var5 < var3 && var6 > var0 && var7 > var1;
   }

   private static boolean __m_a_3689eace6957(int var0, int var1, int var2, int var3, Image var4, int var5, Image var6, int var7, int var8, int var9) {
      int var16;
      int[] var17 = new int[var16 = var9 * var8];
      int[] var18 = new int[var16];
      int var10;
      int var11;
      int var12;
      Image var25;
      int[] var10001;
      byte var10002;
      int var10003;
      int var10004;
      int var10005;
      int var10006;
      int var10007;
      if (0 != (var5 & 4)) {
         int var10000;
         if (0 != (var5 & 1)) {
            var11 = -var9;
            var10000 = var16 - var9;
         } else {
            var11 = var9;
            var10000 = 0;
         }

         var10 = var10000;
         if (0 != (var5 & 2)) {
            var12 = -1;
            var10 += var9 - 1;
         } else {
            var12 = 1;
         }

         var25 = var4;
         var10001 = var17;
         var10002 = 0;
         var10003 = var9;
         var10004 = var0;
         var10005 = var1;
         var10006 = var9;
         var10007 = var8;
      } else {
         int var26;
         if (0 != (var5 & 1)) {
            var10 = var16 - var8;
            var26 = -var8;
         } else {
            var10 = 0;
            var26 = var8;
         }

         var12 = var26;
         if (0 != (var5 & 2)) {
            var11 = -1;
            var10 += var8 - 1;
         } else {
            var11 = 1;
         }

         var25 = var4;
         var10001 = var17;
         var10002 = 0;
         var10003 = var8;
         var10004 = var0;
         var10005 = var1;
         var10006 = var8;
         var10007 = var9;
      }

      var25.getRGB(var10001, var10002, var10003, var10004, var10005, var10006, var10007);
      int var13;
      int var14;
      int var15;
      if (0 != (var7 & 4)) {
         int var27;
         if (0 != (var7 & 1)) {
            var14 = -var9;
            var27 = var16 - var9;
         } else {
            var14 = var9;
            var27 = 0;
         }

         var13 = var27;
         if (0 != (var7 & 2)) {
            var15 = -1;
            var13 += var9 - 1;
         } else {
            var15 = 1;
         }

         var25 = var6;
         var10001 = var18;
         var10002 = 0;
         var10003 = var9;
         var10004 = var2;
         var10005 = var3;
         var10006 = var9;
         var10007 = var8;
      } else {
         int var29;
         if (0 != (var7 & 1)) {
            var13 = var16 - var8;
            var29 = -var8;
         } else {
            var13 = 0;
            var29 = var8;
         }

         var15 = var29;
         if (0 != (var7 & 2)) {
            var14 = -1;
            var13 += var8 - 1;
         } else {
            var14 = 1;
         }

         var25 = var6;
         var10001 = var18;
         var10002 = 0;
         var10003 = var8;
         var10004 = var2;
         var10005 = var3;
         var10006 = var8;
         var10007 = var9;
      }

      var25.getRGB(var10001, var10002, var10003, var10004, var10005, var10006, var10007);
      int var23 = 0;
      int var21 = var10;

      for(int var22 = var13; var23 < var9; ++var23) {
         int var24 = 0;
         int var19 = var21;

         for(int var20 = var22; var24 < var8; ++var24) {
            if ((var17[var19] & 0xFF000000) != 0 && (var18[var20] & 0xFF000000) != 0) {
               return true;
            }

            var19 += var11;
            var20 += var14;
         }

         var21 += var12;
         var22 += var15;
      }

      return false;
   }

   private int __m_a_7f61ff130576(int var1, int var2, int var3, int var4) {
      int var5 = 0;
      int var10000;
      int var10001;
      switch(this.__f_j_a83dd0ccbffe) {
         case 0:
         case 1:
            var10000 = var1;
            var10001 = super.__f_o_a83dd0ccbffe;
            break;
         case 2:
         case 3:
            var10000 = super.__f_o_a83dd0ccbffe + super.__f_q_a83dd0ccbffe;
            var10001 = var3;
            break;
         case 4:
         case 5:
            var10000 = var2;
            var10001 = super.__f_p_a83dd0ccbffe;
            break;
         case 6:
         case 7:
            var10000 = super.__f_p_a83dd0ccbffe + super.__f_r_a83dd0ccbffe;
            var10001 = var4;
            break;
         default:
            int var8;
            return var8 = var5 + this.__f_a_28f5b604679c[this.__f_c_28f5b604679c[this.__f_s_a83dd0ccbffe]];
      }

      var5 = var10000 - var10001;
      int var6;
      return var6 = var5 + this.__f_a_28f5b604679c[this.__f_c_28f5b604679c[this.__f_s_a83dd0ccbffe]];
   }

   private int __m_b_7f61ff130576(int var1, int var2, int var3, int var4) {
      int var5 = 0;
      int var10000;
      int var10001;
      switch(this.__f_j_a83dd0ccbffe) {
         case 0:
         case 2:
            var10000 = var2;
            var10001 = super.__f_p_a83dd0ccbffe;
            break;
         case 1:
         case 3:
            var10000 = super.__f_p_a83dd0ccbffe + super.__f_r_a83dd0ccbffe;
            var10001 = var4;
            break;
         case 4:
         case 6:
            var10000 = var1;
            var10001 = super.__f_o_a83dd0ccbffe;
            break;
         case 5:
         case 7:
            var10000 = super.__f_o_a83dd0ccbffe + super.__f_q_a83dd0ccbffe;
            var10001 = var3;
            break;
         default:
            int var8;
            return var8 = var5 + this.__f_b_28f5b604679c[this.__f_c_28f5b604679c[this.__f_s_a83dd0ccbffe]];
      }

      var5 = var10000 - var10001;
      int var6;
      return var6 = var5 + this.__f_b_28f5b604679c[this.__f_c_28f5b604679c[this.__f_s_a83dd0ccbffe]];
   }

   private void __m_c_d00df7729def(int var1) {
      super.__f_o_a83dd0ccbffe = super.__f_o_a83dd0ccbffe
         + this.__m_a_cabccf1c645f(this.__f_d_a83dd0ccbffe, this.__f_e_a83dd0ccbffe, this.__f_j_a83dd0ccbffe)
         - this.__m_a_cabccf1c645f(this.__f_d_a83dd0ccbffe, this.__f_e_a83dd0ccbffe, var1);
      super.__f_p_a83dd0ccbffe = super.__f_p_a83dd0ccbffe
         + this.__m_b_cabccf1c645f(this.__f_d_a83dd0ccbffe, this.__f_e_a83dd0ccbffe, this.__f_j_a83dd0ccbffe)
         - this.__m_b_cabccf1c645f(this.__f_d_a83dd0ccbffe, this.__f_e_a83dd0ccbffe, var1);
      this.__m_d_d00df7729def(var1);
      this.__f_j_a83dd0ccbffe = var1;
   }

   private void __m_d_d00df7729def(int var1) {
      switch(var1) {
         case 0:
            this.__f_k_a83dd0ccbffe = this.__f_f_a83dd0ccbffe;
            this.__f_l_a83dd0ccbffe = this.__f_g_a83dd0ccbffe;
            this.__f_m_a83dd0ccbffe = this.__f_h_a83dd0ccbffe;
            this.__f_n_a83dd0ccbffe = this.__f_i_a83dd0ccbffe;
            super.__f_q_a83dd0ccbffe = this.__f_b_a83dd0ccbffe;
            super.__f_r_a83dd0ccbffe = this.__f_c_a83dd0ccbffe;
            return;
         case 1:
            this.__f_l_a83dd0ccbffe = this.__f_c_a83dd0ccbffe - (this.__f_g_a83dd0ccbffe + this.__f_i_a83dd0ccbffe);
            this.__f_k_a83dd0ccbffe = this.__f_f_a83dd0ccbffe;
            this.__f_m_a83dd0ccbffe = this.__f_h_a83dd0ccbffe;
            this.__f_n_a83dd0ccbffe = this.__f_i_a83dd0ccbffe;
            super.__f_q_a83dd0ccbffe = this.__f_b_a83dd0ccbffe;
            super.__f_r_a83dd0ccbffe = this.__f_c_a83dd0ccbffe;
            return;
         case 2:
            this.__f_k_a83dd0ccbffe = this.__f_b_a83dd0ccbffe - (this.__f_f_a83dd0ccbffe + this.__f_h_a83dd0ccbffe);
            this.__f_l_a83dd0ccbffe = this.__f_g_a83dd0ccbffe;
            this.__f_m_a83dd0ccbffe = this.__f_h_a83dd0ccbffe;
            this.__f_n_a83dd0ccbffe = this.__f_i_a83dd0ccbffe;
            super.__f_q_a83dd0ccbffe = this.__f_b_a83dd0ccbffe;
            super.__f_r_a83dd0ccbffe = this.__f_c_a83dd0ccbffe;
            return;
         case 3:
            this.__f_k_a83dd0ccbffe = this.__f_b_a83dd0ccbffe - (this.__f_h_a83dd0ccbffe + this.__f_f_a83dd0ccbffe);
            this.__f_l_a83dd0ccbffe = this.__f_c_a83dd0ccbffe - (this.__f_i_a83dd0ccbffe + this.__f_g_a83dd0ccbffe);
            this.__f_m_a83dd0ccbffe = this.__f_h_a83dd0ccbffe;
            this.__f_n_a83dd0ccbffe = this.__f_i_a83dd0ccbffe;
            super.__f_q_a83dd0ccbffe = this.__f_b_a83dd0ccbffe;
            super.__f_r_a83dd0ccbffe = this.__f_c_a83dd0ccbffe;
            return;
         case 4:
            this.__f_l_a83dd0ccbffe = this.__f_f_a83dd0ccbffe;
            this.__f_k_a83dd0ccbffe = this.__f_g_a83dd0ccbffe;
            this.__f_n_a83dd0ccbffe = this.__f_h_a83dd0ccbffe;
            this.__f_m_a83dd0ccbffe = this.__f_i_a83dd0ccbffe;
            super.__f_q_a83dd0ccbffe = this.__f_c_a83dd0ccbffe;
            super.__f_r_a83dd0ccbffe = this.__f_b_a83dd0ccbffe;
            return;
         case 5:
            this.__f_k_a83dd0ccbffe = this.__f_c_a83dd0ccbffe - (this.__f_i_a83dd0ccbffe + this.__f_g_a83dd0ccbffe);
            this.__f_l_a83dd0ccbffe = this.__f_f_a83dd0ccbffe;
            this.__f_n_a83dd0ccbffe = this.__f_h_a83dd0ccbffe;
            this.__f_m_a83dd0ccbffe = this.__f_i_a83dd0ccbffe;
            super.__f_q_a83dd0ccbffe = this.__f_c_a83dd0ccbffe;
            super.__f_r_a83dd0ccbffe = this.__f_b_a83dd0ccbffe;
            return;
         case 6:
            this.__f_k_a83dd0ccbffe = this.__f_g_a83dd0ccbffe;
            this.__f_l_a83dd0ccbffe = this.__f_b_a83dd0ccbffe - (this.__f_h_a83dd0ccbffe + this.__f_f_a83dd0ccbffe);
            this.__f_n_a83dd0ccbffe = this.__f_h_a83dd0ccbffe;
            this.__f_m_a83dd0ccbffe = this.__f_i_a83dd0ccbffe;
            super.__f_q_a83dd0ccbffe = this.__f_c_a83dd0ccbffe;
            super.__f_r_a83dd0ccbffe = this.__f_b_a83dd0ccbffe;
            return;
         case 7:
            this.__f_k_a83dd0ccbffe = this.__f_c_a83dd0ccbffe - (this.__f_i_a83dd0ccbffe + this.__f_g_a83dd0ccbffe);
            this.__f_l_a83dd0ccbffe = this.__f_b_a83dd0ccbffe - (this.__f_h_a83dd0ccbffe + this.__f_f_a83dd0ccbffe);
            this.__f_n_a83dd0ccbffe = this.__f_h_a83dd0ccbffe;
            this.__f_m_a83dd0ccbffe = this.__f_i_a83dd0ccbffe;
            super.__f_q_a83dd0ccbffe = this.__f_c_a83dd0ccbffe;
            super.__f_r_a83dd0ccbffe = this.__f_b_a83dd0ccbffe;
            return;
         default:
            throw new IllegalArgumentException();
      }
   }

   final int __m_a_cabccf1c645f(int var1, int var2, int var3) {
      int var4 = 0;
      switch(var3) {
         case 0:
            var4 = var1;
            break;
         case 1:
            var4 = var1;
            break;
         case 2:
            var4 = this.__f_b_a83dd0ccbffe - var1 - 1;
            break;
         case 3:
            var4 = this.__f_b_a83dd0ccbffe - var1 - 1;
            break;
         case 4:
            var4 = var2;
            break;
         case 5:
            var4 = this.__f_c_a83dd0ccbffe - var2 - 1;
            break;
         case 6:
            var4 = var2;
            break;
         case 7:
            var4 = this.__f_c_a83dd0ccbffe - var2 - 1;
            break;
         default:
            throw new IllegalArgumentException();
      }

      return var4;
   }

   final int __m_b_cabccf1c645f(int var1, int var2, int var3) {
      int var4 = 0;
      switch(var3) {
         case 0:
            var4 = var2;
            break;
         case 1:
            var4 = this.__f_c_a83dd0ccbffe - var2 - 1;
            break;
         case 2:
            var4 = var2;
            break;
         case 3:
            var4 = this.__f_c_a83dd0ccbffe - var2 - 1;
            break;
         case 4:
            var4 = var1;
            break;
         case 5:
            var4 = var1;
            break;
         case 6:
            var4 = this.__f_b_a83dd0ccbffe - var1 - 1;
            break;
         case 7:
            var4 = this.__f_b_a83dd0ccbffe - var1 - 1;
            break;
         default:
            throw new IllegalArgumentException();
      }

      return var4;
   }
}
