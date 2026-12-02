package com.mascotcapsule.micro3d.v3;

import java.io.IOException;

public class Util3D {
   static final NullPointerException __f_a_4627b56b722d = new NullPointerException();
   static final IllegalArgumentException __f_a_1c44aa5e7a9b = new IllegalArgumentException();
   static final ArrayIndexOutOfBoundsException __f_a_c5723fe77a7f = new ArrayIndexOutOfBoundsException();
   static final RuntimeException __f_a_2eb92864271b = new RuntimeException("Object already disposed");
   public static final int FIGURE_SCALE_SHIFT = 9;
   public static final int FIGURE_SCALE_ONE = 512;
   public static final int COS_SIN_SHIFT = 10;
   public static final int COS_SIN_ONE = 1024;
   public static final int PRECISION_SHIFT = 12;
   public static final int PRECISION_ONE = 4096;
   public static final int ANGLE_SHIFT = 12;
   public static final int ANGLE_2PI = 4096;
   public static final int ANGLE_PI = 2048;
   public static final int ANGLE_MASK = 4095;
   public static final int ANGLE_360 = 4096;
   public static final int ANGLE_180 = 2048;
   public static final int ANGLE_90 = 1024;
   public static final int ANGLE_45 = 512;

   public static final int sqrt(int var0) {
      return (int)Math.sqrt((double)var0);
   }

   public static final int sin(int var0) {
      return (int)(Math.sin((double)var0 / 2048.0 * 3.141592653589793) * 1024.0);
   }

   public static final int cos(int var0) {
      return (int)(Math.cos((double)var0 / 2048.0 * 3.141592653589793) * 1024.0);
   }

   static final int __m_a_0f7a48eca20d(int var0) {
      return sin(var0) >> 10 << 12;
   }

   static final int __m_b_0f7a48eca20d(int var0) {
      return cos(var0) >> 10 << 12;
   }

   static {
      new IOException();
      new RuntimeException();
   }
}
