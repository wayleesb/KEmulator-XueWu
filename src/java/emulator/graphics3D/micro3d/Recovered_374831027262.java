package emulator.graphics3D.micro3d;

import emulator.Emulator;
import emulator.graphics3D.IGraphics3D;
import javax.microedition.lcdui.Graphics;

public final class Recovered_374831027262 {
   private Graphics __f_a_50afa7b3ecb3 = null;
   private IGraphics3D __f_a_84850f9bcdc2 = Emulator.getEmulator().getGraphics3D();

   public final boolean __m_a_aae029aa0a82() {
      return this.__f_a_50afa7b3ecb3 != null;
   }

   public final synchronized void __m_a_785f49132a38(Graphics var1) throws IllegalStateException, NullPointerException {
      if (this.__f_a_50afa7b3ecb3 != null) {
         throw new IllegalStateException("Target already bound");
      } else if (var1 == null) {
         throw new NullPointerException();
      } else {
         this.__f_a_84850f9bcdc2.v3bind(var1);
         this.__f_a_50afa7b3ecb3 = var1;
      }
   }

   public final synchronized void __m_b_785f49132a38(Graphics var1) throws IllegalArgumentException, NullPointerException {
      if (var1 != this.__f_a_50afa7b3ecb3) {
         throw new IllegalArgumentException("Unknown target");
      } else {
         this.__f_a_84850f9bcdc2.v3release(var1);
         this.__f_a_50afa7b3ecb3 = null;
      }
   }

   public final void __m_a_da8c82d5d403() {
      this.__f_a_84850f9bcdc2.v3flush();
   }
}
