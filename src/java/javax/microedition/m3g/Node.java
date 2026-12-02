package javax.microedition.m3g;

import emulator.graphics3D.G3DUtils;
import emulator.graphics3D.Recovered_bb82f6304dab;
import emulator.graphics3D.Recovered_c1153893cdb8;

public abstract class Node extends Transformable {
   public static final int NONE = 144;
   public static final int ORIGIN = 145;
   public static final int X_AXIS = 146;
   public static final int Y_AXIS = 147;
   public static final int Z_AXIS = 148;
   Node __f_a_fc7b74858bab = null;
   private boolean __f_a_bbeebd879e1d = true;
   private boolean __f_b_bbeebd879e1d = true;
   private float __f_a_f67ab10ad4e4 = 1.0F;
   private int __f_b_a83dd0ccbffe = -1;
   private int __f_c_a83dd0ccbffe;
   private int __f_d_a83dd0ccbffe;
   private Node __f_b_fc7b74858bab;
   private Node __f_c_fc7b74858bab;
   private boolean __f_c_bbeebd879e1d;
   protected Node m_duplicatedNode;

   Node() {
      this.__f_c_a83dd0ccbffe = this.__f_d_a83dd0ccbffe = 144;
      this.__f_b_fc7b74858bab = this.__f_c_fc7b74858bab = null;
      this.__f_c_bbeebd879e1d = false;
   }

   public void setRenderingEnable(boolean var1) {
      this.__f_a_bbeebd879e1d = var1;
   }

   public void setPickingEnable(boolean var1) {
      this.__f_b_bbeebd879e1d = var1;
   }

   public void setScope(int var1) {
      this.__f_b_a83dd0ccbffe = var1;
   }

   public void setAlphaFactor(float var1) {
      if (!(var1 < 0.0F) && !(var1 > 1.0F)) {
         this.__f_a_f67ab10ad4e4 = var1;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public boolean isRenderingEnabled() {
      return this.__f_a_bbeebd879e1d;
   }

   public boolean isPickingEnabled() {
      return this.__f_b_bbeebd879e1d;
   }

   public int getScope() {
      return this.__f_b_a83dd0ccbffe;
   }

   public float getAlphaFactor() {
      return this.__f_a_f67ab10ad4e4;
   }

   public Node getParent() {
      return this.__f_a_fc7b74858bab;
   }

   public boolean getTransformTo(Node var1, Transform var2) {
      if (var1 != null && var2 != null) {
         Transform var3 = new Transform();
         Transform var4 = new Transform();
         Transform var5 = new Transform();
         Node var6 = this;
         Node var7 = var1;
         if (this.getRoot() != var1.getRoot()) {
            return false;
         } else {
            int var8 = var1.getDepth();

            int var9;
            for(var9 = this.getDepth(); var9 > var8; var6 = var6.__f_a_fc7b74858bab) {
               var6.getCompositeTransform(var5);
               var4.preMultiply(var5);
               --var9;
            }

            while(var8 > var9) {
               var7.getCompositeTransform(var5);
               var3.preMultiply(var5);
               --var8;
               var7 = var7.__f_a_fc7b74858bab;
            }

            while(var6 != var7) {
               var6.getCompositeTransform(var5);
               var4.preMultiply(var5);
               var6 = var6.__f_a_fc7b74858bab;
               var7.getCompositeTransform(var5);
               var3.preMultiply(var5);
               var7 = var7.__f_a_fc7b74858bab;
            }

            var3.getImpl().__m_c_da8c82d5d403();
            var3.postMultiply(var4);
            var2.set(var3);
            return true;
         }
      } else {
         throw new NullPointerException();
      }
   }

   protected int getDepth() {
      Node var1 = this;

      int var2;
      for(var2 = 0; var1.__f_a_fc7b74858bab != null; ++var2) {
         var1 = var1.__f_a_fc7b74858bab;
      }

      return var2;
   }

   protected boolean isParentOf(Node var1) {
      Node var10000 = var1;

      while(true) {
         Node var2 = var10000;
         if (var10000 == null) {
            return false;
         }

         if (this.equals(var2)) {
            return true;
         }

         var10000 = var2.getParent();
      }
   }

   protected boolean isDescendantOf(Node var1) {
      Node var10000 = this.__f_a_fc7b74858bab;

      while(true) {
         Node var2 = var10000;
         if (var10000 == null) {
            return false;
         }

         if (var1.equals(var2)) {
            return true;
         }

         var10000 = var2.getParent();
      }
   }

   public final void align(Node var1) {
      this.alignment(var1);
   }

   protected void alignment(Node var1) {
      Node var10000;
      Node var10001;
      if (var1 == null) {
         var10000 = this;
         var10001 = this;
      } else {
         var10000 = this;
         var10001 = var1;
      }

      var10000.computeAlignment(var10001, null, null, null, null);
   }

   protected void computeAlignment(
      Node var1, Recovered_bb82f6304dab var2, Recovered_bb82f6304dab var3, Recovered_bb82f6304dab var4, Recovered_bb82f6304dab var5
   ) {
      Node var6 = this.getRoot();
      if (this.__f_c_fc7b74858bab == null || !this.__f_c_fc7b74858bab.isDescendantOf(this) && this.__f_c_fc7b74858bab.getRoot() == var6) {
         if (this.__f_b_fc7b74858bab == null || !this.__f_b_fc7b74858bab.isDescendantOf(this) && this.__f_b_fc7b74858bab.getRoot() == var6) {
            Transform var7 = new Transform();
            Transform var8 = new Transform();
            Recovered_bb82f6304dab var9 = new Recovered_bb82f6304dab();
            Recovered_c1153893cdb8 var10 = new Recovered_c1153893cdb8(0.0F, 0.0F, 0.0F, 1.0F);
            float[] var11 = new float[3];
            this.getTranslation(var11);
            if (this.__f_d_a83dd0ccbffe != 144) {
               if (this.__f_c_fc7b74858bab == null && var1 == this) {
                  throw new IllegalStateException();
               }

               (this.__f_c_fc7b74858bab == null ? var1 : this.__f_c_fc7b74858bab).getTransformTo(this.__f_a_fc7b74858bab, var7);
               var8.postTranslate(-var11[0], -var11[1], -var11[2]);
               var7.preMultiply(var8);
               __m_a_8472bd6b42e7(this.__f_d_a83dd0ccbffe, var7, var2, var3, var4, var5, var9);
               var9.__f_d_f67ab10ad4e4 = 0.0F;
               var10.__m_a_afd28e0fa8f7(Recovered_bb82f6304dab.__f_c_44f583e4a9f8, var9, null);
            }

            if (this.__f_c_a83dd0ccbffe != 144) {
               if (this.__f_b_fc7b74858bab == null && var1 == this) {
                  throw new IllegalStateException();
               }

               (this.__f_b_fc7b74858bab == null ? var1 : this.__f_b_fc7b74858bab).getTransformTo(this.__f_a_fc7b74858bab, var7);
               var8.postTranslate(-var11[0], -var11[1], -var11[2]);
               var7.preMultiply(var8);
               if (this.__f_d_a83dd0ccbffe != 144) {
                  var8.setIdentity();
                  var8.postRotateQuat(var10.__f_a_f67ab10ad4e4, var10.__f_b_f67ab10ad4e4, var10.__f_c_f67ab10ad4e4, -var10.__f_d_f67ab10ad4e4);
                  var7.preMultiply(var8);
               }

               __m_a_8472bd6b42e7(this.__f_c_a83dd0ccbffe, var7, var2, var3, var4, var5, var9);
               var9.__f_d_f67ab10ad4e4 = 0.0F;
               if (this.__f_d_a83dd0ccbffe != 144) {
                  Recovered_c1153893cdb8 var13;
                  (var13 = new Recovered_c1153893cdb8())
                     .__m_a_afd28e0fa8f7(Recovered_bb82f6304dab.__f_b_44f583e4a9f8, var9, Recovered_bb82f6304dab.__f_c_44f583e4a9f8);
                  var10.__m_b_d51e56a7566e(var13);
               } else {
                  var10.__m_a_afd28e0fa8f7(Recovered_bb82f6304dab.__f_b_44f583e4a9f8, var9, null);
               }
            }

            if (this.__f_d_a83dd0ccbffe != 144 || this.__f_c_a83dd0ccbffe != 144) {
               super.__f_a_0ec23b80e14e.__m_a_d51e56a7566e(var10);
            }
         } else {
            throw new IllegalStateException();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static void __m_a_8472bd6b42e7(
      int var0,
      Transform var1,
      Recovered_bb82f6304dab var2,
      Recovered_bb82f6304dab var3,
      Recovered_bb82f6304dab var4,
      Recovered_bb82f6304dab var5,
      Recovered_bb82f6304dab var6
   ) {
      switch(var0) {
         case 145:
            var6.__m_a_84e12e335099(var2 == null ? Recovered_bb82f6304dab.__f_d_44f583e4a9f8 : var2);
            break;
         case 146:
            var6.__m_a_84e12e335099(var3 == null ? Recovered_bb82f6304dab.__f_a_44f583e4a9f8 : var3);
            break;
         case 147:
            var6.__m_a_84e12e335099(var4 == null ? Recovered_bb82f6304dab.__f_b_44f583e4a9f8 : var4);
            break;
         case 148:
            var6.__m_a_84e12e335099(var5 == null ? Recovered_bb82f6304dab.__f_c_44f583e4a9f8 : var5);
      }

      var1.getImpl().__m_a_84e12e335099(var6);
   }

   public void setAlignment(Node var1, int var2, Node var3, int var4) {
      if (var2 < 144 || var2 > 148 || var4 < 144 || var4 > 148) {
         throw new IllegalArgumentException("yTarget or zTarget is not one of the symbolic constants");
      } else if (var1 == var3 && var2 == var4 && var4 != 144) {
         throw new IllegalArgumentException("(zRef == yRef) &&  (zTarget == yTarget != NONE)");
      } else if (var1 != this && var3 != this) {
         this.__f_d_a83dd0ccbffe = var2;
         this.__f_c_a83dd0ccbffe = var4;
         this.__f_c_fc7b74858bab = var1;
         this.__f_b_fc7b74858bab = var3;
      } else {
         throw new IllegalArgumentException("zRef or yRef is this Node");
      }
   }

   public int getAlignmentTarget(int var1) {
      if (var1 != 148 && var1 != 147) {
         throw new IllegalArgumentException("axis != Z_AXIS && axis != Y_AXIS");
      } else {
         return var1 == 148 ? this.__f_d_a83dd0ccbffe : this.__f_c_a83dd0ccbffe;
      }
   }

   public Node getAlignmentReference(int var1) {
      if (var1 != 148 && var1 != 147) {
         throw new IllegalArgumentException("axis != Z_AXIS && axis != Y_AXIS");
      } else {
         return var1 == 148 ? this.__f_c_fc7b74858bab : this.__f_b_fc7b74858bab;
      }
   }

   protected void updateProperty(int var1, float[] var2) {
      switch(var1) {
         case 256:
            this.__f_a_f67ab10ad4e4 = G3DUtils.__m_a_ef9a6720f72a(var2[0], 0.0F, 1.0F);
            return;
         case 269:
            this.__f_b_bbeebd879e1d = var2[0] >= 0.5F;
            return;
         case 276:
            this.__f_a_bbeebd879e1d = var2[0] >= 0.5F;
            return;
         default:
            super.updateProperty(var1, var2);
      }
   }

   protected Node getRoot() {
      Node var10000 = this;

      while(true) {
         Node var1 = var10000;
         if (var10000.__f_a_fc7b74858bab == null) {
            return var1;
         }

         var10000 = var1.__f_a_fc7b74858bab;
      }
   }

   protected boolean isPickable(Node var1) {
      Node var10000 = this;

      while(true) {
         Node var2 = var10000;
         if (var10000 == null) {
            break;
         }

         if (!var2.__f_b_bbeebd879e1d) {
            return false;
         }

         if (var2 == var1) {
            break;
         }

         var10000 = var2.__f_a_fc7b74858bab;
      }

      return true;
   }

   protected abstract boolean rayIntersect(int var1, float[] var2, RayIntersection var3, Transform var4);

   protected void enableBoneFlag() {
      this.__f_c_bbeebd879e1d = true;
   }

   protected void setSkinnedMeshBone() {
      Node var10000 = this;

      while(true) {
         Node var1 = var10000;
         if (var10000 == null || var1 instanceof SkinnedMesh) {
            return;
         }

         var1.enableBoneFlag();
         var10000 = var1.getParent();
      }
   }

   protected boolean isSkinnedMeshBone() {
      return this.__f_c_bbeebd879e1d;
   }

   protected void updateAlignReferences() {
      if (this.__f_d_a83dd0ccbffe != 144) {
         Node var1 = this.__f_c_fc7b74858bab.m_duplicatedNode;
         if (this.__f_c_fc7b74858bab != null && var1 != null && var1.isDescendantOf(this.m_duplicatedNode.getRoot())) {
            this.m_duplicatedNode.__f_c_fc7b74858bab = var1;
         }
      }

      if (this.__f_c_a83dd0ccbffe != 144) {
         Node var2 = this.__f_b_fc7b74858bab.m_duplicatedNode;
         if (this.__f_b_fc7b74858bab != null && var2 != null && var2.isDescendantOf(this.m_duplicatedNode.getRoot())) {
            this.m_duplicatedNode.__f_b_fc7b74858bab = var2;
         }
      }
   }

   protected void clearAlignReferences() {
      this.m_duplicatedNode = null;
   }

   protected Object3D duplicateObject() {
      Node var1;
      (var1 = (Node)super.duplicateObject()).__f_a_fc7b74858bab = null;
      this.m_duplicatedNode = var1;
      return var1;
   }
}
