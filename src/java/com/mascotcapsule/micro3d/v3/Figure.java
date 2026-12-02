package com.mascotcapsule.micro3d.v3;

import emulator.custom.Recovered_0b90e73295e6;
import emulator.graphics3D.micro3d.Recovered_4adf321996ae;
import java.io.IOException;

public class Figure {
   Recovered_4adf321996ae __f_a_7c5a4f9a76d8;
   private Texture[] __f_a_2155af98892c;
   private Texture __f_a_0018c25d9340;

   public Figure(byte[] var1) {
      if (var1 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else {
         this.__f_a_7c5a4f9a76d8 = new Recovered_4adf321996ae();
      }
   }

   public Figure(String var1) throws IOException {
      if (var1 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else {
         Recovered_0b90e73295e6.__m_a_cadef1a5bcfc(var1);
         this.__f_a_7c5a4f9a76d8 = new Recovered_4adf321996ae();
      }
   }

   public final void dispose() {
      this.__f_a_7c5a4f9a76d8 = null;
   }

   public Recovered_4adf321996ae getImpl() {
      return this.__f_a_7c5a4f9a76d8;
   }

   public final void setPosture(ActionTable var1, int var2, int var3) {
      if (var2 < 0 || var1 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else if (var2 >= var1.getNumActions()) {
         throw Util3D.__f_a_1c44aa5e7a9b;
      }
   }

   public final Texture getTexture() {
      return this.__f_a_0018c25d9340;
   }

   public final void setTexture(Texture var1) {
      if (var1 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else if (!var1.__f_a_bbeebd879e1d) {
         throw Util3D.__f_a_1c44aa5e7a9b;
      } else {
         this.__f_a_2155af98892c = new Texture[1];
         this.__f_a_2155af98892c[0] = var1;
         this.__f_a_0018c25d9340 = var1;
      }
   }

   public final void setTexture(Texture[] var1) {
      if (var1 != null && var1.length != 0) {
         for(int var2 = 0; var2 < var1.length; ++var2) {
            if (var1[var2] == null) {
               throw Util3D.__f_a_4627b56b722d;
            }

            if (!var1[var2].__f_a_bbeebd879e1d) {
               throw Util3D.__f_a_1c44aa5e7a9b;
            }
         }

         this.__f_a_2155af98892c = var1;
      } else {
         throw Util3D.__f_a_4627b56b722d;
      }
   }

   public final int getNumTextures() {
      return this.__f_a_2155af98892c == null ? 0 : this.__f_a_2155af98892c.length;
   }

   public final void selectTexture(int var1) {
      if (var1 >= 0 && var1 < this.getNumTextures()) {
         this.__f_a_0018c25d9340 = this.__f_a_2155af98892c[var1];
      } else {
         throw Util3D.__f_a_1c44aa5e7a9b;
      }
   }

   public final int getNumPattern() {
      return Recovered_4adf321996ae.__m_a_8abf5c68719e();
   }

   public final void setPattern(int var1) {
   }
}
