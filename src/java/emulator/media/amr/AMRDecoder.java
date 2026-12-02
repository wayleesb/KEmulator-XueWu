package emulator.media.amr;

import emulator.Recovered_4295a515b8bd;

public class AMRDecoder {
   static boolean __f_a_bbeebd879e1d;

   public static native short[] decode(short[] var0, int var1);

   public static boolean __m_a_aae029aa0a82() {
      if (__f_a_bbeebd879e1d) {
         return true;
      } else {
         try {
            Recovered_4295a515b8bd.__m_a_a7421bf54c64("amrdecoder");
            __f_a_bbeebd879e1d = true;
            return __f_a_bbeebd879e1d;
         } catch (UnsatisfiedLinkError var1) {
         } catch (Exception var2) {
         }

         __f_a_bbeebd879e1d = false;
         return __f_a_bbeebd879e1d;
      }
   }
}
