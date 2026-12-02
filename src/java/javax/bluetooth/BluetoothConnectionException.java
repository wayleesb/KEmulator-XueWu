package javax.bluetooth;

import java.io.IOException;

public class BluetoothConnectionException extends IOException {
   private static final long serialVersionUID = 1L;
   int __f_a_a83dd0ccbffe;
   public static final int UNKNOWN_PSM = 1;
   public static final int SECURITY_BLOCK = 2;
   public static final int NO_RESOURCES = 3;
   public static final int FAILED_NOINFO = 4;
   public static final int TIMEOUT = 5;
   public static final int UNACCEPTABLE_PARAMS = 6;

   public BluetoothConnectionException(int var1) {
      this(var1, null);
   }

   public BluetoothConnectionException(int var1, String var2) {
      super(__m_a_8a91df81bdad(var1, var2));
   }

   public int getStatus() {
      return this.__f_a_a83dd0ccbffe;
   }

   private static final String __m_a_8a91df81bdad(int var0, String var1) {
      Object var2 = null;
      String var3;
      switch(var0) {
         case 1:
            var3 = "UNKNOWN_PSM";
            break;
         case 2:
            var3 = "SECURITY_BLOCK";
            break;
         case 3:
            var3 = "NO_RESOURCES";
            break;
         case 4:
            var3 = "FAILED_NOINFO";
            break;
         case 5:
            var3 = "TIMEOUT";
            break;
         case 6:
            var3 = "UNACCEPTABLE_PARAMS";
            break;
         default:
            throw new IllegalArgumentException("Invalid error code");
      }

      return var1 != null ? var3 + ":" + var1 : var3;
   }
}
