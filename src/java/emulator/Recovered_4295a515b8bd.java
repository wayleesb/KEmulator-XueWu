package emulator;

public final class Recovered_4295a515b8bd {
   public static void __m_a_a7421bf54c64(String var0) {
      try {
         try {
            System.load(Emulator.getAbsolutePath() + "/" + var0 + ".dll");
         } catch (UnsatisfiedLinkError var2) {
            System.loadLibrary(var0);
         }
      } catch (UnsatisfiedLinkError var3) {
         throw var3;
      }
   }
}
