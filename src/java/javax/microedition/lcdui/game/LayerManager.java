package javax.microedition.lcdui.game;

import javax.microedition.lcdui.Graphics;

public class LayerManager {
   private int __f_a_a83dd0ccbffe;
   private Layer[] __f_a_1438f17d2509 = new Layer[4];
   private int __f_b_a83dd0ccbffe;
   private int __f_c_a83dd0ccbffe;
   private int __f_d_a83dd0ccbffe;
   private int __f_e_a83dd0ccbffe;

   public LayerManager() {
      this.setViewWindow(0, 0, 2147483647, 2147483647);
   }

   public void append(Layer var1) {
      this.__m_a_b3d3b4c5628d(var1);
      this.__m_a_799375bb119d(var1, this.__f_a_a83dd0ccbffe);
   }

   public void insert(Layer var1, int var2) {
      if (var2 >= 0 && var2 <= this.__f_a_a83dd0ccbffe) {
         this.__m_a_b3d3b4c5628d(var1);
         this.__m_a_799375bb119d(var1, var2);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public Layer getLayerAt(int var1) {
      if (var1 >= 0 && var1 < this.__f_a_a83dd0ccbffe) {
         return this.__f_a_1438f17d2509[var1];
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public int getSize() {
      return this.__f_a_a83dd0ccbffe;
   }

   public void remove(Layer var1) {
      this.__m_a_b3d3b4c5628d(var1);
   }

   public void paint(Graphics var1, int var2, int var3) {
      int var4 = var1.getClipX();
      int var5 = var1.getClipY();
      int var6 = var1.getClipWidth();
      int var7 = var1.getClipHeight();
      var1.translate(var2 - this.__f_b_a83dd0ccbffe, var3 - this.__f_c_a83dd0ccbffe);
      var1.clipRect(this.__f_b_a83dd0ccbffe, this.__f_c_a83dd0ccbffe, this.__f_d_a83dd0ccbffe, this.__f_e_a83dd0ccbffe);
      int var8 = this.__f_a_a83dd0ccbffe;

      while(--var8 >= 0) {
         Layer var9;
         if ((var9 = this.__f_a_1438f17d2509[var8]).__f_a_bbeebd879e1d) {
            var9.paint(var1);
         }
      }

      var1.translate(-var2 + this.__f_b_a83dd0ccbffe, -var3 + this.__f_c_a83dd0ccbffe);
      var1.setClip(var4, var5, var6, var7);
   }

   public void setViewWindow(int var1, int var2, int var3, int var4) {
      if (var3 >= 0 && var4 >= 0) {
         this.__f_b_a83dd0ccbffe = var1;
         this.__f_c_a83dd0ccbffe = var2;
         this.__f_d_a83dd0ccbffe = var3;
         this.__f_e_a83dd0ccbffe = var4;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private void __m_a_799375bb119d(Layer var1, int var2) {
      if (this.__f_a_a83dd0ccbffe == this.__f_a_1438f17d2509.length) {
         Layer[] var3 = new Layer[this.__f_a_a83dd0ccbffe + 4];
         System.arraycopy(this.__f_a_1438f17d2509, 0, var3, 0, this.__f_a_a83dd0ccbffe);
         System.arraycopy(this.__f_a_1438f17d2509, var2, var3, var2 + 1, this.__f_a_a83dd0ccbffe - var2);
         this.__f_a_1438f17d2509 = var3;
      } else {
         System.arraycopy(this.__f_a_1438f17d2509, var2, this.__f_a_1438f17d2509, var2 + 1, this.__f_a_a83dd0ccbffe - var2);
      }

      this.__f_a_1438f17d2509[var2] = var1;
      ++this.__f_a_a83dd0ccbffe;
   }

   private void __m_a_b3d3b4c5628d(Layer var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else {
         int var2 = this.__f_a_a83dd0ccbffe;

         while(--var2 >= 0) {
            if (this.__f_a_1438f17d2509[var2] == var1) {
               this.__m_a_d00df7729def(var2);
            }
         }
      }
   }

   private void __m_a_d00df7729def(int var1) {
      System.arraycopy(this.__f_a_1438f17d2509, var1 + 1, this.__f_a_1438f17d2509, var1, this.__f_a_a83dd0ccbffe - var1 - 1);
      this.__f_a_1438f17d2509[--this.__f_a_a83dd0ccbffe] = null;
   }
}
