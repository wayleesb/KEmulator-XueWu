package emulator.debug;

import com.nokia.mid.sound.Sound;
import com.samsung.util.AudioClip;
import emulator.Emulator;
import emulator.Recovered_b68981c32a9a;
import emulator.graphics2D.IImage;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Image;
import javax.microedition.m3g.Image2D;
import javax.microedition.m3g.Node;
import javax.microedition.m3g.Object3D;
import javax.microedition.media.Player;

public final class Recovered_c9400f346de9 {
   public Hashtable __f_a_95b43b6092b0 = new Hashtable();
   public Vector __f_a_9710203407b8 = new Vector();
   public Vector __f_b_9710203407b8 = new Vector();
   public Vector __f_c_9710203407b8 = new Vector();
   public Vector __f_d_9710203407b8 = new Vector();
   public Vector __f_e_9710203407b8 = new Vector();
   static Class __f_a_aff7202b29a5;
   static Class __f_b_aff7202b29a5;
   static Class __f_c_aff7202b29a5;
   static Class __f_d_aff7202b29a5;
   static Class __f_e_aff7202b29a5;
   static Class __f_f_aff7202b29a5;
   static Class __f_g_aff7202b29a5;
   static Class __f_h_aff7202b29a5;
   static Class __f_i_aff7202b29a5;
   static Class __f_j_aff7202b29a5;
   static Class __f_k_aff7202b29a5;
   static Class __f_l_aff7202b29a5;

   public final void __m_a_da8c82d5d403() {
      if (Recovered_b68981c32a9a.__f_i_bbeebd879e1d) {
         for(int var1 = 0; var1 < this.__f_b_9710203407b8.size(); ++var1) {
            if (!this.__f_c_9710203407b8.contains(this.__f_b_9710203407b8.get(var1))) {
               this.__f_c_9710203407b8.addElement(this.__f_b_9710203407b8.get(var1));
            }
         }
      }

      this.__f_a_95b43b6092b0.clear();
      this.__f_a_9710203407b8.clear();
      this.__f_b_9710203407b8.clear();
      this.__f_d_9710203407b8.clear();
      this.__f_e_9710203407b8.clear();

      for(int var2 = 0; var2 < Emulator.jarClasses.size(); ++var2) {
         String var3 = (String)Emulator.jarClasses.get(var2);
         Recovered_c9400f346de9 var10000;
         Class var10001;
         Object var10002;
         if (Emulator.getMIDlet().getClass().getName().equals(var3)) {
            var10000 = this;
            var10001 = __m_b_406e808cae43(var3);
            var10002 = Emulator.getMIDlet();
         } else if (Emulator.getCurrentDisplay().getCurrent().getClass().getName().equals(var3)) {
            var10000 = this;
            var10001 = __m_b_406e808cae43(var3);
            var10002 = Emulator.getCurrentDisplay().getCurrent();
         } else {
            var10000 = this;
            var10001 = __m_b_406e808cae43(var3);
            var10002 = null;
         }

         var10000.__m_a_1a4a671cbc27(var10001, var10002, var3);
      }
   }

   private void __m_a_1a4a671cbc27(Class var1, Object var2, String var3) {
      String var4 = var1.getName();
      if (var1.isArray()) {
         var4 = Recovered_00c4f6dde685.__m_a_514a84142616(var1);
      }

      Recovered_64603dc554e8 var5 = (Recovered_64603dc554e8)this.__f_a_95b43b6092b0.get(var4);
      if (!var1.isInterface()) {
         if (var5 == null) {
            var5 = new Recovered_64603dc554e8(this, var1.getName());
            this.__f_a_95b43b6092b0.put(var4, var5);
         } else if (var2 == null) {
            return;
         }

         if (var2 != null) {
            if (this.__f_a_9710203407b8.contains(var2)) {
               return;
            }

            ++var5.__f_a_a83dd0ccbffe;
            var5.__f_a_9710203407b8.add(new Recovered_d58c77deb8fd(this, var3, var2));
            this.__f_a_9710203407b8.add(var2);
            if (var2 instanceof Image) {
               this.__f_b_9710203407b8.add(var2);
               if (Recovered_b68981c32a9a.__f_i_bbeebd879e1d && this.__f_c_9710203407b8.contains(var2)) {
                  this.__f_c_9710203407b8.removeElement(var2);
               }
            } else if (var2 instanceof Sound || var2 instanceof AudioClip || var2 instanceof Player) {
               this.__f_d_9710203407b8.add(var2);
            } else if (var2 instanceof Node) {
               this.__f_e_9710203407b8.add(var2);
            } else {
               IImage var6;
               if (var2 instanceof Image2D && (var6 = Recovered_8760c541b2b3.__m_a_5e9af4fcfdd2((Image2D)var2)) != null) {
                  this.__f_b_9710203407b8.add(new Recovered_8760c541b2b3(var6));
               }
            }
         }

         if (var2 != null && var1.isArray()) {
            Class var10000 = var1;

            Class var15;
            while((var15 = var10000.getComponentType()).getComponentType() != null) {
               var10000 = var15;
            }

            if (!Recovered_00c4f6dde685.__m_a_53171c618a26(var15)) {
               return;
            }

            for(int var19 = 0; var19 < Array.getLength(var2); ++var19) {
               Object var22;
               if ((var22 = Array.get(var2, var19)) != null) {
                  this.__m_a_1a4a671cbc27(var22.getClass(), var22, var3 + '[' + var19 + ']');
               }
            }
         } else if (var2 != null && var2 instanceof Vector) {
            Enumeration var18 = ((Vector)var2).elements();

            while(var18.hasMoreElements()) {
               Object var14;
               if ((var14 = var18.nextElement()) != null) {
                  this.__m_a_1a4a671cbc27(var14.getClass(), var14, var3 + "(VectorElement)");
               }
            }
         } else if (var2 instanceof Hashtable) {
            Enumeration var8 = ((Hashtable)var2).keys();

            while(var8.hasMoreElements()) {
               Object var11 = var8.nextElement();
               Object var7;
               if ((var7 = ((Hashtable)var2).get(var11)) != null) {
                  this.__m_a_1a4a671cbc27(var7.getClass(), var7, var3 + "(HashtableKey=" + var11 + ")");
               }
            }
         } else if (var2 instanceof Object3D) {
            Field[] var12 = __m_a_81f51ebed9d8(var1);

            for(int var16 = 0; var16 < var12.length; ++var16) {
               String var20 = var12[var16].getName();
               var12[var16].setAccessible(true);
               Object var9 = Recovered_00c4f6dde685.__m_a_69050020ec7c(var2, var12[var16]);
               String var10 = var3 + '.' + var20;
               if (!var12[var16].getType().isPrimitive() && var9 != null) {
                  this.__m_a_1a4a671cbc27(var9.getClass(), var9, var10);
               }
            }
         } else if (Emulator.jarClasses.contains(var1.getName())
            || (__f_j_aff7202b29a5 != null ? __f_j_aff7202b29a5 : (__f_j_aff7202b29a5 = __m_b_406e808cae43("java.io.InputStream"))).isAssignableFrom(var1)) {
            Field[] var13 = __m_a_81f51ebed9d8(var1);

            for(int var17 = 0; var17 < var13.length; ++var17) {
               String var21 = var13[var17].getName();
               if (!Modifier.isFinal(var13[var17].getModifiers()) || !var13[var17].getType().isPrimitive()) {
                  var13[var17].setAccessible(true);
                  Object var23 = Recovered_00c4f6dde685.__m_a_69050020ec7c(var2, var13[var17]);
                  String var24 = var3 + '.' + var21;
                  if (!var13[var17].getType().isPrimitive() && var23 != null) {
                     this.__m_a_1a4a671cbc27(var23.getClass(), var23, var24);
                  }
               }
            }
         }
      }
   }

   private static Field[] __m_a_81f51ebed9d8(Class var0) {
      Vector var1 = new Vector();
      __m_a_d28ec6ad6aa5(var0, var1);
      Field[] var2 = new Field[var1.size()];

      for(int var3 = 0; var3 < var2.length; ++var3) {
         var2[var3] = (Field)var1.get(var3);
      }

      return var2;
   }

   private static void __m_a_d28ec6ad6aa5(Class var0, Vector var1) {
      try {
         if (var0.getSuperclass() != null) {
            __m_a_d28ec6ad6aa5(var0.getSuperclass(), var1);
         }

         Field[] var2 = var0.getDeclaredFields();

         for(int var3 = 0; var3 < var2.length; ++var3) {
            var1.add(var2[var3]);
         }
      } catch (Error var4) {
         Emulator.getEmulator().getLogStream().printStackTrace(var4.toString());
      }
   }

   public final int __m_a_2152224cb71d(Class var1, Object var2) {
      Field[] var3 = __m_a_81f51ebed9d8(var1);
      int var4 = 0;

      for(int var5 = 0; var5 < var3.length; ++var5) {
         Field var6;
         Class var7 = (var6 = var3[var5]).getType();
         if ((!Modifier.isFinal(var6.getModifiers()) || !var7.isPrimitive())
            && (!Modifier.isStatic(var6.getModifiers()) || var2 == null)
            && (Modifier.isStatic(var6.getModifiers()) || var2 != null)) {
            if (var7 != Long.TYPE && var7 != Double.TYPE) {
               var4 += 4;
            } else {
               var4 += 8;
            }
         }
      }

      if (var2 != null) {
         int var10000;
         int var10001;
         if (var1.isArray()) {
            var10000 = var4;
            var10001 = this.__m_b_2152224cb71d(var1, var2);
         } else {
            var4 += 12;
            int var10002;
            if (var1 == (__f_i_aff7202b29a5 != null ? __f_i_aff7202b29a5 : (__f_i_aff7202b29a5 = __m_b_406e808cae43("java.lang.String")))) {
               var10000 = var4;
               var10001 = 2;
               var10002 = ((String)var2).length();
            } else {
               if (var1 == (__f_k_aff7202b29a5 != null ? __f_k_aff7202b29a5 : (__f_k_aff7202b29a5 = __m_b_406e808cae43("javax.microedition.lcdui.Image")))) {
                  Image var8 = (Image)var2;
                  var10000 = var4;
                  var10001 = var8.getWidth();
                  var10002 = var8.getHeight();
               } else {
                  if (var1 != (__f_l_aff7202b29a5 != null ? __f_l_aff7202b29a5 : (__f_l_aff7202b29a5 = __m_b_406e808cae43("javax.microedition.m3g.Image2D")))) {
                     return var4;
                  }

                  Image2D var9 = (Image2D)var2;
                  var10000 = var4;
                  var10001 = var9.getWidth();
                  var10002 = var9.getHeight();
               }

               var10001 *= var10002;
               var10002 = 2;
            }

            var10001 *= var10002;
         }

         var4 = var10000 + var10001;
      }

      return var4;
   }

   private int __m_b_2152224cb71d(Class var1, Object var2) {
      int var3 = 0;
      var3 += 16;
      if (var1 == (__f_a_aff7202b29a5 != null ? __f_a_aff7202b29a5 : (__f_a_aff7202b29a5 = __m_b_406e808cae43("[J")))) {
         var3 = 16 + 8 * Array.getLength(var2);
      } else if (var1 == (__f_b_aff7202b29a5 != null ? __f_b_aff7202b29a5 : (__f_b_aff7202b29a5 = __m_b_406e808cae43("[I")))) {
         var3 = 16 + 4 * Array.getLength(var2);
      } else if (var1 == (__f_c_aff7202b29a5 != null ? __f_c_aff7202b29a5 : (__f_c_aff7202b29a5 = __m_b_406e808cae43("[S")))) {
         var3 = 16 + 2 * Array.getLength(var2);
      } else if (var1 == (__f_d_aff7202b29a5 != null ? __f_d_aff7202b29a5 : (__f_d_aff7202b29a5 = __m_b_406e808cae43("[B")))) {
         var3 = 16 + 1 * Array.getLength(var2);
      } else if (var1 == (__f_e_aff7202b29a5 != null ? __f_e_aff7202b29a5 : (__f_e_aff7202b29a5 = __m_b_406e808cae43("[Z")))) {
         var3 = 16 + 4 * Array.getLength(var2);
      } else if (var1 == (__f_g_aff7202b29a5 != null ? __f_g_aff7202b29a5 : (__f_g_aff7202b29a5 = __m_b_406e808cae43("[D")))) {
         var3 = 16 + 8 * Array.getLength(var2);
      } else if (var1 == (__f_f_aff7202b29a5 != null ? __f_f_aff7202b29a5 : (__f_f_aff7202b29a5 = __m_b_406e808cae43("[F")))) {
         var3 = 16 + 4 * Array.getLength(var2);
      } else if (var1 == (__f_h_aff7202b29a5 != null ? __f_h_aff7202b29a5 : (__f_h_aff7202b29a5 = __m_b_406e808cae43("[C")))) {
         var3 = 16 + 1 * Array.getLength(var2);
      } else {
         for(int var5 = Array.getLength(var2) - 1; var5 >= 0; --var5) {
            Object var4;
            if ((var4 = Array.get(var2, var5)) == null || !var4.getClass().isArray() && Recovered_00c4f6dde685.__m_a_53171c618a26(var1.getComponentType())) {
               var3 += 4;
            } else {
               var3 += this.__m_a_2152224cb71d(var4.getClass(), var4);
            }
         }
      }

      return var3;
   }

   private static Class __m_b_406e808cae43(String var0) {
      try {
         return Class.forName(var0, false, Emulator.getCustomClassLoader());
      } catch (ClassNotFoundException var3) {
         Emulator.AntiCrack(var3);
         throw new NoClassDefFoundError(var3.getMessage());
      }
   }

   static Class __m_a_406e808cae43(String var0) {
      return __m_b_406e808cae43(var0);
   }
}
