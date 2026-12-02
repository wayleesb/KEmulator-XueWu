package com.samsung.util;

import emulator.custom.Recovered_0b90e73295e6;
import emulator.media.MMFPlayer;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class AudioClip {
   public static final int TYPE_MMF = 1;
   public static final int TYPE_MP3 = 2;
   public static final int TYPE_MIDI = 3;
   public int dataLen;
   public int loopCount;
   public int volume5;
   private byte[] __f_a_1be31765b9ea;
   private boolean __f_a_bbeebd879e1d;
   public static final int STATUS_STOP = 0;
   public static final int STATUS_PLAY = 1;
   public static final int STATUS_PAUSE = 2;
   private int __f_a_a83dd0ccbffe;

   public AudioClip(int var1, byte[] var2, int var3, int var4) {
      byte[] var5 = new byte[var4];
      System.arraycopy(var2, var3, var5, 0, var4);
      this.__m_a_cb303bd1b10a(var5);
   }

   public AudioClip(int var1, String var2) throws IOException {
      InputStream var3 = Recovered_0b90e73295e6.__m_a_9131ad99525f(var2);
      ByteArrayOutputStream var4 = new ByteArrayOutputStream();
      byte[] var5 = new byte[512];

      while(var3.available() > 0) {
         int var6 = var3.read(var5);
         var4.write(var5, 0, var6);
      }

      byte[] var7 = new byte[var4.toByteArray().length];
      System.arraycopy(var4.toByteArray(), 0, var7, 0, var7.length);
      this.__m_a_cb303bd1b10a(var7);
   }

   private void __m_a_cb303bd1b10a(byte[] var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else {
         this.__f_a_bbeebd879e1d = MMFPlayer.__m_a_aae029aa0a82();
         this.__f_a_1be31765b9ea = var1;
         this.dataLen = var1.length;
         this.__f_a_a83dd0ccbffe = 0;
      }
   }

   public int getStatus() {
      return this.__f_a_a83dd0ccbffe;
   }

   public static boolean isSupported() {
      return true;
   }

   public void pause() {
      if (this.__f_a_bbeebd879e1d && MMFPlayer.isPlaying()) {
         MMFPlayer.pause();
         this.__f_a_a83dd0ccbffe = 2;
      }
   }

   public void play(int var1, int var2) {
      if (var1 < 0 || var1 > 255) {
         throw new IllegalArgumentException("loop must be in range 0 to 255: " + var1);
      } else if (var2 >= 0 && var2 <= 5) {
         this.loopCount = var1;
         this.volume5 = var2;
         if (this.__f_a_bbeebd879e1d) {
            MMFPlayer.initPlayer(this.__f_a_1be31765b9ea);
            MMFPlayer.play(var1, var2);
            this.__f_a_a83dd0ccbffe = 1;
         }
      } else {
         throw new IllegalArgumentException("volume must be in range from 0 to 5: " + var2);
      }
   }

   public void resume() {
      if (this.__f_a_bbeebd879e1d) {
         MMFPlayer.resume();
         this.__f_a_a83dd0ccbffe = 1;
      }
   }

   public void stop() {
      if (this.__f_a_bbeebd879e1d && MMFPlayer.isPlaying()) {
         MMFPlayer.stop();
         this.__f_a_a83dd0ccbffe = 0;
      }
   }
}
