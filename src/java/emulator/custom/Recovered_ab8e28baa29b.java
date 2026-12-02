package emulator.custom;

import emulator.Emulator;
import emulator.Recovered_b68981c32a9a;
import emulator.debug.Recovered_00c4f6dde685;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodAdapter;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;

public final class Recovered_ab8e28baa29b extends MethodAdapter implements Opcodes {
   private int __f_a_a83dd0ccbffe = 0;
   private String __f_a_388008bbb2ba;
   private String __f_b_388008bbb2ba;
   private String __f_c_388008bbb2ba;
   private String __f_d_388008bbb2ba;
   private int __f_b_a83dd0ccbffe;

   private void __m_a_d00df7729def(int var1) {
      this.__f_a_a83dd0ccbffe = Math.max(this.__f_a_a83dd0ccbffe, var1);
   }

   public final void visitMethodInsn(int var1, String var2, String var3, String var4) {
      if (var2.equals("java/lang/System")) {
         if (var3.equals("gc")) {
            super.visitMethodInsn(184, "emulator/custom/CustomMethod", "gc", var4);
            return;
         }

         if (var3.equals("currentTimeMillis")) {
            super.visitMethodInsn(184, "emulator/custom/CustomMethod", "currentTimeMillis", var4);
            return;
         }

         if (var3.equals("getProperty")) {
            super.visitMethodInsn(184, "emulator/custom/CustomMethod", "getProperty", var4);
            return;
         }
      } else if (!var2.equals("java/util/Random") || !Recovered_b68981c32a9a.__f_r_bbeebd879e1d && !Recovered_b68981c32a9a.__f_q_bbeebd879e1d) {
         if (var2.equals("java/lang/Thread")) {
            if (var3.equals("yield")) {
               super.visitMethodInsn(184, "emulator/custom/CustomMethod", "yield", var4);
               return;
            }
         } else if (var2.equals("java/lang/Class")) {
            if (var3.equals("getResourceAsStream")) {
               super.visitMethodInsn(184, "emulator/custom/CustomMethod", "getResourceAsStream", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/io/InputStream;");
               return;
            }
         } else if (var2.equals("java/lang/String")) {
            if (var3.equals("<init>") && var4.startsWith("([B") && !var4.endsWith("Ljava/lang/String;)V")) {
               this.__m_a_d00df7729def(1);
               super.visitLdcInsn(Recovered_b68981c32a9a.__f_a_388008bbb2ba);
               super.visitMethodInsn(var1, var2, var3, var4.substring(0, var4.length() - 2) + "Ljava/lang/String;)V");
               return;
            }

            if (var3.equals("getBytes") && var4.startsWith("()")) {
               this.__m_a_d00df7729def(1);
               super.visitLdcInsn(Recovered_b68981c32a9a.__f_a_388008bbb2ba);
               super.visitMethodInsn(var1, var2, var3, "(Ljava/lang/String;)[B");
               return;
            }
         } else if (var2.equals("java/util/Vector")) {
            if (var3.equals("add") || var3.equals("get") || var3.equals("set") || var3.equals("clear") || var3.equals("remove")) {
               System.out.println("!!Error in verify methods: \"" + var2 + "." + var3 + var4 + "\" not supported!!");
            }
         } else {
            label100: {
               if (var2.equals("java/util/Timer")) {
                  if (var4.indexOf("java/util/TimerTask") != -1) {
                     var4 = var4.replaceAll("java/util/TimerTask", "emulator/custom/subclass/SubTimerTask");
                  }

                  super.visitMethodInsn(var1, "emulator/custom/subclass/Timer", var3, var4);
                  return;
               }

               if (var2.equals("java/util/TimerTask")) {
                  super.visitMethodInsn(var1, "emulator/custom/subclass/SubTimerTask", var3, var4);
                  return;
               }

               String var10000;
               String var10001;
               String var10002;
               if (var4.indexOf("java/util/TimerTask") != -1) {
                  var10000 = var4;
                  var10001 = "java/util/TimerTask";
                  var10002 = "emulator/custom/subclass/SubTimerTask";
               } else {
                  if (var4.indexOf("java/util/Timer") == -1) {
                     break label100;
                  }

                  var10000 = var4;
                  var10001 = "java/util/Timer";
                  var10002 = "emulator/custom/subclass/Timer";
               }

               var4 = var10000.replaceAll(var10001, var10002);
            }
         }
      } else if (var3.equals("<init>")) {
         if (var4.equals("()V")) {
            this.__m_a_d00df7729def(2);
            super.visitLdcInsn(new Long(Recovered_b68981c32a9a.__f_c_6da43b944e49));
            super.visitMethodInsn(var1, var2, var3, "(J)V");
            return;
         }

         super.visitInsn(88);
         super.visitLdcInsn(new Long(Recovered_b68981c32a9a.__f_c_6da43b944e49));
         super.visitMethodInsn(var1, var2, var3, var4);
         return;
      }

      super.visitMethodInsn(var1, var2, var3, var4);
   }

   public final void visitFieldInsn(int var1, String var2, String var3, String var4) {
      label14: {
         String var10000;
         if (var4.equals("Ljava/util/TimerTask;")) {
            var10000 = "Lemulator/custom/subclass/SubTimerTask;";
         } else {
            if (!var4.equals("Ljava/util/Timer;")) {
               break label14;
            }

            var10000 = "Lemulator/custom/subclass/Timer;";
         }

         var4 = var10000;
      }

      super.visitFieldInsn(var1, var2, var3, var4);
   }

   public final void visitMaxs(int var1, int var2) {
      super.visitMaxs(var1 + this.__f_a_a83dd0ccbffe, var2);
   }

   public Recovered_ab8e28baa29b(MethodVisitor var1, String var2, String var3, String var4) {
      super(var1);
      if (Recovered_b68981c32a9a.__f_o_bbeebd879e1d || Recovered_b68981c32a9a.__f_n_bbeebd879e1d) {
         this.__f_a_388008bbb2ba = var2;
         this.__f_b_388008bbb2ba = var2 + "." + var3;
         this.__f_c_388008bbb2ba = var4;
         this.__f_d_388008bbb2ba = "";
         this.__f_b_a83dd0ccbffe = 0;
         int var5;
         if ((var5 = this.__f_a_388008bbb2ba.lastIndexOf(36)) != -1) {
            this.__f_a_388008bbb2ba = this.__f_a_388008bbb2ba.substring(0, var5);
         }

         if ((var5 = this.__f_a_388008bbb2ba.lastIndexOf(46)) != -1) {
            this.__f_a_388008bbb2ba = this.__f_a_388008bbb2ba.substring(var5 + 1);
         }
      }
   }

   public final void visitLineNumber(int var1, Label var2) {
      if (Recovered_b68981c32a9a.__f_o_bbeebd879e1d) {
         this.__f_b_a83dd0ccbffe = var1;
      }

      super.visitLineNumber(var1, var2);
   }

   private void __m_a_a7421bf54c64(String var1) {
      try {
         this.__f_d_388008bbb2ba = var1 + "\t at " + this.__f_b_388008bbb2ba + " (" + this.__f_a_388008bbb2ba + ".java:" + this.__f_b_a83dd0ccbffe + ")\n";
         super.visitLdcInsn(this.__f_d_388008bbb2ba);
         super.visitMethodInsn(184, "emulator/custom/CustomMethod", "showTrackInfo", "(Ljava/lang/String;)V");
         this.__m_a_d00df7729def(1);
      } catch (Exception var3) {
         Emulator.AntiCrack(var3);
      }
   }

   public final void visitMultiANewArrayInsn(String var1, int var2) {
      if (Recovered_b68981c32a9a.__f_o_bbeebd879e1d) {
         this.__m_a_a7421bf54c64("new " + Recovered_00c4f6dde685.__m_a_7b622a9996ce(var1));
      }

      super.visitMultiANewArrayInsn(var1, var2);
   }

   public final void visitTypeInsn(int var1, String var2) {
      label18:
      if (Recovered_b68981c32a9a.__f_o_bbeebd879e1d) {
         Recovered_ab8e28baa29b var10000;
         StringBuffer var10001;
         String var10002;
         switch(var1) {
            case 187:
               var10000 = this;
               var10001 = new StringBuffer().append("new ");
               var10002 = var2;
               break;
            case 189:
               var10000 = this;
               var10001 = new StringBuffer().append("new ").append(var2);
               var10002 = "[]";
               break;
            default:
               break label18;
         }

         var10000.__m_a_a7421bf54c64(var10001.append(var10002).toString());
      }

      if (var2.equals("java/util/Timer")) {
         super.visitTypeInsn(var1, "emulator/custom/subclass/Timer");
      } else {
         super.visitTypeInsn(var1, var2);
      }
   }

   public final void visitIntInsn(int var1, int var2) {
      label22:
      if (Recovered_b68981c32a9a.__f_o_bbeebd879e1d && var1 == 188) {
         Recovered_ab8e28baa29b var10000;
         String var10001;
         switch(var2) {
            case 4:
               var10000 = this;
               var10001 = "new boolean[]";
               break;
            case 5:
               var10000 = this;
               var10001 = "new char[]";
               break;
            case 6:
               var10000 = this;
               var10001 = "new float[]";
               break;
            case 7:
               var10000 = this;
               var10001 = "new double[]";
               break;
            case 8:
               var10000 = this;
               var10001 = "new byte[]";
               break;
            case 9:
               var10000 = this;
               var10001 = "new short[]";
               break;
            case 10:
               var10000 = this;
               var10001 = "new int[]";
               break;
            case 11:
               var10000 = this;
               var10001 = "new long[]";
               break;
            default:
               break label22;
         }

         var10000.__m_a_a7421bf54c64(var10001);
      }

      super.visitIntInsn(var1, var2);
   }

   public final void visitCode() {
      if (Recovered_b68981c32a9a.__f_n_bbeebd879e1d) {
         this.__m_a_d00df7729def(1);
         super.visitLdcInsn(this.__f_b_388008bbb2ba + this.__f_c_388008bbb2ba);
         super.visitMethodInsn(184, "emulator/custom/CustomMethod", "beginMethod", "(Ljava/lang/String;)V");
      }
   }

   public final void visitInsn(int var1) {
      if (Recovered_b68981c32a9a.__f_n_bbeebd879e1d) {
         switch(var1) {
            case 172:
            case 173:
            case 174:
            case 175:
            case 176:
            case 177:
            case 191:
               this.__m_a_d00df7729def(1);
               super.visitLdcInsn(this.__f_b_388008bbb2ba + this.__f_c_388008bbb2ba);
               super.visitMethodInsn(184, "emulator/custom/CustomMethod", "endMethod", "(Ljava/lang/String;)V");
            case 178:
            case 179:
            case 180:
            case 181:
            case 182:
            case 183:
            case 184:
            case 185:
            case 186:
            case 187:
            case 188:
            case 189:
            case 190:
         }
      }

      super.visitInsn(var1);
   }
}
