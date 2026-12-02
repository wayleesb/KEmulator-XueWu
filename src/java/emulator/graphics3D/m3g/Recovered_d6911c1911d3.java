package emulator.graphics3D.m3g;

import javax.microedition.m3g.Camera;
import javax.microedition.m3g.Transform;

public final class Recovered_d6911c1911d3 {
   public static Camera __f_a_23ebd5e86ddb;
   public static Transform __f_a_761b728e6cdc = new Transform();
   private static Transform __f_b_761b728e6cdc = new Transform();

   public static void __m_a_b40c22b005ab(Camera var0, Transform var1) {
      if (var1 != null) {
         __f_b_761b728e6cdc.set(var1);
         __f_a_761b728e6cdc.set(var1);
         __f_a_761b728e6cdc.getImpl().__m_c_da8c82d5d403();
      } else {
         __f_b_761b728e6cdc.setIdentity();
         __f_a_761b728e6cdc.setIdentity();
      }

      __f_a_23ebd5e86ddb = var0;
   }

   public static Camera __m_a_a03cd1ce4254(Transform var0) {
      if (var0 != null) {
         var0.set(__f_b_761b728e6cdc);
      }

      return __f_a_23ebd5e86ddb;
   }
}
