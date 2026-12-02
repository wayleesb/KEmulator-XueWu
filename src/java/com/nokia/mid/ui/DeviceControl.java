package com.nokia.mid.ui;

import emulator.Emulator;

public class DeviceControl {
   public static void flashLights(long var0) {
      Emulator.getEmulator().getLogStream().println("*** com.nokia.mid.ui.DeviceControl.flashLisghts() ***");
   }

   public static void setLights(int var0, int var1) {
      Emulator.getEmulator().getLogStream().println("*** com.nokia.mid.ui.DeviceControl.setLights() ***");
   }

   public static void startVibra(int var0, long var1) {
      Emulator.getEmulator().getScreen().startVibra(var1);
   }

   public static void stopVibra() {
      Emulator.getEmulator().getScreen().stopVibra();
   }
}
