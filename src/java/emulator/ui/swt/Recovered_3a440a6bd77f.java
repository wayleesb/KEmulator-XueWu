package emulator.ui.swt;

final class Recovered_3a440a6bd77f implements Runnable {
   private final Recovered_e56392851117 __f_a_e20e63281326;

   private Recovered_3a440a6bd77f(Recovered_e56392851117 var1) {
      this.__f_a_e20e63281326 = var1;
   }

   public final void run() {
      while(Recovered_e56392851117.__m_a_bc8200973731(this.__f_a_e20e63281326) != null) {
         if (Recovered_e56392851117.__m_a_bc8200973731(this.__f_a_e20e63281326).isDisposed()) {
            return;
         }

         Recovered_a484ab02a16b.__m_a_f98697054d83(new Recovered_8b67614d847b(this));

         try {
            Thread.sleep(10L);
         } catch (Exception var2) {
         }
      }
   }

   Recovered_3a440a6bd77f(Recovered_e56392851117 var1, Recovered_8b67614d847b var2) {
      this(var1);
   }

   static Recovered_e56392851117 __m_a_14a4f237b404(Recovered_3a440a6bd77f var0) {
      return var0.__f_a_e20e63281326;
   }
}
