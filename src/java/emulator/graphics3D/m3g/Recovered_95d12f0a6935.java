package emulator.graphics3D.m3g;

import emulator.graphics3D.G3DUtils;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.m3g.Graphics3D;
import javax.microedition.m3g.Mesh;
import javax.microedition.m3g.MorphingMesh;
import javax.microedition.m3g.SkinnedMesh;
import javax.microedition.m3g.VertexArray;
import javax.microedition.m3g.VertexBuffer;

public final class Recovered_95d12f0a6935 {
   private static Recovered_95d12f0a6935 __f_a_4465467478de;
   private static Recovered_95d12f0a6935 __f_b_4465467478de;
   private Hashtable __f_a_95b43b6092b0;
   private Hashtable __f_b_95b43b6092b0;
   public VertexBuffer __f_a_4a9c529610da;
   private VertexArray[] __f_a_5e271b3de230;
   private VertexArray __f_a_3fbc2522e64f;
   private VertexArray __f_b_3fbc2522e64f;
   private VertexArray __f_c_3fbc2522e64f;
   private VertexArray[] __f_b_5e271b3de230;
   private float[] __f_a_06b4556eb205;
   private float[] __f_b_06b4556eb205 = new float[4];
   private float[] __f_c_06b4556eb205 = new float[4];
   private float[] __f_d_06b4556eb205 = new float[3];
   private float[] __f_e_06b4556eb205 = new float[3];

   private Recovered_95d12f0a6935() {
      this.__f_a_95b43b6092b0 = new Hashtable();
      this.__f_b_95b43b6092b0 = new Hashtable();
   }

   public static Recovered_95d12f0a6935 __m_a_0f627bd9a055() {
      if (__f_a_4465467478de == null) {
         __f_a_4465467478de = new Recovered_95d12f0a6935();
      }

      return __f_a_4465467478de;
   }

   public static Recovered_95d12f0a6935 __m_b_0f627bd9a055() {
      if (__f_b_4465467478de == null) {
         __f_b_4465467478de = new Recovered_95d12f0a6935();
      }

      return __f_b_4465467478de;
   }

   public final void __m_a_da8c82d5d403() {
      this.__f_a_95b43b6092b0.clear();
   }

   public final VertexBuffer __m_a_196558f18a0f(Mesh var1) {
      VertexBuffer var2;
      Recovered_95d12f0a6935 var10000;
      VertexBuffer var10001;
      if ((var2 = (VertexBuffer)this.__f_a_95b43b6092b0.get(var1)) != null) {
         var10000 = this;
         var10001 = var2;
      } else {
         if (var1 instanceof MorphingMesh) {
            this.__m_a_f41e8560eff1((MorphingMesh)var1);
            this.__f_a_95b43b6092b0.put(var1, this.__f_a_4a9c529610da);
            return this.__f_a_4a9c529610da;
         }

         if (var1 instanceof SkinnedMesh) {
            this.__m_a_d6401bd0ff66((SkinnedMesh)var1);
            this.__f_a_95b43b6092b0.put(var1, this.__f_a_4a9c529610da);
            return this.__f_a_4a9c529610da;
         }

         var10000 = this;
         var10001 = var1.getVertexBuffer();
      }

      var10000.__f_a_4a9c529610da = var10001;
      return this.__f_a_4a9c529610da;
   }

   private void __m_a_f41e8560eff1(MorphingMesh var1) {
      VertexBuffer var2 = var1.getVertexBuffer();
      int var3 = var1.getMorphTargetCount();
      this.__m_a_92f1a7a33922(var2);
      this.__f_a_5e271b3de230 = new VertexArray[var3];
      float[] var4 = new float[var3];
      var1.getWeights(var4);
      float var5 = var1.m_baseWeight;
      if (this.__f_a_3fbc2522e64f != null) {
         int var6 = 0;

         for(int var7 = 0; var7 < var3; ++var7) {
            this.__f_a_5e271b3de230[var7] = var1.getMorphTarget(var7).getPositions(null);
            if (this.__f_a_5e271b3de230[var7] == null) {
               ++var6;
            }
         }

         if (var6 != var3 && var6 != 0) {
            throw new IllegalStateException();
         }

         if (var6 == 0) {
            this.__f_a_3fbc2522e64f.morph(this.__f_a_5e271b3de230, var2.getPositions(null), var4, var5);
         }
      } else {
         for(int var12 = 0; var12 < var3; ++var12) {
            if (var1.getMorphTarget(var12).getPositions(null) != null) {
               throw new IllegalStateException();
            }
         }
      }

      if (this.__f_b_3fbc2522e64f != null) {
         int var13 = 0;

         for(int var21 = 0; var21 < var3; ++var21) {
            this.__f_a_5e271b3de230[var21] = var1.getMorphTarget(var21).getNormals();
            if (this.__f_a_5e271b3de230[var21] == null) {
               ++var13;
            }
         }

         if (var13 != var3 && var13 != 0) {
            throw new IllegalStateException();
         }

         if (var13 == 0) {
            this.__f_b_3fbc2522e64f.morph(this.__f_a_5e271b3de230, var2.getNormals(), var4, var5);
         }
      } else {
         for(int var14 = 0; var14 < var3; ++var14) {
            if (var1.getMorphTarget(var14).getNormals() != null) {
               throw new IllegalStateException();
            }
         }
      }

      if (this.__f_c_3fbc2522e64f != null) {
         int var15 = 0;

         for(int var22 = 0; var22 < var3; ++var22) {
            this.__f_a_5e271b3de230[var22] = var1.getMorphTarget(var22).getColors();
            if (this.__f_a_5e271b3de230[var22] == null) {
               ++var15;
            }
         }

         if (var15 != var3 && var15 != 0) {
            throw new IllegalStateException();
         }

         if (var15 == 0) {
            this.__f_c_3fbc2522e64f.morphColors(this.__f_a_5e271b3de230, var2.getColors(), var4, var5);
         }
      } else {
         for(int var16 = 0; var16 < var3; ++var16) {
            if (var1.getMorphTarget(var16).getColors() != null) {
               throw new IllegalStateException();
            }
         }

         int var17 = var2.getDefaultColor();
         float var23 = var5 * (float)(var17 >> 24 & 0xFF);
         float var8 = var5 * (float)(var17 >> 16 & 0xFF);
         float var9 = var5 * (float)(var17 >> 8 & 0xFF);
         float var10 = var5 * (float)(var17 & 0xFF);

         for(int var11 = 0; var11 < var3; ++var11) {
            var17 = var1.getMorphTarget(var11).getDefaultColor();
            var23 += var4[var11] * (float)(var17 >> 24 & 0xFF);
            var8 += var4[var11] * (float)(var17 >> 16 & 0xFF);
            var9 += var4[var11] * (float)(var17 >> 8 & 0xFF);
            var10 += var4[var11] * (float)(var17 & 0xFF);
         }

         var17 = (
                  (G3DUtils.__m_a_cabccf1c645f((int)(var23 + 0.5F), 0, 255) << 8 | G3DUtils.__m_a_cabccf1c645f((int)(var8 + 0.5F), 0, 255)) << 8
                     | G3DUtils.__m_a_cabccf1c645f((int)(var9 + 0.5F), 0, 255)
               )
               << 8
            | G3DUtils.__m_a_cabccf1c645f((int)(var10 + 0.5F), 0, 255);
         this.__f_a_4a9c529610da.setDefaultColor(var17);
      }

      for(int var20 = 0; var20 < this.__f_b_5e271b3de230.length; ++var20) {
         if (this.__f_b_5e271b3de230[var20] == null) {
            for(int var25 = 0; var25 < var3; ++var25) {
               if (var1.getMorphTarget(var25).getTexCoords(var20, null) != null) {
                  throw new IllegalStateException();
               }
            }
         } else {
            int var24 = 0;

            for(int var26 = 0; var26 < var3; ++var26) {
               this.__f_a_5e271b3de230[var26] = var1.getMorphTarget(var26).getTexCoords(var20, null);
               if (this.__f_a_5e271b3de230[var26] == null) {
                  ++var24;
               }
            }

            if (var24 != var3 && var24 != 0) {
               throw new IllegalStateException();
            }

            if (var24 == 0) {
               this.__f_b_5e271b3de230[var20].morph(this.__f_a_5e271b3de230, var2.getTexCoords(var20, null), var4, var5);
            }
         }
      }
   }

   private void __m_a_92f1a7a33922(VertexBuffer var1) {
      this.__f_a_4a9c529610da = (VertexBuffer)var1.duplicate();
      if (var1.getPositions(null) != null) {
         this.__f_a_3fbc2522e64f = (VertexArray)var1.getPositions(this.__f_c_06b4556eb205).duplicate();
         this.__f_b_06b4556eb205[0] = this.__f_c_06b4556eb205[1];
         this.__f_b_06b4556eb205[1] = this.__f_c_06b4556eb205[2];
         this.__f_b_06b4556eb205[2] = this.__f_c_06b4556eb205[3];
         this.__f_a_4a9c529610da.setPositions(this.__f_a_3fbc2522e64f, this.__f_c_06b4556eb205[0], this.__f_b_06b4556eb205);
      } else {
         this.__f_a_3fbc2522e64f = null;
      }

      if (var1.getNormals() != null) {
         this.__f_b_3fbc2522e64f = (VertexArray)var1.getNormals().duplicate();
         this.__f_a_4a9c529610da.setNormals(this.__f_b_3fbc2522e64f);
      } else {
         this.__f_b_3fbc2522e64f = null;
      }

      if (var1.getColors() != null) {
         this.__f_c_3fbc2522e64f = (VertexArray)var1.getColors().duplicate();
         this.__f_a_4a9c529610da.setColors(this.__f_c_3fbc2522e64f);
      } else {
         this.__f_c_3fbc2522e64f = null;
      }

      this.__f_b_5e271b3de230 = new VertexArray[Graphics3D.NumTextureUnits];

      for(int var2 = 0; var2 < this.__f_b_5e271b3de230.length; ++var2) {
         if (var1.getTexCoords(var2, null) != null) {
            this.__f_b_5e271b3de230[var2] = (VertexArray)var1.getTexCoords(var2, this.__f_c_06b4556eb205).duplicate();
            this.__f_b_06b4556eb205[0] = this.__f_c_06b4556eb205[1];
            this.__f_b_06b4556eb205[1] = this.__f_c_06b4556eb205[2];
            this.__f_b_06b4556eb205[2] = this.__f_c_06b4556eb205[3];
            this.__f_a_4a9c529610da.setTexCoords(var2, this.__f_b_5e271b3de230[var2], this.__f_c_06b4556eb205[0], this.__f_b_06b4556eb205);
         } else {
            this.__f_b_5e271b3de230[var2] = null;
         }
      }
   }

   private void __m_b_92f1a7a33922(VertexBuffer var1) {
      this.__f_a_4a9c529610da = (VertexBuffer)var1.duplicate();
      int var3 = var1.getPositions(null).getVertexCount();
      if (this.__f_a_3fbc2522e64f == null || this.__f_a_3fbc2522e64f.getVertexCount() != var3) {
         this.__f_a_3fbc2522e64f = new VertexArray(var3, 3, 2);
      }

      this.__f_a_4a9c529610da.setPositions(this.__f_a_3fbc2522e64f, 1.0F, null);
      if (this.__f_a_06b4556eb205 == null || this.__f_a_06b4556eb205.length < var3 * 3) {
         this.__f_a_06b4556eb205 = new float[var3 * 3];
      }

      if (var1.getNormals() != null) {
         var3 = var1.getNormals().getVertexCount();
         if (this.__f_b_3fbc2522e64f == null || this.__f_b_3fbc2522e64f.getVertexCount() != var3) {
            this.__f_b_3fbc2522e64f = new VertexArray(var3, 3, 2);
         }

         this.__f_a_4a9c529610da.setNormals(this.__f_b_3fbc2522e64f);
      }
   }

   private void __m_a_d6401bd0ff66(SkinnedMesh var1) {
      VertexBuffer var2 = var1.getVertexBuffer();
      this.__m_b_92f1a7a33922(var2);
      VertexArray var3;
      if ((var3 = var2.getPositions(this.__f_c_06b4556eb205)) == null) {
         throw new IllegalStateException();
      } else {
         VertexArray var4 = var2.getNormals();
         int var5 = var2.getVertexCount();
         Vector var6 = var1.m_transforms;

         for(int var7 = 0; var7 < var6.size(); ++var7) {
            Recovered_a69fb7e25300 var8;
            if ((var8 = (Recovered_a69fb7e25300)var6.elementAt(var7)).__f_b_a83dd0ccbffe < 0 || var8.__f_c_a83dd0ccbffe >= var5) {
               throw new IllegalStateException();
            }

            Recovered_a69fb7e25300 var9;
            if ((var9 = (Recovered_a69fb7e25300)this.__f_b_95b43b6092b0.get(var8.__f_a_fc7b74858bab)) != null) {
               var8.__f_b_761b728e6cdc.set(var9.__f_b_761b728e6cdc);
               if (var4 != null) {
                  var8.__f_c_761b728e6cdc.set(var9.__f_c_761b728e6cdc);
               }
            } else {
               var8.__f_a_fc7b74858bab.getTransformTo(var1, var8.__f_b_761b728e6cdc);
               var8.__f_b_761b728e6cdc.postMultiply(var8.__f_a_761b728e6cdc);
               if (var4 != null) {
                  var8.__f_c_761b728e6cdc.set(var8.__f_b_761b728e6cdc);
                  var8.__f_c_761b728e6cdc.getImpl().__m_c_da8c82d5d403();
                  var8.__f_c_761b728e6cdc.transpose();
               }

               this.__f_b_95b43b6092b0.put(var8.__f_a_fc7b74858bab, var8);
            }
         }

         this.__f_b_95b43b6092b0.clear();
         short[] var23 = var3.getShortValues();
         byte[] var24 = var3.getByteValues();
         short[] var25 = this.__f_a_3fbc2522e64f.getShortValues();
         short[] var10 = var4 == null ? null : var4.getShortValues();
         byte[] var11 = var4 == null ? null : var4.getByteValues();
         short[] var12 = var4 == null ? null : this.__f_b_3fbc2522e64f.getShortValues();
         int var13 = 0;
         int var14 = 0;
         int var15 = -1;
         float var16 = 0.0F;
         this.__f_d_06b4556eb205[0] = this.__f_d_06b4556eb205[1] = this.__f_d_06b4556eb205[2] = -2.1474836E9F;
         this.__f_e_06b4556eb205[0] = this.__f_e_06b4556eb205[1] = this.__f_e_06b4556eb205[2] = 2.1474836E9F;

         for(int var17 = 0; var17 < var5; ++var17) {
            Recovered_a69fb7e25300 var18;
            while(var6.size() > var15 + 1 && (var18 = (Recovered_a69fb7e25300)var6.elementAt(var15 + 1)).__f_b_a83dd0ccbffe <= var17) {
               var13 += var18.__f_a_a83dd0ccbffe;
               ++var14;
               ++var15;
            }

            int expiredWeight = 0;
            if (var14 <= 0) {
               for(int var30 = 0; var30 < 3; ++var30) {
                  float[] var36;
                  int var41;
                  short var46;
                  if (var3.getComponentType() == 2) {
                     var36 = this.__f_a_06b4556eb205;
                     var41 = var17 * 3 + var30;
                     var46 = var23[var17 * 3 + var30];
                  } else {
                     var36 = this.__f_a_06b4556eb205;
                     var41 = var17 * 3 + var30;
                     var46 = (short)(var24[var17 * 3 + var30] * 257);
                  }

                  var36[var41] = (float)var46;
                  this.__f_a_06b4556eb205[var17 * 3 + var30] = this.__f_a_06b4556eb205[var17 * 3 + var30] * this.__f_c_06b4556eb205[0]
                     + this.__f_c_06b4556eb205[var30 + 1];
                  var36 = this.__f_d_06b4556eb205;
                  float[] var47;
                  int var52;
                  if (this.__f_d_06b4556eb205[var30] <= this.__f_a_06b4556eb205[var17 * 3 + var30]) {
                     var47 = this.__f_a_06b4556eb205;
                     var52 = var17 * 3 + var30;
                  } else {
                     var47 = this.__f_d_06b4556eb205;
                     var52 = var30;
                  }

                  var36[var30] = var47[var52];
                  var36 = this.__f_e_06b4556eb205;
                  float[] var48;
                  if (this.__f_e_06b4556eb205[var30] >= this.__f_a_06b4556eb205[var17 * 3 + var30]) {
                     var48 = this.__f_a_06b4556eb205;
                     var52 = var17 * 3 + var30;
                  } else {
                     var48 = this.__f_e_06b4556eb205;
                     var52 = var30;
                  }

                  var36[var30] = var48[var52];
                  if (var12 != null) {
                     short[] var39;
                     if (var4.getComponentType() == 2) {
                        var39 = var12;
                        var41 = var17 * 3 + var30;
                        var46 = var10[var17 * 3 + var30];
                     } else {
                        var39 = var12;
                        var41 = var17 * 3 + var30;
                        var46 = (short)(var11[var17 * 3 + var30] * 257);
                     }

                     var39[var41] = var46;
                  }
               }
            } else {
               this.__f_a_06b4556eb205[var17 * 3] = this.__f_a_06b4556eb205[var17 * 3 + 1] = this.__f_a_06b4556eb205[var17 * 3 + 2] = 0.0F;
               if (var12 != null) {
                  var12[var17 * 3] = var12[var17 * 3 + 1] = var12[var17 * 3 + 2] = 0;
               }

               if (var13 != 0 && this.__f_c_06b4556eb205[0] != 0.0F) {
                  for(int var19 = 0; var19 <= var15; ++var19) {
                     Recovered_a69fb7e25300 var20;
                     if ((var20 = (Recovered_a69fb7e25300)var6.elementAt(var19)).__f_c_a83dd0ccbffe >= var17) {
                        if (var20.__f_c_a83dd0ccbffe == var17) {
                           --var14;
                           expiredWeight += var20.__f_a_a83dd0ccbffe;
                        }

                        float var21 = (float)var20.__f_a_a83dd0ccbffe / (float)var13;

                        for(int var22 = 0; var22 < 3; ++var22) {
                           float[] var10000;
                           int var10001;
                           short var10002;
                           if (var3.getComponentType() == 2) {
                              var10000 = this.__f_b_06b4556eb205;
                              var10001 = var22;
                              var10002 = var23[var17 * 3 + var22];
                           } else {
                              var10000 = this.__f_b_06b4556eb205;
                              var10001 = var22;
                              var10002 = var24[var17 * 3 + var22];
                           }

                           var10000[var10001] = (float)var10002;
                        }

                        this.__f_b_06b4556eb205[0] = var21 * (this.__f_b_06b4556eb205[0] * this.__f_c_06b4556eb205[0] + this.__f_c_06b4556eb205[1]);
                        this.__f_b_06b4556eb205[1] = var21 * (this.__f_b_06b4556eb205[1] * this.__f_c_06b4556eb205[0] + this.__f_c_06b4556eb205[2]);
                        this.__f_b_06b4556eb205[2] = var21 * (this.__f_b_06b4556eb205[2] * this.__f_c_06b4556eb205[0] + this.__f_c_06b4556eb205[3]);
                        this.__f_b_06b4556eb205[3] = var21;
                        var20.__f_b_761b728e6cdc.transform(this.__f_b_06b4556eb205);
                        this.__f_a_06b4556eb205[var17 * 3] += this.__f_b_06b4556eb205[0];
                        this.__f_a_06b4556eb205[var17 * 3 + 1] += this.__f_b_06b4556eb205[1];
                        this.__f_a_06b4556eb205[var17 * 3 + 2] += this.__f_b_06b4556eb205[2];

                        for(int var31 = 0; var31 < 3; ++var31) {
                           float[] var33 = this.__f_d_06b4556eb205;
                           float[] var43;
                           int var10003;
                           if (this.__f_d_06b4556eb205[var31] <= this.__f_a_06b4556eb205[var17 * 3 + var31]) {
                              var43 = this.__f_a_06b4556eb205;
                              var10003 = var17 * 3 + var31;
                           } else {
                              var43 = this.__f_d_06b4556eb205;
                              var10003 = var31;
                           }

                           var33[var31] = var43[var10003];
                           var33 = this.__f_e_06b4556eb205;
                           if (this.__f_e_06b4556eb205[var31] >= this.__f_a_06b4556eb205[var17 * 3 + var31]) {
                              var43 = this.__f_a_06b4556eb205;
                              var10003 = var17 * 3 + var31;
                           } else {
                              var43 = this.__f_e_06b4556eb205;
                              var10003 = var31;
                           }

                           var33[var31] = var43[var10003];
                        }

                        if (var12 != null) {
                           for(int var32 = 0; var32 < 3; ++var32) {
                              float[] var35;
                              int var40;
                              float var45;
                              float var51;
                              if (var4.getComponentType() == 2) {
                                 var35 = this.__f_b_06b4556eb205;
                                 var40 = var32;
                                 var45 = (float)var10[var17 * 3 + var32] + 0.5F;
                                 var51 = 32767.5F;
                              } else {
                                 var35 = this.__f_b_06b4556eb205;
                                 var40 = var32;
                                 var45 = (float)var11[var17 * 3 + var32] + 0.5F;
                                 var51 = 127.5F;
                              }

                              var35[var40] = var45 / var51;
                           }

                           this.__f_b_06b4556eb205[0] *= var21;
                           this.__f_b_06b4556eb205[1] *= var21;
                           this.__f_b_06b4556eb205[2] *= var21;
                           this.__f_b_06b4556eb205[3] = 0.0F;
                           var20.__f_c_761b728e6cdc.transform(this.__f_b_06b4556eb205);
                           var12[var17 * 3] += (short)G3DUtils.__m_a_5c35a9eb1218(this.__f_b_06b4556eb205[0] * 32767.5F - 0.5F);
                           var12[var17 * 3 + 1] += (short)G3DUtils.__m_a_5c35a9eb1218(this.__f_b_06b4556eb205[1] * 32767.5F - 0.5F);
                           var12[var17 * 3 + 2] += (short)G3DUtils.__m_a_5c35a9eb1218(this.__f_b_06b4556eb205[2] * 32767.5F - 0.5F);
                        }
                     }
                  }

                  var13 -= expiredWeight;
               }
            }
         }

         for(int var26 = 0; var26 < 3; ++var26) {
            this.__f_b_06b4556eb205[var26] = (this.__f_e_06b4556eb205[var26] + this.__f_d_06b4556eb205[var26]) / 2.0F;
            float var28 = (this.__f_d_06b4556eb205[var26] - this.__f_e_06b4556eb205[var26]) / 2.0F;
            var16 = var16 <= var28 ? var28 : var16;
         }

         float var27 = var16 != 0.0F ? var16 / 32767.0F : 1.0F;

         for(int var29 = 0; var29 < var5; ++var29) {
            var25[var29 * 3] = (short)G3DUtils.__m_a_5c35a9eb1218((this.__f_a_06b4556eb205[var29 * 3] - this.__f_b_06b4556eb205[0]) / var27);
            var25[var29 * 3 + 1] = (short)G3DUtils.__m_a_5c35a9eb1218((this.__f_a_06b4556eb205[var29 * 3 + 1] - this.__f_b_06b4556eb205[1]) / var27);
            var25[var29 * 3 + 2] = (short)G3DUtils.__m_a_5c35a9eb1218((this.__f_a_06b4556eb205[var29 * 3 + 2] - this.__f_b_06b4556eb205[2]) / var27);
         }

         this.__f_a_4a9c529610da.setPositions(this.__f_a_3fbc2522e64f, var27, this.__f_b_06b4556eb205);
      }
   }
}
