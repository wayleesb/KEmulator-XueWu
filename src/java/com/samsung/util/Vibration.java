package com.samsung.util;

import emulator.Emulator;

public class Vibration {
   public static boolean isSupported() {
      return false;
   }

   public static void start(int var0, int var1) {
      Emulator.getEmulator().getScreen().startVibra((long)var0);
   }

   public static void stop() {
      Emulator.getEmulator().getScreen().stopVibra();
   }
}
