package com.mascotcapsule.micro3d.v3;

import emulator.custom.Recovered_0b90e73295e6;
import emulator.graphics3D.micro3d.Recovered_ddcce9ac07d1;
import java.io.IOException;

public class Texture {
   boolean __f_a_bbeebd879e1d;
   Recovered_ddcce9ac07d1 __f_a_0a39dec53e2f;

   public Texture(byte[] var1, boolean var2) {
      if (var1 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else {
         this.__f_a_0a39dec53e2f = new Recovered_ddcce9ac07d1();
         this.__f_a_0a39dec53e2f.__m_a_cb303bd1b10a(var1);
         this.__f_a_bbeebd879e1d = var2;
      }
   }

   public Texture(String var1, boolean var2) throws IOException {
      if (var1 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else {
         byte[] var3 = Recovered_0b90e73295e6.__m_a_cadef1a5bcfc(var1);
         this.__f_a_0a39dec53e2f = new Recovered_ddcce9ac07d1();
         this.__f_a_0a39dec53e2f.__m_a_cb303bd1b10a(var3);
         this.__f_a_bbeebd879e1d = var2;
      }
   }

   public final void dispose() {
      this.__f_a_0a39dec53e2f = null;
   }

   protected boolean isDisposed() {
      return this.__f_a_0a39dec53e2f == null;
   }

   public Recovered_ddcce9ac07d1 getImpl() {
      return this.__f_a_0a39dec53e2f;
   }
}
