package emulator.custom;

import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.util.TraceMethodVisitor;

final class Recovered_aad9573b4f4a extends TraceMethodVisitor implements Opcodes {
   private Recovered_18ddb85a4726 __f_a_e7244a99adc7;

   public Recovered_aad9573b4f4a(MethodVisitor var1, Recovered_18ddb85a4726 var2) {
      super(var1);
      this.__f_a_e7244a99adc7 = var2;
   }

   public final void visitMethodInsn(int var1, String var2, String var3, String var4) {
      Recovered_18ddb85a4726 var5;
      if ((var5 = (Recovered_18ddb85a4726)Recovered_ca1ea9ae7e72.__f_a_95b43b6092b0.get(var2 + '.' + var3 + var4)) != null) {
         ++var5.__f_a_a83dd0ccbffe;
      }

      super.visitMethodInsn(var1, var2, var3, var4);
   }

   public final void visitEnd() {
      if (this.__f_a_e7244a99adc7 != null) {
         this.getText();
      }

      super.visitEnd();
   }
}
