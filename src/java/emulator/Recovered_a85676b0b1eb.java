package emulator;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Stack;

public final class Recovered_a85676b0b1eb {
   private static Hashtable __f_a_95b43b6092b0 = new Hashtable();
   private static Hashtable __f_b_95b43b6092b0 = new Hashtable();
   private static Hashtable __f_c_95b43b6092b0 = new Hashtable();
   public static Stack __f_a_9cee2271f508 = new Stack();
   public static String[] __f_a_0447afade992 = new String[]{
      "48", "55", "56", "57", "52", "53", "54", "49", "50", "51", "42", "47", "1", "2", "3", "4", "13", "10", "11"
   };

   public static String __m_a_b52d34d97136(int var0) {
      String var1;
      return __m_a_7b622a9996ce(var1 = __f_a_0447afade992[var0]);
   }

   public static String __m_a_7b622a9996ce(String var0) {
      String var1;
      if ((var1 = (String)__f_c_95b43b6092b0.get(var0)) == null) {
         int var2;
         if ((var2 = Integer.parseInt(var0)) >= 65 && var2 <= 122) {
            char[] var3 = new char[]{(char)var2};
            return new String(var3).toUpperCase();
         } else {
            return var1;
         }
      } else {
         return (String)__f_c_95b43b6092b0.get(var0);
      }
   }

   public static String __m_b_7b622a9996ce(String var0) {
      Enumeration var1 = __f_c_95b43b6092b0.keys();
      String var2 = null;

      while(var1.hasMoreElements()) {
         String var3 = (String)var1.nextElement();
         if (((String)__f_c_95b43b6092b0.get(var3)).equalsIgnoreCase(var0)) {
            var2 = var3;
            break;
         }
      }

      if (var2 == "80") {
         var2 = "13";
      }

      if (var2 == null && var0.length() == 1) {
         var2 = String.valueOf(var0.toLowerCase().charAt(0));
      }

      return var2;
   }

   public static int __m_a_0f7a48eca20d(int var0) {
      int var1 = 0;
      switch(var0) {
         case 1:
            var1 = Recovered_62252cc3694f.__m_a_2f485d5ba3ab("KEY_UP") != 0 ? Recovered_62252cc3694f.__m_a_2f485d5ba3ab("KEY_UP") : 1;
            break;
         case 2:
            var1 = Recovered_62252cc3694f.__m_a_2f485d5ba3ab("KEY_LEFT") != 0 ? Recovered_62252cc3694f.__m_a_2f485d5ba3ab("KEY_LEFT") : 2;
         case 3:
         case 4:
         case 7:
         default:
            break;
         case 5:
            var1 = Recovered_62252cc3694f.__m_a_2f485d5ba3ab("KEY_RIGHT") != 0 ? Recovered_62252cc3694f.__m_a_2f485d5ba3ab("KEY_RIGHT") : 5;
            break;
         case 6:
            var1 = Recovered_62252cc3694f.__m_a_2f485d5ba3ab("KEY_DOWN") != 0 ? Recovered_62252cc3694f.__m_a_2f485d5ba3ab("KEY_DOWN") : 6;
            break;
         case 8:
            var1 = Recovered_62252cc3694f.__m_a_2f485d5ba3ab("KEY_FIRE") != 0 ? Recovered_62252cc3694f.__m_a_2f485d5ba3ab("KEY_FIRE") : 8;
      }

      return var1;
   }

   private static void __m_b_da8c82d5d403() {
      int var0 = __m_a_0f7a48eca20d(8);
      int var1 = __m_a_0f7a48eca20d(1);
      int var2 = __m_a_0f7a48eca20d(2);
      int var3 = __m_a_0f7a48eca20d(6);
      int var4 = __m_a_0f7a48eca20d(5);
      int var5 = Recovered_62252cc3694f.__m_a_2f485d5ba3ab("KEY_S1") != 0 ? Recovered_62252cc3694f.__m_a_2f485d5ba3ab("KEY_S1") : 21;
      int var6 = Recovered_62252cc3694f.__m_a_2f485d5ba3ab("KEY_S2") != 0 ? Recovered_62252cc3694f.__m_a_2f485d5ba3ab("KEY_S2") : 22;
      __f_b_95b43b6092b0.clear();
      __f_b_95b43b6092b0.put("NUM_0", "48");
      __f_b_95b43b6092b0.put("NUM_1", "49");
      __f_b_95b43b6092b0.put("NUM_2", "50");
      __f_b_95b43b6092b0.put("NUM_3", "51");
      __f_b_95b43b6092b0.put("NUM_4", "52");
      __f_b_95b43b6092b0.put("NUM_5", "53");
      __f_b_95b43b6092b0.put("NUM_6", "54");
      __f_b_95b43b6092b0.put("NUM_7", "55");
      __f_b_95b43b6092b0.put("NUM_8", "56");
      __f_b_95b43b6092b0.put("NUM_9", "57");
      __f_b_95b43b6092b0.put("*", "42");
      __f_b_95b43b6092b0.put("#", "35");
      __f_b_95b43b6092b0.put("UP", String.valueOf(var1));
      __f_b_95b43b6092b0.put("DOWN", String.valueOf(var3));
      __f_b_95b43b6092b0.put("LEFT", String.valueOf(var2));
      __f_b_95b43b6092b0.put("RIGHT", String.valueOf(var4));
      __f_b_95b43b6092b0.put("MIDDLE", String.valueOf(var0));
      __f_b_95b43b6092b0.put("S1", String.valueOf(var5));
      __f_b_95b43b6092b0.put("S2", String.valueOf(var6));
   }

   private static void __m_c_da8c82d5d403() {
      __f_a_95b43b6092b0.clear();
      __f_a_95b43b6092b0.put(__f_a_0447afade992[0], "NUM_0");
      __f_a_95b43b6092b0.put(__f_a_0447afade992[1], "NUM_1");
      __f_a_95b43b6092b0.put(__f_a_0447afade992[2], "NUM_2");
      __f_a_95b43b6092b0.put(__f_a_0447afade992[3], "NUM_3");
      __f_a_95b43b6092b0.put(__f_a_0447afade992[4], "NUM_4");
      __f_a_95b43b6092b0.put(__f_a_0447afade992[5], "NUM_5");
      __f_a_95b43b6092b0.put(__f_a_0447afade992[6], "NUM_6");
      __f_a_95b43b6092b0.put(__f_a_0447afade992[7], "NUM_7");
      __f_a_95b43b6092b0.put(__f_a_0447afade992[8], "NUM_8");
      __f_a_95b43b6092b0.put(__f_a_0447afade992[9], "NUM_9");
      __f_a_95b43b6092b0.put(__f_a_0447afade992[10], "*");
      __f_a_95b43b6092b0.put(__f_a_0447afade992[11], "#");
      __f_a_95b43b6092b0.put(__f_a_0447afade992[12], "UP");
      __f_a_95b43b6092b0.put(__f_a_0447afade992[13], "DOWN");
      __f_a_95b43b6092b0.put(__f_a_0447afade992[14], "LEFT");
      __f_a_95b43b6092b0.put(__f_a_0447afade992[15], "RIGHT");
      __f_a_95b43b6092b0.put(__f_a_0447afade992[16], "MIDDLE");
      __f_a_95b43b6092b0.put(__f_a_0447afade992[17], "S1");
      __f_a_95b43b6092b0.put(__f_a_0447afade992[18], "S2");
   }

   public static void __m_a_47b608bee6b9(int var0, String var1) {
      if (var1 != null) {
         __f_a_0447afade992[var0] = var1;
      }
   }

   public static boolean __m_a_9a6ad9dfe596(int var0) {
      return Integer.parseInt(__m_b_b52d34d97136(Integer.parseInt(__f_a_0447afade992[17]))) == var0;
   }

   public static boolean __m_b_9a6ad9dfe596(int var0) {
      return Integer.parseInt(__m_b_b52d34d97136(Integer.parseInt(__f_a_0447afade992[18]))) == var0;
   }

   public static int __m_a_8abf5c68719e() {
      return Integer.parseInt((String)__f_b_95b43b6092b0.get("S1"));
   }

   public static int __m_b_8abf5c68719e() {
      return Integer.parseInt((String)__f_b_95b43b6092b0.get("S2"));
   }

   public static void __m_a_da8c82d5d403() {
      __m_b_da8c82d5d403();
      __m_c_da8c82d5d403();
   }

   public static String __m_b_b52d34d97136(int var0) {
      if (var0 == 80) {
         var0 = 13;
      }

      Object var1;
      return (var1 = __f_a_95b43b6092b0.get(String.valueOf(var0))) == null ? null : (String)__f_b_95b43b6092b0.get(var1);
   }

   static {
      __f_c_95b43b6092b0.put("48", "NUM_0");
      __f_c_95b43b6092b0.put("49", "NUM_1");
      __f_c_95b43b6092b0.put("50", "NUM_2");
      __f_c_95b43b6092b0.put("51", "NUM_3");
      __f_c_95b43b6092b0.put("52", "NUM_4");
      __f_c_95b43b6092b0.put("53", "NUM_5");
      __f_c_95b43b6092b0.put("54", "NUM_6");
      __f_c_95b43b6092b0.put("55", "NUM_7");
      __f_c_95b43b6092b0.put("56", "NUM_8");
      __f_c_95b43b6092b0.put("57", "NUM_9");
      __f_c_95b43b6092b0.put("47", "Key /");
      __f_c_95b43b6092b0.put("46", "Key .");
      __f_c_95b43b6092b0.put("42", "Key *");
      __f_c_95b43b6092b0.put("10", "F1");
      __f_c_95b43b6092b0.put("11", "F2");
      __f_c_95b43b6092b0.put("12", "F3");
      __f_c_95b43b6092b0.put("13", "F4");
      __f_c_95b43b6092b0.put("14", "F5");
      __f_c_95b43b6092b0.put("15", "F6");
      __f_c_95b43b6092b0.put("16", "F7");
      __f_c_95b43b6092b0.put("17", "F8");
      __f_c_95b43b6092b0.put("18", "F9");
      __f_c_95b43b6092b0.put("19", "F10");
      __f_c_95b43b6092b0.put("20", "F11");
      __f_c_95b43b6092b0.put("21", "F12");
      __f_c_95b43b6092b0.put("1", "UP");
      __f_c_95b43b6092b0.put("2", "DOWN");
      __f_c_95b43b6092b0.put("3", "LEFT");
      __f_c_95b43b6092b0.put("4", "RIGHT");
      __f_c_95b43b6092b0.put("5", "PageUp");
      __f_c_95b43b6092b0.put("6", "PageDown");
      __f_c_95b43b6092b0.put("7", "Home");
      __f_c_95b43b6092b0.put("8", "End");
      __f_c_95b43b6092b0.put("9", "Insert");
      __f_c_95b43b6092b0.put("13", "Enter");
      __f_c_95b43b6092b0.put("80", "Enter");
   }
}
