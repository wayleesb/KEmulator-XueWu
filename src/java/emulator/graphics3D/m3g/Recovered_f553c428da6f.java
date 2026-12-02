package emulator.graphics3D.m3g;

import java.util.Vector;
import javax.microedition.m3g.Group;
import javax.microedition.m3g.Mesh;
import javax.microedition.m3g.Node;
import javax.microedition.m3g.SkinnedMesh;
import javax.microedition.m3g.Sprite3D;
import javax.microedition.m3g.Transform;

public final class Recovered_f553c428da6f {
   private static Recovered_f553c428da6f __f_a_cfa51de80261;
   private static Recovered_f553c428da6f __f_b_cfa51de80261;
   private Node __f_a_fc7b74858bab;
   private Vector __f_a_9710203407b8 = new Vector();

   private Recovered_f553c428da6f() {
   }

   public static Recovered_f553c428da6f __m_a_7e346e95f2e5() {
      if (__f_a_cfa51de80261 == null) {
         __f_a_cfa51de80261 = new Recovered_f553c428da6f();
      }

      return __f_a_cfa51de80261;
   }

   public static Recovered_f553c428da6f __m_b_7e346e95f2e5() {
      if (__f_b_cfa51de80261 == null) {
         __f_b_cfa51de80261 = new Recovered_f553c428da6f();
      }

      return __f_b_cfa51de80261;
   }

   private void __m_a_358ff2581394(Recovered_a1688de92317 var1) {
      Object var2 = null;
      int var3 = 0;

      while(var3 < this.__f_a_9710203407b8.size() && ((Recovered_a1688de92317)this.__f_a_9710203407b8.get(var3)).__f_b_a83dd0ccbffe <= var1.__f_b_a83dd0ccbffe) {
         ++var3;
      }

      this.__f_a_9710203407b8.insertElementAt(var1, var3);
   }

   public final int __m_a_8abf5c68719e() {
      return this.__f_a_9710203407b8.size();
   }

   public final void __m_a_da8c82d5d403() {
      this.__f_a_9710203407b8.clear();
      this.__f_a_fc7b74858bab = null;
   }

   public final Recovered_a1688de92317 __m_a_07f819c06857(int var1) {
      return (Recovered_a1688de92317)this.__f_a_9710203407b8.get(var1);
   }

   public final boolean __m_a_b9bce9c906a7(Node var1) {
      Node var10000 = var1;

      while(true) {
         Node var2 = var10000;
         if (var10000 == null) {
            break;
         }

         if (!var2.isRenderingEnabled()) {
            return false;
         }

         if (this.__f_a_fc7b74858bab == null || var2 == this.__f_a_fc7b74858bab) {
            break;
         }

         var10000 = var2.getParent();
      }

      return true;
   }

   public final float __m_a_1f4b92927094(Node var1) {
      float var2 = var1.getAlphaFactor();
      Node var10000 = var1;

      while(true) {
         Node var3 = var10000;
         if (var10000.getParent() == null || var1 == this.__f_a_fc7b74858bab) {
            return var2;
         }

         var2 *= var3.getAlphaFactor();
         var10000 = var3.getParent();
      }
   }

   public final void __m_a_2f580d9d9ee0(Node var1, Transform var2) {
      this.__f_a_fc7b74858bab = var1;
      this.__m_b_2f580d9d9ee0(var1, var2);
   }

   private void __m_b_2f580d9d9ee0(Node var1, Transform var2) {
      if (this.__m_a_b9bce9c906a7(var1)) {
         if (var2 == null) {
            var2 = new Transform();
         }

         if (var1 instanceof Sprite3D) {
            Sprite3D var9;
            if ((var9 = (Sprite3D)var1).getAppearance() != null && var9.getCropWidth() != 0 && var9.getCropHeight() != 0) {
               this.__m_a_358ff2581394(new Recovered_a1688de92317(var1, var2, 0, this));
            }
         } else {
            if (var1 instanceof Mesh) {
               int var3 = ((Mesh)var1).getSubmeshCount();

               for(int var4 = 0; var4 < var3; ++var4) {
                  if (((Mesh)var1).getAppearance(var4) != null) {
                     this.__m_a_358ff2581394(new Recovered_a1688de92317(var1, var2, var4, this));
                  }
               }

               if (var1 instanceof SkinnedMesh) {
                  Group var10 = ((SkinnedMesh)var1).getSkeleton();
                  Transform var5 = new Transform();
                  Transform var6 = new Transform(var2);
                  var10.getCompositeTransform(var5);
                  var6.postMultiply(var5);
                  this.__m_b_2f580d9d9ee0(((SkinnedMesh)var1).getSkeleton(), var6);
                  return;
               }
            } else if (var1 instanceof Group) {
               Transform var8 = new Transform();
               Transform var11 = new Transform(var2);
               Group var12 = (Group)var1;

               for(int var7 = 0; var7 < var12.getChildCount(); ++var7) {
                  Node var13;
                  (var13 = var12.getChild(var7)).getCompositeTransform(var8);
                  var8.preMultiply(var11);
                  this.__m_b_2f580d9d9ee0(var13, var8);
               }
            }
         }
      }
   }
}
