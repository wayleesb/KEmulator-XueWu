package javax.microedition.m3g;

import emulator.graphics3D.m3g.Recovered_95d12f0a6935;
import emulator.graphics3D.m3g.Recovered_a69fb7e25300;
import java.util.Vector;

public class SkinnedMesh extends Mesh {
   Group __f_a_bf3a8034cfd6;
   public Vector m_transforms;

   public SkinnedMesh(VertexBuffer var1, IndexBuffer var2, Appearance var3, Group var4) {
      super(var1, var2, var3);
      if (var4 == null) {
         throw new NullPointerException();
      } else if (!(var4 instanceof World) && var4.getParent() == null) {
         this.__f_a_bf3a8034cfd6 = var4;
         this.__f_a_bf3a8034cfd6.__f_a_fc7b74858bab = this;
         this.addReference(this.__f_a_bf3a8034cfd6);
         this.m_transforms = new Vector();
      } else {
         throw new IllegalArgumentException();
      }
   }

   public SkinnedMesh(VertexBuffer var1, IndexBuffer[] var2, Appearance[] var3, Group var4) {
      super(var1, var2, var3);
      if (!(var4 instanceof World) && var4.getParent() == null) {
         this.__f_a_bf3a8034cfd6 = var4;
         this.__f_a_bf3a8034cfd6.__f_a_fc7b74858bab = this;
         this.addReference(this.__f_a_bf3a8034cfd6);
         this.m_transforms = new Vector();
      } else {
         throw new IllegalArgumentException();
      }
   }

   public Group getSkeleton() {
      return this.__f_a_bf3a8034cfd6;
   }

   protected Object3D duplicateObject() {
      SkinnedMesh var1;
      Group var2 = (Group)(var1 = (SkinnedMesh)super.duplicateObject()).getSkeleton().duplicateObject();
      var1.removeReference(var1.__f_a_bf3a8034cfd6);
      var2.__f_a_fc7b74858bab = var1;
      var1.__f_a_bf3a8034cfd6 = var2;
      var1.addReference(var2);
      var1.m_transforms = (Vector)this.m_transforms.clone();
      return var1;
   }

   public void addTransform(Node var1, int var2, int var3, int var4) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (var1 != this.__f_a_bf3a8034cfd6 && !var1.isDescendantOf(this.__f_a_bf3a8034cfd6)) {
         throw new IllegalArgumentException();
      } else if (var2 > 0 && var4 > 0) {
         if (var3 >= 0 && var3 + var4 <= 65535) {
            int var5 = 0;

            while(var5 < this.m_transforms.size() && var3 > ((Recovered_a69fb7e25300)this.m_transforms.elementAt(var5)).__f_b_a83dd0ccbffe) {
               ++var5;
            }

            Transform var6 = new Transform();
            if (!this.getTransformTo(var1, var6)) {
               throw new ArithmeticException();
            } else {
               Recovered_a69fb7e25300 var7 = new Recovered_a69fb7e25300(var1, var6, var2, var3, var3 + var4 - 1);
               this.m_transforms.insertElementAt(var7, var5);
               var1.setSkinnedMeshBone();
            }
         } else {
            throw new IndexOutOfBoundsException();
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   public void getBoneTransform(Node var1, Transform var2) {
      if (var1 != null && var2 != null) {
         if (var1 != this.__f_a_bf3a8034cfd6 && !var1.isDescendantOf(this.__f_a_bf3a8034cfd6)) {
            throw new IllegalArgumentException();
         } else {
            Object var3 = null;

            for(int var4 = 0; var4 < this.m_transforms.size(); ++var4) {
               Recovered_a69fb7e25300 var5;
               if ((var5 = (Recovered_a69fb7e25300)this.m_transforms.elementAt(var4)).__f_a_fc7b74858bab == var1) {
                  var2.set(var5.__f_a_761b728e6cdc);
                  return;
               }
            }
         }
      } else {
         throw new NullPointerException();
      }
   }

   public int getBoneVertices(Node var1, int[] var2, float[] var3) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (var1 != this.__f_a_bf3a8034cfd6 && !var1.isDescendantOf(this.__f_a_bf3a8034cfd6)) {
         throw new IllegalArgumentException();
      } else {
         int var4 = 0;
         int var5;
         float[] var6 = new float[var5 = super.m_vertices.getVertexCount()];
         Recovered_a69fb7e25300 var7 = null;

         for(int var8 = 0; var8 < this.m_transforms.size(); ++var8) {
            if ((var7 = (Recovered_a69fb7e25300)this.m_transforms.elementAt(var8)).__f_a_fc7b74858bab == var1 && var7.__f_b_a83dd0ccbffe < var5) {
               int var9 = Math.min(var5, var7.__f_c_a83dd0ccbffe + 1);

               for(int var10 = var7.__f_b_a83dd0ccbffe; var10 < var9; ++var10) {
                  var6[var10] += (float)var7.__f_a_a83dd0ccbffe;
               }
            }
         }

         for(int var12 = 0; var12 < var5; ++var12) {
            if (!(var6[var12] <= 0.0F)) {
               if (var2 != null) {
                  var2[var4] = var12;
               }

               if (var3 != null) {
                  var3[var4] = var6[var12];
               }

               ++var4;
            }
         }

         return var4;
      }
   }

   protected void alignment(Node var1) {
      super.alignment(var1);
      if (this.__f_a_bf3a8034cfd6 != null) {
         this.__f_a_bf3a8034cfd6.alignment(var1);
      }
   }

   protected boolean rayIntersect(int var1, float[] var2, RayIntersection var3, Transform var4) {
      Recovered_95d12f0a6935.__m_a_0f627bd9a055().__m_a_196558f18a0f(this);
      Recovered_95d12f0a6935.__m_a_0f627bd9a055().__m_a_da8c82d5d403();
      return super.rayIntersect(var1, var2, var3, var4, Recovered_95d12f0a6935.__m_a_0f627bd9a055().__f_a_4a9c529610da);
   }
}
