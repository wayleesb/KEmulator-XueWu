package emulator.ui.swt;

import emulator.lcdui.Recovered_201966d28b65;
import emulator.ui.ICaret;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.TextField;
import org.eclipse.swt.events.KeyEvent;
import org.eclipse.swt.graphics.Transform;
import org.eclipse.swt.widgets.Canvas;
import org.eclipse.swt.widgets.Caret;

public final class Recovered_968bdf72847d implements ICaret {
   private static final Font __f_a_1fbb70e34db5 = Font.getDefaultFont();
   private Canvas __f_a_b6c0a81146ab;
   private Caret __f_a_16315da65e7d;
   private float __f_a_f67ab10ad4e4;
   private int __f_a_a83dd0ccbffe;
   private int __f_b_a83dd0ccbffe;
   private int __f_c_a83dd0ccbffe;
   private int __f_d_a83dd0ccbffe;
   private Transform __f_a_d40d936d42e8;
   private int __f_e_a83dd0ccbffe;
   private TextField __f_a_262bf21a2c84;
   private int __f_f_a83dd0ccbffe;
   private int __f_g_a83dd0ccbffe;
   private int __f_h_a83dd0ccbffe;

   public Recovered_968bdf72847d(Canvas var1) {
      this.__f_a_b6c0a81146ab = var1;
      this.__f_a_16315da65e7d = new Caret(this.__f_a_b6c0a81146ab, 0);
      this.__f_a_16315da65e7d.setVisible(false);
      this.__f_a_f67ab10ad4e4 = 1.0F;
   }

   public final int getCaretPosition() {
      return this.__f_f_a83dd0ccbffe;
   }

   public final void __m_a_2be79a64576c(Transform var1, int var2) {
      this.__f_a_d40d936d42e8 = var1;
      this.__f_e_a83dd0ccbffe = var2;
   }

   public final void __m_a_df16004b03da(int var1, int var2) {
      this.__f_a_a83dd0ccbffe = var1;
      this.__f_b_a83dd0ccbffe = var2;
      float[] var3;
      (var3 = new float[2])[0] = (float)var1;
      var3[1] = (float)var2;
      this.__f_a_d40d936d42e8.transform(var3);
      this.__f_a_16315da65e7d.setLocation((int)(var3[0] * this.__f_a_f67ab10ad4e4), (int)(var3[1] * this.__f_a_f67ab10ad4e4));
   }

   public final void __m_a_24a796ab4c1a(float var1) {
      this.__f_a_f67ab10ad4e4 = var1;
      if (this.__f_a_16315da65e7d.isVisible()) {
         float var2;
         label30: {
            Caret var10000;
            int var10001;
            int var10002;
            label23: {
               label22: {
                  switch(this.__f_e_a83dd0ccbffe) {
                     case 0:
                        var10000 = this.__f_a_16315da65e7d;
                        var10001 = (int)var1;
                        var2 = (float)__f_a_1fbb70e34db5.getBaselinePosition() * var1;
                        break label22;
                     case 1:
                        var10000 = this.__f_a_16315da65e7d;
                        var10001 = -((int)((float)__f_a_1fbb70e34db5.getBaselinePosition() * var1));
                        break;
                     case 2:
                        var10000 = this.__f_a_16315da65e7d;
                        var10001 = (int)var1;
                        var10002 = -((int)((float)__f_a_1fbb70e34db5.getBaselinePosition() * var1));
                        break label23;
                     case 3:
                        var10000 = this.__f_a_16315da65e7d;
                        var10001 = (int)((float)__f_a_1fbb70e34db5.getBaselinePosition() * var1);
                        break;
                     default:
                        break label30;
                  }

                  var2 = var1;
               }

               var10002 = (int)var2;
            }

            var10000.setSize(var10001, var10002);
         }

         this.__m_a_df16004b03da(this.__f_a_a83dd0ccbffe, this.__f_b_a83dd0ccbffe);
      }
   }

   public final void foucsItem(TextField var1, int var2, int var3) {
      this.__f_a_262bf21a2c84 = var1;
      this.__f_c_a83dd0ccbffe = var2;
      this.__f_d_a83dd0ccbffe = var3;
      this.__f_f_a83dd0ccbffe = 0;
      this.__f_g_a83dd0ccbffe = 0;
      this.__f_h_a83dd0ccbffe = 0;
      Recovered_a484ab02a16b.__m_a_f98697054d83(new Recovered_c74f8e7d93c4(this));
   }

   public final void defoucsItem(TextField var1) {
      this.__f_a_262bf21a2c84 = null;
      Recovered_a484ab02a16b.__m_a_f98697054d83(new Recovered_d2c9d18ed3ba(this));
   }

   public final void __m_b_df16004b03da(int var1, int var2) {
      if (this.__f_a_262bf21a2c84 != null) {
         int var3 = __f_a_1fbb70e34db5.getHeight() + 4;
         int var4 = (var2 - this.__f_d_a83dd0ccbffe) / var3;
         int var5 = this.__f_a_262bf21a2c84.getPreferredWidth() - 8;
         String[] var7;
         if ((
                  var7 = Recovered_201966d28b65.__m_a_5f66dc66f639(
                     this.__f_a_262bf21a2c84.getString() == null ? "" : this.__f_a_262bf21a2c84.getString(), __f_a_1fbb70e34db5, var5, var5
                  )
               )
               != null
            && var4 >= 0
            && var4 < var7.length) {
            int var8 = var7[var4].length();
            int var9 = 0;
            int var10 = 0;
            this.__f_g_a83dd0ccbffe = 0;

            int var11;
            for(var11 = var1 - this.__f_c_a83dd0ccbffe; this.__f_g_a83dd0ccbffe <= var8; ++this.__f_g_a83dd0ccbffe) {
               var10 = var9;
               if ((var9 = __f_a_1fbb70e34db5.substringWidth(var7[var4], 0, this.__f_g_a83dd0ccbffe)) >= var11) {
                  break;
               }
            }

            int var12 = (var9 - var10) / 2;
            Recovered_968bdf72847d var10000;
            int var10001;
            int var10002;
            if (var11 >= var10 + var12) {
               var10000 = this;
               var10001 = this.__f_c_a83dd0ccbffe;
               var10002 = var9;
            } else {
               --this.__f_g_a83dd0ccbffe;
               var10000 = this;
               var10001 = this.__f_c_a83dd0ccbffe;
               var10002 = var10;
            }

            var10000.__m_a_df16004b03da(var10001 + var10002, this.__f_d_a83dd0ccbffe + var4 * var3);
            this.__f_h_a83dd0ccbffe = var4;
            this.__f_g_a83dd0ccbffe = Math.min(Math.max(0, this.__f_g_a83dd0ccbffe), var8);
            var10000 = this;
            var10001 = this.__f_g_a83dd0ccbffe;

            while(true) {
               var10000.__f_f_a83dd0ccbffe = var10001;
               if (var4 <= 0) {
                  return;
               }

               var10000 = this;
               var10001 = this.__f_f_a83dd0ccbffe + var7[--var4].length();
            }
         }
      }
   }

   public final void __m_a_8c1bf19e7f4a(KeyEvent var1) {
      if (this.__f_a_262bf21a2c84 != null) {
         int var2 = this.__f_a_262bf21a2c84.getPreferredWidth() - 8;
         String var3;
         String[] var4;
         if ((
                  var4 = Recovered_201966d28b65.__m_a_5f66dc66f639(
                     var3 = this.__f_a_262bf21a2c84.getString() == null ? "" : this.__f_a_262bf21a2c84.getString(), __f_a_1fbb70e34db5, var2, var2
                  )
               )
               != null
            && this.__f_h_a83dd0ccbffe >= 0
            && this.__f_h_a83dd0ccbffe < var4.length) {
            int var5;
            String var6;
            int var7;
            var5 = __f_a_1fbb70e34db5.getHeight() + 4;
            var7 = (var6 = var4[this.__f_h_a83dd0ccbffe]).length();
            label118:
            if (var1.character == 0) {
               label116: {
                  Recovered_968bdf72847d var10000;
                  int var10001;
                  switch(var1.keyCode) {
                     case 16777219:
                        var10000 = this;
                        var10001 = this.__f_g_a83dd0ccbffe - 1;
                        break;
                     case 16777220:
                        var10000 = this;
                        var10001 = this.__f_g_a83dd0ccbffe + 1;
                        break;
                     case 16777221:
                     case 16777222:
                     default:
                        break label116;
                     case 16777223:
                        var10000 = this;
                        var10001 = 0;
                        break;
                     case 16777224:
                        var10000 = this;
                        var10001 = var7;
                  }

                  var10000.__f_g_a83dd0ccbffe = var10001;
               }

               Recovered_968bdf72847d var24;
               int var25;
               label111: {
                  if (this.__f_g_a83dd0ccbffe < 0) {
                     if (this.__f_h_a83dd0ccbffe <= 0) {
                        var24 = this;
                        var25 = 0;
                        break label111;
                     }

                     --this.__f_h_a83dd0ccbffe;
                     var7 = (var6 = var4[this.__f_h_a83dd0ccbffe]).length();
                  } else {
                     if (this.__f_g_a83dd0ccbffe <= var7) {
                        break label118;
                     }

                     if (this.__f_h_a83dd0ccbffe < var4.length - 1) {
                        ++this.__f_h_a83dd0ccbffe;
                        var7 = (var6 = var4[this.__f_h_a83dd0ccbffe]).length();
                        var24 = this;
                        var25 = 0;
                        break label111;
                     }
                  }

                  var24 = this;
                  var25 = var7;
               }

               var24.__f_g_a83dd0ccbffe = var25;
            }

            String var8 = var6.substring(0, this.__f_g_a83dd0ccbffe);
            var6.substring(this.__f_g_a83dd0ccbffe, var7);
            Object var9 = null;
            switch(var1.character) {
               case '\b':
                  if (this.__f_g_a83dd0ccbffe == 0) {
                     if (this.__f_h_a83dd0ccbffe > 0) {
                        --this.__f_h_a83dd0ccbffe;
                        var7 = (var6 = var4[this.__f_h_a83dd0ccbffe]).length();
                        this.__f_g_a83dd0ccbffe = var7;
                        var8 = var6.substring(0, this.__f_g_a83dd0ccbffe);
                        var6.substring(this.__f_g_a83dd0ccbffe, var7);
                     }
                  } else {
                     var8 = var6.substring(0, --this.__f_g_a83dd0ccbffe);
                     if (this.__f_g_a83dd0ccbffe == 0 && this.__f_h_a83dd0ccbffe > 0) {
                        --this.__f_h_a83dd0ccbffe;
                        var7 = (var6 = var4[this.__f_h_a83dd0ccbffe]).length();
                        this.__f_g_a83dd0ccbffe = var7;
                        var8 = var6.substring(0, this.__f_g_a83dd0ccbffe);
                        var6.substring(this.__f_g_a83dd0ccbffe, var7);
                     }

                     var3 = var3.substring(0, this.__f_f_a83dd0ccbffe - 1) + var3.substring(this.__f_f_a83dd0ccbffe, var3.length());
                  }
               case '\t':
               case '\n':
               case '\r':
                  break;
               case '\u007f':
                  if (this.__f_g_a83dd0ccbffe == var7) {
                     if (this.__f_h_a83dd0ccbffe < var4.length - 1) {
                        ++this.__f_h_a83dd0ccbffe;
                        var7 = (var6 = var4[this.__f_h_a83dd0ccbffe]).length();
                        this.__f_g_a83dd0ccbffe = 0;
                        var8 = var6.substring(0, this.__f_g_a83dd0ccbffe);
                        var6.substring(this.__f_g_a83dd0ccbffe, var7);
                     }
                  } else {
                     if (var6.substring(this.__f_g_a83dd0ccbffe + 1, var7).length() == 0 && this.__f_g_a83dd0ccbffe == 0 && this.__f_h_a83dd0ccbffe > 0) {
                        --this.__f_h_a83dd0ccbffe;
                        var7 = (var6 = var4[this.__f_h_a83dd0ccbffe]).length();
                        this.__f_g_a83dd0ccbffe = var7;
                        var8 = var6.substring(0, this.__f_g_a83dd0ccbffe);
                        var6.substring(this.__f_g_a83dd0ccbffe, var7);
                     }

                     var3 = var3.substring(0, this.__f_f_a83dd0ccbffe) + var3.substring(this.__f_f_a83dd0ccbffe + 1, var3.length());
                  }
                  break;
               default:
                  if (var1.character >= ' ' && var3.length() < this.__f_a_262bf21a2c84.getMaxSize()) {
                     try {
                        var3 = var3.substring(0, this.__f_f_a83dd0ccbffe) + var1.character + var3.substring(this.__f_f_a83dd0ccbffe, var3.length());
                        if (var1.character != ' ' || var3.charAt(this.__f_f_a83dd0ccbffe + 1) == ' ') {
                           if (this.__f_g_a83dd0ccbffe == var7 && this.__f_h_a83dd0ccbffe < var4.length - 1) {
                              ++this.__f_h_a83dd0ccbffe;
                              var7 = (var6 = var4[this.__f_h_a83dd0ccbffe]).length();
                              this.__f_g_a83dd0ccbffe = 0;
                              var8 = var6.substring(0, this.__f_g_a83dd0ccbffe);
                              var6.substring(this.__f_g_a83dd0ccbffe, var7);
                           }

                           var8 = var8 + var1.character;
                           ++this.__f_g_a83dd0ccbffe;
                           if (__f_a_1fbb70e34db5.stringWidth(var8) > var2) {
                              String var23 = "";
                              var8 = var23 + var1.character;
                              this.__f_g_a83dd0ccbffe = 1;
                              ++this.__f_h_a83dd0ccbffe;
                           }
                        }
                     } catch (Exception var12) {
                     }
                  }
            }

            int var10 = __f_a_1fbb70e34db5.stringWidth(var8);
            this.__m_a_df16004b03da(this.__f_c_a83dd0ccbffe + var10, this.__f_d_a83dd0ccbffe + this.__f_h_a83dd0ccbffe * var5);
            if (var1.character != 0) {
               this.__f_a_262bf21a2c84.setString(var3);
            }

            this.__f_f_a83dd0ccbffe = this.__f_g_a83dd0ccbffe;

            for(int var11 = 0; var11 < this.__f_h_a83dd0ccbffe; ++var11) {
               this.__f_f_a83dd0ccbffe += var4[var11].length();
            }
         }
      }
   }

   static int __m_a_4257f20220b4(Recovered_968bdf72847d var0) {
      return var0.__f_c_a83dd0ccbffe;
   }

   static int __m_b_4257f20220b4(Recovered_968bdf72847d var0) {
      return var0.__f_d_a83dd0ccbffe;
   }

   static Caret __m_a_9340a8647b7c(Recovered_968bdf72847d var0) {
      return var0.__f_a_16315da65e7d;
   }

   static float __m_a_6834b33bbed9(Recovered_968bdf72847d var0) {
      return var0.__f_a_f67ab10ad4e4;
   }
}
