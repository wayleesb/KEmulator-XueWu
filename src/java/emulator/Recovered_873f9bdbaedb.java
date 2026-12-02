package emulator;

final class Recovered_873f9bdbaedb implements Runnable {
   private boolean __f_a_bbeebd879e1d;
   private Runnable __f_a_3382daff2388;
   private final Recovered_30e6e8cf1c5b __f_a_7557227f1f4e;

   private Recovered_873f9bdbaedb(Recovered_30e6e8cf1c5b var1) {
      this.__f_a_7557227f1f4e = var1;
   }

   public final void __m_a_f98697054d83(Runnable var1) {
      if (var1 != null) {
         this.__f_a_3382daff2388 = var1;
         this.__f_a_bbeebd879e1d = true;
      }
   }

   public final void run() {
      while(Recovered_30e6e8cf1c5b.__m_a_7be0aba25c9b(this.__f_a_7557227f1f4e)) {
         if (this.__f_a_bbeebd879e1d) {
            this.__f_a_bbeebd879e1d = false;
            this.__f_a_3382daff2388.run();
         }

         try {
            Thread.sleep(1L);
         } catch (Exception var2) {
         }
      }
   }

   Recovered_873f9bdbaedb(Recovered_30e6e8cf1c5b var1, Recovered_f35eda56a405 var2) {
      this(var1);
   }
}
