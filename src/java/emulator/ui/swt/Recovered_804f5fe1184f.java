package emulator.ui.swt;

final class Recovered_804f5fe1184f implements Runnable {
   private final Recovered_a549625f9179 __f_a_faff144c16ff;

   private Recovered_804f5fe1184f(Recovered_a549625f9179 var1) {
      this.__f_a_faff144c16ff = var1;
   }

   public final void run() {
      if (!Recovered_a549625f9179.__m_a_4c1af04ddbc7(this.__f_a_faff144c16ff).isDisposed()) {
         Recovered_a549625f9179.__m_a_4c1af04ddbc7(this.__f_a_faff144c16ff).append(Recovered_a549625f9179.__f_a_388008bbb2ba);
         Recovered_a549625f9179.__m_a_4c1af04ddbc7(this.__f_a_faff144c16ff)
            .setTopIndex(Recovered_a549625f9179.__m_a_4c1af04ddbc7(this.__f_a_faff144c16ff).getLineCount());
      }
   }

   Recovered_804f5fe1184f(Recovered_a549625f9179 var1, Recovered_fd64414241a0 var2) {
      this(var1);
   }
}
