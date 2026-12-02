package javax.microedition.m3g;

import emulator.graphics3D.G3DUtils;
import emulator.graphics3D.Recovered_bb82f6304dab;

public class Mesh extends Node {
   protected VertexBuffer m_vertices;
   private IndexBuffer[] __f_a_80f3c90ca4af;
   private Appearance[] __f_a_b239faf9b4f8;

   public Mesh(VertexBuffer var1, IndexBuffer var2, Appearance var3) {
      if (var1 != null && var2 != null) {
         this.m_vertices = var1;
         this.__f_a_80f3c90ca4af = new IndexBuffer[1];
         this.__f_a_80f3c90ca4af[0] = var2;
         this.addReference(this.m_vertices);
         this.addReference(this.__f_a_80f3c90ca4af[0]);
         this.__f_a_b239faf9b4f8 = new Appearance[1];
         if (var3 != null) {
            this.__f_a_b239faf9b4f8[0] = var3;
            this.addReference(this.__f_a_b239faf9b4f8[0]);
         }
      } else {
         throw new NullPointerException();
      }
   }

   public Mesh(VertexBuffer var1, IndexBuffer[] var2, Appearance[] var3) {
      if (var1 != null && var2 != null) {
         if (var2.length != 0 && (var3 == null || var3.length >= var2.length)) {
            this.m_vertices = var1;
            this.addReference(this.m_vertices);
            this.__f_a_80f3c90ca4af = new IndexBuffer[var2.length];
            this.__f_a_b239faf9b4f8 = new Appearance[var2.length];

            for(int var4 = var2.length - 1; var4 >= 0; --var4) {
               if (var2[var4] == null) {
                  throw new NullPointerException();
               }

               this.__f_a_80f3c90ca4af[var4] = var2[var4];
               this.addReference(this.__f_a_80f3c90ca4af[var4]);
               if (var3 != null) {
                  this.__f_a_b239faf9b4f8[var4] = var3[var4];
                  this.addReference(this.__f_a_b239faf9b4f8[var4]);
               }
            }
         } else {
            throw new IllegalArgumentException();
         }
      } else {
         throw new NullPointerException();
      }
   }

   protected Object3D duplicateObject() {
      Mesh var1;
      (var1 = (Mesh)super.duplicateObject()).__f_a_80f3c90ca4af = (IndexBuffer[])this.__f_a_80f3c90ca4af.clone();
      var1.__f_a_b239faf9b4f8 = (Appearance[])this.__f_a_b239faf9b4f8.clone();
      return var1;
   }

   public void setAppearance(int var1, Appearance var2) {
      if (var1 >= 0 && var1 < this.__f_a_80f3c90ca4af.length) {
         this.removeReference(this.__f_a_b239faf9b4f8[var1]);
         this.__f_a_b239faf9b4f8[var1] = var2;
         this.addReference(this.__f_a_b239faf9b4f8[var1]);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public Appearance getAppearance(int var1) {
      if (var1 >= 0 && var1 < this.__f_a_80f3c90ca4af.length) {
         return this.__f_a_b239faf9b4f8[var1];
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public IndexBuffer getIndexBuffer(int var1) {
      if (var1 >= 0 && var1 < this.__f_a_80f3c90ca4af.length) {
         return this.__f_a_80f3c90ca4af[var1];
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public VertexBuffer getVertexBuffer() {
      return this.m_vertices;
   }

   public int getSubmeshCount() {
      return this.__f_a_80f3c90ca4af.length;
   }

   protected boolean rayIntersect(int var1, float[] var2, RayIntersection var3, Transform var4) {
      return this.rayIntersect(var1, var2, var3, var4, this.m_vertices);
   }

   protected boolean rayIntersect(int var1, float[] var2, RayIntersection var3, Transform var4, VertexBuffer var5) {
      if (var5 != null && this.__f_a_b239faf9b4f8 != null && this.__f_a_80f3c90ca4af != null) {
         if (var5.getPositions(null) == null) {
            throw new IllegalStateException("No vertex positions");
         } else {
            boolean var6 = false;
            Recovered_bb82f6304dab var7 = new Recovered_bb82f6304dab(var2[0], var2[1], var2[2], 1.0F);
            Recovered_bb82f6304dab var8 = new Recovered_bb82f6304dab(var2[3], var2[4], var2[5], 1.0F);
            Transform var9;
            (var9 = new Transform()).set(var4);
            var9.getImpl().__m_c_da8c82d5d403();
            var9.getImpl().__m_a_84e12e335099(var7);
            var9.getImpl().__m_a_84e12e335099(var8);
            var7.__m_a_24a796ab4c1a(1.0F / var7.__f_d_f67ab10ad4e4);
            var8.__m_a_24a796ab4c1a(1.0F / var8.__f_d_f67ab10ad4e4);
            var8.__m_c_84e12e335099(var7);
            Recovered_bb82f6304dab var10 = new Recovered_bb82f6304dab();
            Recovered_bb82f6304dab var11 = new Recovered_bb82f6304dab();
            Recovered_bb82f6304dab var12 = new Recovered_bb82f6304dab();
            Recovered_bb82f6304dab var13 = new Recovered_bb82f6304dab();
            Recovered_bb82f6304dab var14 = new Recovered_bb82f6304dab();
            Transform var15 = new Transform();
            int[] var16 = new int[4];
            float[] var17 = new float[Graphics3D.NumTextureUnits];
            float[] var18 = new float[Graphics3D.NumTextureUnits];
            float[] var19 = null;

            for(int var20 = 0; var20 < this.__f_a_80f3c90ca4af.length; ++var20) {
               if (this.__f_a_b239faf9b4f8[var20] != null && this.__f_a_80f3c90ca4af[var20] != null) {
                  int var21;
                  label103:
                  if (this.__f_a_b239faf9b4f8[var20].getPolygonMode() != null) {
                     var21 = this.__f_a_b239faf9b4f8[var20].getPolygonMode().getWinding() != 168 ? 1 : 0;
                     int var10000;
                     switch(this.__f_a_b239faf9b4f8[var20].getPolygonMode().getCulling()) {
                        case 161:
                           var10000 = var21 ^ 1;
                           break;
                        case 162:
                           var10000 = 2;
                           break;
                        default:
                           break label103;
                     }

                     var21 = var10000;
                  } else {
                     var21 = 0;
                  }

                  TriangleStripArray var22 = (TriangleStripArray)this.__f_a_80f3c90ca4af[var20];

                  for(int var23 = 0; var22.getIndices(var23, var16); ++var23) {
                     int var24 = var5.getVertexCount();
                     if (var16[0] >= var24 || var16[1] >= var24 || var16[2] >= var24) {
                        throw new IllegalStateException("Index overflow: (" + var16[0] + ", " + var16[1] + ", " + var16[2] + ") >=" + var24);
                     }

                     if (var16[0] < 0 || var16[1] < 0 || var16[2] < 0) {
                        throw new IllegalStateException("Index underflow");
                     }

                     var5.getVertex(var16[0], var10);
                     var5.getVertex(var16[1], var11);
                     var5.getVertex(var16[2], var12);
                     if (G3DUtils.__m_a_d3ba7e7d02de(var7, var8, var10, var11, var12, var14, var16[3] ^ var21) && var3.testDistance(var14.__f_a_f67ab10ad4e4)) {
                        if (var5.getNormalVertex(var16[0], var10)) {
                           var5.getNormalVertex(var16[1], var11);
                           var5.getNormalVertex(var16[2], var12);
                           (var19 = new float[3])[0] = var10.__f_a_f67ab10ad4e4 * (1.0F - (var14.__f_b_f67ab10ad4e4 + var14.__f_c_f67ab10ad4e4))
                              + var11.__f_a_f67ab10ad4e4 * var14.__f_b_f67ab10ad4e4
                              + var12.__f_a_f67ab10ad4e4 * var14.__f_c_f67ab10ad4e4;
                           var19[1] = var10.__f_b_f67ab10ad4e4 * (1.0F - (var14.__f_b_f67ab10ad4e4 + var14.__f_c_f67ab10ad4e4))
                              + var11.__f_b_f67ab10ad4e4 * var14.__f_b_f67ab10ad4e4
                              + var12.__f_b_f67ab10ad4e4 * var14.__f_c_f67ab10ad4e4;
                           var19[2] = var10.__f_c_f67ab10ad4e4 * (1.0F - (var14.__f_b_f67ab10ad4e4 + var14.__f_c_f67ab10ad4e4))
                              + var11.__f_c_f67ab10ad4e4 * var14.__f_b_f67ab10ad4e4
                              + var12.__f_c_f67ab10ad4e4 * var14.__f_c_f67ab10ad4e4;
                        }

                        for(int var25 = 0; var25 < var17.length; ++var25) {
                           float[] var26;
                           int var10001;
                           float var10002;
                           if (var5.getTexVertex(var16[0], var25, var10)) {
                              var5.getTexVertex(var16[1], var25, var11);
                              var5.getTexVertex(var16[2], var25, var12);
                              var13.__f_a_f67ab10ad4e4 = var10.__f_a_f67ab10ad4e4 * (1.0F - (var14.__f_b_f67ab10ad4e4 + var14.__f_c_f67ab10ad4e4))
                                 + var11.__f_a_f67ab10ad4e4 * var14.__f_b_f67ab10ad4e4
                                 + var12.__f_a_f67ab10ad4e4 * var14.__f_c_f67ab10ad4e4;
                              var13.__f_b_f67ab10ad4e4 = var10.__f_b_f67ab10ad4e4 * (1.0F - (var14.__f_b_f67ab10ad4e4 + var14.__f_c_f67ab10ad4e4))
                                 + var11.__f_b_f67ab10ad4e4 * var14.__f_b_f67ab10ad4e4
                                 + var12.__f_b_f67ab10ad4e4 * var14.__f_c_f67ab10ad4e4;
                              var13.__f_c_f67ab10ad4e4 = 0.0F;
                              var13.__f_d_f67ab10ad4e4 = 1.0F;
                              if (this.__f_a_b239faf9b4f8[var20] != null && this.__f_a_b239faf9b4f8[var20].getTexture(var25) != null) {
                                 this.__f_a_b239faf9b4f8[var20].getTexture(var25).getCompositeTransform(var15);
                                 var15.getImpl().__m_a_84e12e335099(var13);
                                 var13.__m_a_24a796ab4c1a(1.0F / var13.__f_d_f67ab10ad4e4);
                              }

                              var18[var25] = var13.__f_a_f67ab10ad4e4;
                              var26 = var17;
                              var10001 = var25;
                              var10002 = var13.__f_b_f67ab10ad4e4;
                           } else {
                              var18[var25] = 0.0F;
                              var26 = var17;
                              var10001 = var25;
                              var10002 = 0.0F;
                           }

                           var26[var10001] = var10002;
                        }

                        if (var3.endPick(var14.__f_a_f67ab10ad4e4, var18, var17, var20, this, var14.__f_a_f67ab10ad4e4, var19)) {
                           var6 = true;
                        }
                     }
                  }
               }
            }

            return var6;
         }
      } else {
         return false;
      }
   }
}
