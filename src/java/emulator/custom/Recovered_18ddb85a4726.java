package emulator.custom;

import org.objectweb.asm.Type;
import org.objectweb.asm.commons.Method;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;

public final class Recovered_18ddb85a4726 {
   ClassNode __f_a_e7ea913f78fe;
   MethodNode __f_a_ab9282351e9f;
   public String __f_a_388008bbb2ba;
   public String __f_b_388008bbb2ba;
   public int __f_a_a83dd0ccbffe;
   public int __f_b_a83dd0ccbffe;
   public long __f_a_6da43b944e49;
   public long __f_b_6da43b944e49;

   public Recovered_18ddb85a4726(ClassNode var1, MethodNode var2) {
      this.__f_a_e7ea913f78fe = var1;
      this.__f_a_ab9282351e9f = var2;
      __m_a_216f87576dfa(this.__f_a_ab9282351e9f);
      this.__f_a_a83dd0ccbffe = 0;
      this.__f_a_388008bbb2ba = this.__f_a_e7ea913f78fe.name.replace('/', '.');
      this.__f_b_388008bbb2ba = this.__f_a_ab9282351e9f.name;
   }

   private static String __m_a_216f87576dfa(MethodNode var0) {
      Method var1 = new Method(var0.name, var0.desc);
      String var2 = var1.getReturnType().getClassName() + " " + var0.name + "(";
      Type[] var3 = var1.getArgumentTypes();

      for(int var4 = 0; var4 < var3.length; ++var4) {
         var2 = var2 + var3[var4].getClassName();
         var2 = var2 + (var4 >= var3.length - 1 ? "" : ", ");
      }

      return var2 + ")";
   }

   public final String __m_a_0e30dfc96608() {
      return this.__f_a_388008bbb2ba + '.' + this.__f_b_388008bbb2ba + this.__f_a_ab9282351e9f.desc;
   }

   public final String toString() {
      return this.__m_a_0e30dfc96608() + " refCount=" + this.__f_a_a83dd0ccbffe;
   }

   static {
      new StringBuffer();
   }
}
