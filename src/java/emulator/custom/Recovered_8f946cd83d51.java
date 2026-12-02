package emulator.custom;

import org.objectweb.asm.ClassAdapter;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;

final class Recovered_8f946cd83d51 extends ClassAdapter implements Opcodes {
   private String __f_a_388008bbb2ba;

   public Recovered_8f946cd83d51(ClassVisitor var1) {
      super(var1);
   }

   public final void visit(int var1, int var2, String var3, String var4, String var5, String[] var6) {
      this.__f_a_388008bbb2ba = var3;
      super.visit(var1, var2, var3, var4, var5, var6);
   }

   public final MethodVisitor visitMethod(int var1, String var2, String var3, String var4, String[] var5) {
      MethodVisitor var6;
      return (var6 = super.visitMethod(var1, var2, var3, var4, var5)) != null
         ? new Recovered_aad9573b4f4a(var6, (Recovered_18ddb85a4726)Recovered_ca1ea9ae7e72.__f_a_95b43b6092b0.get(this.__f_a_388008bbb2ba + '.' + var2 + var3))
         : null;
   }
}
