package emulator.graphics3D.egl;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import java.util.Hashtable;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.opengles.GL10;
import javax.microedition.khronos.opengles.GL10Ext;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL14;

public class Recovered_d01ba488d486 implements GL10, GL10Ext {
   static int __f_a_a83dd0ccbffe;
   static boolean __f_a_bbeebd879e1d;
   static boolean __f_b_bbeebd879e1d;
   static int __f_b_a83dd0ccbffe;
   EGLContext __f_a_cda65b7de145 = null;
   public static Hashtable __f_a_95b43b6092b0 = new Hashtable();
   public static Hashtable __f_b_95b43b6092b0 = new Hashtable();
   public static Hashtable __f_c_95b43b6092b0 = new Hashtable();
   public static Hashtable __f_d_95b43b6092b0 = new Hashtable();
   public static Hashtable __f_e_95b43b6092b0 = new Hashtable();

   final void __m_a_da8c82d5d403() {
      Thread var1 = (Thread)__f_b_95b43b6092b0.get(this.__f_a_cda65b7de145);
      if (Thread.currentThread() != var1) {
         throw new IllegalStateException("GL call from improper thread");
      }
   }

   public synchronized void glActiveTexture(int var1) {
      this.__m_a_da8c82d5d403();
      GL13.glActiveTexture(var1);
   }

   public synchronized void glAlphaFunc(int var1, float var2) {
      this.__m_a_da8c82d5d403();
      GL11.glAlphaFunc(var1, var2);
   }

   public synchronized void glAlphaFuncx(int var1, int var2) {
      this.__m_a_da8c82d5d403();
      GL11.glAlphaFunc(var1, (float)var2 / 65536.0F);
   }

   public synchronized void glBindTexture(int var1, int var2) {
      this.__m_a_da8c82d5d403();
      GL11.glBindTexture(var1, var2);
   }

   public synchronized void glBlendFunc(int var1, int var2) {
      this.__m_a_da8c82d5d403();
      GL11.glBlendFunc(var1, var2);
   }

   public synchronized void glClear(int var1) {
      this.__m_a_da8c82d5d403();
      GL11.glClear(var1);
   }

   public synchronized void glClearColor(float var1, float var2, float var3, float var4) {
      this.__m_a_da8c82d5d403();
      __f_b_a83dd0ccbffe = ((int)(var4 * 255.0F) << 24) + ((int)(var1 * 255.0F) << 16) + ((int)(var2 * 255.0F) << 8) + (int)(var3 * 255.0F);
      GL11.glClearColor(var1, var2, var3, var4);
   }

   public synchronized void glClearColorx(int var1, int var2, int var3, int var4) {
      this.__m_a_da8c82d5d403();
      this.glClearColor((float)var1 / 65536.0F, (float)var2 / 65536.0F, (float)var3 / 65536.0F, (float)var4 / 65536.0F);
   }

   public synchronized void glClearDepthf(float var1) {
      this.__m_a_da8c82d5d403();
      GL11.glClearDepth((double)var1);
   }

   public synchronized void glClearDepthx(int var1) {
      this.__m_a_da8c82d5d403();
      GL11.glClearDepth((double)((float)var1 / 65536.0F));
   }

   public synchronized void glClearStencil(int var1) {
      this.__m_a_da8c82d5d403();
      GL11.glClearStencil(var1);
   }

   public synchronized void glClientActiveTexture(int var1) {
      this.__m_a_da8c82d5d403();
      GL13.glClientActiveTexture(var1);
   }

   public synchronized void glColor4f(float var1, float var2, float var3, float var4) {
      this.__m_a_da8c82d5d403();
      GL11.glColor4f(var1, var2, var3, var4);
   }

   public synchronized void glColor4x(int var1, int var2, int var3, int var4) {
      this.__m_a_da8c82d5d403();
      this.glColor4f((float)var1 / 65536.0F, (float)var2 / 65536.0F, (float)var3 / 65536.0F, (float)var4 / 65536.0F);
   }

   public synchronized void glColor4ub(byte var1, byte var2, byte var3, byte var4) {
      this.__m_a_da8c82d5d403();
      GL11.glColor4ub(var1, var2, var3, var4);
   }

   public synchronized void glColorMask(boolean var1, boolean var2, boolean var3, boolean var4) {
      this.__m_a_da8c82d5d403();
      GL11.glColorMask(var1, var2, var3, var4);
   }

   public synchronized void glColorPointer(int var1, int var2, int var3, Buffer var4) {
      this.__m_a_da8c82d5d403();
      if (var2 == 5121) {
         GL11.glColorPointer(var1, true, var3, (ByteBuffer)var4);
      } else {
         int var10000;
         int var10001;
         FloatBuffer var10002;
         if (var2 == 5126) {
            var10000 = var1;
            var10001 = var3;
            var10002 = (FloatBuffer)var4;
         } else {
            if (var2 != 5132) {
               return;
            }

            IntBuffer var5;
            int var6 = (var5 = (IntBuffer)var4).remaining();
            int var7 = var5.position();
            FloatBuffer var8 = BufferUtils.createFloatBuffer(var6);

            for(int var9 = 0; var9 < var6; ++var9) {
               var8.put((float)var5.get(var7 + var9) / 65536.0F);
            }

            ((Buffer)var8).position(0);
            var10000 = var1;
            var10001 = var3;
            var10002 = var8;
         }

         GL11.glColorPointer(var10000, var10001, var10002);
      }
   }

   public synchronized void glCompressedTexImage2D(int var1, int var2, int var3, int var4, int var5, int var6, int var7, Buffer var8) {
      this.__m_a_da8c82d5d403();
      GL13.glCompressedTexImage2D(var1, var2, var3, var4, var5, var6, (ByteBuffer)var8);
   }

   public synchronized void glCompressedTexSubImage2D(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, Buffer var9) {
      this.__m_a_da8c82d5d403();
      GL13.glCompressedTexSubImage2D(var1, var2, var3, var4, var5, var6, var7, (ByteBuffer)var9);
   }

   public synchronized void glCopyTexImage2D(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      this.__m_a_da8c82d5d403();
      GL11.glCopyTexImage2D(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public synchronized void glCopyTexSubImage2D(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      this.__m_a_da8c82d5d403();
      GL11.glCopyTexSubImage2D(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public synchronized void glCullFace(int var1) {
      this.__m_a_da8c82d5d403();
      GL11.glCullFace(var1);
   }

   public synchronized void glDeleteTextures(int var1, int[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      IntBuffer var4;
      (var4 = BufferUtils.createIntBuffer(var1)).put(var2, var3, var1);
      ((Buffer)var4).position(0);
      GL11.glDeleteTextures(var4);
   }

   public synchronized void glDeleteTextures(int var1, IntBuffer var2) {
      this.__m_a_da8c82d5d403();
      GL11.glDeleteTextures(var2);
   }

   public synchronized void glDepthFunc(int var1) {
      this.__m_a_da8c82d5d403();
      GL11.glDepthFunc(var1);
   }

   public synchronized void glDepthMask(boolean var1) {
      this.__m_a_da8c82d5d403();
      GL11.glDepthMask(var1);
   }

   public synchronized void glDepthRangef(float var1, float var2) {
      this.__m_a_da8c82d5d403();
      GL11.glDepthRange((double)var1, (double)var2);
   }

   public synchronized void glDepthRangex(int var1, int var2) {
      this.__m_a_da8c82d5d403();
      GL11.glDepthRange((double)((float)var1 / 65536.0F), (double)((float)var2 / 65536.0F));
   }

   public synchronized void glDisable(int var1) {
      this.__m_a_da8c82d5d403();
      if (var1 == 2896) {
         __f_a_bbeebd879e1d = true;
      } else if (var1 == 2912) {
         __f_b_bbeebd879e1d = true;
      }

      GL11.glDisable(var1);
   }

   public synchronized void glDisableClientState(int var1) {
      this.__m_a_da8c82d5d403();
      GL11.glDisableClientState(var1);
   }

   public synchronized void glDrawArrays(int var1, int var2, int var3) {
      this.__m_a_da8c82d5d403();
      GL11.glDrawArrays(var1, var2, var3);
   }

   public synchronized void glDrawElements(int var1, int var2, int var3, Buffer var4) {
      this.__m_a_da8c82d5d403();
      if (var3 == 5121) {
         GL11.glDrawElements(var1, (ByteBuffer)var4);
      } else {
         if (var3 == 5123) {
            GL11.glDrawElements(var1, (ShortBuffer)var4);
         }
      }
   }

   public synchronized void glEnable(int var1) {
      this.__m_a_da8c82d5d403();
      if (var1 == 2896) {
         __f_a_bbeebd879e1d = true;
      } else if (var1 == 2912) {
         __f_b_bbeebd879e1d = true;
      }

      GL11.glEnable(var1);
   }

   public synchronized void glEnableClientState(int var1) {
      this.__m_a_da8c82d5d403();
      GL11.glEnableClientState(var1);
   }

   public synchronized void glFinish() {
      this.__m_a_da8c82d5d403();
      GL11.glFinish();
   }

   public synchronized void glFlush() {
      this.__m_a_da8c82d5d403();
      GL11.glFlush();
   }

   public synchronized void glFogf(int var1, float var2) {
      this.__m_a_da8c82d5d403();
      GL11.glFogf(var1, var2);
   }

   public synchronized void glFogfv(int var1, float[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      int var4;
      FloatBuffer var5;
      (var5 = BufferUtils.createFloatBuffer(var4 = Recovered_5567793cb72e.__m_a_0f7a48eca20d(var1))).put(var2, var3, var4);
      ((Buffer)var5).position(0);
      GL11.glFog(var1, var5);
   }

   public synchronized void glFogfv(int var1, FloatBuffer var2) {
      this.__m_a_da8c82d5d403();
      GL11.glFog(var1, var2);
   }

   public synchronized void glFogx(int var1, int var2) {
      this.__m_a_da8c82d5d403();
      GL11.glFogi(var1, var2);
   }

   public synchronized void glFogxv(int var1, int[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      int var4;
      FloatBuffer var5 = BufferUtils.createFloatBuffer(var4 = Recovered_5567793cb72e.__m_a_0f7a48eca20d(var1));

      for(int var6 = 0; var6 < var4; ++var6) {
         var5.put((float)var2[var3 + var6] / 65536.0F);
      }

      ((Buffer)var5).position(0);
      GL11.glFog(var1, var5);
   }

   public synchronized void glFogxv(int var1, IntBuffer var2) {
      this.__m_a_da8c82d5d403();
      int var3 = Recovered_5567793cb72e.__m_a_0f7a48eca20d(var1);
      int var4 = var2.position();
      FloatBuffer var5 = BufferUtils.createFloatBuffer(var3);

      for(int var6 = 0; var6 < var3; ++var6) {
         var5.put((float)var2.get(var4 + var6) / 65536.0F);
      }

      ((Buffer)var5).position(0);
      GL11.glFog(var1, var5);
   }

   public synchronized void glFrontFace(int var1) {
      this.__m_a_da8c82d5d403();
      GL11.glFrontFace(var1);
   }

   public synchronized void glFrustumf(float var1, float var2, float var3, float var4, float var5, float var6) {
      this.__m_a_da8c82d5d403();
      GL11.glFrustum((double)var1, (double)var2, (double)var3, (double)var4, (double)var5, (double)var6);
   }

   public synchronized void glFrustumx(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.__m_a_da8c82d5d403();
      this.glFrustumf(
         (float)var1 / 65536.0F, (float)var2 / 65536.0F, (float)var3 / 65536.0F, (float)var4 / 65536.0F, (float)var5 / 65536.0F, (float)var6 / 65536.0F
      );
   }

   public synchronized void glGenTextures(int var1, int[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      IntBuffer var4;
      GL11.glGenTextures(var4 = BufferUtils.createIntBuffer(var1));
      var4.get(var2, var3, var1);
   }

   public synchronized void glGenTextures(int var1, IntBuffer var2) {
      this.__m_a_da8c82d5d403();
      GL11.glGenTextures(var2);
   }

   public synchronized void glGetBooleanv(int var1, boolean[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      int var4 = Recovered_5567793cb72e.__m_a_0f7a48eca20d(var1);
      ByteBuffer var5 = BufferUtils.createByteBuffer(16);
      GL11.glGetBoolean(var1, var5);

      for(int var6 = 0; var6 < var4; ++var6) {
         var2[var3 + var6] = var5.get(var6) == 1;
      }
   }

   public synchronized void glGetBooleanv(int var1, IntBuffer var2) {
      this.__m_a_da8c82d5d403();
      int var3 = Recovered_5567793cb72e.__m_a_0f7a48eca20d(var1);
      ByteBuffer var4 = BufferUtils.createByteBuffer(16);
      GL11.glGetBoolean(var1, var4);

      for(int var5 = 0; var5 < var3; ++var5) {
         var2.put(var4.get(var5));
      }
   }

   public synchronized void glGetIntegerv(int var1, int[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      int var4 = Recovered_5567793cb72e.__m_a_0f7a48eca20d(var1);
      IntBuffer var5 = BufferUtils.createIntBuffer(16);
      GL11.glGetInteger(var1, var5);
      var5.get(var2, var3, var4);
   }

   public synchronized void glGetIntegerv(int var1, IntBuffer var2) {
      this.__m_a_da8c82d5d403();
      int var3 = Recovered_5567793cb72e.__m_a_0f7a48eca20d(var1);
      IntBuffer var4 = BufferUtils.createIntBuffer(16);
      GL11.glGetInteger(var1, var4);

      for(int var5 = 0; var5 < var3; ++var5) {
         var2.put(var4.get(var5));
      }
   }

   public synchronized int glGetError() {
      this.__m_a_da8c82d5d403();
      return GL11.glGetError();
   }

   public synchronized String glGetString(int var1) {
      this.__m_a_da8c82d5d403();
      return GL11.glGetString(var1);
   }

   public synchronized void glHint(int var1, int var2) {
      this.__m_a_da8c82d5d403();
      GL11.glHint(var1, var2);
   }

   public synchronized void glLightModelf(int var1, float var2) {
      this.__m_a_da8c82d5d403();
      GL11.glLightModelf(var1, var2);
   }

   public synchronized void glLightModelfv(int var1, float[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      int var4;
      FloatBuffer var5;
      (var5 = BufferUtils.createFloatBuffer(var4 = Recovered_5567793cb72e.__m_c_0f7a48eca20d(var1))).put(var2, var3, var4);
      ((Buffer)var5).position(0);
      GL11.glLightModel(var1, var5);
   }

   public synchronized void glLightModelfv(int var1, FloatBuffer var2) {
      this.__m_a_da8c82d5d403();
      GL11.glLightModel(var1, var2);
   }

   public synchronized void glLightModelx(int var1, int var2) {
      this.__m_a_da8c82d5d403();
      GL11.glLightModelf(var1, (float)var2 / 65536.0F);
   }

   public synchronized void glLightModelxv(int var1, int[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      int var4;
      FloatBuffer var5 = BufferUtils.createFloatBuffer(var4 = Recovered_5567793cb72e.__m_c_0f7a48eca20d(var1));

      for(int var6 = 0; var6 < var4; ++var6) {
         var5.put((float)var2[var3 + var6] / 65536.0F);
      }

      ((Buffer)var5).position(0);
      GL11.glLightModel(var1, var5);
   }

   public synchronized void glLightModelxv(int var1, IntBuffer var2) {
      this.__m_a_da8c82d5d403();
      int var3 = Recovered_5567793cb72e.__m_a_0f7a48eca20d(var1);
      int var4 = var2.position();
      FloatBuffer var5 = BufferUtils.createFloatBuffer(var3);

      for(int var6 = 0; var6 < var3; ++var6) {
         var5.put((float)var2.get(var4 + var6) / 65536.0F);
      }

      ((Buffer)var5).position(0);
      GL11.glLightModel(var1, var5);
   }

   public synchronized void glLightf(int var1, int var2, float var3) {
      this.__m_a_da8c82d5d403();
      GL11.glLightf(var1, var2, var3);
   }

   public synchronized void glLightfv(int var1, int var2, float[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      int var5;
      FloatBuffer var6;
      (var6 = BufferUtils.createFloatBuffer(var5 = Recovered_5567793cb72e.__m_b_0f7a48eca20d(var2))).put(var3, var4, var5);
      ((Buffer)var6).position(0);
      GL11.glLight(var1, var2, var6);
   }

   public synchronized void glLightfv(int var1, int var2, FloatBuffer var3) {
      this.__m_a_da8c82d5d403();
      GL11.glLight(var1, var2, var3);
   }

   public synchronized void glLightx(int var1, int var2, int var3) {
      this.__m_a_da8c82d5d403();
      GL11.glLightf(var1, var2, (float)var3 / 65536.0F);
   }

   public synchronized void glLightxv(int var1, int var2, int[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      int var5;
      FloatBuffer var6 = BufferUtils.createFloatBuffer(var5 = Recovered_5567793cb72e.__m_b_0f7a48eca20d(var2));

      for(int var7 = 0; var7 < var5; ++var7) {
         var6.put((float)var3[var4 + var7] / 65536.0F);
      }

      ((Buffer)var6).position(0);
      GL11.glLight(var1, var2, var6);
   }

   public synchronized void glLightxv(int var1, int var2, IntBuffer var3) {
      this.__m_a_da8c82d5d403();
      int var4 = Recovered_5567793cb72e.__m_a_0f7a48eca20d(var2);
      int var5 = var3.position();
      FloatBuffer var6 = BufferUtils.createFloatBuffer(var4);

      for(int var7 = 0; var7 < var4; ++var7) {
         var6.put((float)var3.get(var5 + var7) / 65536.0F);
      }

      ((Buffer)var6).position(0);
      GL11.glLight(var1, var2, var6);
   }

   public synchronized void glLineWidth(float var1) {
      this.__m_a_da8c82d5d403();
      GL11.glLineWidth(var1);
   }

   public synchronized void glLineWidthx(int var1) {
      this.__m_a_da8c82d5d403();
      GL11.glLineWidth((float)var1 / 65536.0F);
   }

   public synchronized void glLoadIdentity() {
      this.__m_a_da8c82d5d403();
      GL11.glLoadIdentity();
   }

   public synchronized void glLoadMatrixf(float[] var1, int var2) {
      this.__m_a_da8c82d5d403();
      FloatBuffer var3;
      (var3 = BufferUtils.createFloatBuffer(16)).put(var1, var2, 16);
      ((Buffer)var3).position(0);
      GL11.glLoadMatrix(var3);
   }

   public synchronized void glLoadMatrixf(FloatBuffer var1) {
      this.__m_a_da8c82d5d403();
      GL11.glLoadMatrix(var1);
   }

   public synchronized void glLoadMatrixx(int[] var1, int var2) {
      this.__m_a_da8c82d5d403();
      FloatBuffer var3 = BufferUtils.createFloatBuffer(16);

      for(int var4 = 0; var4 < 16; ++var4) {
         var3.put((float)var1[var2 + var4] / 65536.0F);
      }

      ((Buffer)var3).position(0);
      GL11.glLoadMatrix(var3);
   }

   public synchronized void glLoadMatrixx(IntBuffer var1) {
      this.__m_a_da8c82d5d403();
      FloatBuffer var2 = BufferUtils.createFloatBuffer(16);

      for(int var3 = 0; var3 < 16; ++var3) {
         var2.put((float)var1.get() / 65536.0F);
      }

      ((Buffer)var2).position(0);
      GL11.glLoadMatrix(var2);
   }

   public synchronized void glLogicOp(int var1) {
      this.__m_a_da8c82d5d403();
      GL11.glLogicOp(var1);
   }

   public synchronized void glMaterialf(int var1, int var2, float var3) {
      this.__m_a_da8c82d5d403();
      GL11.glMaterialf(var1, var2, var3);
   }

   public synchronized void glMaterialfv(int var1, int var2, float[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      int var5;
      FloatBuffer var6;
      (var6 = BufferUtils.createFloatBuffer(var5 = Recovered_5567793cb72e.__m_d_0f7a48eca20d(var2))).put(var3, var4, var5);
      ((Buffer)var6).position(0);
      GL11.glMaterial(var1, var2, var6);
   }

   public synchronized void glMaterialfv(int var1, int var2, FloatBuffer var3) {
      this.__m_a_da8c82d5d403();
      GL11.glMaterial(var1, var2, var3);
   }

   public synchronized void glMaterialx(int var1, int var2, int var3) {
      this.__m_a_da8c82d5d403();
      GL11.glMaterialf(var1, var2, (float)var3 / 65536.0F);
   }

   public synchronized void glMaterialxv(int var1, int var2, int[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      int var5;
      FloatBuffer var6 = BufferUtils.createFloatBuffer(var5 = Recovered_5567793cb72e.__m_d_0f7a48eca20d(var2));

      for(int var7 = 0; var7 < var5; ++var7) {
         var6.put((float)var3[var4 + var7] / 65536.0F);
      }

      ((Buffer)var6).position(0);
      GL11.glMaterial(var1, var2, var6);
   }

   public synchronized void glMaterialxv(int var1, int var2, IntBuffer var3) {
      this.__m_a_da8c82d5d403();
      int var4 = Recovered_5567793cb72e.__m_a_0f7a48eca20d(var2);
      int var5 = var3.position();
      FloatBuffer var6 = BufferUtils.createFloatBuffer(var4);

      for(int var7 = 0; var7 < var4; ++var7) {
         var6.put((float)var3.get(var5 + var7) / 65536.0F);
      }

      ((Buffer)var6).position(0);
      GL11.glMaterial(var1, var2, var6);
   }

   public synchronized void glMatrixMode(int var1) {
      this.__m_a_da8c82d5d403();
      __f_a_a83dd0ccbffe = var1;
      GL11.glMatrixMode(var1);
   }

   public synchronized void glMultMatrixf(float[] var1, int var2) {
      this.__m_a_da8c82d5d403();
      FloatBuffer var3;
      (var3 = BufferUtils.createFloatBuffer(16)).put(var1, var2, 16);
      ((Buffer)var3).position(0);
      GL11.glMultMatrix(var3);
   }

   public synchronized void glMultMatrixf(FloatBuffer var1) {
      this.__m_a_da8c82d5d403();
      GL11.glMultMatrix(var1);
   }

   public synchronized void glMultMatrixx(int[] var1, int var2) {
      this.__m_a_da8c82d5d403();
      FloatBuffer var3 = BufferUtils.createFloatBuffer(16);

      for(int var4 = 0; var4 < 16; ++var4) {
         var3.put((float)var1[var4] / 65536.0F);
      }

      ((Buffer)var3).position(0);
      GL11.glMultMatrix(var3);
   }

   public synchronized void glMultMatrixx(IntBuffer var1) {
      this.__m_a_da8c82d5d403();
      FloatBuffer var2 = BufferUtils.createFloatBuffer(16);

      for(int var3 = 0; var3 < 16; ++var3) {
         var2.put((float)var1.get() / 65536.0F);
      }

      ((Buffer)var2).position(0);
      GL11.glMultMatrix(var2);
   }

   public synchronized void glMultiTexCoord4f(int var1, float var2, float var3, float var4, float var5) {
      this.__m_a_da8c82d5d403();
      GL13.glMultiTexCoord4f(var1, var2, var3, var4, var5);
   }

   public synchronized void glMultiTexCoord4x(int var1, int var2, int var3, int var4, int var5) {
      this.__m_a_da8c82d5d403();
      this.glMultiTexCoord4f(var1, (float)var2 / 65536.0F, (float)var3 / 65536.0F, (float)var4 / 65536.0F, (float)var5 / 65536.0F);
   }

   public synchronized void glNormal3f(float var1, float var2, float var3) {
      this.__m_a_da8c82d5d403();
      GL11.glNormal3f(var1, var2, var3);
   }

   public synchronized void glNormal3x(int var1, int var2, int var3) {
      this.__m_a_da8c82d5d403();
      GL11.glNormal3f((float)var1 / 65536.0F, (float)var2 / 65536.0F, (float)var3 / 65536.0F);
   }

   public synchronized void glNormalPointer(int var1, int var2, Buffer var3) {
      this.__m_a_da8c82d5d403();
      if (var1 == 5120) {
         GL11.glNormalPointer(var2, (ByteBuffer)var3);
      } else if (var1 == 5122) {
         GL11.glNormalPointer(var2, (ShortBuffer)var3);
      } else {
         int var10000;
         FloatBuffer var10001;
         if (var1 == 5126) {
            var10000 = var2;
            var10001 = (FloatBuffer)var3;
         } else {
            if (var1 != 5132) {
               return;
            }

            IntBuffer var4;
            int var5 = (var4 = (IntBuffer)var3).remaining();
            int var6 = var4.position();
            FloatBuffer var7 = BufferUtils.createFloatBuffer(var5);

            for(int var8 = 0; var8 < var5; ++var8) {
               var7.put((float)var4.get(var6 + var8) / 65536.0F);
            }

            ((Buffer)var7).position(0);
            var10000 = var2;
            var10001 = var7;
         }

         GL11.glNormalPointer(var10000, var10001);
      }
   }

   public synchronized void glOrthof(float var1, float var2, float var3, float var4, float var5, float var6) {
      this.__m_a_da8c82d5d403();
      GL11.glOrtho((double)var1, (double)var2, (double)var3, (double)var4, (double)var5, (double)var6);
   }

   public synchronized void glOrthox(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.__m_a_da8c82d5d403();
      this.glOrthof(
         (float)var1 / 65536.0F, (float)var2 / 65536.0F, (float)var3 / 65536.0F, (float)var4 / 65536.0F, (float)var5 / 65536.0F, (float)var6 / 65536.0F
      );
   }

   public synchronized void glPixelStorei(int var1, int var2) {
      this.__m_a_da8c82d5d403();
      GL11.glPixelStorei(var1, var2);
   }

   public synchronized void glPointParameterf(int var1, float var2) {
      this.__m_a_da8c82d5d403();
      GL14.glPointParameterf(var1, var2);
   }

   public synchronized void glPointParameterfv(int var1, float[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      int var4;
      FloatBuffer var5;
      (var5 = BufferUtils.createFloatBuffer(var4 = Recovered_5567793cb72e.__m_e_0f7a48eca20d(var1))).put(var2, var3, var4);
      ((Buffer)var5).position(0);
      GL14.glPointParameter(var1, var5);
   }

   public synchronized void glPointParameterfv(int var1, FloatBuffer var2) {
      this.__m_a_da8c82d5d403();
      GL14.glPointParameter(var1, var2);
   }

   public synchronized void glPointParameterx(int var1, int var2) {
      this.__m_a_da8c82d5d403();
      GL14.glPointParameteri(var1, var2);
   }

   public synchronized void glPointParameterxv(int var1, int[] var2, int var3) {
      this.__m_a_da8c82d5d403();
      int var4;
      FloatBuffer var5 = BufferUtils.createFloatBuffer(var4 = Recovered_5567793cb72e.__m_e_0f7a48eca20d(var1));

      for(int var6 = 0; var6 < var4; ++var6) {
         var5.put((float)var2[var3 + var6] / 65536.0F);
      }

      ((Buffer)var5).position(0);
      GL14.glPointParameter(var1, var5);
   }

   public synchronized void glPointParameterxv(int var1, IntBuffer var2) {
      this.__m_a_da8c82d5d403();
      int var3 = Recovered_5567793cb72e.__m_e_0f7a48eca20d(var1);
      int var4 = var2.position();
      FloatBuffer var5 = BufferUtils.createFloatBuffer(var3);

      for(int var6 = 0; var6 < var3; ++var6) {
         var5.put((float)var2.get(var4 + var6) / 65536.0F);
      }

      ((Buffer)var5).position(0);
      GL14.glPointParameter(var1, var5);
   }

   public synchronized void glPointSize(float var1) {
      this.__m_a_da8c82d5d403();
      GL11.glPointSize(var1);
   }

   public synchronized void glPointSizex(int var1) {
      this.__m_a_da8c82d5d403();
      GL11.glPointSize((float)var1 / 65536.0F);
   }

   public synchronized void glPolygonOffset(float var1, float var2) {
      this.__m_a_da8c82d5d403();
      GL11.glPolygonOffset(var1, var2);
   }

   public synchronized void glPolygonOffsetx(int var1, int var2) {
      this.__m_a_da8c82d5d403();
      GL11.glPolygonOffset((float)var1 / 65536.0F, (float)var2 / 65536.0F);
   }

   public synchronized void glPopMatrix() {
      this.__m_a_da8c82d5d403();
      GL11.glPopMatrix();
   }

   public synchronized void glPushMatrix() {
      this.__m_a_da8c82d5d403();
      GL11.glPushMatrix();
   }

   public synchronized void glReadPixels(int var1, int var2, int var3, int var4, int var5, int var6, Buffer var7) {
      this.__m_a_da8c82d5d403();
      if (var7 instanceof ByteBuffer) {
         GL11.glReadPixels(var1, var2, var3, var4, var5, var6, (ByteBuffer)var7);
      } else if (var7 instanceof ShortBuffer) {
         GL11.glReadPixels(var1, var2, var3, var4, var5, var6, (ShortBuffer)var7);
      } else if (var7 instanceof IntBuffer) {
         GL11.glReadPixels(var1, var2, var3, var4, var5, var6, (IntBuffer)var7);
      } else {
         if (var7 instanceof FloatBuffer) {
            GL11.glReadPixels(var1, var2, var3, var4, var5, var6, (FloatBuffer)var7);
         }
      }
   }

   public synchronized void glRotatef(float var1, float var2, float var3, float var4) {
      this.__m_a_da8c82d5d403();
      GL11.glRotatef(var1, var2, var3, var4);
   }

   public synchronized void glRotatex(int var1, int var2, int var3, int var4) {
      this.__m_a_da8c82d5d403();
      GL11.glRotatef((float)var1 / 65536.0F, (float)var2 / 65536.0F, (float)var3 / 65536.0F, (float)var4 / 65536.0F);
   }

   public synchronized void glSampleCoverage(float var1, boolean var2) {
      this.__m_a_da8c82d5d403();
      GL13.glSampleCoverage(var1, var2);
   }

   public synchronized void glSampleCoveragex(int var1, boolean var2) {
      this.__m_a_da8c82d5d403();
      GL13.glSampleCoverage((float)var1 / 65536.0F, var2);
   }

   public synchronized void glScalef(float var1, float var2, float var3) {
      this.__m_a_da8c82d5d403();
      GL11.glScalef(var1, var2, var3);
   }

   public synchronized void glScalex(int var1, int var2, int var3) {
      this.__m_a_da8c82d5d403();
      GL11.glScalef((float)var1 / 65536.0F, (float)var2 / 65536.0F, (float)var3 / 65536.0F);
   }

   public synchronized void glScissor(int var1, int var2, int var3, int var4) {
      this.__m_a_da8c82d5d403();
      GL11.glScissor(var1, var2, var3, var4);
   }

   public synchronized void glShadeModel(int var1) {
      this.__m_a_da8c82d5d403();
      GL11.glShadeModel(var1);
   }

   public synchronized void glStencilFunc(int var1, int var2, int var3) {
      this.__m_a_da8c82d5d403();
      GL11.glStencilFunc(var1, var2, var3);
   }

   public synchronized void glStencilMask(int var1) {
      this.__m_a_da8c82d5d403();
      GL11.glStencilMask(var1);
   }

   public synchronized void glStencilOp(int var1, int var2, int var3) {
      this.__m_a_da8c82d5d403();
      GL11.glStencilOp(var1, var2, var3);
   }

   public synchronized void glTexCoordPointer(int var1, int var2, int var3, Buffer var4) {
      this.__m_a_da8c82d5d403();
      if (var2 == 5126) {
         FloatBuffer var11;
         int var13 = (var11 = (FloatBuffer)var4).remaining();
         int var15 = var11.position();
         DoubleBuffer var16 = BufferUtils.createDoubleBuffer(var13);

         for(int var18 = 0; var18 < var13; ++var18) {
            var16.put((double)var11.get(var15 + var18));
         }

         ((Buffer)var16).rewind();
         GL11.glTexCoordPointer(var1, var3, var16);
      } else if (var2 == 5122) {
         GL11.glTexCoordPointer(var1, var3, (ShortBuffer)var4);
      } else {
         FloatBuffer var8;
         if (var2 == 5120) {
            ByteBuffer var5;
            int var6 = (var5 = (ByteBuffer)var4).remaining();
            int var7 = var5.position();
            var8 = BufferUtils.createFloatBuffer(var6);

            for(int var9 = 0; var9 < var6; ++var9) {
               var8.put((float)var5.get(var7 + var9));
            }

            ((Buffer)var8).rewind();
         } else {
            if (var2 != 5132) {
               return;
            }

            IntBuffer var10;
            int var12 = (var10 = (IntBuffer)var4).remaining();
            int var14 = var10.position();
            var8 = BufferUtils.createFloatBuffer(var12);

            for(int var17 = 0; var17 < var12; ++var17) {
               var8.put((float)var10.get(var14 + var17) / 65536.0F);
            }

            ((Buffer)var8).position(0);
         }

         GL11.glTexCoordPointer(var1, var3, var8);
      }
   }

   public synchronized void glTexEnvi(int var1, int var2, int var3) {
      this.__m_a_da8c82d5d403();
      GL11.glTexEnvi(var1, var2, var3);
   }

   public synchronized void glTexEnviv(int var1, int var2, int[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      int var5;
      IntBuffer var6;
      (var6 = BufferUtils.createIntBuffer(var5 = Recovered_5567793cb72e.__m_f_0f7a48eca20d(var2))).put(var3, var4, var5);
      ((Buffer)var6).position(0);
      GL11.glTexEnv(var1, var2, var6);
   }

   public synchronized void glTexEnviv(int var1, int var2, IntBuffer var3) {
      this.__m_a_da8c82d5d403();
      GL11.glTexEnv(var1, var2, var3);
   }

   public synchronized void glTexEnvf(int var1, int var2, float var3) {
      this.__m_a_da8c82d5d403();
      GL11.glTexEnvf(var1, var2, var3);
   }

   public synchronized void glTexEnvfv(int var1, int var2, float[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      int var5;
      FloatBuffer var6;
      (var6 = BufferUtils.createFloatBuffer(var5 = Recovered_5567793cb72e.__m_f_0f7a48eca20d(var2))).put(var3, var4, var5);
      ((Buffer)var6).position(0);
      GL11.glTexEnv(var1, var2, var6);
   }

   public synchronized void glTexEnvfv(int var1, int var2, FloatBuffer var3) {
      this.__m_a_da8c82d5d403();
      GL11.glTexEnv(var1, var2, var3);
   }

   public synchronized void glTexEnvx(int var1, int var2, int var3) {
      this.__m_a_da8c82d5d403();
      this.glTexEnvi(var1, var2, var3);
   }

   public synchronized void glTexEnvxv(int var1, int var2, int[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      int var5;
      FloatBuffer var6 = BufferUtils.createFloatBuffer(var5 = Recovered_5567793cb72e.__m_f_0f7a48eca20d(var2));

      for(int var7 = 0; var7 < var5; ++var7) {
         var6.put((float)var3[var4 + var7] / 65536.0F);
      }

      ((Buffer)var6).position(0);
      GL11.glTexEnv(var1, var2, var6);
   }

   public synchronized void glTexEnvxv(int var1, int var2, IntBuffer var3) {
      this.__m_a_da8c82d5d403();
      int var4;
      FloatBuffer var5 = BufferUtils.createFloatBuffer(var4 = Recovered_5567793cb72e.__m_f_0f7a48eca20d(var2));

      for(int var6 = 0; var6 < var4; ++var6) {
         var5.put((float)var3.get() / 65536.0F);
      }

      ((Buffer)var5).position(0);
      GL11.glTexEnv(var1, var2, var5);
   }

   public synchronized void glTexImage2D(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, Buffer var9) {
      this.__m_a_da8c82d5d403();
      if (var9 instanceof ByteBuffer) {
         GL11.glTexImage2D(var1, var2, var3, var4, var5, var6, var7, var8, (ByteBuffer)var9);
      } else if (var9 instanceof ShortBuffer) {
         GL11.glTexImage2D(var1, var2, var3, var4, var5, var6, var7, var8, (ShortBuffer)var9);
      } else {
         if (var9 instanceof IntBuffer) {
            GL11.glTexImage2D(var1, var2, var3, var4, var5, var6, var7, var8, (IntBuffer)var9);
         }
      }
   }

   public synchronized void glTexParameterf(int var1, int var2, float var3) {
      this.__m_a_da8c82d5d403();
      GL11.glTexParameterf(var1, var2, var3);
   }

   public synchronized void glTexParameterx(int var1, int var2, int var3) {
      this.__m_a_da8c82d5d403();
      this.glTexParameterf(var1, var2, (float)var3);
   }

   public synchronized void glTexParameterfv(int var1, int var2, float[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      int var5;
      FloatBuffer var6;
      (var6 = BufferUtils.createFloatBuffer(var5 = Recovered_5567793cb72e.__m_g_0f7a48eca20d(var2))).put(var3, var4, var5);
      ((Buffer)var6).position(0);
      GL11.glTexParameter(var1, var2, var6);
   }

   public synchronized void glTexParameterfv(int var1, int var2, FloatBuffer var3) {
      this.__m_a_da8c82d5d403();
      GL11.glTexParameter(var1, var2, var3);
   }

   public synchronized void glTexParameteri(int var1, int var2, int var3) {
      this.__m_a_da8c82d5d403();
      GL11.glTexParameteri(var1, var2, var3);
   }

   public synchronized void glTexParameteriv(int var1, int var2, int[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      int var5;
      IntBuffer var6;
      (var6 = BufferUtils.createIntBuffer(var5 = Recovered_5567793cb72e.__m_g_0f7a48eca20d(var2))).put(var3, var4, var5);
      ((Buffer)var6).position(0);
      GL11.glTexParameter(var1, var2, var6);
   }

   public synchronized void glTexParameteriv(int var1, int var2, IntBuffer var3) {
      this.__m_a_da8c82d5d403();
      GL11.glTexParameter(var1, var2, var3);
   }

   public synchronized void glTexParameterxv(int var1, int var2, int[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      int var5;
      FloatBuffer var6 = BufferUtils.createFloatBuffer(var5 = Recovered_5567793cb72e.__m_g_0f7a48eca20d(var2));

      for(int var7 = 0; var7 < var5; ++var7) {
         var6.put((float)var3[var4 + var7] / 65536.0F);
      }

      ((Buffer)var6).position(0);
      GL11.glTexParameter(var1, var2, var6);
   }

   public synchronized void glTexParameterxv(int var1, int var2, IntBuffer var3) {
      this.__m_a_da8c82d5d403();
      int var4;
      FloatBuffer var5 = BufferUtils.createFloatBuffer(var4 = Recovered_5567793cb72e.__m_g_0f7a48eca20d(var2));

      for(int var6 = 0; var6 < var4; ++var6) {
         var5.put((float)var3.get() / 65536.0F);
      }

      ((Buffer)var5).position(0);
      GL11.glTexParameter(var1, var2, var5);
   }

   public synchronized void glTexSubImage2D(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, Buffer var9) {
      this.__m_a_da8c82d5d403();
      if (var9 instanceof ByteBuffer) {
         GL11.glTexSubImage2D(var1, var2, var3, var4, var5, var6, var7, var8, (ByteBuffer)var9);
      } else if (var9 instanceof ShortBuffer) {
         GL11.glTexSubImage2D(var1, var2, var3, var4, var5, var6, var7, var8, (ShortBuffer)var9);
      } else {
         if (var9 instanceof IntBuffer) {
            GL11.glTexSubImage2D(var1, var2, var3, var4, var5, var6, var7, var8, (IntBuffer)var9);
         }
      }
   }

   public synchronized void glTranslatef(float var1, float var2, float var3) {
      this.__m_a_da8c82d5d403();
      GL11.glTranslatef(var1, var2, var3);
   }

   public synchronized void glTranslatex(int var1, int var2, int var3) {
      this.__m_a_da8c82d5d403();
      GL11.glTranslatef((float)var1 / 65536.0F, (float)var2 / 65536.0F, (float)var3 / 65536.0F);
   }

   public synchronized void glVertexPointer(int var1, int var2, int var3, Buffer var4) {
      this.__m_a_da8c82d5d403();
      if (var2 == 5120) {
         ByteBuffer var10;
         int var11 = (var10 = (ByteBuffer)var4).remaining();
         int var12 = var10.position();
         ShortBuffer var13 = BufferUtils.createShortBuffer(var11);

         for(int var14 = 0; var14 < var11; ++var14) {
            var13.put(var14, (short)var10.get(var12 + var14));
         }

         GL11.glVertexPointer(var1, var3, var13);
      } else if (var2 == 5122) {
         GL11.glVertexPointer(var1, var3, (ShortBuffer)var4);
      } else {
         int var10000;
         int var10001;
         FloatBuffer var10002;
         if (var2 == 5126) {
            var10000 = var1;
            var10001 = var3;
            var10002 = (FloatBuffer)var4;
         } else {
            if (var2 != 5132) {
               return;
            }

            IntBuffer var5;
            int var6 = (var5 = (IntBuffer)var4).remaining();
            int var7 = var5.position();
            FloatBuffer var8 = BufferUtils.createFloatBuffer(var6);

            for(int var9 = 0; var9 < var6; ++var9) {
               var8.put((float)var5.get(var7 + var9) / 65536.0F);
            }

            ((Buffer)var8).position(0);
            var10000 = var1;
            var10001 = var3;
            var10002 = var8;
         }

         GL11.glVertexPointer(var10000, var10001, var10002);
      }
   }

   public synchronized void glViewport(int var1, int var2, int var3, int var4) {
      this.__m_a_da8c82d5d403();
      GL11.glViewport(var1, var2, var3, var4);
   }

   public synchronized int glQueryMatrixxOES(int[] var1, int var2, int[] var3, int var4) {
      this.__m_a_da8c82d5d403();
      System.out.println("GL10Ext.glQueryMatrixxOES is not implemented.");
      return 0;
   }

   public Recovered_d01ba488d486(EGLContext var1) {
      this.__f_a_cda65b7de145 = var1;
   }

   static {
      EGLContext.getEGL();
   }
}
