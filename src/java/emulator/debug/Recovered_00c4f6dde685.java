package emulator.debug;

import emulator.Emulator;
import java.lang.reflect.Array;
import java.lang.reflect.Field;

public final class Recovered_00c4f6dde685 {
   static Class __f_a_aff7202b29a5;

   public static String __m_a_514a84142616(Class var0) {
      return !var0.isArray() ? var0.getName() : __m_a_7b622a9996ce(var0.getName());
   }

   public static String __m_a_7b622a9996ce(String var0) {
      if (var0 == null) {
         return var0;
      } else {
         int var1;
         if ((var1 = var0.lastIndexOf(91)) == -1) {
            return var0;
         } else {
            label34: {
               String var10000;
               switch((var0 = var0.substring(var1 + 1)).charAt(0)) {
                  case 'B':
                     var10000 = "byte";
                     break;
                  case 'C':
                     var10000 = "char";
                     break;
                  case 'D':
                     var10000 = "double";
                     break;
                  case 'E':
                  case 'G':
                  case 'H':
                  case 'K':
                  case 'M':
                  case 'N':
                  case 'O':
                  case 'P':
                  case 'Q':
                  case 'R':
                  case 'T':
                  case 'U':
                  case 'W':
                  case 'X':
                  case 'Y':
                  default:
                     break label34;
                  case 'F':
                     var10000 = "float";
                     break;
                  case 'I':
                     var10000 = "int";
                     break;
                  case 'J':
                     var10000 = "long";
                     break;
                  case 'L':
                     var10000 = var0.substring(1, var0.length() - 1);
                     break;
                  case 'S':
                     var10000 = "short";
                     break;
                  case 'V':
                     var10000 = "void";
                     break;
                  case 'Z':
                     var10000 = "boolean";
               }

               var0 = var10000;
            }

            for(int var2 = var1; var2 >= 0; --var2) {
               var0 = var0 + "[]";
            }

            return var0;
         }
      }
   }

   public static boolean __m_a_53171c618a26(Class var0) {
      if (var0 == Integer.TYPE) {
         return false;
      } else if (var0 == Boolean.TYPE) {
         return false;
      } else if (var0 == Byte.TYPE) {
         return false;
      } else if (var0 == Short.TYPE) {
         return false;
      } else if (var0 == Long.TYPE) {
         return false;
      } else if (var0 == Float.TYPE) {
         return false;
      } else if (var0 == Double.TYPE) {
         return false;
      } else if (var0 == Character.TYPE) {
         return false;
      } else if (var0 == (__f_a_aff7202b29a5 != null ? __f_a_aff7202b29a5 : (__f_a_aff7202b29a5 = __m_a_406e808cae43("java.lang.String")))) {
         return false;
      } else {
         return !var0.isArray();
      }
   }

   public static String __m_a_2493f782c357(Object var0, int var1, boolean var2) {
      if (var0 != null && var0.getClass().isArray()) {
         Object var3;
         if ((var3 = Array.get(var0, var1)) == null) {
            return "null";
         } else {
            Class var4;
            if ((var4 = var0.getClass().getComponentType()) == Integer.TYPE) {
               return var2 ? "0x" + Integer.toHexString(Array.getInt(var0, var1)) : String.valueOf(Array.getInt(var0, var1));
            } else if (var4 == Boolean.TYPE) {
               return String.valueOf(Array.getBoolean(var0, var1));
            } else if (var4 == Byte.TYPE) {
               return var2 ? "0x" + Integer.toHexString(Array.getByte(var0, var1)) : String.valueOf(Array.getByte(var0, var1));
            } else if (var4 == Short.TYPE) {
               return var2 ? "0x" + Integer.toHexString(Array.getShort(var0, var1)) : String.valueOf(Array.getShort(var0, var1));
            } else if (var4 == Long.TYPE) {
               return var2 ? "0x" + Long.toHexString(Array.getLong(var0, var1)) : String.valueOf(Array.getLong(var0, var1));
            } else if (var4 == Float.TYPE) {
               return String.valueOf(Array.getFloat(var0, var1));
            } else if (var4 == Double.TYPE) {
               return String.valueOf(Array.getDouble(var0, var1));
            } else if (var4 == Character.TYPE) {
               return String.valueOf(Array.getChar(var0, var1));
            } else if (var4 == (__f_a_aff7202b29a5 != null ? __f_a_aff7202b29a5 : (__f_a_aff7202b29a5 = __m_a_406e808cae43("java.lang.String")))) {
               return String.valueOf(var3);
            } else {
               return !var4.isArray() ? var3.toString() : "[" + Array.getLength(var3) + "]";
            }
         }
      } else {
         return "null";
      }
   }

   public static void __m_a_4f04a5aa0cc9(Object var0, int var1, String var2) {
      if (var0 != null && var0.getClass().isArray()) {
         if (Array.get(var0, var1) != null) {
            int var4;
            if ((var4 = var2.startsWith("0x") ? 16 : 10) == 16) {
               var2 = var2.substring(2);
            }

            Class var5;
            if ((var5 = var0.getClass().getComponentType()) == Long.TYPE) {
               Array.setLong(var0, var1, Long.parseLong(var2, var4));
            } else if (var5 == Integer.TYPE) {
               Array.setInt(var0, var1, Integer.parseInt(var2, var4));
            } else if (var5 == Short.TYPE) {
               Array.setShort(var0, var1, (short)Integer.parseInt(var2, var4));
            } else if (var5 == Byte.TYPE) {
               Array.setByte(var0, var1, (byte)Integer.parseInt(var2, var4));
            } else if (var5 == Boolean.TYPE) {
               Array.setBoolean(var0, var1, Boolean.valueOf(var2).booleanValue());
            } else if (var5 == Float.TYPE) {
               Array.setFloat(var0, var1, Float.parseFloat(var2));
            } else if (var5 == Double.TYPE) {
               Array.setDouble(var0, var1, Double.parseDouble(var2));
            } else if (var5 == Character.TYPE) {
               Array.setChar(var0, var1, var2.charAt(0));
            } else {
               if (var5 == (__f_a_aff7202b29a5 != null ? __f_a_aff7202b29a5 : (__f_a_aff7202b29a5 = __m_a_406e808cae43("java.lang.String")))) {
                  Array.set(var0, var1, var2);
               }
            }
         }
      }
   }

   public static String __m_a_1d05f64fc2d8(Object var0, Field var1, boolean var2) {
      try {
         if (var1.get(var0) == null) {
            return "null";
         } else if (var1.getType() == Integer.TYPE) {
            return var2 ? "0x" + Integer.toHexString(var1.getInt(var0)) : String.valueOf(var1.getInt(var0));
         } else if (var1.getType() == Boolean.TYPE) {
            return String.valueOf(var1.getBoolean(var0));
         } else if (var1.getType() == Byte.TYPE) {
            return var2 ? "0x" + Integer.toHexString(var1.getByte(var0)) : String.valueOf(var1.getByte(var0));
         } else if (var1.getType() == Short.TYPE) {
            return var2 ? "0x" + Integer.toHexString(var1.getShort(var0)) : String.valueOf(var1.getShort(var0));
         } else if (var1.getType() == Long.TYPE) {
            return var2 ? "0x" + Long.toHexString(var1.getLong(var0)) : String.valueOf(var1.getLong(var0));
         } else if (var1.getType() == Float.TYPE) {
            return String.valueOf(var1.getFloat(var0));
         } else if (var1.getType() == Double.TYPE) {
            return String.valueOf(var1.getDouble(var0));
         } else if (var1.getType() == Character.TYPE) {
            return String.valueOf(var1.getChar(var0));
         } else if (var1.getType() == (__f_a_aff7202b29a5 != null ? __f_a_aff7202b29a5 : (__f_a_aff7202b29a5 = __m_a_406e808cae43("java.lang.String")))) {
            return String.valueOf(var1.get(var0));
         } else {
            return !var1.getType().isArray() ? var1.get(var0).toString() : "[" + Array.getLength(var1.get(var0)) + "]";
         }
      } catch (Exception var4) {
         return "!!error!!";
      }
   }

   public static void __m_a_a04afd9744d5(Object var0, Field var1, String var2) {
      try {
         int var3;
         if ((var3 = var2.startsWith("0x") ? 16 : 10) == 16) {
            var2 = var2.substring(2);
         }

         if (var1.getType() == Long.TYPE) {
            var1.setLong(var0, Long.parseLong(var2, var3));
         } else if (var1.getType() == Integer.TYPE) {
            var1.setInt(var0, Integer.parseInt(var2, var3));
         } else if (var1.getType() == Short.TYPE) {
            var1.setShort(var0, (short)Integer.parseInt(var2, var3));
         } else if (var1.getType() == Byte.TYPE) {
            var1.setByte(var0, (byte)Integer.parseInt(var2, var3));
         } else if (var1.getType() == Boolean.TYPE) {
            var1.setBoolean(var0, Boolean.valueOf(var2).booleanValue());
         } else if (var1.getType() == Float.TYPE) {
            var1.setFloat(var0, Float.parseFloat(var2));
         } else if (var1.getType() == Double.TYPE) {
            var1.setDouble(var0, Double.parseDouble(var2));
         } else {
            if (var1.getType() != Character.TYPE) {
               if (var1.getType() == (__f_a_aff7202b29a5 != null ? __f_a_aff7202b29a5 : (__f_a_aff7202b29a5 = __m_a_406e808cae43("java.lang.String")))) {
                  var1.set(var0, var2);
               }

               return;
            }

            var1.setChar(var0, var2.charAt(0));
         }
      } catch (Exception var4) {
         Emulator.getEmulator().getLogStream().println(var4.toString());
      }
   }

   public static Object __m_a_69050020ec7c(Object var0, Field var1) {
      try {
         return var1.get(var0);
      } catch (Exception var3) {
         return null;
      }
   }

   private static Class __m_a_406e808cae43(String var0) {
      try {
         return Class.forName(var0);
      } catch (ClassNotFoundException var3) {
         Emulator.AntiCrack(var3);
         throw new NoClassDefFoundError(var3.getMessage());
      }
   }
}
