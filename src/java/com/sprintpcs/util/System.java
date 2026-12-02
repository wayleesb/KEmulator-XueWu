package com.sprintpcs.util;

public class System {
   public static void setExitURI(String var0) {
      try {
         String var1 = "rundll32 url.dll,FileProtocolHandler " + var0;
         Runtime.getRuntime().exec(var1);
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public static void promptMasterVolume() {
   }
}
