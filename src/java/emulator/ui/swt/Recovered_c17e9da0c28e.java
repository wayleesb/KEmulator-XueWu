package emulator.ui.swt;

final class Recovered_c17e9da0c28e implements Runnable {
   int __f_a_a83dd0ccbffe;
   int __f_b_a83dd0ccbffe;
   boolean __f_a_bbeebd879e1d;
   private final Recovered_c1aea3247ce9 __f_a_61804d157b9a;

   Recovered_c17e9da0c28e(Recovered_c1aea3247ce9 var1, int var2, int var3, boolean var4) {
      this.__f_a_61804d157b9a = var1;
      this.__f_a_a83dd0ccbffe = var2;
      this.__f_b_a83dd0ccbffe = var3;
      this.__f_a_bbeebd879e1d = var4;
   }

   public final void run() {
      if (this.__f_a_bbeebd879e1d) {
         this.__f_a_a83dd0ccbffe = Recovered_c1aea3247ce9.__m_a_2bdb887f4c94(this.__f_a_61804d157b9a).getLocation().__f_x_a83dd0ccbffe;
         this.__f_b_a83dd0ccbffe = Recovered_c1aea3247ce9.__m_a_2bdb887f4c94(this.__f_a_61804d157b9a).getLocation().__f_y_a83dd0ccbffe;
      } else {
         Recovered_c1aea3247ce9.__m_a_2bdb887f4c94(this.__f_a_61804d157b9a).setLocation(this.__f_a_a83dd0ccbffe, this.__f_b_a83dd0ccbffe);
      }
   }
}
