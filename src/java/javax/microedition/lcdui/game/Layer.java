package javax.microedition.lcdui.game;

import javax.microedition.lcdui.Graphics;

public abstract class Layer {
   int __f_o_a83dd0ccbffe;
   int __f_p_a83dd0ccbffe;
   int __f_q_a83dd0ccbffe;
   int __f_r_a83dd0ccbffe;
   boolean __f_a_bbeebd879e1d = true;

   Layer() {
   }

   Layer(int var1, int var2) {
      this.__m_a_d00df7729def(var1);
      this.__m_b_d00df7729def(var2);
   }

   public void setPosition(int var1, int var2) {
      this.__f_o_a83dd0ccbffe = var1;
      this.__f_p_a83dd0ccbffe = var2;
   }

   public void move(int var1, int var2) {
      this.__f_o_a83dd0ccbffe += var1;
      this.__f_p_a83dd0ccbffe += var2;
   }

   public final int getX() {
      return this.__f_o_a83dd0ccbffe;
   }

   public final int getY() {
      return this.__f_p_a83dd0ccbffe;
   }

   public final int getWidth() {
      return this.__f_q_a83dd0ccbffe;
   }

   public final int getHeight() {
      return this.__f_r_a83dd0ccbffe;
   }

   public void setVisible(boolean var1) {
      this.__f_a_bbeebd879e1d = var1;
   }

   public final boolean isVisible() {
      return this.__f_a_bbeebd879e1d;
   }

   public abstract void paint(Graphics var1);

   final void __m_a_d00df7729def(int var1) {
      if (var1 < 0) {
         throw new IllegalArgumentException();
      } else {
         this.__f_q_a83dd0ccbffe = var1;
      }
   }

   final void __m_b_d00df7729def(int var1) {
      if (var1 < 0) {
         throw new IllegalArgumentException();
      } else {
         this.__f_r_a83dd0ccbffe = var1;
      }
   }
}
