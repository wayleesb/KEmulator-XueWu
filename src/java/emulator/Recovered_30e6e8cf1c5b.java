package emulator;

import emulator.graphics2D.IImage;
import javax.microedition.lcdui.Graphics;

public final class Recovered_30e6e8cf1c5b implements Runnable {
   private int[] __f_a_28f5b604679c = new int[50];
   private int __f_a_a83dd0ccbffe = 0;
   private int __f_b_a83dd0ccbffe = 0;
   private int __f_c_a83dd0ccbffe = 0;
   private boolean __f_a_bbeebd879e1d;
   private Recovered_873f9bdbaedb __f_a_80cc3e4894f1;
   private Thread __f_a_cba35d81efca;
   private boolean __f_b_bbeebd879e1d = false;
   private boolean __f_c_bbeebd879e1d;
   private boolean __f_d_bbeebd879e1d;
   public static Runnable __f_a_3382daff2388;

   public Recovered_30e6e8cf1c5b() {
      this.__f_a_bbeebd879e1d = true;
      this.__f_c_bbeebd879e1d = true;
      this.__f_d_bbeebd879e1d = true;
      this.__f_a_80cc3e4894f1 = new Recovered_873f9bdbaedb(this, null);
      this.__f_a_cba35d81efca = new Thread(this);
      this.__f_a_cba35d81efca.setPriority(1);
      this.__f_a_cba35d81efca.start();
   }

   public final void __m_a_da8c82d5d403() {
      this.__f_a_bbeebd879e1d = false;
   }

   public final void __m_a_df16004b03da(int var1, int var2) {
      int var3 = var1 | __m_a_0f7a48eca20d(var2);
      this.__m_a_d00df7729def(var3);
      Emulator.getNetMonitor().__m_b_d00df7729def(var3);
   }

   private static int __m_a_0f7a48eca20d(int var0) {
      return var0 < 0 ? -var0 & 4095 | 32768 : var0 & 4095;
   }

   private int __m_a_2b55a13493d2(int var1, boolean var2) {
      int var3 = var1 & 4095;
      if (var2) {
         return (this.__f_c_a83dd0ccbffe & 32768) != 0 ? -var3 : var3;
      } else {
         return var3;
      }
   }

   public final void __m_a_23922dd44493(int var1, int var2, int var3) {
      int var4 = var1 | __m_a_0f7a48eca20d(var2) | __m_a_0f7a48eca20d(var3) << 12;
      this.__m_a_d00df7729def(var4);
      Emulator.getNetMonitor().__m_b_d00df7729def(var4);
   }

   public final synchronized void __m_a_d00df7729def(int var1) {
      int var2 = (this.__f_b_a83dd0ccbffe + 50 - 1) % 50;
      if (this.__f_a_28f5b604679c[var2] != var1 || var1 >= 10) {
         if (var1 == 1) {
            this.__f_c_bbeebd879e1d = false;
         }

         if (var1 == 3) {
            this.__f_d_bbeebd879e1d = false;
         }

         if (var1 == 15) {
            this.__f_b_bbeebd879e1d = false;
         }

         this.__f_a_28f5b604679c[this.__f_b_a83dd0ccbffe++] = var1;
         if (this.__f_b_a83dd0ccbffe >= 50) {
            this.__f_b_a83dd0ccbffe = 0;
         }
      }
   }

   private synchronized int __m_a_8abf5c68719e() {
      if (this.__f_a_a83dd0ccbffe == this.__f_b_a83dd0ccbffe) {
         return 0;
      } else {
         int var1 = this.__f_a_28f5b604679c[this.__f_a_a83dd0ccbffe];
         this.__f_a_28f5b604679c[this.__f_a_a83dd0ccbffe++] = 0;
         if (this.__f_a_a83dd0ccbffe >= 50) {
            this.__f_a_a83dd0ccbffe = 0;
         }

         return var1;
      }
   }

   public final void __m_b_da8c82d5d403() {
      if (Thread.currentThread() != this.__f_a_cba35d81efca) {
         while(!this.__f_c_bbeebd879e1d && this.__f_a_bbeebd879e1d) {
            try {
               Thread.sleep(1L);
            } catch (Exception var2) {
            }
         }
      }
   }

   public final void __m_c_da8c82d5d403() {
      if (Thread.currentThread() != this.__f_a_cba35d81efca) {
         while(!this.__f_d_bbeebd879e1d && this.__f_a_bbeebd879e1d) {
            try {
               Thread.sleep(1L);
            } catch (Exception var2) {
            }
         }
      }
   }

   public final void run() {
      new Thread(this.__f_a_80cc3e4894f1).start();

      while(this.__f_a_bbeebd879e1d) {
         if (Emulator.getMIDlet() != null && !this.__f_b_bbeebd879e1d) {
            this.__f_c_a83dd0ccbffe = this.__m_a_8abf5c68719e();
            switch(this.__f_c_a83dd0ccbffe) {
               case 0:
                  break;
               case 1:
                  if (Emulator.getCanvas() != null && Emulator.getCurrentDisplay().getCurrent() == Emulator.getCanvas()) {
                     IImage var10 = Emulator.getEmulator().getScreen().getBackBufferImage();
                     IImage var19 = Emulator.getEmulator().getScreen().getXRayScreenImage();

                     try {
                        Emulator.getCanvas().invokePaint(new Graphics(var10, var19));
                     } catch (Exception var7) {
                        var7.printStackTrace();
                     }

                     IImage var25 = Emulator.getEmulator().getScreen().getScreenImage();
                     (Recovered_b68981c32a9a.__f_j_bbeebd879e1d ? var19 : var10).cloneImage(var25);
                     Emulator.getEmulator().getScreen().repaint();
                     this.__f_c_bbeebd879e1d = true;
                  } else {
                     this.__f_c_bbeebd879e1d = true;
                  }
                  break;
               case 2:
                  this.__f_a_80cc3e4894f1.__m_a_f98697054d83(__f_a_3382daff2388);
                  break;
               case 3:
                  if (Emulator.getCanvas() != null && Emulator.getCurrentDisplay().getCurrent() == Emulator.getCanvas()) {
                     IImage var9 = Emulator.getEmulator().getScreen().getScreenImage();
                     IImage var18 = Emulator.getEmulator().getScreen().getBackBufferImage();
                     IImage var24 = Emulator.getEmulator().getScreen().getXRayScreenImage();
                     (Recovered_b68981c32a9a.__f_j_bbeebd879e1d ? var24 : var18).cloneImage(var9);
                     Emulator.getEmulator().getScreen().repaint();
                     this.__f_d_bbeebd879e1d = true;
                  } else {
                     this.__f_d_bbeebd879e1d = true;
                  }
                  break;
               case 4:
                  if (Emulator.getScreen() != null && Emulator.getCurrentDisplay().getCurrent() == Emulator.getScreen()) {
                     IImage var1 = Emulator.getEmulator().getScreen().getBackBufferImage();
                     IImage var2 = Emulator.getEmulator().getScreen().getXRayScreenImage();
                     Emulator.getScreen().invokePaint(new Graphics(var1, var2));
                     IImage var3 = Emulator.getEmulator().getScreen().getScreenImage();
                     (Recovered_b68981c32a9a.__f_j_bbeebd879e1d ? var2 : var1).cloneImage(var3);
                     Emulator.getEmulator().getScreen().repaint();

                     try {
                        Thread.sleep(100L);
                     } catch (Exception var6) {
                     }

                     this.__m_a_d00df7729def(4);
                  }
                  break;
               case 5:
               case 6:
               case 7:
               case 8:
               case 9:
               case 12:
               case 13:
               case 14:
               default:
                  if ((this.__f_c_a83dd0ccbffe & 67108864) != 0) {
                     if (Emulator.getCurrentDisplay().getCurrent() != null) {
                        int var11 = this.__m_a_2b55a13493d2(this.__f_c_a83dd0ccbffe, true);
                        if (!Emulator.getCurrentDisplay().getCurrent().handleSoftKeyAction(var11, true)) {
                           if (Emulator.getCurrentDisplay().getCurrent() == Emulator.getCanvas()) {
                              Emulator.getCanvas().invokeKeyPressed(var11);
                           } else {
                              Emulator.getScreen().invokeKeyPressed(var11);
                           }
                        }
                     }
                  } else if ((this.__f_c_a83dd0ccbffe & 134217728) != 0) {
                     if (Emulator.getCurrentDisplay().getCurrent() != null) {
                        int var12 = this.__m_a_2b55a13493d2(this.__f_c_a83dd0ccbffe, true);
                        if (!Emulator.getCurrentDisplay().getCurrent().handleSoftKeyAction(var12, false)) {
                           if (Emulator.getCurrentDisplay().getCurrent() == Emulator.getCanvas()) {
                              Emulator.getCanvas().invokeKeyReleased(var12);
                           } else {
                              Emulator.getScreen().invokeKeyReleased(var12);
                           }
                        }
                     }
                  } else if ((this.__f_c_a83dd0ccbffe & 33554432) != 0) {
                     if (Emulator.getCanvas() != null && Emulator.getCurrentDisplay().getCurrent() == Emulator.getCanvas()) {
                        int var13 = this.__m_a_2b55a13493d2(this.__f_c_a83dd0ccbffe, true);
                        Emulator.getCanvas().invokeKeyRepeated(var13);
                     }
                  } else if ((this.__f_c_a83dd0ccbffe & -2147483648) != 0) {
                     if (Emulator.getCanvas() != null && Emulator.getCurrentDisplay().getCurrent() == Emulator.getCanvas()) {
                        int var14 = this.__m_a_2b55a13493d2(this.__f_c_a83dd0ccbffe, false);
                        int var20 = this.__m_a_2b55a13493d2(this.__f_c_a83dd0ccbffe >> 12, false);
                        Emulator.getCanvas().invokeSizeChanged(var14, var20);
                     }
                  } else if ((this.__f_c_a83dd0ccbffe & 268435456) != 0) {
                     if (Emulator.getCurrentDisplay().getCurrent() != null) {
                        int var15 = this.__m_a_2b55a13493d2(this.__f_c_a83dd0ccbffe, false);
                        int var21 = this.__m_a_2b55a13493d2(this.__f_c_a83dd0ccbffe >> 12, false);
                        if (Emulator.getCurrentDisplay().getCurrent() == Emulator.getCanvas()) {
                           Emulator.getCanvas().invokePointerPressed(var15, var21);
                        } else {
                           Emulator.getScreen().invokePointerPressed(var15, var21);
                        }
                     }
                  } else if ((this.__f_c_a83dd0ccbffe & 536870912) != 0) {
                     if (Emulator.getCurrentDisplay().getCurrent() != null) {
                        int var16 = this.__m_a_2b55a13493d2(this.__f_c_a83dd0ccbffe, false);
                        int var22 = this.__m_a_2b55a13493d2(this.__f_c_a83dd0ccbffe >> 12, false);
                        if (Emulator.getCurrentDisplay().getCurrent() == Emulator.getCanvas()) {
                           Emulator.getCanvas().invokePointerReleased(var16, var22);
                        } else {
                           Emulator.getScreen().invokePointerReleased(var16, var22);
                        }
                     }
                  } else if ((this.__f_c_a83dd0ccbffe & 1073741824) != 0 && Emulator.getCurrentDisplay().getCurrent() != null) {
                     int var17 = this.__m_a_2b55a13493d2(this.__f_c_a83dd0ccbffe, false);
                     int var23 = this.__m_a_2b55a13493d2(this.__f_c_a83dd0ccbffe >> 12, false);
                     if (Emulator.getCurrentDisplay().getCurrent() == Emulator.getCanvas()) {
                        Emulator.getCanvas().invokePointerDragged(var17, var23);
                     } else {
                        Emulator.getScreen().invokePointerDragged(var17, var23);
                     }
                  }
                  break;
               case 10:
                  if (Emulator.getMIDlet() != null) {
                     new Thread(new Recovered_f35eda56a405(this)).start();
                  }
                  break;
               case 11:
                  Emulator.getNetMonitor().__m_a_da8c82d5d403();
                  this.__m_a_da8c82d5d403();
                  if (Emulator.getMIDlet() != null) {
                     this.__f_c_bbeebd879e1d = true;
                     this.__f_d_bbeebd879e1d = true;
                     new Thread(new Recovered_4234967acfea(this)).start();
                  }
                  break;
               case 15:
                  if (Emulator.getCanvas() != null && Emulator.getCurrentDisplay().getCurrent() == Emulator.getCanvas()) {
                     Emulator.getCanvas().invokeShowNotify();
                  }
                  break;
               case 16:
                  if (Emulator.getCanvas() != null && Emulator.getCurrentDisplay().getCurrent() == Emulator.getCanvas()) {
                     Emulator.getCanvas().invokeHideNotify();
                     this.__f_b_bbeebd879e1d = true;
                  }
            }

            this.__f_c_a83dd0ccbffe = 0;
            Recovered_76e5a2c81f30.__m_a_da8c82d5d403();

            try {
               Thread.sleep(1L);
            } catch (Exception var5) {
            }
         } else {
            try {
               Thread.sleep(1L);
            } catch (Exception var8) {
            }
         }
      }
   }

   static boolean __m_a_7be0aba25c9b(Recovered_30e6e8cf1c5b var0) {
      return var0.__f_a_bbeebd879e1d;
   }
}
