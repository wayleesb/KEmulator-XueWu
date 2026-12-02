package network;

import emulator.Emulator;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

public final class Recovered_4338c261df6f implements Runnable {
   protected DatagramSocket __f_a_87d1ce84326b;
   protected int __f_a_a83dd0ccbffe;
   protected int __f_b_a83dd0ccbffe;
   private boolean __f_a_bbeebd879e1d = false;
   private boolean __f_b_bbeebd879e1d = false;
   private boolean __f_c_bbeebd879e1d = false;

   public Recovered_4338c261df6f() {
      this.__f_b_a83dd0ccbffe = 0;
   }

   public final int __m_a_8abf5c68719e() {
      return this.__f_b_a83dd0ccbffe;
   }

   public final void __m_a_f633c984d8bb(boolean var1) {
      Recovered_4338c261df6f var10000;
      int var10001;
      if (var1) {
         var10000 = this;
         var10001 = Math.min(this.__f_b_a83dd0ccbffe + 1, 100);
      } else {
         var10000 = this;
         var10001 = Math.max(this.__f_b_a83dd0ccbffe - 1, 0);
      }

      var10000.__f_b_a83dd0ccbffe = var10001;
   }

   public final boolean __m_a_aae029aa0a82() {
      try {
         InetAddress.getLocalHost().getHostName();
      } catch (IOException var5) {
         return false;
      }

      boolean var1 = false;

      try {
         this.__f_a_87d1ce84326b = new DatagramSocket(2110);
         this.__f_a_a83dd0ccbffe = 2110;
         this.__f_a_bbeebd879e1d = true;
         var1 = true;
      } catch (SocketException var7) {
         this.__f_a_bbeebd879e1d = false;

         for(int var3 = 10000; var3 < 10010; ++var3) {
            try {
               this.__f_a_87d1ce84326b = new DatagramSocket(var3);
               this.__f_a_a83dd0ccbffe = var3;
               var1 = true;
               break;
            } catch (SocketException var6) {
            }
         }
      }

      if (var1) {
         this.__f_b_bbeebd879e1d = true;
         new Thread(this).start();
      }

      return var1;
   }

   public final boolean __m_b_aae029aa0a82() {
      return this.__f_b_bbeebd879e1d;
   }

   public final void __m_a_da8c82d5d403() {
      if (this.__f_b_bbeebd879e1d) {
         this.__f_b_bbeebd879e1d = false;
         this.__f_a_87d1ce84326b.close();

         try {
            if (this.__f_a_bbeebd879e1d) {
               this.__f_a_87d1ce84326b = new DatagramSocket(2111);
               byte[] var1 = this.__m_a_4113ab981844(1, 0);
               this.__m_b_cb303bd1b10a(var1);
               this.__f_a_87d1ce84326b.close();
            }
         } catch (IOException var2) {
         }
      }
   }

   public static void __m_a_d00df7729def(int var0) {
      Emulator.getEventQueue().__m_a_d00df7729def(var0);
   }

   public final void __m_b_d00df7729def(int var1) {
      if (this.__f_b_bbeebd879e1d) {
         try {
            byte[] var2 = this.__m_a_4113ab981844(16, var1);
            this.__m_a_cb303bd1b10a(var2);
            if (this.__f_a_bbeebd879e1d) {
               this.__m_b_cb303bd1b10a(var2);
            }
         } catch (IOException var3) {
         }
      }
   }

   protected static int __m_a_4e6e478e49d2(byte[] var0, int var1) {
      return (var0[var1] & 0xFF) << 24 | (var0[var1 + 1] & 0xFF) << 16 | (var0[var1 + 2] & 0xFF) << 8 | var0[var1 + 3] & 0xFF;
   }

   private static void __m_a_b72d15aba375(byte[] var0, int var1, int var2) {
      var0[var1] = (byte)(var2 >> 24 & 0xFF);
      var0[var1 + 1] = (byte)(var2 >> 16 & 0xFF);
      var0[var1 + 2] = (byte)(var2 >> 8 & 0xFF);
      var0[var1 + 3] = (byte)(var2 & 0xFF);
   }

   protected static int __m_b_4e6e478e49d2(byte[] var0, int var1) {
      return var0[var1] & 0xFF;
   }

   private static void __m_b_b72d15aba375(byte[] var0, int var1, int var2) {
      var0[var1] = (byte)(var2 & 0xFF);
   }

   private byte[] __m_a_4113ab981844(int var1, int var2) {
      byte[] var3;
      __m_b_b72d15aba375(var3 = new byte[20], 0, 1);
      __m_b_b72d15aba375(var3, 1, this.__f_b_a83dd0ccbffe);
      __m_a_b72d15aba375(var3, 2, this.__f_a_a83dd0ccbffe);
      __m_a_b72d15aba375(var3, 6, var1);
      __m_a_b72d15aba375(var3, 10, var2);
      return var3;
   }

   private void __m_a_cb303bd1b10a(byte[] var1) throws IOException {
      DatagramPacket var2 = new DatagramPacket(var1, var1.length, InetAddress.getByName("255.255.255.255"), 2110);
      this.__f_a_87d1ce84326b.send(var2);
   }

   private void __m_b_cb303bd1b10a(byte[] var1) throws IOException {
      for(int var2 = 10000; var2 < 10010; ++var2) {
         DatagramPacket var3 = new DatagramPacket(var1, var1.length, InetAddress.getLocalHost(), var2);
         this.__f_a_87d1ce84326b.send(var3);
      }
   }

   public final void run() {
      try {
         this.__f_c_bbeebd879e1d = true;

         while(this.__f_b_bbeebd879e1d) {
            byte[] var1 = new byte[20];
            DatagramPacket var2 = new DatagramPacket(var1, var1.length);
            this.__f_a_87d1ce84326b.receive(var2);
            new Recovered_dd21654a5510(this, var2).start();
         }
      } catch (Exception var3) {
      }

      this.__f_c_bbeebd879e1d = false;
   }

   static boolean __m_a_2d5c656171b9(Recovered_4338c261df6f var0) {
      return var0.__f_a_bbeebd879e1d;
   }

   static void __m_a_ae4ef717e542(Recovered_4338c261df6f var0, byte[] var1) throws IOException {
      var0.__m_b_cb303bd1b10a(var1);
   }
}
