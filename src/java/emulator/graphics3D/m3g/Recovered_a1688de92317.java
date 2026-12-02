package emulator.graphics3D.m3g;

import javax.microedition.m3g.Appearance;
import javax.microedition.m3g.Mesh;
import javax.microedition.m3g.Node;
import javax.microedition.m3g.Sprite3D;
import javax.microedition.m3g.Transform;

public final class Recovered_a1688de92317 {
   public Node __f_a_fc7b74858bab;
   public Transform __f_a_761b728e6cdc;
   public int __f_a_a83dd0ccbffe;
   public int __f_b_a83dd0ccbffe;
   public float __f_a_f67ab10ad4e4;

   public Recovered_a1688de92317(Node var1, Transform var2, int var3, Recovered_f553c428da6f var4) {
      this.__f_a_fc7b74858bab = var1;
      this.__f_a_761b728e6cdc = new Transform(var2);
      this.__f_a_a83dd0ccbffe = var3;
      Recovered_a1688de92317 var10000;
      Appearance var10001;
      if (var1 instanceof Sprite3D) {
         var10000 = this;
         var10001 = ((Sprite3D)var1).getAppearance();
      } else {
         var10000 = this;
         var10001 = ((Mesh)var1).getAppearance(var3);
      }

      var10000.__f_b_a83dd0ccbffe = __m_a_75736ff0d06b(var10001);
      this.__f_a_f67ab10ad4e4 = var4.__m_a_1f4b92927094(var1);
   }

   private static int __m_a_75736ff0d06b(Appearance var0) {
      int var1 = var0.getLayer() << 25;
      if (var0.getCompositingMode() != null && var0.getCompositingMode().getBlending() != 68) {
         var1 += 16777216;
      }

      return var1;
   }
}
