package emulator;

import java.util.ArrayList;
import net.java.games.input.Controller;
import net.java.games.input.ControllerEnvironment;
import net.java.games.input.Event;
import net.java.games.input.Component.Identifier;
import net.java.games.input.Component.Identifier.Axis;
import net.java.games.input.Component.Identifier.Button;
import net.java.games.input.Controller.Type;

public final class Recovered_76e5a2c81f30 {
   private static ArrayList __f_a_c1edc18eec77 = new ArrayList();
   private static ArrayList __f_b_c1edc18eec77 = new ArrayList();
   private static int __f_a_a83dd0ccbffe;
   private static boolean __f_a_bbeebd879e1d;
   private static String[][] __f_a_c92118c1f27a;
   private static boolean[][] __f_a_596b228b1cba;
   private static String __f_a_388008bbb2ba;

   private static void __m_b_da8c82d5d403() throws Exception {
      if (!__f_a_bbeebd879e1d) {
         try {
            Controller[] var1 = ControllerEnvironment.getDefaultEnvironment().getControllers();
            ArrayList var2 = new ArrayList();

            for(int var3 = 0; var3 < var1.length; ++var3) {
               Controller var4;
               if (!(var4 = var1[var3]).getType().equals(Type.KEYBOARD) && !var4.getType().equals(Type.MOUSE)) {
                  var2.add(var4);
               }
            }

            int var7 = var2.size();

            for(int var8 = 0; var8 < var7; ++var8) {
               __m_a_e6b1a5df6177((Controller)var2.get(var8));
            }

            __f_a_bbeebd879e1d = true;
         } catch (Throwable var6) {
            throw new Exception("Failed to initialise controllers", var6);
         }
      }
   }

   private static void __m_a_e6b1a5df6177(Controller var0) {
      Controller[] var1;
      if ((var1 = var0.getControllers()).length == 0) {
         __f_a_c1edc18eec77.add(var0);
         ++__f_a_a83dd0ccbffe;
         __f_b_c1edc18eec77.add(null);
      } else {
         for(int var2 = 0; var2 < var1.length; ++var2) {
            __m_a_e6b1a5df6177(var1[var2]);
         }
      }
   }

   public static int __m_a_8abf5c68719e() {
      return __f_a_a83dd0ccbffe;
   }

   public static Controller __m_a_a7f338f9a92c(int var0) {
      return (Controller)__f_a_c1edc18eec77.get(var0);
   }

   private static void __m_c_da8c82d5d403() {
      __f_a_c92118c1f27a = new String[__f_a_a83dd0ccbffe][19];

      for(int var0 = 0; var0 < __f_a_a83dd0ccbffe; ++var0) {
         __f_a_c92118c1f27a[var0][0] = "0";
         __f_a_c92118c1f27a[var0][1] = "1";
         __f_a_c92118c1f27a[var0][2] = "2";
         __f_a_c92118c1f27a[var0][3] = "3";
         __f_a_c92118c1f27a[var0][4] = "4";
         __f_a_c92118c1f27a[var0][5] = "5";
         __f_a_c92118c1f27a[var0][6] = "6";
         __f_a_c92118c1f27a[var0][7] = "7";
         __f_a_c92118c1f27a[var0][8] = "8";
         __f_a_c92118c1f27a[var0][9] = "12";
         __f_a_c92118c1f27a[var0][10] = "13";
         __f_a_c92118c1f27a[var0][11] = "14";
         __f_a_c92118c1f27a[var0][12] = "UP";
         __f_a_c92118c1f27a[var0][13] = "DOWN";
         __f_a_c92118c1f27a[var0][14] = "LEFT";
         __f_a_c92118c1f27a[var0][15] = "RIGHT";
         __f_a_c92118c1f27a[var0][16] = "9";
         __f_a_c92118c1f27a[var0][17] = "10";
         __f_a_c92118c1f27a[var0][18] = "11";
      }
   }

   public static void __m_a_df33d5f3f3c6(int var0, int var1, String var2) {
      __f_a_c92118c1f27a[var0][var1] = var2;
   }

   public static String __m_a_37a41657635e(int var0, int var1) {
      String var2;
      if (!(var2 = __f_a_c92118c1f27a[var0][var1]).equalsIgnoreCase("LEFT")
         && !var2.equalsIgnoreCase("RIGHT")
         && !var2.equalsIgnoreCase("UP")
         && !var2.equalsIgnoreCase("DOWN")) {
         var2 = "B_" + var2;
      }

      return var2;
   }

   private static int __m_a_361d0d54aa07(int var0, String var1) {
      int var2 = 0;

      while(var2 < 19 && !var1.equalsIgnoreCase(__f_a_c92118c1f27a[var0][var2])) {
         ++var2;
      }

      return var2 == 19 ? 10000 : __m_a_2f485d5ba3ab(Recovered_a85676b0b1eb.__f_a_0447afade992[var2]);
   }

   private static int __m_a_2f485d5ba3ab(String var0) {
      return Integer.parseInt(Recovered_a85676b0b1eb.__m_b_b52d34d97136(Integer.parseInt(var0)));
   }

   private static boolean __m_a_eef0755b5b4f(String var0) {
      __f_a_388008bbb2ba = var0;
      return Emulator.getEmulator().getProperty().updateController();
   }

   public static String __m_a_0e30dfc96608() {
      return __f_a_388008bbb2ba;
   }

   public static void __m_a_f633c984d8bb(boolean var0) {
      if (var0) {
         try {
            __m_b_da8c82d5d403();
            if (__f_a_a83dd0ccbffe > 0) {
               __f_a_596b228b1cba = new boolean[__f_a_a83dd0ccbffe][4];
               __m_c_da8c82d5d403();
            }

            return;
         } catch (Exception var2) {
            Emulator.getEmulator().getLogStream().println(var2.toString());
         }
      }

      __m_d_da8c82d5d403();
   }

   private static void __m_d_da8c82d5d403() {
      __f_a_bbeebd879e1d = false;
      __f_a_c1edc18eec77.clear();
      __f_a_a83dd0ccbffe = 0;
      __f_b_c1edc18eec77.clear();
      __f_a_596b228b1cba = (boolean[][])null;
      __f_a_c92118c1f27a = (String[][])null;
   }

   public static void __m_a_da8c82d5d403() {
      if (__f_a_bbeebd879e1d) {
         if (__f_a_a83dd0ccbffe != 0) {
            for(int var0 = 0; var0 < __f_a_a83dd0ccbffe; ++var0) {
               Controller var1;
               (var1 = __m_a_a7f338f9a92c(var0)).poll();
               Event var2 = new Event();
               if (var1.getEventQueue().getNextEvent(var2)) {
                  Identifier var4;
                  String var5 = (var4 = var2.getComponent().getIdentifier()).getName();
                  float var6 = var2.getValue();
                  if (var4 instanceof Button) {
                     int var7 = var2.getValue() == 1.0F ? 67108864 : 134217728;
                     int var8 = __m_a_361d0d54aa07(var0, var4.getName());
                     boolean var9 = false;
                     if (var7 == 67108864) {
                        var9 = __m_a_eef0755b5b4f(var4.getName());
                     }

                     if (!var9 && var8 != 10000) {
                        Emulator.getEventQueue().__m_a_df16004b03da(var7, var8);
                     }
                  } else {
                     int var10000;
                     float var10001;
                     if (var4.equals(Axis.POV)) {
                        float var10 = __m_a_f6c4892e3938(var6);
                        float var11 = __m_b_f6c4892e3938(var6);
                        __m_a_3ebc9ac54d57(var0, var10);
                        var10000 = var0;
                        var10001 = var11;
                     } else {
                        if (Math.abs(var6) < 0.05F) {
                           var6 = 0.0F;
                        }

                        if (var5.equalsIgnoreCase("x")) {
                           __m_a_3ebc9ac54d57(var0, var6);
                           continue;
                        }

                        if (!var5.equalsIgnoreCase("y")) {
                           continue;
                        }

                        var10000 = var0;
                        var10001 = var6;
                     }

                     __m_b_3ebc9ac54d57(var10000, var10001);
                  }
               }
            }
         }
      }
   }

   private static void __m_a_3ebc9ac54d57(int var0, float var1) {
      boolean[] var10000;
      byte var10001;
      boolean var10002;
      if (var1 == -1.0F) {
         if (__m_a_eef0755b5b4f("LEFT")) {
            return;
         }

         Emulator.getEventQueue().__m_a_df16004b03da(67108864, __m_a_361d0d54aa07(var0, "LEFT"));
         var10000 = __f_a_596b228b1cba[var0];
         var10001 = 0;
         var10002 = true;
      } else if (var1 == 1.0F) {
         if (__m_a_eef0755b5b4f("RIGHT")) {
            return;
         }

         Emulator.getEventQueue().__m_a_df16004b03da(67108864, __m_a_361d0d54aa07(var0, "RIGHT"));
         var10000 = __f_a_596b228b1cba[var0];
         var10001 = 1;
         var10002 = true;
      } else {
         if (__f_a_596b228b1cba[var0][0]) {
            Emulator.getEventQueue().__m_a_df16004b03da(134217728, __m_a_361d0d54aa07(var0, "LEFT"));
            var10000 = __f_a_596b228b1cba[var0];
            var10001 = 0;
         } else {
            if (!__f_a_596b228b1cba[var0][1]) {
               return;
            }

            Emulator.getEventQueue().__m_a_df16004b03da(134217728, __m_a_361d0d54aa07(var0, "RIGHT"));
            var10000 = __f_a_596b228b1cba[var0];
            var10001 = 1;
         }

         var10002 = false;
      }

      var10000[var10001] = var10002;
   }

   private static void __m_b_3ebc9ac54d57(int var0, float var1) {
      boolean[] var10000;
      byte var10001;
      boolean var10002;
      if (var1 == -1.0F) {
         if (__m_a_eef0755b5b4f("UP")) {
            return;
         }

         Emulator.getEventQueue().__m_a_df16004b03da(67108864, __m_a_361d0d54aa07(var0, "UP"));
         var10000 = __f_a_596b228b1cba[var0];
         var10001 = 2;
         var10002 = true;
      } else if (var1 == 1.0F) {
         if (__m_a_eef0755b5b4f("DOWN")) {
            return;
         }

         Emulator.getEventQueue().__m_a_df16004b03da(67108864, __m_a_361d0d54aa07(var0, "DOWN"));
         var10000 = __f_a_596b228b1cba[var0];
         var10001 = 3;
         var10002 = true;
      } else {
         if (__f_a_596b228b1cba[var0][2]) {
            Emulator.getEventQueue().__m_a_df16004b03da(134217728, __m_a_361d0d54aa07(var0, "UP"));
            var10000 = __f_a_596b228b1cba[var0];
            var10001 = 2;
         } else {
            if (!__f_a_596b228b1cba[var0][3]) {
               return;
            }

            Emulator.getEventQueue().__m_a_df16004b03da(134217728, __m_a_361d0d54aa07(var0, "DOWN"));
            var10000 = __f_a_596b228b1cba[var0];
            var10001 = 3;
         }

         var10002 = false;
      }

      var10000[var10001] = var10002;
   }

   private static float __m_a_f6c4892e3938(float var0) {
      if (var0 == 0.875F || var0 == 0.125F || var0 == 1.0F) {
         return -1.0F;
      } else {
         return var0 != 0.625F && var0 != 0.375F && var0 != 0.5F ? 0.0F : 1.0F;
      }
   }

   private static float __m_b_f6c4892e3938(float var0) {
      if (var0 == 0.875F || var0 == 0.625F || var0 == 0.75F) {
         return 1.0F;
      } else {
         return var0 != 0.125F && var0 != 0.375F && var0 != 0.25F ? 0.0F : -1.0F;
      }
   }
}
