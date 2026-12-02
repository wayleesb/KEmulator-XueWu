package emulator.graphics3D.lwjgl;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;
import org.lwjgl.BufferUtils;

public final class Recovered_1b194ec778f9 {
   private static ByteBuffer __f_a_f6f83258b655;
   private static ByteBuffer __f_b_f6f83258b655;
   private static ShortBuffer __f_a_bdb5fdab60df;
   private static ShortBuffer __f_b_bdb5fdab60df;
   private static ByteBuffer __f_c_f6f83258b655;
   private static ShortBuffer __f_c_bdb5fdab60df;
   private static IntBuffer __f_a_e74470ccd58a;
   private static IntBuffer __f_b_e74470ccd58a;
   private static IntBuffer __f_c_e74470ccd58a;
   private static IntBuffer __f_d_e74470ccd58a;
   private static FloatBuffer __f_a_18894945e379;

   public static ByteBuffer __m_a_2067a6602ded(byte[] var0) {
      if (__f_a_f6f83258b655 == null || __f_a_f6f83258b655.capacity() < var0.length) {
         __f_a_f6f83258b655 = BufferUtils.createByteBuffer(var0.length);
      }

      ((Buffer)__f_a_f6f83258b655).position(__f_a_f6f83258b655.capacity() - var0.length);
      __f_a_f6f83258b655.put(var0);
      ((Buffer)__f_a_f6f83258b655).position(__f_a_f6f83258b655.capacity() - var0.length);
      return __f_a_f6f83258b655;
   }

   public static ByteBuffer __m_b_2067a6602ded(byte[] var0) {
      if (__f_b_f6f83258b655 == null || __f_b_f6f83258b655.capacity() < var0.length) {
         __f_b_f6f83258b655 = BufferUtils.createByteBuffer(var0.length);
      }

      ((Buffer)__f_b_f6f83258b655).position(__f_b_f6f83258b655.capacity() - var0.length);
      __f_b_f6f83258b655.put(var0);
      ((Buffer)__f_b_f6f83258b655).position(__f_b_f6f83258b655.capacity() - var0.length);
      return __f_b_f6f83258b655;
   }

   public static ShortBuffer __m_a_1bf96e332a9c(short[] var0) {
      if (__f_a_bdb5fdab60df == null || __f_a_bdb5fdab60df.capacity() < var0.length) {
         __f_a_bdb5fdab60df = BufferUtils.createShortBuffer(var0.length);
      }

      ((Buffer)__f_a_bdb5fdab60df).position(__f_a_bdb5fdab60df.capacity() - var0.length);
      __f_a_bdb5fdab60df.put(var0);
      ((Buffer)__f_a_bdb5fdab60df).position(__f_a_bdb5fdab60df.capacity() - var0.length);
      return __f_a_bdb5fdab60df;
   }

   public static ShortBuffer __m_b_1bf96e332a9c(short[] var0) {
      if (__f_b_bdb5fdab60df == null || __f_b_bdb5fdab60df.capacity() < var0.length) {
         __f_b_bdb5fdab60df = BufferUtils.createShortBuffer(var0.length);
      }

      ((Buffer)__f_b_bdb5fdab60df).position(__f_b_bdb5fdab60df.capacity() - var0.length);
      __f_b_bdb5fdab60df.put(var0);
      ((Buffer)__f_b_bdb5fdab60df).position(__f_b_bdb5fdab60df.capacity() - var0.length);
      return __f_b_bdb5fdab60df;
   }

   public static ByteBuffer __m_a_42dd36534487(byte[] var0, float var1, int var2) {
      int var3 = var1 == 1.0F ? var0.length : 4 * var2;
      if (__f_c_f6f83258b655 == null || __f_c_f6f83258b655.capacity() < var3) {
         __f_c_f6f83258b655 = BufferUtils.createByteBuffer(var3);
      }

      ((Buffer)__f_c_f6f83258b655).position(__f_c_f6f83258b655.capacity() - var3);
      if (var1 == 1.0F) {
         __f_c_f6f83258b655.put(var0);
      } else if (var0.length == var3) {
         int var4 = 0;

         while(var4 < var3) {
            __f_c_f6f83258b655.put(var0[var4++]);
            __f_c_f6f83258b655.put(var0[var4++]);
            __f_c_f6f83258b655.put(var0[var4++]);
            __f_c_f6f83258b655.put((byte)((int)((float)(var0[var4++] & 255) * var1 + 0.5F)));
         }
      } else {
         int var8 = 0;

         while(var8 < var0.length) {
            __f_c_f6f83258b655.put(var0[var8++]);
            __f_c_f6f83258b655.put(var0[var8++]);
            __f_c_f6f83258b655.put(var0[var8++]);
            __f_c_f6f83258b655.put((byte)((int)(255.0F * var1 + 0.5F)));
         }
      }

      ((Buffer)__f_c_f6f83258b655).position(__f_c_f6f83258b655.capacity() - var3);
      return __f_c_f6f83258b655;
   }

   public static ShortBuffer __m_a_1daf6a333f09(short[] var0, float var1, int var2) {
      int var3 = var1 == 1.0F ? var0.length : 4 * var2;
      if (__f_c_bdb5fdab60df == null || __f_c_bdb5fdab60df.capacity() < var3) {
         __f_c_bdb5fdab60df = BufferUtils.createShortBuffer(var3);
      }

      ((Buffer)__f_c_bdb5fdab60df).position(__f_c_bdb5fdab60df.capacity() - var3);
      if (var1 == 1.0F) {
         for(int var4 = 0; var4 < var0.length; ++var4) {
            __f_c_bdb5fdab60df.put(var0);
         }
      } else if (var0.length == var3) {
         int var5 = 0;

         while(var5 < var3) {
            __f_c_bdb5fdab60df.put(var0[var5++]);
            __f_c_bdb5fdab60df.put(var0[var5++]);
            __f_c_bdb5fdab60df.put(var0[var5++]);
            __f_c_bdb5fdab60df.put((short)((int)((float)(var0[var5++] & '\uffff') * var1 + 0.5F)));
         }
      } else {
         int var9 = 0;

         while(var9 < var0.length) {
            __f_c_bdb5fdab60df.put(var0[var9++]);
            __f_c_bdb5fdab60df.put(var0[var9++]);
            __f_c_bdb5fdab60df.put(var0[var9++]);
            __f_c_bdb5fdab60df.put((short)((int)(65535.0F * var1 + 0.5F)));
         }
      }

      ((Buffer)__f_c_bdb5fdab60df).position(__f_c_bdb5fdab60df.capacity() - var3);
      return __f_c_bdb5fdab60df;
   }

   public static IntBuffer __m_a_eb2a94fed0b3(int[] var0) {
      if (__f_a_e74470ccd58a == null || __f_a_e74470ccd58a.capacity() < var0.length) {
         __f_a_e74470ccd58a = BufferUtils.createIntBuffer(var0.length);
      }

      ((Buffer)__f_a_e74470ccd58a).position(__f_a_e74470ccd58a.capacity() - var0.length);
      __f_a_e74470ccd58a.put(var0);
      ((Buffer)__f_a_e74470ccd58a).position(__f_a_e74470ccd58a.capacity() - var0.length);
      return __f_a_e74470ccd58a;
   }

   public static IntBuffer __m_a_b08bf3b67466(short[] var0) {
      if (__f_b_e74470ccd58a == null || __f_b_e74470ccd58a.capacity() < var0.length) {
         __f_b_e74470ccd58a = BufferUtils.createIntBuffer(var0.length);
      }

      ((Buffer)__f_b_e74470ccd58a).position(__f_b_e74470ccd58a.capacity() - var0.length);
      int var1 = 0;
      int var2 = var0.length;

      while(var1 < var2) {
         __f_b_e74470ccd58a.put(var0[var1++]);
      }

      ((Buffer)__f_b_e74470ccd58a).position(__f_b_e74470ccd58a.capacity() - var0.length);
      return __f_b_e74470ccd58a;
   }

   public static IntBuffer __m_a_3b55497fc9c6(byte[] var0) {
      if (__f_c_e74470ccd58a == null || __f_c_e74470ccd58a.capacity() < var0.length) {
         __f_c_e74470ccd58a = BufferUtils.createIntBuffer(var0.length);
      }

      ((Buffer)__f_c_e74470ccd58a).position(__f_c_e74470ccd58a.capacity() - var0.length);
      int var1 = 0;
      int var2 = var0.length;

      while(var1 < var2) {
         __f_c_e74470ccd58a.put(var0[var1++]);
      }

      ((Buffer)__f_c_e74470ccd58a).position(__f_c_e74470ccd58a.capacity() - var0.length);
      return __f_c_e74470ccd58a;
   }

   public static IntBuffer __m_b_3b55497fc9c6(byte[] var0) {
      if (__f_d_e74470ccd58a == null || __f_d_e74470ccd58a.capacity() < var0.length) {
         __f_d_e74470ccd58a = BufferUtils.createIntBuffer(var0.length);
      }

      ((Buffer)__f_d_e74470ccd58a).position(__f_d_e74470ccd58a.capacity() - var0.length);
      int var1 = 0;
      int var2 = var0.length;

      while(var1 < var2) {
         __f_d_e74470ccd58a.put(var0[var1++]);
      }

      ((Buffer)__f_d_e74470ccd58a).position(__f_d_e74470ccd58a.capacity() - var0.length);
      return __f_d_e74470ccd58a;
   }

   public static FloatBuffer __m_a_c55ecb12f59d(float[] var0) {
      if (__f_a_18894945e379 == null || __f_a_18894945e379.capacity() < var0.length) {
         __f_a_18894945e379 = BufferUtils.createFloatBuffer(var0.length);
      }

      ((Buffer)__f_a_18894945e379).position(__f_a_18894945e379.capacity() - var0.length);
      __f_a_18894945e379.put(var0);
      ((Buffer)__f_a_18894945e379).position(__f_a_18894945e379.capacity() - var0.length);
      return __f_a_18894945e379;
   }
}
