package emulator.ui.swt;

final class Recovered_7525bf7e40d5 implements Runnable {
   private final Recovered_973dbc4da3d3 __f_a_c71877305c99;

   private Recovered_7525bf7e40d5(Recovered_973dbc4da3d3 var1) {
      this.__f_a_c71877305c99 = var1;
   }

   public final void run() {
      if (Recovered_973dbc4da3d3.__m_a_b7ef7ba055bd(this.__f_a_c71877305c99) != null
         && !Recovered_973dbc4da3d3.__m_a_b7ef7ba055bd(this.__f_a_c71877305c99).isDisposed()) {
         Recovered_973dbc4da3d3.__m_a_b7ef7ba055bd(this.__f_a_c71877305c99).append(Recovered_973dbc4da3d3.__f_a_388008bbb2ba);
         Recovered_973dbc4da3d3.__m_a_b7ef7ba055bd(this.__f_a_c71877305c99)
            .setTopIndex(Recovered_973dbc4da3d3.__m_a_b7ef7ba055bd(this.__f_a_c71877305c99).getLineCount());
      }
   }

   Recovered_7525bf7e40d5(Recovered_973dbc4da3d3 var1, Recovered_075ea78cf73e var2) {
      this(var1);
   }
}
