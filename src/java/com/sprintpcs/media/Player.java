package com.sprintpcs.media;

import javax.microedition.media.Manager;
import javax.microedition.media.MediaException;
import javax.microedition.media.control.ToneControl;

public class Player {
   private static int __f_a_a83dd0ccbffe = 0;
   private static int __f_b_a83dd0ccbffe = 0;
   private static Object __f_a_7fd512f142a6 = null;
   private static int __f_c_a83dd0ccbffe = -2;
   private static int __f_d_a83dd0ccbffe = -2;
   private static int __f_e_a83dd0ccbffe = -2;
   static javax.microedition.media.Player __f_a_2f4f68a3dd99 = null;
   static javax.microedition.media.Player __f_b_2f4f68a3dd99 = null;
   static javax.microedition.media.Player __f_c_2f4f68a3dd99 = null;
   private static ToneControl __f_a_18750322beff = null;
   static Clip __f_a_230306e22a1b = null;
   static DualTone __f_a_66535ce0099f = null;
   static Clip __f_b_230306e22a1b = null;
   private static PlayerListener __f_a_b1b9f5b44cf8 = null;

   public static void addPlayerListener(PlayerListener var0) {
      new Recovered_2c78803430f6(var0);
   }

   public static void play(Clip var0, int var1) throws IllegalArgumentException {
      if (var1 < -1) {
         throw new IllegalArgumentException("Repeat must be -1 or greater");
      } else if (var0 != null && var0.priority >= __f_b_a83dd0ccbffe) {
         try {
            switch(__f_a_a83dd0ccbffe) {
               case 0:
                  break;
               case 1:
                  if (__f_a_2f4f68a3dd99 != null) {
                     __f_a_2f4f68a3dd99.close();
                     __f_a_2f4f68a3dd99 = null;
                  }

                  if (__f_a_b1b9f5b44cf8 != null) {
                     __f_a_b1b9f5b44cf8.playerUpdate(7, __f_a_7fd512f142a6);
                  }
                  break;
               case 2:
               case 3:
               case 5:
               default:
                  return;
               case 4:
                  if (__f_b_2f4f68a3dd99 != null) {
                     __f_b_2f4f68a3dd99.stop();
                  }

                  if (__f_a_b1b9f5b44cf8 != null) {
                     __f_a_b1b9f5b44cf8.playerUpdate(7, __f_a_7fd512f142a6);
                  }
                  break;
               case 6:
                  if (__f_c_2f4f68a3dd99 != null) {
                     __f_c_2f4f68a3dd99.close();
                     __f_c_2f4f68a3dd99 = null;
                  }

                  if (__f_a_b1b9f5b44cf8 != null) {
                     __f_a_b1b9f5b44cf8.playerUpdate(7, __f_a_7fd512f142a6);
                  }
            }

            __f_a_2f4f68a3dd99 = var0.__m_a_39541ae4dce9();
            __f_c_a83dd0ccbffe = var1 != -1 ? var1 + 1 : -1;
            __f_a_2f4f68a3dd99.setLoopCount(__f_c_a83dd0ccbffe);
            Recovered_2c78803430f6.__m_a_c884ad65ec19(new Recovered_2c78803430f6(__f_a_b1b9f5b44cf8), __f_a_2f4f68a3dd99);
            __f_b_a83dd0ccbffe = var0.priority;
            __f_a_230306e22a1b = var0;
            __f_a_a83dd0ccbffe = 1;
            __f_a_7fd512f142a6 = var0;
            Vibrator.vibrate(var0.vibration);
            __f_a_2f4f68a3dd99.start();
         } catch (MediaException var3) {
            if (__f_a_b1b9f5b44cf8 != null) {
               __f_a_b1b9f5b44cf8.playerUpdate(2, __f_a_7fd512f142a6);
            }

            System.out.println("Player.play() clip encountered a MediaException: " + var3.getMessage());
            var3.printStackTrace();
            __f_a_a83dd0ccbffe = 0;
            __f_a_7fd512f142a6 = null;
            __f_a_230306e22a1b = null;
            __f_b_a83dd0ccbffe = 0;
         } catch (Exception var4) {
            __f_a_a83dd0ccbffe = 0;
            __f_a_7fd512f142a6 = null;
            __f_a_230306e22a1b = null;
            __f_b_a83dd0ccbffe = 0;
            var4.printStackTrace();
         }
      }
   }

   public static void play(DualTone var0, int var1) throws IllegalArgumentException {
      if (var1 < -1) {
         throw new IllegalArgumentException("Repeat must be -1 or greater");
      } else if (var0.__f_a_a83dd0ccbffe >= __f_b_a83dd0ccbffe) {
         try {
            switch(__f_a_a83dd0ccbffe) {
               case 0:
                  break;
               case 1:
                  if (__f_a_2f4f68a3dd99 != null) {
                     __f_a_2f4f68a3dd99.close();
                     __f_a_2f4f68a3dd99 = null;
                  }

                  if (__f_a_b1b9f5b44cf8 != null) {
                     __f_a_b1b9f5b44cf8.playerUpdate(7, __f_a_7fd512f142a6);
                  }
                  break;
               case 2:
               case 3:
               case 5:
               default:
                  return;
               case 4:
                  if (__f_b_2f4f68a3dd99 != null) {
                     __f_b_2f4f68a3dd99.stop();
                  }

                  if (__f_a_b1b9f5b44cf8 != null) {
                     __f_a_b1b9f5b44cf8.playerUpdate(7, __f_a_7fd512f142a6);
                  }
                  break;
               case 6:
                  if (__f_c_2f4f68a3dd99 != null) {
                     __f_c_2f4f68a3dd99.close();
                     __f_c_2f4f68a3dd99 = null;
                  }

                  if (__f_a_b1b9f5b44cf8 != null) {
                     __f_a_b1b9f5b44cf8.playerUpdate(7, __f_a_7fd512f142a6);
                  }
            }

            if (__f_c_2f4f68a3dd99 != null) {
               __f_c_2f4f68a3dd99.close();
               __f_c_2f4f68a3dd99 = null;
            }

            __f_c_2f4f68a3dd99 = Manager.createPlayer("device://tone");
            __f_c_2f4f68a3dd99.realize();
            __f_a_18750322beff = (ToneControl)__f_c_2f4f68a3dd99.getControl("ToneControl");
            __f_d_a83dd0ccbffe = var1 != -1 ? var1 + 1 : -1;
            __f_c_2f4f68a3dd99.setLoopCount(__f_d_a83dd0ccbffe);
            __f_a_18750322beff.setSequence(var0.__f_a_1be31765b9ea);
            Recovered_2c78803430f6.__m_a_c884ad65ec19(new Recovered_2c78803430f6(__f_a_b1b9f5b44cf8), __f_c_2f4f68a3dd99);
            __f_b_a83dd0ccbffe = var0.__f_a_a83dd0ccbffe;
            __f_a_7fd512f142a6 = var0;
            __f_a_66535ce0099f = var0;
            __f_a_a83dd0ccbffe = 6;
            __f_c_2f4f68a3dd99.start();
         } catch (MediaException var3) {
            if (__f_a_b1b9f5b44cf8 != null) {
               __f_a_b1b9f5b44cf8.playerUpdate(2, __f_a_7fd512f142a6);
            }

            var3.printStackTrace();
            System.out.println("Player.play(DualTone) encountered an exception: " + var3.getMessage());
         } catch (Exception var4) {
            var4.printStackTrace();
         }
      }
   }

   public static void playBackground(Clip var0, int var1) throws IllegalArgumentException {
      if (var1 < -1) {
         throw new IllegalArgumentException("Repeat must be -1 or greater");
      } else if (var0 != null) {
         switch(__f_a_a83dd0ccbffe) {
            case 0:
               __f_a_a83dd0ccbffe = 4;
            case 1:
            case 4:
            case 6:
               try {
                  if (__f_b_2f4f68a3dd99 != null) {
                     __f_b_2f4f68a3dd99.close();
                  }

                  __f_b_2f4f68a3dd99 = var0.__m_a_39541ae4dce9();
                  __f_e_a83dd0ccbffe = var1 != -1 ? var1 + 1 : -1;
                  __f_b_2f4f68a3dd99.setLoopCount(__f_e_a83dd0ccbffe);
                  Recovered_2c78803430f6.__m_a_c884ad65ec19(new Recovered_2c78803430f6(__f_a_b1b9f5b44cf8), __f_b_2f4f68a3dd99);
                  __f_b_230306e22a1b = var0;
                  if (__f_a_a83dd0ccbffe != 1 && __f_a_a83dd0ccbffe != 6) {
                     __f_a_7fd512f142a6 = __f_b_230306e22a1b;
                     __f_b_2f4f68a3dd99.start();
                  }

                  return;
               } catch (MediaException var3) {
                  if (__f_a_b1b9f5b44cf8 != null) {
                     __f_a_b1b9f5b44cf8.playerUpdate(2, __f_a_7fd512f142a6);
                  }

                  var3.printStackTrace();
                  System.out.println("playBackground() encountered a MediaException: " + var3.getMessage());
                  __f_a_a83dd0ccbffe = 0;
                  __f_a_7fd512f142a6 = null;
                  __f_b_230306e22a1b = null;
                  return;
               } catch (Exception var4) {
                  if (__f_a_b1b9f5b44cf8 != null) {
                     __f_a_b1b9f5b44cf8.playerUpdate(2, __f_a_7fd512f142a6);
                  }

                  System.out.println("playBackground() encountered an IOException: " + var4.getMessage());
                  __f_a_a83dd0ccbffe = 0;
                  __f_a_7fd512f142a6 = null;
                  __f_b_230306e22a1b = null;
                  var4.printStackTrace();
                  return;
               }
            case 2:
            case 3:
            case 5:
         }
      }
   }

   public static void pause() {
      try {
         switch(__f_a_a83dd0ccbffe) {
            case 1:
               if (__f_a_2f4f68a3dd99.getState() == 400) {
                  __f_a_a83dd0ccbffe = 2;
                  __f_a_2f4f68a3dd99.stop();
                  return;
               }
               break;
            case 4:
               if (__f_b_2f4f68a3dd99.getState() == 400) {
                  __f_a_a83dd0ccbffe = 5;
                  __f_b_2f4f68a3dd99.stop();
               }
            case 6:
         }
      } catch (MediaException var1) {
         System.out.println("Player.pause encountered an exception: " + var1.getMessage());
         var1.printStackTrace();
         __f_a_a83dd0ccbffe = 0;
         __f_a_7fd512f142a6 = null;
         __f_b_230306e22a1b = null;
         if (__f_a_b1b9f5b44cf8 != null) {
            __f_a_b1b9f5b44cf8.playerUpdate(2, __f_a_7fd512f142a6);
         }
      } catch (Exception var2) {
         __f_a_a83dd0ccbffe = 0;
         __f_a_7fd512f142a6 = null;
         __f_b_230306e22a1b = null;
         var2.printStackTrace();
      }
   }

   public static void resume() {
      try {
         switch(__f_a_a83dd0ccbffe) {
            case 2:
               __f_a_a83dd0ccbffe = 1;
               __f_a_2f4f68a3dd99.start();
               break;
            case 3:
            case 4:
            default:
               return;
            case 5:
               __f_a_a83dd0ccbffe = 4;
               __f_b_2f4f68a3dd99.start();
         }
      } catch (Exception var1) {
         if (__f_a_b1b9f5b44cf8 != null) {
            __f_a_b1b9f5b44cf8.playerUpdate(2, __f_a_7fd512f142a6);
         }

         __f_a_a83dd0ccbffe = 0;
         __f_a_7fd512f142a6 = null;
         __f_b_230306e22a1b = null;
         var1.printStackTrace();
      }
   }

   public static void stop() {
      switch(__f_a_a83dd0ccbffe) {
         case 1:
            if (__f_a_2f4f68a3dd99 != null) {
               __f_a_2f4f68a3dd99.close();
               __f_a_2f4f68a3dd99 = null;
            }
            break;
         case 2:
            if (__f_a_2f4f68a3dd99 != null) {
               __f_a_2f4f68a3dd99.close();
               __f_a_2f4f68a3dd99 = null;
            }
            break;
         case 3:
         default:
            return;
         case 4:
            if (__f_b_2f4f68a3dd99 != null) {
               __f_b_2f4f68a3dd99.close();
               __f_b_2f4f68a3dd99 = null;
            }
            break;
         case 5:
            if (__f_b_2f4f68a3dd99 != null) {
               __f_b_2f4f68a3dd99.close();
               __f_b_2f4f68a3dd99 = null;
            }
            break;
         case 6:
            if (__f_c_2f4f68a3dd99 != null) {
               __f_c_2f4f68a3dd99.close();
               System.out.println("entering here");
               __f_c_2f4f68a3dd99 = null;
            }
      }

      try {
         __f_a_a83dd0ccbffe = 0;
         __f_a_7fd512f142a6 = null;
         __f_b_a83dd0ccbffe = 0;
      } catch (Exception var1) {
         if (__f_a_b1b9f5b44cf8 != null) {
            __f_a_b1b9f5b44cf8.playerUpdate(2, __f_a_7fd512f142a6);
         }

         __f_a_a83dd0ccbffe = 0;
         __f_a_7fd512f142a6 = null;
         __f_b_a83dd0ccbffe = 0;
         var1.printStackTrace();
      }
   }

   static Object __m_a_0502b11602e6() {
      return __f_a_7fd512f142a6;
   }

   static PlayerListener __m_a_a94801bba8a8() {
      return __f_a_b1b9f5b44cf8;
   }

   static int __m_a_8abf5c68719e() {
      return __f_a_a83dd0ccbffe;
   }

   static int __m_b_8abf5c68719e() {
      return __f_c_a83dd0ccbffe;
   }

   static int __m_c_8abf5c68719e() {
      return __f_d_a83dd0ccbffe;
   }

   static Object __m_a_262c527aafd0(Object var0) {
      __f_a_7fd512f142a6 = var0;
      return var0;
   }

   static int __m_a_0f7a48eca20d(int var0) {
      __f_a_a83dd0ccbffe = var0;
      return var0;
   }

   static int __m_b_0f7a48eca20d(int var0) {
      __f_b_a83dd0ccbffe = var0;
      return var0;
   }

   static PlayerListener __m_a_6dcdd45dcec0(PlayerListener var0) {
      __f_a_b1b9f5b44cf8 = var0;
      return var0;
   }
}
