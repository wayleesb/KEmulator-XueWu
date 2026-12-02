package emulator.ui.swt;

import emulator.Recovered_62252cc3694f;
import emulator.Recovered_b68981c32a9a;
import emulator.graphics2D.IFont;
import emulator.graphics2D.IImage;
import emulator.graphics2D.awt.Recovered_c2c3c06a1c15;
import emulator.graphics2D.awt.Recovered_fc2c0d43b9dc;
import emulator.graphics2D.swt.Recovered_7c92f44e8ffa;
import emulator.graphics2D.swt.Recovered_bf4e13180538;
import emulator.graphics3D.IGraphics3D;
import emulator.graphics3D.lwjgl.Recovered_6833f7260d29;
import emulator.graphics3D.swtgl.Recovered_a5dc6331aa43;
import emulator.ui.IEmulator;
import emulator.ui.ILogStream;
import emulator.ui.IMessage;
import emulator.ui.IPlugin;
import emulator.ui.IProperty;
import emulator.ui.IScreen;
import java.util.Properties;
import java.util.Vector;
import org.eclipse.swt.widgets.Display;

public final class Recovered_a484ab02a16b implements IEmulator {
   private static Display __f_a_7d787484605e;
   private Vector __f_a_9710203407b8;
   private int __f_a_a83dd0ccbffe;
   private Recovered_fe44c87efafa __f_a_182e69881890;
   private Recovered_c1aea3247ce9 __f_a_61804d157b9a;
   private Recovered_a549625f9179 __f_a_faff144c16ff;
   private Recovered_41d5c5bae1f7 __f_a_b497a5ff3290;
   private Recovered_4b05ae585081 __f_a_7372d5b86198;
   private Recovered_e56392851117 __f_a_e20e63281326;
   private Recovered_973dbc4da3d3 __f_a_c71877305c99;
   public Properties __f_a_ba5b2b11f641;

   public Recovered_a484ab02a16b() {
      __f_a_7d787484605e = new Display();
      this.__f_a_9710203407b8 = new Vector();
      this.__f_a_a83dd0ccbffe = __f_a_7d787484605e.getDepth();
      this.__f_a_182e69881890 = new Recovered_fe44c87efafa();
      this.__f_a_faff144c16ff = new Recovered_a549625f9179();
      this.__f_a_c71877305c99 = new Recovered_973dbc4da3d3();
      this.__f_a_7372d5b86198 = new Recovered_4b05ae585081();
      this.__f_a_b497a5ff3290 = new Recovered_41d5c5bae1f7();
      this.__f_a_e20e63281326 = new Recovered_e56392851117();
   }

   public static void __m_a_da8c82d5d403() {
      if (!__f_a_7d787484605e.isDisposed()) {
         __f_a_7d787484605e.dispose();
      }
   }

   public static Display __m_a_25214301954c() {
      return __f_a_7d787484605e;
   }

   public static void __m_a_f98697054d83(Runnable var0) {
      if (!__f_a_7d787484605e.isDisposed()) {
         __f_a_7d787484605e.syncExec(var0);
      }
   }

   public static void __m_b_f98697054d83(Runnable var0) {
      if (!__f_a_7d787484605e.isDisposed()) {
         __f_a_7d787484605e.asyncExec(var0);
      }
   }

   public final int getScreenDepth() {
      return this.__f_a_a83dd0ccbffe;
   }

   public final Recovered_c1aea3247ce9 __m_a_23e856c047b1() {
      if (this.__f_a_61804d157b9a == null) {
         this.__f_a_61804d157b9a = new Recovered_c1aea3247ce9(
            Recovered_62252cc3694f.__m_a_2f485d5ba3ab("SCREEN_WIDTH"), Recovered_62252cc3694f.__m_a_2f485d5ba3ab("SCREEN_HEIGHT")
         );
      }

      return this.__f_a_61804d157b9a;
   }

   public final Recovered_4b05ae585081 __m_a_5dbdf132d746() {
      return this.__f_a_7372d5b86198;
   }

   public final Recovered_41d5c5bae1f7 __m_a_1f3c2260e7c6() {
      return this.__f_a_b497a5ff3290;
   }

   public final Recovered_e56392851117 __m_a_6231e527e28f() {
      return this.__f_a_e20e63281326;
   }

   public final void __m_b_da8c82d5d403() {
      this.__f_a_b497a5ff3290.__m_a_da8c82d5d403();
      this.__f_a_faff144c16ff.__m_a_da8c82d5d403();
      this.__f_a_c71877305c99.__m_a_da8c82d5d403();
      this.__f_a_7372d5b86198.__m_a_da8c82d5d403();
      this.__f_a_e20e63281326.__m_b_da8c82d5d403();

      while(Recovered_d5479ae594ce.__f_a_9710203407b8.size() > 0) {
         ((Recovered_d5479ae594ce)Recovered_d5479ae594ce.__f_a_9710203407b8.get(0)).__m_a_da8c82d5d403();
      }

      for(int var1 = 0; var1 < this.__f_a_9710203407b8.size(); ++var1) {
         ((IPlugin)this.__f_a_9710203407b8.get(var1)).close();
      }
   }

   public final void pushPlugin(IPlugin var1) {
      this.__f_a_9710203407b8.add(var1);
   }

   public final ILogStream getLogStream() {
      return this.__f_a_faff144c16ff;
   }

   public final IProperty getProperty() {
      return this.__f_a_182e69881890;
   }

   public final IScreen getScreen() {
      return this.__f_a_61804d157b9a;
   }

   public final IMessage getMessage() {
      return this.__f_a_c71877305c99;
   }

   public final IFont newFont(int var1, int var2) {
      if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
         return new Recovered_7c92f44e8ffa(this.__f_a_182e69881890.getDefaultFontName(), var1, var2);
      } else {
         return Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 1 ? new Recovered_c2c3c06a1c15(this.__f_a_182e69881890.getDefaultFontName(), var1, var2) : null;
      }
   }

   public final IImage newImage(int var1, int var2, boolean var3) {
      if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
         return new Recovered_bf4e13180538(var1, var2, var3, -1);
      } else {
         return Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 1 ? new Recovered_fc2c0d43b9dc(var1, var2, var3, -1) : null;
      }
   }

   public final IImage newImage(int var1, int var2, boolean var3, int var4) {
      if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
         return new Recovered_bf4e13180538(var1, var2, var3, var4);
      } else {
         return Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 1 ? new Recovered_fc2c0d43b9dc(var1, var2, var3, var4) : null;
      }
   }

   public final IImage newImage(byte[] var1) {
      if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
         return new Recovered_bf4e13180538(var1);
      } else {
         return Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 1 ? new Recovered_fc2c0d43b9dc(var1) : null;
      }
   }

   public final IGraphics3D getGraphics3D() {
      if (Recovered_b68981c32a9a.__f_b_a83dd0ccbffe == 0) {
         return Recovered_a5dc6331aa43.__m_a_3605ad6d3035();
      } else {
         return Recovered_b68981c32a9a.__f_b_a83dd0ccbffe == 1 ? Recovered_6833f7260d29.__m_a_32dfcb721af5() : null;
      }
   }

   public final void syncValues() {
      for(int var1 = 0; var1 < Recovered_d5479ae594ce.__f_a_9710203407b8.size(); ++var1) {
         __m_b_f98697054d83((Recovered_d5479ae594ce)Recovered_d5479ae594ce.__f_a_9710203407b8.get(var1));
      }
   }

   public final String getAppProperty(String var1) {
      String var2;
      return (var2 = this.__f_a_ba5b2b11f641.getProperty(var1)) != null ? var2.trim() : null;
   }
}
