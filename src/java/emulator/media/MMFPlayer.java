package emulator.media;

import emulator.Emulator;
import emulator.Recovered_4295a515b8bd;

public class MMFPlayer {
   static boolean __f_a_bbeebd879e1d;

   public static boolean __m_a_aae029aa0a82() {
      if (__f_a_bbeebd879e1d) {
         return true;
      } else {
         try {
            Recovered_4295a515b8bd.__m_a_a7421bf54c64("mmfplayer");
            initMMFLibrary(Emulator.getAbsolutePath() + "/ma3smwemu.dll");
            __f_a_bbeebd879e1d = true;
            return __f_a_bbeebd879e1d;
         } catch (UnsatisfiedLinkError var1) {
         } catch (Exception var2) {
         }

         __f_a_bbeebd879e1d = false;
         return __f_a_bbeebd879e1d;
      }
   }

   public static void __m_a_da8c82d5d403() {
      if (__f_a_bbeebd879e1d) {
         stop();
         destroy();
         __f_a_bbeebd879e1d = false;
      }
   }

   public static native int initMMFLibrary(String var0);

   public static native void initPlayer(byte[] var0);

   public static native void play(int var0, int var1);

   public static native void destroy();

   public static native boolean isPlaying();

   public static native void stop();

   public static native void pause();

   public static native void resume();
}
