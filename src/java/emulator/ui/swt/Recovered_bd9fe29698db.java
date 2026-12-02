package emulator.ui.swt;

final class Recovered_bd9fe29698db implements Runnable {
   private final Recovered_e56392851117 __f_a_e20e63281326;

   private Recovered_bd9fe29698db(Recovered_e56392851117 var1) {
      this.__f_a_e20e63281326 = var1;
   }

   public final void run() {
      Recovered_e56392851117.__m_b_b0bb745770d7(
         this.__f_a_e20e63281326,
         Recovered_e56392851117.__m_a_49d903da252f(this.__f_a_e20e63281326)
            .__m_a_9df804aab8fa(Recovered_e56392851117.__m_a_bc8200973731(this.__f_a_e20e63281326))
      );

      while(Recovered_e56392851117.__m_a_bc8200973731(this.__f_a_e20e63281326) != null) {
         if (Recovered_e56392851117.__m_a_bc8200973731(this.__f_a_e20e63281326).isDisposed()) {
            return;
         }

         if (Recovered_e56392851117.__m_a_a9bbb128eddb(this.__f_a_e20e63281326) && Recovered_e56392851117.__m_b_a9bbb128eddb(this.__f_a_e20e63281326)) {
            try {
               Recovered_e56392851117.__m_b_01bbc6d1c9f4(this.__f_a_e20e63281326);
            } catch (Exception var2) {
            }

            Recovered_e56392851117.__m_a_b0bb745770d7(this.__f_a_e20e63281326, false);
         }

         try {
            Thread.sleep(10L);
         } catch (Exception var3) {
         }
      }
   }

   Recovered_bd9fe29698db(Recovered_e56392851117 var1, Recovered_8b67614d847b var2) {
      this(var1);
   }
}
