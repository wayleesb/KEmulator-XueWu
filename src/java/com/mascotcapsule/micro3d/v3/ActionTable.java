package com.mascotcapsule.micro3d.v3;

import emulator.custom.Recovered_0b90e73295e6;
import emulator.graphics3D.micro3d.Recovered_c6809148e4d9;
import java.io.IOException;

public class ActionTable {
   Recovered_c6809148e4d9 __f_a_836ecede5bde;

   public ActionTable(byte[] var1) {
      if (var1 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else {
         this.__f_a_836ecede5bde = new Recovered_c6809148e4d9();
      }
   }

   public ActionTable(String var1) throws IOException {
      if (var1 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else {
         Recovered_0b90e73295e6.__m_a_cadef1a5bcfc(var1);
         this.__f_a_836ecede5bde = new Recovered_c6809148e4d9();
      }
   }

   public final void dispose() {
      this.__f_a_836ecede5bde = null;
   }

   public Recovered_c6809148e4d9 getImpl() {
      return this.__f_a_836ecede5bde;
   }

   /** @deprecated */
   public final int getNumAction() {
      return this.getNumActions();
   }

   public final int getNumActions() {
      return this.__f_a_836ecede5bde == null ? 0 : Recovered_c6809148e4d9.__m_a_8abf5c68719e();
   }

   /** @deprecated */
   public final int getNumFrame(int var1) {
      return this.getNumFrames(var1);
   }

   public final int getNumFrames(int var1) {
      if (var1 < 0 || var1 >= this.getNumActions()) {
         throw Util3D.__f_a_1c44aa5e7a9b;
      } else {
         return this.__f_a_836ecede5bde == null ? 0 : Recovered_c6809148e4d9.__m_b_8abf5c68719e();
      }
   }
}
