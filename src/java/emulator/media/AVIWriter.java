package emulator.media;

import emulator.Emulator;

public class AVIWriter {
   public final boolean __m_a_08c580b33943(String var1, int var2, int var3, int var4) {
      try {
         return this.startAVI(var1, var2, var3, var4);
      } catch (UnsatisfiedLinkError var6) {
         Emulator.getEmulator().getLogStream().println("+++ emulator.dll not loaded +++");
      } catch (Exception var7) {
      }

      return false;
   }

   public final boolean __m_a_aae029aa0a82() {
      try {
         this.finishAVI();
      } catch (UnsatisfiedLinkError var2) {
         Emulator.getEmulator().getLogStream().println("+++ emulator.dll not loaded +++");
      } catch (Exception var3) {
      }

      return true;
   }

   public final void __m_a_2022b4f670cc(int[] var1) {
      try {
         this.addFrameAVI(var1);
      } catch (UnsatisfiedLinkError var3) {
         Emulator.getEmulator().getLogStream().println("+++ emulator.dll not loaded +++");
      } catch (Exception var4) {
      }
   }

   public native boolean startAVI(String var1, int var2, int var3, int var4);

   public native void finishAVI();

   public native void addFrameAVI(int[] var1);
}
