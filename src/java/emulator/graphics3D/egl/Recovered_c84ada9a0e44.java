package emulator.graphics3D.egl;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.opengles.GL11;
import javax.microedition.khronos.opengles.GL11Ext;
import javax.microedition.khronos.opengles.GL11ExtensionPack;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL15;

public final class Recovered_c84ada9a0e44 extends Recovered_d01ba488d486 implements GL11, GL11Ext, GL11ExtensionPack {
   public final synchronized boolean glIsBuffer(int var1) {
      this.__m_a_da8c82d5d403();
      return GL15.glIsBuffer(var1);
   }

   public final synchronized boolean glIsEnabled(int var1) {
      this.__m_a_da8c82d5d403();
      return org.lwjgl.opengl.GL11.glIsEnabled(var1);
   }

   public final synchronized boolean glIsTexture(int var1) {
      this.__m_a_da8c82d5d403();
      return org.lwjgl.opengl.GL11.glIsTexture(var1);
   }

   public final synchronized void glGenBuffers(int var1, int[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      IntBuffer var4;
      GL15.glGenBuffers(var4 = BufferUtils.createIntBuffer(var1));
      var4.get(var2, var3, var1);
   }

   public final synchronized void glGenBuffers(int var1, IntBuffer var2) {
      this.__m_a_da8c82d5d403();
      GL15.glGenBuffers(var2);
   }

   public final synchronized void glDeleteBuffers(int var1, int[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      IntBuffer var4;
      (var4 = BufferUtils.createIntBuffer(var1)).put(var2, var3, var1);
      ((Buffer)var4).position(0);
      GL15.glDeleteBuffers(var4);
   }

   public final synchronized void glDeleteBuffers(int var1, IntBuffer var2) {
      this.__m_a_da8c82d5d403();
      GL15.glDeleteBuffers(var2);
   }

   public final synchronized void glBindBuffer(int var1, int var2) {
      this.__m_a_da8c82d5d403();
      GL15.glBindBuffer(var1, var2);
   }

   public final synchronized void glBufferData(int var1, int var2, Buffer var3, int var4) {
      this.__m_a_da8c82d5d403();
      if (var3 instanceof ByteBuffer) {
         GL15.glBufferData(var1, (ByteBuffer)var3, var4);
      } else if (var3 instanceof ShortBuffer) {
         GL15.glBufferData(var1, (ShortBuffer)var3, var4);
      } else if (var3 instanceof IntBuffer) {
         GL15.glBufferData(var1, (IntBuffer)var3, var4);
      } else {
         if (var3 instanceof FloatBuffer) {
            GL15.glBufferData(var1, (FloatBuffer)var3, var4);
         }
      }
   }

   public final synchronized void glBufferSubData(int var1, int var2, int var3, Buffer var4) {
      this.__m_a_da8c82d5d403();
      if (var4 instanceof ByteBuffer) {
         GL15.glBufferSubData(var1, (long)var2, (ByteBuffer)var4);
      } else if (var4 instanceof ShortBuffer) {
         GL15.glBufferSubData(var1, (long)var2, (ShortBuffer)var4);
      } else if (var4 instanceof IntBuffer) {
         GL15.glBufferSubData(var1, (long)var2, (IntBuffer)var4);
      } else {
         if (var4 instanceof FloatBuffer) {
            GL15.glBufferSubData(var1, (long)var2, (FloatBuffer)var4);
         }
      }
   }

   public final synchronized void glGetBufferParameteriv(int var1, int var2, int[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      int var5 = Recovered_5567793cb72e.__m_a_8abf5c68719e();
      IntBuffer var6;
      (var6 = BufferUtils.createIntBuffer(var2)).put(var3, var4, var5);
      ((Buffer)var6).position(0);
      GL15.glGetBufferParameter(var1, var2, var6);
   }

   public final synchronized void glGetBufferParameteriv(int var1, int var2, IntBuffer var3) {
      this.__m_a_da8c82d5d403();
      GL15.glGetBufferParameter(var1, var2, var3);
   }

   public final synchronized void glColorPointer(int var1, int var2, int var3, int var4) {
      this.__m_a_da8c82d5d403();
      org.lwjgl.opengl.GL11.glColorPointer(var1, var2, var3, (long)var4);
   }

   public final synchronized void glNormalPointer(int var1, int var2, int var3) {
      this.__m_a_da8c82d5d403();
      org.lwjgl.opengl.GL11.glNormalPointer(var1, var2, (long)var3);
   }

   public final synchronized void glTexCoordPointer(int var1, int var2, int var3, int var4) {
      this.__m_a_da8c82d5d403();
      org.lwjgl.opengl.GL11.glTexCoordPointer(var1, var2, var3, (long)var4);
   }

   public final synchronized void glVertexPointer(int var1, int var2, int var3, int var4) {
      this.__m_a_da8c82d5d403();
      org.lwjgl.opengl.GL11.glVertexPointer(var1, var2, var3, (long)var4);
   }

   public final synchronized void glDrawElements(int var1, int var2, int var3, int var4) {
      this.__m_a_da8c82d5d403();
      org.lwjgl.opengl.GL11.glDrawElements(var1, var2, var3, (long)var4);
   }

   public final synchronized void glClipPlanef(int var1, float[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      DoubleBuffer var4;
      (var4 = BufferUtils.createDoubleBuffer(4)).put((double)var2[var3]);
      var4.put((double)var2[var3 + 1]);
      var4.put((double)var2[var3 + 2]);
      var4.put((double)var2[var3 + 3]);
      ((Buffer)var4).position(0);
      org.lwjgl.opengl.GL11.glClipPlane(var1, var4);
   }

   public final synchronized void glClipPlanef(int var1, FloatBuffer var2) {
      this.__m_a_da8c82d5d403();
      DoubleBuffer var3;
      (var3 = BufferUtils.createDoubleBuffer(4)).put((double)var2.get());
      var3.put((double)var2.get());
      var3.put((double)var2.get());
      var3.put((double)var2.get());
      ((Buffer)var3).position(0);
      org.lwjgl.opengl.GL11.glClipPlane(var1, var3);
   }

   public final synchronized void glClipPlanex(int var1, int[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      DoubleBuffer var4;
      (var4 = BufferUtils.createDoubleBuffer(4)).put((double)((float)var2[var3] / 65536.0F));
      var4.put((double)((float)var2[var3 + 1] / 65536.0F));
      var4.put((double)((float)var2[var3 + 2] / 65536.0F));
      var4.put((double)((float)var2[var3 + 3] / 65536.0F));
      ((Buffer)var4).position(0);
      org.lwjgl.opengl.GL11.glClipPlane(var1, var4);
   }

   public final synchronized void glClipPlanex(int var1, IntBuffer var2) {
      this.__m_a_da8c82d5d403();
      DoubleBuffer var3;
      (var3 = BufferUtils.createDoubleBuffer(4)).put((double)((float)var2.get() / 65536.0F));
      var3.put((double)((float)var2.get() / 65536.0F));
      var3.put((double)((float)var2.get() / 65536.0F));
      var3.put((double)((float)var2.get() / 65536.0F));
      ((Buffer)var3).position(0);
      org.lwjgl.opengl.GL11.glClipPlane(var1, var3);
   }

   public final synchronized void glGetClipPlanef(int var1, float[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      DoubleBuffer var4 = BufferUtils.createDoubleBuffer(4);
      org.lwjgl.opengl.GL11.glGetClipPlane(var1, var4);
      var2[var3] = (float)var4.get(0);
      var2[var3 + 1] = (float)var4.get(1);
      var2[var3 + 2] = (float)var4.get(2);
      var2[var3 + 3] = (float)var4.get(3);
   }

   public final synchronized void glGetClipPlanef(int var1, FloatBuffer var2) {
      this.__m_a_da8c82d5d403();
      DoubleBuffer var3 = BufferUtils.createDoubleBuffer(4);
      org.lwjgl.opengl.GL11.glGetClipPlane(var1, var3);
      var2.put((float)var3.get(0));
      var2.put((float)var3.get(1));
      var2.put((float)var3.get(2));
      var2.put((float)var3.get(3));
   }

   public final synchronized void glGetClipPlanex(int var1, int[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      DoubleBuffer var4 = BufferUtils.createDoubleBuffer(4);
      org.lwjgl.opengl.GL11.glGetClipPlane(var1, var4);
      var2[var3] = (int)(var4.get(0) * 65536.0);
      var2[var3 + 1] = (int)(var4.get(1) * 65536.0);
      var2[var3 + 2] = (int)(var4.get(2) * 65536.0);
      var2[var3 + 3] = (int)(var4.get(3) * 65536.0);
   }

   public final synchronized void glGetClipPlanex(int var1, IntBuffer var2) {
      this.__m_a_da8c82d5d403();
      DoubleBuffer var3 = BufferUtils.createDoubleBuffer(4);
      org.lwjgl.opengl.GL11.glGetClipPlane(var1, var3);
      var2.put((int)(var3.get(0) * 65536.0));
      var2.put((int)(var3.get(1) * 65536.0));
      var2.put((int)(var3.get(2) * 65536.0));
      var2.put((int)(var3.get(3) * 65536.0));
   }

   public final synchronized void glGetFixedv(int var1, int[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      int var4 = Recovered_5567793cb72e.__m_a_0f7a48eca20d(var1);
      FloatBuffer var5 = BufferUtils.createFloatBuffer(16);
      org.lwjgl.opengl.GL11.glGetFloat(var1, var5);

      for(int var6 = 0; var6 < var4; ++var6) {
         var2[var3 + var6] = (int)(var5.get(var6) * 65536.0F);
      }
   }

   public final synchronized void glGetFixedv(int var1, IntBuffer var2) {
      this.__m_a_da8c82d5d403();
      int var3 = Recovered_5567793cb72e.__m_a_0f7a48eca20d(var1);
      FloatBuffer var4 = BufferUtils.createFloatBuffer(16);
      org.lwjgl.opengl.GL11.glGetFloat(var1, var4);

      for(int var5 = 0; var5 < var3; ++var5) {
         var2.put((int)(var4.get(var5) * 65536.0F));
      }
   }

   public final synchronized void glGetFloatv(int var1, float[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      int var4 = Recovered_5567793cb72e.__m_a_0f7a48eca20d(var1);
      FloatBuffer var5 = BufferUtils.createFloatBuffer(16);
      org.lwjgl.opengl.GL11.glGetFloat(var1, var5);

      for(int var6 = 0; var6 < var4; ++var6) {
         var2[var3 + var6] = var5.get(var6);
      }
   }

   public final synchronized void glGetFloatv(int var1, FloatBuffer var2) {
      this.__m_a_da8c82d5d403();
      int var3 = Recovered_5567793cb72e.__m_a_0f7a48eca20d(var1);
      FloatBuffer var4 = BufferUtils.createFloatBuffer(16);
      org.lwjgl.opengl.GL11.glGetFloat(var1, var4);

      for(int var5 = 0; var5 < var3; ++var5) {
         var2.put(var4.get(var5));
      }
   }

   public final synchronized void glGetLightfv(int var1, int var2, float[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      int var5;
      FloatBuffer var6 = BufferUtils.createFloatBuffer(var5 = Recovered_5567793cb72e.__m_a_0f7a48eca20d(var2));
      org.lwjgl.opengl.GL11.glGetLight(var1, var2, var6);

      for(int var7 = 0; var7 < var5; ++var7) {
         var3[var4 + var7] = var6.get(var7);
      }
   }

   public final synchronized void glGetLightfv(int var1, int var2, FloatBuffer var3) {
      this.__m_a_da8c82d5d403();
      org.lwjgl.opengl.GL11.glGetLight(var1, var2, var3);
   }

   public final synchronized void glGetLightxv(int var1, int var2, int[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      int var5;
      FloatBuffer var6 = BufferUtils.createFloatBuffer(var5 = Recovered_5567793cb72e.__m_a_0f7a48eca20d(var2));
      org.lwjgl.opengl.GL11.glGetLight(var1, var2, var6);

      for(int var7 = 0; var7 < var5; ++var7) {
         var3[var4 + var7] = (int)(var6.get(var7) * 65536.0F);
      }
   }

   public final synchronized void glGetLightxv(int var1, int var2, IntBuffer var3) {
      this.__m_a_da8c82d5d403();
      int var4;
      FloatBuffer var5 = BufferUtils.createFloatBuffer(var4 = Recovered_5567793cb72e.__m_a_0f7a48eca20d(var2));
      org.lwjgl.opengl.GL11.glGetLight(var1, var2, var5);

      for(int var6 = 0; var6 < var4; ++var6) {
         var3.put((int)(var5.get(var6) * 65536.0F));
      }
   }

   public final synchronized void glGetMaterialfv(int var1, int var2, float[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      int var5;
      FloatBuffer var6 = BufferUtils.createFloatBuffer(var5 = Recovered_5567793cb72e.__m_a_0f7a48eca20d(var2));
      org.lwjgl.opengl.GL11.glGetMaterial(var1, var2, var6);

      for(int var7 = 0; var7 < var5; ++var7) {
         var3[var4 + var7] = var6.get(var7);
      }
   }

   public final synchronized void glGetMaterialfv(int var1, int var2, FloatBuffer var3) {
      this.__m_a_da8c82d5d403();
      org.lwjgl.opengl.GL11.glGetMaterial(var1, var2, var3);
   }

   public final synchronized void glGetMaterialxv(int var1, int var2, int[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      int var5;
      FloatBuffer var6 = BufferUtils.createFloatBuffer(var5 = Recovered_5567793cb72e.__m_a_0f7a48eca20d(var2));
      org.lwjgl.opengl.GL11.glGetMaterial(var1, var2, var6);

      for(int var7 = 0; var7 < var5; ++var7) {
         var3[var4 + var7] = (int)(var6.get(var7) * 65536.0F);
      }
   }

   public final synchronized void glGetMaterialxv(int var1, int var2, IntBuffer var3) {
      this.__m_a_da8c82d5d403();
      int var4;
      FloatBuffer var5 = BufferUtils.createFloatBuffer(var4 = Recovered_5567793cb72e.__m_a_0f7a48eca20d(var2));
      org.lwjgl.opengl.GL11.glGetMaterial(var1, var2, var5);

      for(int var6 = 0; var6 < var4; ++var6) {
         var3.put((int)(var5.get(var6) * 65536.0F));
      }
   }

   public final synchronized void glGetPointerv(int var1, Buffer[] var2) {
      if (var2 != null && var2.length >= 1) {
         var2[0] = org.lwjgl.opengl.GL11.glGetPointer(var1, (long)var2[0].remaining());
      } else {
         throw new IllegalArgumentException();
      }
   }

   public final synchronized void glGetTexEnvfv(int var1, int var2, float[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      int var5;
      FloatBuffer var6 = BufferUtils.createFloatBuffer(var5 = Recovered_5567793cb72e.__m_f_0f7a48eca20d(var2));
      org.lwjgl.opengl.GL11.glGetTexEnv(var1, var2, var6);
      var6.get(var3, var4, var5);
   }

   public final synchronized void glGetTexEnvfv(int var1, int var2, FloatBuffer var3) {
      this.__m_a_da8c82d5d403();
      org.lwjgl.opengl.GL11.glGetTexEnv(var1, var2, var3);
   }

   public final synchronized void glGetTexEnviv(int var1, int var2, int[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      int var5;
      IntBuffer var6 = BufferUtils.createIntBuffer(var5 = Recovered_5567793cb72e.__m_f_0f7a48eca20d(var2));
      org.lwjgl.opengl.GL11.glGetTexEnv(var1, var2, var6);
      var6.get(var3, var4, var5);
   }

   public final synchronized void glGetTexEnviv(int var1, int var2, IntBuffer var3) {
      this.__m_a_da8c82d5d403();
      org.lwjgl.opengl.GL11.glGetTexEnv(var1, var2, var3);
   }

   public final synchronized void glGetTexEnvxv(int var1, int var2, int[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      int var5;
      FloatBuffer var6 = BufferUtils.createFloatBuffer(var5 = Recovered_5567793cb72e.__m_f_0f7a48eca20d(var2));
      org.lwjgl.opengl.GL11.glGetTexEnv(var1, var2, var6);

      for(int var7 = 0; var7 < var5; ++var7) {
         var3[var4 + var7] = (int)(var6.get(var7) * 65536.0F);
      }
   }

   public final synchronized void glGetTexEnvxv(int var1, int var2, IntBuffer var3) {
      this.__m_a_da8c82d5d403();
      int var4;
      FloatBuffer var5 = BufferUtils.createFloatBuffer(var4 = Recovered_5567793cb72e.__m_f_0f7a48eca20d(var2));
      org.lwjgl.opengl.GL11.glGetTexEnv(var1, var2, var5);

      for(int var6 = 0; var6 < var4; ++var6) {
         var3.put((int)(var5.get(var6) * 65536.0F));
      }
   }

   public final synchronized void glGetTexParameterfv(int var1, int var2, float[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      int var5;
      FloatBuffer var6 = BufferUtils.createFloatBuffer(var5 = Recovered_5567793cb72e.__m_f_0f7a48eca20d(var2));
      org.lwjgl.opengl.GL11.glGetTexParameter(var1, var2, var6);
      var6.get(var3, var4, var5);
   }

   public final synchronized void glGetTexParameterfv(int var1, int var2, FloatBuffer var3) {
      this.__m_a_da8c82d5d403();
      org.lwjgl.opengl.GL11.glGetTexParameter(var1, var2, var3);
   }

   public final synchronized void glGetTexParameteriv(int var1, int var2, int[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      int var5;
      IntBuffer var6 = BufferUtils.createIntBuffer(var5 = Recovered_5567793cb72e.__m_f_0f7a48eca20d(var2));
      org.lwjgl.opengl.GL11.glGetTexParameter(var1, var2, var6);
      var6.get(var3, var4, var5);
   }

   public final synchronized void glGetTexParameteriv(int var1, int var2, IntBuffer var3) {
      this.__m_a_da8c82d5d403();
      org.lwjgl.opengl.GL11.glGetTexParameter(var1, var2, var3);
   }

   public final synchronized void glGetTexParameterxv(int var1, int var2, int[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      int var5;
      FloatBuffer var6 = BufferUtils.createFloatBuffer(var5 = Recovered_5567793cb72e.__m_f_0f7a48eca20d(var2));
      org.lwjgl.opengl.GL11.glGetTexParameter(var1, var2, var6);

      for(int var7 = 0; var7 < var5; ++var7) {
         var3[var4 + var7] = (int)(var6.get(var7) * 65536.0F);
      }
   }

   public final synchronized void glGetTexParameterxv(int var1, int var2, IntBuffer var3) {
      this.__m_a_da8c82d5d403();
      int var4;
      FloatBuffer var5 = BufferUtils.createFloatBuffer(var4 = Recovered_5567793cb72e.__m_f_0f7a48eca20d(var2));
      org.lwjgl.opengl.GL11.glGetTexParameter(var1, var2, var5);

      for(int var6 = 0; var6 < var4; ++var6) {
         var3.put((int)(var5.get(var6) * 65536.0F));
      }
   }

   public final synchronized void glDrawTexsOES(short var1, short var2, short var3, short var4, short var5) {
      this.__m_a_da8c82d5d403();
      if (!Recovered_5567793cb72e.__f_a_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_draw_texture extension not available");
      }
   }

   public final synchronized void glDrawTexiOES(int var1, int var2, int var3, int var4, int var5) {
      this.__m_a_da8c82d5d403();
      if (!Recovered_5567793cb72e.__f_a_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_draw_texture extension not available");
      }
   }

   public final synchronized void glDrawTexfOES(float var1, float var2, float var3, float var4, float var5) {
      this.__m_a_da8c82d5d403();
      if (!Recovered_5567793cb72e.__f_a_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_draw_texture extension not available");
      }
   }

   public final synchronized void glDrawTexxOES(int var1, int var2, int var3, int var4, int var5) {
      this.__m_a_da8c82d5d403();
      if (!Recovered_5567793cb72e.__f_a_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_draw_texture extension not available");
      }
   }

   public final synchronized void glDrawTexsvOES(short[] var1, int var2) {
      this.__m_a_da8c82d5d403();
      if (!Recovered_5567793cb72e.__f_a_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_draw_texture extension not available");
      }
   }

   public final synchronized void glDrawTexsvOES(ShortBuffer var1) {
      this.__m_a_da8c82d5d403();
      if (!Recovered_5567793cb72e.__f_a_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_draw_texture extension not available");
      }
   }

   public final synchronized void glDrawTexivOES(int[] var1, int var2) {
      this.__m_a_da8c82d5d403();
      if (!Recovered_5567793cb72e.__f_a_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_draw_texture extension not available");
      }
   }

   public final synchronized void glDrawTexivOES(IntBuffer var1) {
      this.__m_a_da8c82d5d403();
      if (!Recovered_5567793cb72e.__f_a_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_draw_texture extension not available");
      }
   }

   public final synchronized void glDrawTexxvOES(int[] var1, int var2) {
      this.__m_a_da8c82d5d403();
      if (!Recovered_5567793cb72e.__f_a_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_draw_texture extension not available");
      }
   }

   public final synchronized void glDrawTexxvOES(IntBuffer var1) {
      this.__m_a_da8c82d5d403();
      if (!Recovered_5567793cb72e.__f_a_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_draw_texture extension not available");
      }
   }

   public final synchronized void glDrawTexfvOES(float[] var1, int var2) {
      this.__m_a_da8c82d5d403();
      if (!Recovered_5567793cb72e.__f_a_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_draw_texture extension not available");
      }
   }

   public final synchronized void glDrawTexfvOES(FloatBuffer var1) {
      this.__m_a_da8c82d5d403();
      if (!Recovered_5567793cb72e.__f_a_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_draw_texture extension not available");
      }
   }

   public final synchronized void glCurrentPaletteMatrixOES(int var1) {
      this.__m_a_da8c82d5d403();
      if (!Recovered_5567793cb72e.__f_b_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_matrix_palette extension not available");
      }
   }

   public final synchronized void glLoadPaletteFromModelViewMatrixOES() {
      this.__m_a_da8c82d5d403();
      if (!Recovered_5567793cb72e.__f_b_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_matrix_palette extension not available");
      }
   }

   public final synchronized void glMatrixIndexPointerOES(int var1, int var2, int var3, Buffer var4) {
      this.__m_a_da8c82d5d403();
      if (!Recovered_5567793cb72e.__f_b_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_matrix_palette extension not available");
      }
   }

   public final synchronized void glMatrixIndexPointerOES(int var1, int var2, int var3, int var4) {
      this.__m_a_da8c82d5d403();
      if (!Recovered_5567793cb72e.__f_b_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_matrix_palette extension not available");
      }
   }

   public final synchronized void glWeightPointerOES(int var1, int var2, int var3, Buffer var4) {
      this.__m_a_da8c82d5d403();
      if (!Recovered_5567793cb72e.__f_b_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_matrix_palette extension not available");
      }
   }

   public final synchronized void glWeightPointerOES(int var1, int var2, int var3, int var4) {
      this.__m_a_da8c82d5d403();
      if (!Recovered_5567793cb72e.__f_b_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_matrix_palette extension not available");
      }
   }

   private static void __m_b_da8c82d5d403() {
      if (!Recovered_5567793cb72e.__f_c_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_texture_cube_map extension not available");
      }
   }

   public final synchronized void glTexGenf(int var1, int var2, float var3) {
      this.__m_a_da8c82d5d403();
      __m_b_da8c82d5d403();
      org.lwjgl.opengl.GL11.glTexGenf(var1, var2, var3);
   }

   public final synchronized void glTexGeni(int var1, int var2, int var3) {
      this.__m_a_da8c82d5d403();
      __m_b_da8c82d5d403();
      org.lwjgl.opengl.GL11.glTexGeni(var1, var2, var3);
   }

   public final synchronized void glTexGenx(int var1, int var2, int var3) {
      this.__m_a_da8c82d5d403();
      __m_b_da8c82d5d403();
      org.lwjgl.opengl.GL11.glTexGenf(var1, var2, (float)var3 / 65536.0F);
   }

   public final synchronized void glTexGenfv(int var1, int var2, float[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      __m_b_da8c82d5d403();
      int var5;
      FloatBuffer var6;
      (var6 = BufferUtils.createFloatBuffer(var5 = Recovered_5567793cb72e.__m_b_8abf5c68719e())).put(var3, var4, var5);
      ((Buffer)var6).position(0);
      org.lwjgl.opengl.GL11.glTexGen(var1, var2, var6);
   }

   public final synchronized void glTexGenfv(int var1, int var2, FloatBuffer var3) {
      this.__m_a_da8c82d5d403();
      __m_b_da8c82d5d403();
      org.lwjgl.opengl.GL11.glTexGen(var1, var2, var3);
   }

   public final synchronized void glTexGeniv(int var1, int var2, int[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      __m_b_da8c82d5d403();
      int var5;
      IntBuffer var6;
      (var6 = BufferUtils.createIntBuffer(var5 = Recovered_5567793cb72e.__m_b_8abf5c68719e())).put(var3, var4, var5);
      ((Buffer)var6).position(0);
      org.lwjgl.opengl.GL11.glTexGen(var1, var2, var6);
   }

   public final synchronized void glTexGeniv(int var1, int var2, IntBuffer var3) {
      this.__m_a_da8c82d5d403();
      __m_b_da8c82d5d403();
      org.lwjgl.opengl.GL11.glTexGen(var1, var2, var3);
   }

   public final synchronized void glTexGenxv(int var1, int var2, int[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      __m_b_da8c82d5d403();
      int var5;
      FloatBuffer var6 = BufferUtils.createFloatBuffer(var5 = Recovered_5567793cb72e.__m_b_8abf5c68719e());

      for(int var7 = 0; var7 < var5; ++var7) {
         var6.put((float)var3[var7] / 65536.0F);
      }

      ((Buffer)var6).position(0);
      org.lwjgl.opengl.GL11.glTexGen(var1, var2, var6);
   }

   public final synchronized void glTexGenxv(int var1, int var2, IntBuffer var3) {
      this.__m_a_da8c82d5d403();
      __m_b_da8c82d5d403();
      int var4;
      FloatBuffer var5 = BufferUtils.createFloatBuffer(var4 = Recovered_5567793cb72e.__m_b_8abf5c68719e());

      for(int var6 = 0; var6 < var4; ++var6) {
         var5.put((float)var3.get() / 65536.0F);
      }

      ((Buffer)var5).position(0);
      org.lwjgl.opengl.GL11.glTexGen(var1, var2, var5);
   }

   public final synchronized void glGetTexGenfv(int var1, int var2, float[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      __m_b_da8c82d5d403();
      int var5;
      FloatBuffer var6 = BufferUtils.createFloatBuffer(var5 = Recovered_5567793cb72e.__m_b_8abf5c68719e());
      org.lwjgl.opengl.GL11.glGetTexGen(var1, var2, var6);
      var6.get(var3, var4, var5);
   }

   public final synchronized void glGetTexGenfv(int var1, int var2, FloatBuffer var3) {
      this.__m_a_da8c82d5d403();
      __m_b_da8c82d5d403();
      org.lwjgl.opengl.GL11.glGetTexGen(var1, var2, var3);
   }

   public final synchronized void glGetTexGeniv(int var1, int var2, int[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      __m_b_da8c82d5d403();
      int var5;
      IntBuffer var6 = BufferUtils.createIntBuffer(var5 = Recovered_5567793cb72e.__m_b_8abf5c68719e());
      org.lwjgl.opengl.GL11.glGetTexGen(var1, var2, var6);
      var6.get(var3, var4, var5);
   }

   public final synchronized void glGetTexGeniv(int var1, int var2, IntBuffer var3) {
      this.__m_a_da8c82d5d403();
      __m_b_da8c82d5d403();
      org.lwjgl.opengl.GL11.glGetTexGen(var1, var2, var3);
   }

   public final synchronized void glGetTexGenxv(int var1, int var2, int[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      __m_b_da8c82d5d403();
      int var5;
      FloatBuffer var6 = BufferUtils.createFloatBuffer(var5 = Recovered_5567793cb72e.__m_b_8abf5c68719e());
      org.lwjgl.opengl.GL11.glGetTexGen(var1, var2, var6);

      for(int var7 = 0; var7 < var5; ++var7) {
         var3[var7 + var4] = (int)(var6.get(var7) * 65536.0F);
      }
   }

   public final synchronized void glGetTexGenxv(int var1, int var2, IntBuffer var3) {
      this.__m_a_da8c82d5d403();
      __m_b_da8c82d5d403();
      int var4;
      FloatBuffer var5 = BufferUtils.createFloatBuffer(var4 = Recovered_5567793cb72e.__m_b_8abf5c68719e());
      org.lwjgl.opengl.GL11.glGetTexGen(var1, var2, var5);

      for(int var6 = 0; var6 < var4; ++var6) {
         var3.put((int)(var5.get(var6) * 65536.0F));
      }
   }

   public final synchronized void glBlendEquation(int var1) {
      this.__m_a_da8c82d5d403();
      if (!Recovered_5567793cb72e.__f_d_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_blend_subtract extension not available");
      } else {
         GL14.glBlendEquation(var1);
      }
   }

   public final synchronized void glBlendFuncSeparate(int var1, int var2, int var3, int var4) {
      this.__m_a_da8c82d5d403();
      if (!Recovered_5567793cb72e.__f_e_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_blend_func_separate extension not available");
      } else {
         GL14.glBlendFuncSeparate(var1, var2, var3, var4);
      }
   }

   public final synchronized void glBlendEquationSeparate(int var1, int var2) {
      this.__m_a_da8c82d5d403();
      if (!Recovered_5567793cb72e.__f_f_bbeebd879e1d) {
         throw new UnsupportedOperationException("OES_blend_equations_separate extension not available");
      }
   }

   public final synchronized boolean glIsRenderbufferOES(int var1) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
      return true;
   }

   public final synchronized void glBindRenderbufferOES(int var1, int var2) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
   }

   public final synchronized void glDeleteRenderbuffersOES(int var1, int[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
   }

   public final synchronized void glDeleteRenderbuffersOES(int var1, IntBuffer var2) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
   }

   public final synchronized void glGenRenderbuffersOES(int var1, int[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
   }

   public final synchronized void glGenRenderbuffersOES(int var1, IntBuffer var2) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
   }

   public final synchronized void glRenderbufferStorageOES(int var1, int var2, int var3, int var4) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
   }

   public final synchronized void glGetRenderbufferParameterivOES(int var1, int var2, int[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
   }

   public final synchronized void glGetRenderbufferParameterivOES(int var1, int var2, IntBuffer var3) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
   }

   public final synchronized boolean glIsFramebufferOES(int var1) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
      return true;
   }

   public final synchronized void glBindFramebufferOES(int var1, int var2) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
   }

   public final synchronized void glDeleteFramebuffersOES(int var1, int[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
   }

   public final synchronized void glDeleteFramebuffersOES(int var1, IntBuffer var2) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
   }

   public final synchronized void glGenFramebuffersOES(int var1, int[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
   }

   public final synchronized void glGenFramebuffersOES(int var1, IntBuffer var2) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
   }

   public final synchronized int glCheckFramebufferStatusOES(int var1) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
      return 0;
   }

   public final synchronized void glFramebufferTexture2DOES(int var1, int var2, int var3, int var4, int var5) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
   }

   public final synchronized void glFramebufferRenderbufferOES(int var1, int var2, int var3, int var4) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
   }

   public final synchronized void glGetFramebufferAttachmentParameterivOES(int var1, int var2, int var3, int[] var4, int var5) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
   }

   public final synchronized void glGetFramebufferAttachmentParameterivOES(int var1, int var2, int var3, IntBuffer var4) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
   }

   public final synchronized void glGenerateMipmapOES(int var1) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
   }

   public final synchronized void glPointSizePointerOES(int var1, int var2, Buffer var3) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
   }

   public final synchronized void glPointSizePointerOES(int var1, int var2, int var3) {
      this.__m_a_da8c82d5d403();
      System.out.println("OES is not implemented.");
   }

   public Recovered_c84ada9a0e44(EGLContext var1) {
      super(var1);
   }
}
