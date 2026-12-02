package javax.microedition.m3g;

import emulator.Emulator;
import emulator.graphics3D.IGraphics3D;
import emulator.graphics3D.m3g.Recovered_c7a4b23a7e1a;
import emulator.graphics3D.m3g.Recovered_d6911c1911d3;
import java.util.Hashtable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class Graphics3D {
   public static final int ANTIALIAS = 2;
   public static final int DITHER = 4;
   public static final int OVERWRITE = 16;
   public static final int TRUE_COLOR = 8;
   private static Object __f_a_7fd512f142a6 = null;
   private static IGraphics3D __f_a_84850f9bcdc2;
   private static Graphics3D __f_a_85a75a35a1c6 = new Graphics3D();
   public static final int MaxViewportWidth = ((Integer)getProperties().get("maxViewportWidth")).intValue();
   public static final int MaxViewportHeight = ((Integer)getProperties().get("maxViewportHeight")).intValue();
   public static final int NumTextureUnits = ((Integer)getProperties().get("numTextureUnits")).intValue();
   public static final int MaxTextureDimension = ((Integer)getProperties().get("maxTextureDimension")).intValue();
   public static final int MaxSpriteCropDimension = ((Integer)getProperties().get("maxSpriteCropDimension")).intValue();
   private int __f_a_a83dd0ccbffe;
   private int __f_b_a83dd0ccbffe;
   private int __f_c_a83dd0ccbffe;
   private int __f_d_a83dd0ccbffe;
   private float __f_a_f67ab10ad4e4;
   private float __f_b_f67ab10ad4e4;

   private Graphics3D() {
      __f_a_84850f9bcdc2 = Emulator.getEmulator().getGraphics3D();
      this.__f_a_f67ab10ad4e4 = 0.0F;
      this.__f_b_f67ab10ad4e4 = 1.0F;
   }

   public static final Graphics3D getInstance() {
      return __f_a_85a75a35a1c6;
   }

   public static final IGraphics3D getImpl() {
      return __f_a_84850f9bcdc2;
   }

   public static final Hashtable getProperties() {
      return __f_a_84850f9bcdc2.getProperties();
   }

   public void bindTarget(Object var1) {
      this.bindTarget(var1, true, 0);
   }

   public void bindTarget(Object var1, boolean var2, int var3) {
      __f_a_84850f9bcdc2.enableDepthBuffer(var2);
      if (__f_a_7fd512f142a6 != null) {
         throw new IllegalStateException();
      } else if (var1 == null) {
         throw new NullPointerException();
      } else if (var3 != 0 && (var3 & 30) == 0) {
         throw new IllegalArgumentException();
      } else {
         Background var6 = new Background();
         if (var1 instanceof Graphics) {
            Graphics var7;
            int var4 = (var7 = (Graphics)var1).getImage().getWidth();
            int var5 = var7.getImage().getHeight();
            if (var4 > MaxViewportWidth || var5 > MaxViewportHeight) {
               throw new IllegalArgumentException();
            }

            __f_a_7fd512f142a6 = var1;
            __f_a_84850f9bcdc2.bindTarget(var7);
            this.setViewport(var7.getClipX(), var7.getClipY(), var7.getClipWidth(), var7.getClipHeight());
            Image2D var8 = new Image2D(99, new Image(var7.getImage()));
            var6.setImage(var8);
            var6.setCrop(this.__f_a_a83dd0ccbffe, this.__f_b_a83dd0ccbffe, this.__f_c_a83dd0ccbffe, this.__f_d_a83dd0ccbffe);
         } else {
            if (!(var1 instanceof Image2D)) {
               throw new IllegalArgumentException();
            }

            Image2D var11;
            int var9 = (var11 = (Image2D)var1).getWidth();
            int var10 = var11.getHeight();
            if (var11.getWidth() > MaxViewportWidth || var11.getHeight() > MaxViewportHeight) {
               throw new IllegalArgumentException();
            }

            int var12 = var11.getFormat();
            if (!var11.isMutable() || var12 != 99 && var12 != 100) {
               throw new IllegalArgumentException();
            }

            __f_a_7fd512f142a6 = var1;
            __f_a_84850f9bcdc2.bindTarget(var11);
            this.setViewport(0, 0, var9, var10);
            var6.setImage(var11);
            var6.setCrop(this.__f_a_a83dd0ccbffe, this.__f_b_a83dd0ccbffe, this.__f_c_a83dd0ccbffe, this.__f_d_a83dd0ccbffe);
         }

         if (__f_a_7fd512f142a6 != null) {
            __f_a_84850f9bcdc2.setHints(var3);
            this.setDepthRange(this.__f_a_f67ab10ad4e4, this.__f_b_f67ab10ad4e4);
            this.clear(var6);
         }
      }
   }

   public void releaseTarget() {
      if (__f_a_7fd512f142a6 != null) {
         __f_a_84850f9bcdc2.releaseTarget();
         __f_a_7fd512f142a6 = null;
      }
   }

   public Object getTarget() {
      return __f_a_7fd512f142a6;
   }

   public int getHints() {
      return __f_a_84850f9bcdc2.getHints();
   }

   public boolean isDepthBufferEnabled() {
      return __f_a_84850f9bcdc2.isDepthBufferEnabled();
   }

   public void setViewport(int var1, int var2, int var3, int var4) {
      if (var3 > 0 && var4 > 0 && var3 <= MaxViewportWidth && var4 <= MaxViewportHeight) {
         this.__f_a_a83dd0ccbffe = var1;
         this.__f_b_a83dd0ccbffe = var2;
         this.__f_c_a83dd0ccbffe = var3;
         this.__f_d_a83dd0ccbffe = var4;
         __f_a_84850f9bcdc2.setViewport(var1, var2, var3, var4);
      } else {
         throw new IllegalArgumentException();
      }
   }

   public int getViewportX() {
      return this.__f_a_a83dd0ccbffe;
   }

   public int getViewportY() {
      return this.__f_b_a83dd0ccbffe;
   }

   public int getViewportWidth() {
      return this.__f_c_a83dd0ccbffe;
   }

   public int getViewportHeight() {
      return this.__f_d_a83dd0ccbffe;
   }

   public void setDepthRange(float var1, float var2) {
      if (!(var1 < 0.0F) && !(var1 > 1.0F) && !(var2 < 0.0F) && !(var2 > 1.0F)) {
         this.__f_a_f67ab10ad4e4 = var1;
         this.__f_b_f67ab10ad4e4 = var2;
         __f_a_84850f9bcdc2.setDepthRange(var1, var2);
      } else {
         throw new IllegalArgumentException();
      }
   }

   public float getDepthRangeNear() {
      return this.__f_a_f67ab10ad4e4;
   }

   public float getDepthRangeFar() {
      return this.__f_b_f67ab10ad4e4;
   }

   public void clear(Background var1) {
      if (__f_a_7fd512f142a6 == null) {
         throw new IllegalStateException();
      } else {
         __f_a_84850f9bcdc2.clearBackgound(var1);
      }
   }

   public void render(World var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (__f_a_7fd512f142a6 != null && var1.getActiveCamera() != null && var1.getActiveCamera().isDescendantOf(var1)) {
         __f_a_84850f9bcdc2.render(var1);
      } else {
         throw new IllegalStateException();
      }
   }

   public void render(Node var1, Transform var2) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (!(var1 instanceof Sprite3D) && !(var1 instanceof Mesh) && !(var1 instanceof Group)) {
         throw new IllegalArgumentException();
      } else if (__f_a_7fd512f142a6 != null && Recovered_d6911c1911d3.__f_a_23ebd5e86ddb != null) {
         __f_a_84850f9bcdc2.render(var1, var2);
      } else {
         throw new IllegalStateException();
      }
   }

   public void render(VertexBuffer var1, IndexBuffer var2, Appearance var3, Transform var4, int var5) {
      if (var1 == null || var2 == null || var3 == null) {
         throw new NullPointerException();
      } else if (__f_a_7fd512f142a6 != null && Recovered_d6911c1911d3.__f_a_23ebd5e86ddb != null) {
         __f_a_84850f9bcdc2.render(var1, var2, var3, var4, var5);
      } else {
         throw new IllegalStateException();
      }
   }

   public void render(VertexBuffer var1, IndexBuffer var2, Appearance var3, Transform var4) {
      this.render(var1, var2, var3, var4, -1);
   }

   public void setCamera(Camera var1, Transform var2) {
      Recovered_d6911c1911d3.__m_a_b40c22b005ab(var1, var2);
   }

   public Camera getCamera(Transform var1) {
      return Recovered_d6911c1911d3.__m_a_a03cd1ce4254(var1);
   }

   public int addLight(Light var1, Transform var2) {
      return Recovered_c7a4b23a7e1a.__m_a_30104f2cc6f5(var1, var2);
   }

   public void setLight(int var1, Light var2, Transform var3) {
      Recovered_c7a4b23a7e1a.__m_a_859b70eb5eeb(var1, var2, var3);
   }

   public void resetLights() {
      Recovered_c7a4b23a7e1a.__m_a_da8c82d5d403();
   }

   public int getLightCount() {
      return Recovered_c7a4b23a7e1a.__m_a_8abf5c68719e();
   }

   public Light getLight(int var1, Transform var2) {
      return Recovered_c7a4b23a7e1a.__m_a_648528ec73ee(var1, var2);
   }
}
