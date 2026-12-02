package javax.microedition.lcdui.game;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class TiledLayer extends Layer {
   private int __f_a_a83dd0ccbffe;
   private int __f_b_a83dd0ccbffe;
   private int __f_c_a83dd0ccbffe;
   private int __f_d_a83dd0ccbffe;
   private int[][] __f_a_6d20a29d0b44;
   Image __f_a_53eb68498d4b;
   private int __f_e_a83dd0ccbffe;
   int[] __f_a_28f5b604679c;
   int[] __f_b_28f5b604679c;
   private int[] __f_c_28f5b604679c;
   private int __f_f_a83dd0ccbffe;

   public TiledLayer(int var1, int var2, Image var3, int var4, int var5) {
      super(var1 >= 1 && var4 >= 1 ? var1 * var4 : -1, var2 >= 1 && var5 >= 1 ? var2 * var5 : -1);
      if (var3.getWidth() % var4 == 0 && var3.getHeight() % var5 == 0) {
         this.__f_d_a83dd0ccbffe = var1;
         this.__f_c_a83dd0ccbffe = var2;
         this.__f_a_6d20a29d0b44 = new int[var2][var1];
         int var6 = var3.getWidth() / var4 * (var3.getHeight() / var5);
         this.__m_a_f344019d65ac(var3, var6 + 1, var4, var5, true);
      } else {
         throw new IllegalArgumentException();
      }
   }

   public int createAnimatedTile(int var1) {
      if (var1 >= 0 && var1 < this.__f_e_a83dd0ccbffe) {
         if (this.__f_c_28f5b604679c == null) {
            this.__f_c_28f5b604679c = new int[4];
            this.__f_f_a83dd0ccbffe = 1;
         } else if (this.__f_f_a83dd0ccbffe == this.__f_c_28f5b604679c.length) {
            int[] var2 = new int[this.__f_c_28f5b604679c.length * 2];
            System.arraycopy(this.__f_c_28f5b604679c, 0, var2, 0, this.__f_c_28f5b604679c.length);
            this.__f_c_28f5b604679c = var2;
         }

         this.__f_c_28f5b604679c[this.__f_f_a83dd0ccbffe] = var1;
         ++this.__f_f_a83dd0ccbffe;
         return -(this.__f_f_a83dd0ccbffe - 1);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public void setAnimatedTile(int var1, int var2) {
      if (var2 >= 0 && var2 < this.__f_e_a83dd0ccbffe) {
         var1 = -var1;
         if (this.__f_c_28f5b604679c != null && var1 > 0 && var1 < this.__f_f_a83dd0ccbffe) {
            this.__f_c_28f5b604679c[var1] = var2;
         } else {
            throw new IndexOutOfBoundsException();
         }
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public int getAnimatedTile(int var1) {
      var1 = -var1;
      if (this.__f_c_28f5b604679c != null && var1 > 0 && var1 < this.__f_f_a83dd0ccbffe) {
         return this.__f_c_28f5b604679c[var1];
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public void setCell(int var1, int var2, int var3) {
      if (var1 >= 0 && var1 < this.__f_d_a83dd0ccbffe && var2 >= 0 && var2 < this.__f_c_a83dd0ccbffe) {
         if (var3 > 0) {
            if (var3 >= this.__f_e_a83dd0ccbffe) {
               throw new IndexOutOfBoundsException();
            }
         } else if (var3 < 0 && (this.__f_c_28f5b604679c == null || -var3 >= this.__f_f_a83dd0ccbffe)) {
            throw new IndexOutOfBoundsException();
         }

         this.__f_a_6d20a29d0b44[var2][var1] = var3;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public int getCell(int var1, int var2) {
      if (var1 >= 0 && var1 < this.__f_d_a83dd0ccbffe && var2 >= 0 && var2 < this.__f_c_a83dd0ccbffe) {
         return this.__f_a_6d20a29d0b44[var2][var1];
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public void fillCells(int var1, int var2, int var3, int var4, int var5) {
      if (var1 >= 0
         && var1 < this.__f_d_a83dd0ccbffe
         && var2 >= 0
         && var2 < this.__f_c_a83dd0ccbffe
         && var3 >= 0
         && var1 + var3 <= this.__f_d_a83dd0ccbffe
         && var4 >= 0
         && var2 + var4 <= this.__f_c_a83dd0ccbffe) {
         if (var5 > 0) {
            if (var5 >= this.__f_e_a83dd0ccbffe) {
               throw new IndexOutOfBoundsException();
            }
         } else if (var5 < 0 && (this.__f_c_28f5b604679c == null || -var5 >= this.__f_f_a83dd0ccbffe)) {
            throw new IndexOutOfBoundsException();
         }

         for(int var6 = var2; var6 < var2 + var4; ++var6) {
            for(int var7 = var1; var7 < var1 + var3; ++var7) {
               this.__f_a_6d20a29d0b44[var6][var7] = var5;
            }
         }
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public final int getCellWidth() {
      return this.__f_b_a83dd0ccbffe;
   }

   public final int getCellHeight() {
      return this.__f_a_a83dd0ccbffe;
   }

   public final int getColumns() {
      return this.__f_d_a83dd0ccbffe;
   }

   public final int getRows() {
      return this.__f_c_a83dd0ccbffe;
   }

   public void setStaticTileSet(Image var1, int var2, int var3) {
      if (var2 >= 1 && var3 >= 1 && var1.getWidth() % var2 == 0 && var1.getHeight() % var3 == 0) {
         this.__m_a_d00df7729def(this.__f_d_a83dd0ccbffe * var2);
         this.__m_b_d00df7729def(this.__f_c_a83dd0ccbffe * var3);
         int var4;
         TiledLayer var10000;
         Image var10001;
         int var10002;
         int var10003;
         int var10004;
         boolean var10005;
         if ((var4 = var1.getWidth() / var2 * (var1.getHeight() / var3)) >= this.__f_e_a83dd0ccbffe - 1) {
            var10000 = this;
            var10001 = var1;
            var10002 = var4 + 1;
            var10003 = var2;
            var10004 = var3;
            var10005 = true;
         } else {
            var10000 = this;
            var10001 = var1;
            var10002 = var4 + 1;
            var10003 = var2;
            var10004 = var3;
            var10005 = false;
         }

         var10000.__m_a_f344019d65ac(var10001, var10002, var10003, var10004, var10005);
      } else {
         throw new IllegalArgumentException();
      }
   }

   public final void paint(Graphics var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else {
         if (super.__f_a_bbeebd879e1d) {
            int var2 = var1.getClipX() - this.__f_b_a83dd0ccbffe;
            int var3 = var1.getClipY() - this.__f_a_a83dd0ccbffe;
            int var4 = var1.getClipX() + var1.getClipWidth() + this.__f_b_a83dd0ccbffe;
            int var5 = var1.getClipY() + var1.getClipHeight() + this.__f_a_a83dd0ccbffe;
            int var6 = 0;
            int var7 = super.__f_p_a83dd0ccbffe;

            for(int var8 = 0; var8 < this.__f_a_6d20a29d0b44.length; var7 += this.__f_a_a83dd0ccbffe) {
               int var9 = super.__f_o_a83dd0ccbffe;
               int var10 = this.__f_a_6d20a29d0b44[var8].length;

               for(int var11 = 0; var11 < var10; var9 += this.__f_b_a83dd0ccbffe) {
                  if ((var6 = this.__f_a_6d20a29d0b44[var8][var11]) != 0 && var9 >= var2 && var9 <= var4 && var7 >= var3 && var7 <= var5) {
                     if (var6 < 0) {
                        var6 = this.getAnimatedTile(var6);
                     }

                     var1.drawRegion(
                        this.__f_a_53eb68498d4b,
                        this.__f_a_28f5b604679c[var6],
                        this.__f_b_28f5b604679c[var6],
                        this.__f_b_a83dd0ccbffe,
                        this.__f_a_a83dd0ccbffe,
                        0,
                        var9,
                        var7,
                        20
                     );
                  }

                  ++var11;
               }

               ++var8;
            }
         }
      }
   }

   private void __m_a_f344019d65ac(Image var1, int var2, int var3, int var4, boolean var5) {
      this.__f_b_a83dd0ccbffe = var3;
      this.__f_a_a83dd0ccbffe = var4;
      int var6 = var1.getWidth();
      int var7 = var1.getHeight();
      this.__f_a_53eb68498d4b = var1;
      this.__f_e_a83dd0ccbffe = var2;
      this.__f_a_28f5b604679c = new int[this.__f_e_a83dd0ccbffe];
      this.__f_b_28f5b604679c = new int[this.__f_e_a83dd0ccbffe];
      if (!var5) {
         TiledLayer var10000 = this;
         int var10001 = 0;

         while(true) {
            var10000.__f_c_a83dd0ccbffe = var10001;
            if (this.__f_c_a83dd0ccbffe >= this.__f_a_6d20a29d0b44.length) {
               this.__f_c_28f5b604679c = null;
               break;
            }

            int var8 = this.__f_a_6d20a29d0b44[this.__f_c_a83dd0ccbffe].length;
            var10000 = this;
            var10001 = 0;

            while(true) {
               var10000.__f_d_a83dd0ccbffe = var10001;
               if (this.__f_d_a83dd0ccbffe >= var8) {
                  var10000 = this;
                  var10001 = this.__f_c_a83dd0ccbffe + 1;
                  break;
               }

               this.__f_a_6d20a29d0b44[this.__f_c_a83dd0ccbffe][this.__f_d_a83dd0ccbffe] = 0;
               var10000 = this;
               var10001 = this.__f_d_a83dd0ccbffe + 1;
            }
         }
      }

      int var11 = 1;
      int var13 = 0;

      while(true) {
         int var9 = var13;
         if (var13 >= var7) {
            return;
         }

         var13 = 0;

         while(true) {
            int var10 = var13;
            if (var13 >= var6) {
               var13 = var9 + var4;
               break;
            }

            this.__f_a_28f5b604679c[var11] = var10;
            this.__f_b_28f5b604679c[var11] = var9;
            ++var11;
            var13 = var10 + var3;
         }
      }
   }
}
