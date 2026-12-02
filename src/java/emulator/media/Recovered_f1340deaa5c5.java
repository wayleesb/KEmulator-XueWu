package emulator.media;

public final class Recovered_f1340deaa5c5 {
   public int __f_a_a83dd0ccbffe;
   public int __f_b_a83dd0ccbffe;
   public int __f_c_a83dd0ccbffe;
   public int __f_d_a83dd0ccbffe;
   public int __f_e_a83dd0ccbffe;
   public int __f_f_a83dd0ccbffe;
   public int __f_g_a83dd0ccbffe;
   public int __f_h_a83dd0ccbffe;
   static int __f_i_a83dd0ccbffe;
   byte[] __f_a_1be31765b9ea = new byte[100];

   public Recovered_f1340deaa5c5() {
      __f_i_a83dd0ccbffe = 0;
   }

   public final byte[] __m_a_6d5f119058f7() {
      return this.__f_a_1be31765b9ea;
   }

   private void __m_a_df16004b03da(int var1, int var2) {
      if (__f_i_a83dd0ccbffe + var2 >= this.__f_a_1be31765b9ea.length) {
         int var3 = var2 > 100 ? var2 : 100;
         byte[] var4 = new byte[this.__f_a_1be31765b9ea.length];
         System.arraycopy(this.__f_a_1be31765b9ea, 0, var4, 0, this.__f_a_1be31765b9ea.length);
         this.__f_a_1be31765b9ea = new byte[var4.length + var3];
         System.arraycopy(var4, 0, this.__f_a_1be31765b9ea, 0, var4.length);
      }

      for(int var5 = var2 - 1; var5 >= 0; --var5) {
         this.__f_a_1be31765b9ea[__f_i_a83dd0ccbffe++] = (byte)(var1 >> (var5 << 3) & 0xFF);
      }
   }

   private void __m_a_d00df7729def(int var1) {
      if (var1 != this.__f_a_1be31765b9ea.length) {
         byte[] var10000;
         byte var10001;
         byte[] var10002;
         byte var10003;
         int var10004;
         if (var1 < this.__f_a_1be31765b9ea.length) {
            byte[] var2 = new byte[this.__f_a_1be31765b9ea.length];
            System.arraycopy(this.__f_a_1be31765b9ea, 0, var2, 0, this.__f_a_1be31765b9ea.length);
            this.__f_a_1be31765b9ea = new byte[var1];
            var10000 = var2;
            var10001 = 0;
            var10002 = this.__f_a_1be31765b9ea;
            var10003 = 0;
            var10004 = var1;
         } else {
            byte[] var3 = new byte[this.__f_a_1be31765b9ea.length];
            System.arraycopy(this.__f_a_1be31765b9ea, 0, var3, 0, this.__f_a_1be31765b9ea.length);
            this.__f_a_1be31765b9ea = new byte[var1];
            var10000 = var3;
            var10001 = 0;
            var10002 = this.__f_a_1be31765b9ea;
            var10003 = 0;
            var10004 = var3.length;
         }

         System.arraycopy(var10000, var10001, var10002, var10003, var10004);
      }
   }

   private void __m_b_d00df7729def(int var1) {
      int var10000 = 7;

      while(true) {
         int var2 = var10000;
         if (var1 >> var2 == 0) {
            int var4;
            var10000 = var4 = var2 - 7;

            while(true) {
               int var3 = var10000;
               if (var10000 < 0) {
                  return;
               }

               Recovered_f1340deaa5c5 var6;
               int var10001;
               if (var3 != 0) {
                  var6 = this;
                  var10001 = (var1 >> var3 & 127) + 128;
               } else {
                  var6 = this;
                  var10001 = var1 >> var3 & 127;
               }

               var6.__m_a_df16004b03da(var10001, 1);
               var10000 = var3 - 7;
            }
         }

         var10000 = var2 + 7;
      }
   }

   public final void __m_a_da8c82d5d403() {
      this.__m_a_df16004b03da(1297377380, 4);
      this.__m_a_df16004b03da(6, 4);
      this.__m_a_df16004b03da(1, 2);
      this.__f_h_a83dd0ccbffe = __f_i_a83dd0ccbffe;
      this.__m_a_df16004b03da(1, 2);
      this.__m_a_df16004b03da(240, 2);
      this.__m_a_df16004b03da(1297379947, 4);
      this.__f_g_a83dd0ccbffe = __f_i_a83dd0ccbffe;
      this.__m_a_df16004b03da(0, 4);
      this.__m_b_d00df7729def(0);
      this.__m_a_df16004b03da(192, 1);
      this.__m_a_df16004b03da(64, 1);
      this.__m_c_da8c82d5d403();
   }

   public final void __m_b_da8c82d5d403() {
      int var1;
      label28: {
         var1 = (int)(240.0F * (4.0F / (float)(1 << this.__f_b_a83dd0ccbffe)));
         int var10000;
         int var10001;
         byte var10002;
         if (this.__f_c_a83dd0ccbffe == 1) {
            var10000 = var1;
            var10001 = var1;
            var10002 = 2;
         } else {
            if (this.__f_c_a83dd0ccbffe != 2) {
               break label28;
            }

            var10000 = var1 + var1 / 2;
            var10001 = var1;
            var10002 = 4;
         }

         var1 = var10000 + var10001 / var10002;
      }

      this.__m_b_d00df7729def(0);
      this.__m_a_df16004b03da(144, 1);
      Recovered_f1340deaa5c5 var3;
      int var5;
      if (this.__f_a_a83dd0ccbffe == 0) {
         var3 = this;
         var5 = 0;
      } else {
         var3 = this;
         var5 = 60 + (this.__f_a_a83dd0ccbffe - 1) + this.__f_d_a83dd0ccbffe * 12;
      }

      var3.__m_a_df16004b03da(var5, 1);
      this.__m_a_df16004b03da(255, 1);
      this.__m_b_d00df7729def(var1);
      this.__m_a_df16004b03da(128, 1);
      if (this.__f_a_a83dd0ccbffe == 0) {
         this.__m_a_df16004b03da(0, 1);
         var3 = this;
         var5 = 0;
      } else {
         this.__m_a_df16004b03da(60 + (this.__f_a_a83dd0ccbffe - 1) + this.__f_d_a83dd0ccbffe * 12, 1);
         int var2;
         if ((var2 = (int)(255.0F * ((float)this.__f_f_a83dd0ccbffe / 14.0F))) > 255) {
            var2 = 255;
         }

         var3 = this;
         var5 = var2;
      }

      var3.__m_a_df16004b03da(var5, 1);
   }

   public final void __m_c_da8c82d5d403() {
      this.__m_b_d00df7729def(0);
      this.__m_a_df16004b03da(255, 1);
      this.__m_a_df16004b03da(81, 1);
      this.__m_a_df16004b03da(3, 1);
      int var1 = 60000000 / this.__f_e_a83dd0ccbffe;
      this.__m_a_df16004b03da(var1 >> 16, 1);
      this.__m_a_df16004b03da(var1 >> 8 & 0xFF, 1);
      this.__m_a_df16004b03da(var1 & 0xFF, 1);
   }

   public final void __m_d_da8c82d5d403() {
      this.__m_b_d00df7729def(0);
      this.__m_a_df16004b03da(255, 1);
      this.__m_a_df16004b03da(47, 1);
      this.__m_a_df16004b03da(0, 1);
      int var1 = __f_i_a83dd0ccbffe;
      __f_i_a83dd0ccbffe = this.__f_g_a83dd0ccbffe;
      this.__m_a_df16004b03da(var1 - this.__f_g_a83dd0ccbffe - 4, 4);
      __f_i_a83dd0ccbffe = var1;
      this.__m_a_d00df7729def(__f_i_a83dd0ccbffe);
      this.__m_a_23922dd44493(this.__f_g_a83dd0ccbffe - 4, __f_i_a83dd0ccbffe, 10);
   }

   private void __m_a_23922dd44493(int var1, int var2, int var3) {
      int var4 = var2 - var1;
      int var5 = this.__f_a_1be31765b9ea.length;

      for(int var6 = 0; var6 < var3; ++var6) {
         this.__m_a_d00df7729def(var5 + var4);
         System.arraycopy(this.__f_a_1be31765b9ea, var1, this.__f_a_1be31765b9ea, var5, var4);
         var5 = this.__f_a_1be31765b9ea.length;
      }

      int var7 = __f_i_a83dd0ccbffe;
      __f_i_a83dd0ccbffe = this.__f_h_a83dd0ccbffe;
      this.__m_a_df16004b03da(var3 + 1, 2);
      __f_i_a83dd0ccbffe = var7;
   }
}
