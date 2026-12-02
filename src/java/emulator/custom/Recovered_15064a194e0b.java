package emulator.custom;

import org.objectweb.asm.ClassAdapter;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;

public final class Recovered_15064a194e0b extends ClassAdapter implements Opcodes {
   private String __f_a_388008bbb2ba;

   public final MethodVisitor visitMethod(int var1, String var2, String var3, String var4, String[] var5) {
      String var10000;
      String var10001;
      String var10002;
      if (var3.indexOf("java/util/TimerTask") != -1) {
         var10000 = var3;
         var10001 = "java/util/TimerTask";
         var10002 = "emulator/custom/subclass/SubTimerTask";
      } else {
         if (var3.indexOf("java/util/Timer") == -1) {
            MethodVisitor var8;
            return (var8 = super.visitMethod(var1, var2, var3, var4, var5)) != null
               ? new Recovered_ab8e28baa29b(var8, this.__f_a_388008bbb2ba, var2, var3)
               : null;
         }

         var10000 = var3;
         var10001 = "java/util/Timer";
         var10002 = "emulator/custom/subclass/Timer";
      }

      var3 = var10000.replaceAll(var10001, var10002);
      MethodVisitor var6;
      return (var6 = super.visitMethod(var1, var2, var3, var4, var5)) != null ? new Recovered_ab8e28baa29b(var6, this.__f_a_388008bbb2ba, var2, var3) : null;
   }

   public Recovered_15064a194e0b(ClassVisitor var1, String var2) {
      super(var1);
      this.__f_a_388008bbb2ba = var2;
   }

   public final void visit(int var1, int var2, String var3, String var4, String var5, String[] var6) {
      if (var5.equals("java/util/TimerTask")) {
         super.visit(var1, var2, var3, var4, "emulator/custom/subclass/SubTimerTask", var6);
      } else if (var5.equals("java/util/Timer")) {
         super.visit(var1, var2, var3, var4, "emulator/custom/subclass/Timer", var6);
      } else {
         super.visit(var1, var2, var3, var4, var5, var6);
      }
   }

   public final FieldVisitor visitField(int var1, String var2, String var3, String var4, Object var5) {
      String var10000;
      if (var3.equals("Ljava/util/TimerTask;")) {
         var10000 = "Lemulator/custom/subclass/SubTimerTask;";
      } else {
         if (!var3.equals("Ljava/util/Timer;")) {
            return super.visitField(var1, var2, var3, var4, var5);
         }

         var10000 = "Lemulator/custom/subclass/Timer;";
      }

      var3 = var10000;
      return super.visitField(var1, var2, var3, var4, var5);
   }
}
