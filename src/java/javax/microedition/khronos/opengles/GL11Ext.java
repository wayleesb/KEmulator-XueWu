package javax.microedition.khronos.opengles;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.ShortBuffer;

public interface GL11Ext extends Recovered_e0d66851dd0e {
   int GL_TEXTURE_CROP_RECT_OES = 35741;
   int GL_MAX_VERTEX_UNITS_OES = 34468;
   int GL_MAX_PALETTE_MATRICES_OES = 34882;
   int GL_MATRIX_PALETTE_OES = 34880;
   int GL_MATRIX_INDEX_ARRAY_OES = 34884;
   int GL_WEIGHT_ARRAY_OES = 34477;
   int GL_MATRIX_INDEX_ARRAY_SIZE_OES = 34886;
   int GL_MATRIX_INDEX_ARRAY_TYPE_OES = 34887;
   int GL_MATRIX_INDEX_ARRAY_STRIDE_OES = 34888;
   int GL_MATRIX_INDEX_ARRAY_POINTER_OES = 34889;
   int GL_MATRIX_INDEX_ARRAY_BUFFER_BINDING_OES = 35742;
   int GL_WEIGHT_ARRAY_SIZE_OES = 34475;
   int GL_WEIGHT_ARRAY_TYPE_OES = 34473;
   int GL_WEIGHT_ARRAY_STRIDE_OES = 34474;
   int GL_WEIGHT_ARRAY_POINTER_OES = 34476;
   int GL_WEIGHT_ARRAY_BUFFER_BINDING_OES = 34974;

   void glEnable(int var1);

   void glEnableClientState(int var1);

   void glTexParameterfv(int var1, int var2, float[] var3, int var4);

   void glDrawTexfOES(float var1, float var2, float var3, float var4, float var5);

   void glDrawTexsOES(short var1, short var2, short var3, short var4, short var5);

   void glDrawTexiOES(int var1, int var2, int var3, int var4, int var5);

   void glDrawTexxOES(int var1, int var2, int var3, int var4, int var5);

   void glDrawTexfvOES(float[] var1, int var2);

   void glDrawTexfvOES(FloatBuffer var1);

   void glDrawTexsvOES(short[] var1, int var2);

   void glDrawTexsvOES(ShortBuffer var1);

   void glDrawTexivOES(int[] var1, int var2);

   void glDrawTexivOES(IntBuffer var1);

   void glDrawTexxvOES(int[] var1, int var2);

   void glDrawTexxvOES(IntBuffer var1);

   void glCurrentPaletteMatrixOES(int var1);

   void glLoadPaletteFromModelViewMatrixOES();

   void glMatrixIndexPointerOES(int var1, int var2, int var3, Buffer var4);

   void glMatrixIndexPointerOES(int var1, int var2, int var3, int var4);

   void glWeightPointerOES(int var1, int var2, int var3, Buffer var4);

   void glWeightPointerOES(int var1, int var2, int var3, int var4);
}
