package com.nokia.mid.sound;

import emulator.Emulator;
import emulator.media.Recovered_7d797278ee4f;
import java.io.ByteArrayInputStream;
import javax.microedition.media.PlayerImpl;
import javax.microedition.media.control.VolumeControlImpl;

public class Sound {
   public static final int SOUND_PLAYING = 0;
   public static final int SOUND_STOPPED = 1;
   public static final int SOUND_UNINITIALIZED = 3;
   public static final int FORMAT_TONE = 1;
   public static final int FORMAT_WAV = 5;
   public PlayerImpl m_player;
   private Sound __f_a_1b6e0146746c;
   private SoundListener __f_a_a8dc077456ba;
   private int __f_a_a83dd0ccbffe;
   private int __f_b_a83dd0ccbffe;
   public int dataLen;

   public Sound(byte[] var1, int var2) {
      this.__f_b_a83dd0ccbffe = var2;
      this.dataLen = var1.length;
      this.__f_a_1b6e0146746c = this;
      this.init(var1, var2);
   }

   public String getType() {
      if (this.__f_b_a83dd0ccbffe == 1) {
         return "FORMAT_TONE";
      } else {
         return this.__f_b_a83dd0ccbffe == 5 ? "FORMAT_WAV" : null;
      }
   }

   public Sound(int var1, long var2) {
      this.init(var1, var2);
   }

   public static int getConcurrentSoundCount(int var0) {
      return 1;
   }

   public int getGain() {
      return ((VolumeControlImpl)this.m_player.getControl("VolumeControl")).getLevel();
   }

   public int getState() {
      return this.__f_a_a83dd0ccbffe;
   }

   public static int[] getSupportedFormats() {
      return new int[]{1, 5};
   }

   public void init(byte[] var1, int var2) {
      if (var1 == null) {
         throw new NullPointerException();
      } else {
         if (var2 == 1) {
            var1 = new Recovered_7d797278ee4f(var1).__m_a_6d5f119058f7();
         }

         try {
            ByteArrayInputStream var3 = new ByteArrayInputStream(var1);
            this.m_player = new PlayerImpl(var3, "");
            this.m_player.addPlayerListener(new Recovered_cbe2987b34a8(this));
            var3.close();
         } catch (Exception var4) {
         }

         this.__f_a_a83dd0ccbffe = 3;
      }
   }

   public void init(int var1, long var2) {
      Emulator.getEmulator().getLogStream().println("** com.nokia.mid.sound.init(int freq, long duration) not implemented yet **");
   }

   public void play(int var1) {
      this.m_player.setLoopCount(var1 == 0 ? -1 : var1);
      this.resume();
   }

   public void release() {
      if (this.__f_a_a83dd0ccbffe == 0) {
         this.stop();
      }

      if (this.__f_a_a83dd0ccbffe != 3) {
         this.m_player.deallocate();
         this.__f_a_a83dd0ccbffe = 3;
         if (this.__f_a_a8dc077456ba != null) {
            this.__f_a_a8dc077456ba.soundStateChanged(this, 3);
         }
      }
   }

   public void resume() {
      try {
         this.m_player.start();
      } catch (Exception var2) {
      }

      this.__f_a_a83dd0ccbffe = 0;
      if (this.__f_a_a8dc077456ba != null) {
         this.__f_a_a8dc077456ba.soundStateChanged(this, 0);
      }
   }

   public void setGain(int var1) {
      this.m_player.setLevel(var1);
   }

   public void setSoundListener(SoundListener var1) {
      this.__f_a_a8dc077456ba = var1;
   }

   public void stop() {
      try {
         this.m_player.stop();
      } catch (Exception var2) {
      }

      this.__f_a_a83dd0ccbffe = 1;
      if (this.__f_a_a8dc077456ba != null) {
         this.__f_a_a8dc077456ba.soundStateChanged(this, 1);
      }
   }

   static int __m_a_f4b2e7e90873(Sound var0, int var1) {
      return var0.__f_a_a83dd0ccbffe = var1;
   }

   static SoundListener __m_a_5ae21d0acc49(Sound var0) {
      return var0.__f_a_a8dc077456ba;
   }

   static Sound __m_a_7d8cb5cb9973(Sound var0) {
      return var0.__f_a_1b6e0146746c;
   }
}
