package com.sprintpcs.media;

import emulator.Emulator;

public class Vibrator {
   public static void vibrate(int var0) {
      Emulator.getEmulator().getScreen().startVibra((long)var0);
   }
}
