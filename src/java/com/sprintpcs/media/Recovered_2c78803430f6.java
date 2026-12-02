package com.sprintpcs.media;

import javax.microedition.media.MediaException;

final class Recovered_2c78803430f6 implements javax.microedition.media.PlayerListener {
   private void __m_a_e772f2e4bb3f(javax.microedition.media.Player var1) {
      try {
         var1.addPlayerListener(this);
      } catch (Exception var3) {
         System.out.println("Exception in addPlayerListener");
      }
   }

   public final void playerUpdate(javax.microedition.media.Player var1, String var2, Object var3) {
      if (Player.__m_a_0502b11602e6() == null && var2 != "closed") {
         System.out.println("ERROR: currentPlayed is null!");
      }

      label121: {
         PlayerListener var10000;
         byte var10001;
         if (var2 == "started") {
            long var4;
            if ((var4 = Long.parseLong(var3.toString())) > 0L) {
               if (Player.__m_a_a94801bba8a8() == null) {
                  break label121;
               }

               var10000 = Player.__m_a_a94801bba8a8();
               var10001 = 6;
            } else {
               if (var4 != 0L) {
                  System.out.println("com.sprintpcs.media.Player: media time is not supported");
                  break label121;
               }

               if (Player.__m_a_a94801bba8a8() == null) {
                  break label121;
               }

               var10000 = Player.__m_a_a94801bba8a8();
               var10001 = 3;
            }
         } else {
            if (var2 != "stopped") {
               break label121;
            }

            if (Player.__m_a_8abf5c68719e() != 2 && Player.__m_a_8abf5c68719e() != 5) {
               if (Player.__m_a_a94801bba8a8() == null) {
                  break label121;
               }

               var10000 = Player.__m_a_a94801bba8a8();
               var10001 = 4;
            } else {
               if (Player.__m_a_a94801bba8a8() == null) {
                  break label121;
               }

               var10000 = Player.__m_a_a94801bba8a8();
               var10001 = 5;
            }
         }

         var10000.playerUpdate(var10001, Player.__m_a_0502b11602e6());
      }

      if (var2 != "endOfMedia") {
         if (var2 == "deviceUnavailable") {
            if (Player.__m_a_a94801bba8a8() != null) {
               Player.__m_a_a94801bba8a8().playerUpdate(0, Player.__m_a_0502b11602e6());
               return;
            }
         } else if (var2 == "error" && Player.__m_a_a94801bba8a8() != null) {
            Player.__m_a_a94801bba8a8().playerUpdate(2, Player.__m_a_0502b11602e6());
            return;
         }
      } else {
         if (Player.__m_a_a94801bba8a8() != null) {
            Player.__m_a_a94801bba8a8().playerUpdate(1, Player.__m_a_0502b11602e6());
         }

         if (var1 == Player.__f_a_2f4f68a3dd99) {
            if (Player.__m_b_8abf5c68719e() > 0 || Player.__m_b_8abf5c68719e() == -1) {
               return;
            }
         } else if (var1 == Player.__f_c_2f4f68a3dd99) {
            if (Player.__m_c_8abf5c68719e() > 0 || Player.__m_c_8abf5c68719e() == -1) {
               return;
            }
         } else if (var1 == Player.__f_b_2f4f68a3dd99) {
            return;
         }

         switch(Player.__m_a_8abf5c68719e()) {
            case 1:
               Player.__f_a_2f4f68a3dd99.close();
               Player.__f_a_2f4f68a3dd99 = null;
               Player.__f_a_230306e22a1b = null;
               Player.__m_a_262c527aafd0(null);
               Player.__m_a_0f7a48eca20d(0);
               Player.__m_b_0f7a48eca20d(0);
               if (Player.__f_b_2f4f68a3dd99 != null) {
                  Player.__m_b_0f7a48eca20d(0);
                  Player.__m_a_0f7a48eca20d(4);
                  Player.__m_a_262c527aafd0(Player.__f_b_230306e22a1b);

                  try {
                     Player.__f_b_2f4f68a3dd99.start();
                     return;
                  } catch (MediaException var6) {
                     var6.printStackTrace();
                     return;
                  } catch (IllegalStateException var6) {
                     var6.printStackTrace();
                     return;
                  }
               }
               break;
            case 4:
               return;
            case 6:
               Exception var9;
               try {
                  Player.__f_c_2f4f68a3dd99.close();
                  Player.__f_c_2f4f68a3dd99 = null;
                  Player.__f_a_66535ce0099f = null;
                  Player.__m_a_262c527aafd0(null);
                  Player.__m_a_0f7a48eca20d(0);
                  Player.__m_b_0f7a48eca20d(0);
                  if (Player.__f_b_2f4f68a3dd99 != null) {
                     Player.__m_b_0f7a48eca20d(0);
                     Player.__m_a_0f7a48eca20d(4);
                     Player.__m_a_262c527aafd0(Player.__f_b_230306e22a1b);
                     Player.__f_b_2f4f68a3dd99.start();
                     return;
                  }

                  return;
               } catch (MediaException var7) {
                  if (Player.__m_a_a94801bba8a8() != null) {
                     Player.__m_a_a94801bba8a8().playerUpdate(2, Player.__m_a_0502b11602e6());
                     System.out.println("play background clip encountered a MediaException: " + var7.getMessage());
                  }

                  var9 = var7;
               } catch (Exception var8) {
                  var9 = var8;
               }

               var9.printStackTrace();
         }
      }
   }

   Recovered_2c78803430f6(PlayerListener var1) {
      Player.__m_a_6dcdd45dcec0(var1);
   }

   static void __m_a_c884ad65ec19(Recovered_2c78803430f6 var0, javax.microedition.media.Player var1) {
      var0.__m_a_e772f2e4bb3f(var1);
   }
}
