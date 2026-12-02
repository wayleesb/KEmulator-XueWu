package com.mascotcapsule.micro3d.v3;

import emulator.graphics3D.micro3d.Recovered_374831027262;
import javax.microedition.lcdui.Graphics;

public class Graphics3D {
   public static final int COMMAND_LIST_VERSION_1_0 = -33554431;
   public static final int COMMAND_END = -2147483648;
   public static final int COMMAND_NOP = -2130706432;
   public static final int COMMAND_FLUSH = -2113929216;
   public static final int COMMAND_ATTRIBUTE = -2097152000;
   public static final int COMMAND_CLIP = -2080374784;
   public static final int COMMAND_CENTER = -2063597568;
   public static final int COMMAND_TEXTURE_INDEX = -2046820352;
   public static final int COMMAND_AFFINE_INDEX = -2030043136;
   public static final int COMMAND_PARALLEL_SCALE = -1879048192;
   public static final int COMMAND_PARALLEL_SIZE = -1862270976;
   public static final int COMMAND_PERSPECTIVE_FOV = -1845493760;
   public static final int COMMAND_PERSPECTIVE_WH = -1828716544;
   public static final int COMMAND_AMBIENT_LIGHT = -1610612736;
   public static final int COMMAND_DIRECTION_LIGHT = -1593835520;
   public static final int COMMAND_THRESHOLD = -1358954496;
   public static final int PRIMITVE_POINTS = 16777216;
   public static final int PRIMITVE_LINES = 33554432;
   public static final int PRIMITVE_TRIANGLES = 50331648;
   public static final int PRIMITVE_QUADS = 67108864;
   public static final int PRIMITVE_POINT_SPRITES = 83886080;
   public static final int POINT_SPRITE_LOCAL_SIZE = 0;
   public static final int POINT_SPRITE_PIXEL_SIZE = 1;
   public static final int POINT_SPRITE_PERSPECTIVE = 0;
   public static final int POINT_SPRITE_NO_PERS = 2;
   public static final int ENV_ATTR_LIGHTING = 1;
   public static final int ENV_ATTR_SPHERE_MAP = 2;
   public static final int ENV_ATTR_TOON_SHADING = 4;
   public static final int ENV_ATTR_SEMI_TRANSPARENT = 8;
   public static final int PATTR_BLEND_NORMAL = 0;
   public static final int PATTR_LIGHTING = 1;
   public static final int PATTR_SPHERE_MAP = 2;
   public static final int PATTR_COLORKEY = 16;
   public static final int PATTR_BLEND_HALF = 32;
   public static final int PATTR_BLEND_ADD = 64;
   public static final int PATTR_BLEND_SUB = 96;
   public static final int PDATA_NORMAL_NONE = 0;
   public static final int PDATA_NORMAL_PER_FACE = 512;
   public static final int PDATA_NORMAL_PER_VERTEX = 768;
   public static final int PDATA_COLOR_NONE = 0;
   public static final int PDATA_COLOR_PER_COMMAND = 1024;
   public static final int PDATA_COLOR_PER_FACE = 2048;
   public static final int PDATA_TEXURE_COORD_NONE = 0;
   public static final int PDATA_POINT_SPRITE_PARAMS_PER_CMD = 4096;
   public static final int PDATA_POINT_SPRITE_PARAMS_PER_FACE = 8192;
   public static final int PDATA_POINT_SPRITE_PARAMS_PER_VERTEX = 12288;
   public static final int PDATA_TEXURE_COORD = 12288;
   private Recovered_374831027262 __f_a_d289827a78d2 = new Recovered_374831027262();

   public final synchronized void bind(Graphics var1) throws IllegalStateException, NullPointerException {
      this.__f_a_d289827a78d2.__m_a_785f49132a38(var1);
   }

   public final synchronized void release(Graphics var1) throws IllegalArgumentException, NullPointerException {
      this.__f_a_d289827a78d2.__m_b_785f49132a38(var1);
   }

   public final void renderPrimitives(
      Texture var1, int var2, int var3, FigureLayout var4, Effect3D var5, int var6, int var7, int[] var8, int[] var9, int[] var10, int[] var11
   ) {
      if (var4 == null || var5 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else if (var8 == null || var9 == null || var10 == null || var11 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else if (var6 < 0) {
         throw Util3D.__f_a_1c44aa5e7a9b;
      } else if (var7 <= 0 || var7 >= 256) {
         throw Util3D.__f_a_1c44aa5e7a9b;
      } else if (var1 != null && var1.isDisposed()) {
         throw Util3D.__f_a_2eb92864271b;
      } else {
         this.__m_a_da8c82d5d403();
      }
   }

   public final void drawCommandList(Texture[] var1, int var2, int var3, FigureLayout var4, Effect3D var5, int[] var6) {
      if (var4 != null && var5 != null) {
         if (var1 != null) {
            for(int var7 = 0; var7 < var1.length; ++var7) {
               if (var1[var7] == null) {
                  throw Util3D.__f_a_4627b56b722d;
               }
            }

            for(int var8 = 0; var8 < var1.length; ++var8) {
               if (var1[var8].isDisposed()) {
                  throw Util3D.__f_a_2eb92864271b;
               }
            }
         }

         if (var6 == null) {
            throw Util3D.__f_a_4627b56b722d;
         } else {
            this.__m_a_da8c82d5d403();
         }
      } else {
         throw Util3D.__f_a_4627b56b722d;
      }
   }

   public final void drawCommandList(Texture var1, int var2, int var3, FigureLayout var4, Effect3D var5, int[] var6) {
      Texture[] var7 = null;
      if (var1 != null) {
         (var7 = new Texture[1])[0] = var1;
      }

      this.drawCommandList(var7, var2, var3, var4, var5, var6);
   }

   public final void renderFigure(Figure var1, int var2, int var3, FigureLayout var4, Effect3D var5) throws IllegalStateException {
      this.__m_a_da8c82d5d403();
      if (var1 == null || var4 == null || var5 == null) {
         throw Util3D.__f_a_4627b56b722d;
      }
   }

   public final void drawFigure(Figure var1, int var2, int var3, FigureLayout var4, Effect3D var5) throws IllegalStateException {
      this.__m_a_da8c82d5d403();
      if (var1 == null || var4 == null || var5 == null) {
         throw Util3D.__f_a_4627b56b722d;
      }
   }

   public final void flush() throws IllegalStateException {
      this.__m_a_da8c82d5d403();
      this.__f_a_d289827a78d2.__m_a_da8c82d5d403();
   }

   public final void dispose() {
      this.__f_a_d289827a78d2 = null;
   }

   private final void __m_a_da8c82d5d403() throws IllegalStateException {
      if (this.__f_a_d289827a78d2 == null) {
         throw Util3D.__f_a_1c44aa5e7a9b;
      } else if (!this.__f_a_d289827a78d2.__m_a_aae029aa0a82()) {
         throw new IllegalStateException("No target is bound");
      }
   }
}
