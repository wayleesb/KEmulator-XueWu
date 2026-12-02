package emulator.media.amr;

import java.io.ByteArrayOutputStream;

public final class Recovered_10c36f5c33ea {
   public static boolean __f_a_bbeebd879e1d = false;
   public static final int[] __f_a_28f5b604679c = new int[]{95, 103, 118, 134, 148, 159, 204, 244, 39, 43, 38, 37, 0, 0, 0, 0};

   public static byte[] __m_a_011c311a0b33(byte[] var0) throws Exception {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      byte[] var2 = null;
      int var3 = 0;

      try {
         Recovered_29e2574d3bfb var4;
         if (!__m_a_5f54535ff1bd(var4 = new Recovered_29e2574d3bfb(var0))) {
            if (__f_a_bbeebd879e1d) {
               System.out.println("Not AMR sound.");
            }

            return null;
         } else {
            if (__f_a_bbeebd879e1d) {
               System.out.println("ARM mode");
            }

            while(true) {
               try {
                  byte var17 = (byte)var4.__m_a_0f7a48eca20d(1);
                  if (__f_a_bbeebd879e1d) {
                     System.out.println("HeaderBit: " + var17);
                  }
               } catch (Exception var15) {
                  if (__f_a_bbeebd879e1d) {
                     System.out.println("No more frames left...");
                  }

                  var1.flush();
                  byte[] var5;
                  short[] var6 = new short[(var5 = var1.toByteArray()).length];

                  for(int var7 = 0; var7 < var5.length; ++var7) {
                     var6[var7] = (short)var5[var7];
                  }

                  if (__f_a_bbeebd879e1d) {
                     System.out.println("\nData to decoder (frames): " + var6.length / 250);
                  }

                  if (AMRDecoder.__m_a_aae029aa0a82()) {
                     long var8 = System.currentTimeMillis();
                     short[] var10 = AMRDecoder.decode(var6, var6.length / 250);
                     long var11 = System.currentTimeMillis();
                     if (__f_a_bbeebd879e1d) {
                        System.out.println("decoding time: " + (var11 - var8) + "ms");
                     }

                     var2 = new byte[var10.length * 2];
                     int var13 = 0;

                     for(int var14 = 0; var14 < var10.length; ++var14) {
                        var2[var13++] = (byte)(var10[var14] & 255);
                        var2[var13++] = (byte)(var10[var14] >> 8 & 0xFF);
                     }
                  }

                  return var2;
               }

               byte var18 = (byte)var4.__m_a_0f7a48eca20d(4);
               String var19 = "";
               switch(var18) {
                  case 0:
                     if (__f_a_bbeebd879e1d) {
                        var19 = "AMR 4.75 kbit/s";
                     }

                     var3 = 0;
                     break;
                  case 1:
                     if (__f_a_bbeebd879e1d) {
                        var19 = "AMR 5.15 kbit/s";
                     }

                     var3 = 0;
                     break;
                  case 2:
                     if (__f_a_bbeebd879e1d) {
                        var19 = "AMR 5.90 kbit/s";
                     }

                     var3 = 0;
                     break;
                  case 3:
                     if (__f_a_bbeebd879e1d) {
                        var19 = "AMR 6.70 kbit/s";
                     }

                     var3 = 0;
                     break;
                  case 4:
                     if (__f_a_bbeebd879e1d) {
                        var19 = "AMR 7.40 kbit/s";
                     }

                     var3 = 0;
                     break;
                  case 5:
                     if (__f_a_bbeebd879e1d) {
                        var19 = "AMR 7.95 kbit/s";
                     }

                     var3 = 0;
                     break;
                  case 6:
                     if (__f_a_bbeebd879e1d) {
                        var19 = "AMR 10.2 kbit/s";
                     }

                     var3 = 0;
                     break;
                  case 7:
                     if (__f_a_bbeebd879e1d) {
                        var19 = "AMR 12.2 kbit/s";
                     }

                     var3 = 0;
                     break;
                  case 8:
                     if (__f_a_bbeebd879e1d) {
                        var19 = "DTX (SID)";
                     }

                     var3 = 1;
                     break;
                  case 9:
                  case 10:
                  case 11:
                  case 12:
                  case 13:
                  case 14:
                  default:
                     if (__f_a_bbeebd879e1d) {
                        var19 = "not defined=" + var18;
                     }
                     break;
                  case 15:
                     if (__f_a_bbeebd879e1d) {
                        var19 = "No Data";
                     }

                     var3 = 3;
               }

               int var20 = 0;
               if (var18 != 15) {
                  var20 = var4.__m_a_0f7a48eca20d(1);
               }

               if (var18 == 15) {
                  var4.__m_a_0f7a48eca20d(3);
               } else {
                  var4.__m_a_0f7a48eca20d(2);
               }

               int var21 = __f_a_28f5b604679c[var18];
               byte[] var9 = new byte[250];

               for(int var23 = 0; var23 < var21; ++var23) {
                  byte var25 = (byte)var4.__m_a_0f7a48eca20d(1);
                  if (var18 == 8 && var23 == 0) {
                     var3 = var25 == 0 ? 1 : 2;
                  }

                  var9[var23 + 1] = var25;
               }

               byte[] var22;
               (var22 = __m_a_9075b6dee9d7(var9, var18))[0] = (byte)var3;
               var22[245] = var18;
               int var24;
               if ((var24 = var21 % 8) > 0) {
                  var4.__m_a_0f7a48eca20d(8 - var24);
               }

               var1.write(var22);
               if (__f_a_bbeebd879e1d) {
                  System.out.println("Frame Type: " + var19 + ", " + __f_a_28f5b604679c[var18] + " bits in speech frame.");
                  if (var18 != 15) {
                     String var26 = var20 != 1 ? "FQI: Bad frame." : "FQI: Good frame.";
                     System.out.println(var26);
                  }

                  String var10000;
                  switch(var3) {
                     case 0:
                        var10000 = "TX_SPEECH_GOOD";
                        break;
                     case 1:
                        var10000 = "TX_SID_FIRST";
                        break;
                     case 2:
                        var10000 = "TX_SID_UPDATE";
                        break;
                     case 3:
                        var10000 = "TX_NO_DATA";
                        break;
                     default:
                        var10000 = "not defined!!!";
                  }

                  String var27 = var10000;
                  System.out.println("TX_TYPE: " + var27);
                  System.out.println("\n");
               }
            }
         }
      } catch (Exception var16) {
         throw new Exception("Cannot parse this type of AMR");
      }
   }

   private static byte[] __m_a_9075b6dee9d7(byte[] var0, int var1) {
      byte[] var2 = new byte[var0.length];
      int[] var3;
      if ((var3 = Recovered_d3c22f798e98.__m_a_11152b849c57(var1)) == null) {
         return var0;
      } else {
         for(int var4 = 0; var4 < var3.length; ++var4) {
            var2[var3[var4] + 1] = var0[var4 + 1];
         }

         return var2;
      }
   }

   private static boolean __m_a_5f54535ff1bd(Recovered_29e2574d3bfb var0) {
      int var1 = 0;

      for(int var2 = 0; var2 < 6; ++var2) {
         var1 = var0.__m_a_0f7a48eca20d(8);
      }

      return var1 == 10;
   }
}
