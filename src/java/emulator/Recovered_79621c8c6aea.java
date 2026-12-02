package emulator;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public final class Recovered_79621c8c6aea {
   private String __f_a_388008bbb2ba;
   private PrintStream __f_a_d3cc50451d4c;
   private BufferedReader __f_a_d48e192c878d;
   private long __f_a_6da43b944e49;
   private String __f_b_388008bbb2ba;

   public Recovered_79621c8c6aea() {
      if (Recovered_b68981c32a9a.__f_q_bbeebd879e1d) {
         this.__f_a_388008bbb2ba = Recovered_b68981c32a9a.__f_b_388008bbb2ba;

         try {
            this.__f_a_d48e192c878d = new BufferedReader(new FileReader(this.__f_a_388008bbb2ba));
            this.__f_a_d48e192c878d.readLine();
            Recovered_b68981c32a9a.__f_c_6da43b944e49 = Long.parseLong(this.__f_a_d48e192c878d.readLine());
            this.__f_a_6da43b944e49 = -1L;
         } catch (Exception var2) {
            Emulator.getEmulator().getLogStream().println(var2.toString());
            Recovered_b68981c32a9a.__f_q_bbeebd879e1d = false;
         }
      } else {
         if (Recovered_b68981c32a9a.__f_r_bbeebd879e1d) {
            this.__f_a_388008bbb2ba = __m_a_0e30dfc96608();
            this.__f_a_388008bbb2ba = this.__f_a_388008bbb2ba
               + new SimpleDateFormat("yyyy.MM.dd_HH.mm.ss", Locale.ENGLISH).format(Calendar.getInstance().getTime())
               + ".rec";

            try {
               File var1;
               if (!(var1 = new File(this.__f_a_388008bbb2ba)).exists()) {
                  var1.createNewFile();
               }

               this.__f_a_d3cc50451d4c = new PrintStream(new FileOutputStream(var1));
               this.__f_a_d3cc50451d4c.println(Emulator.midletJar);
               this.__f_a_d3cc50451d4c.println(Recovered_b68981c32a9a.__f_c_6da43b944e49);
               return;
            } catch (Exception var3) {
               Emulator.getEmulator().getLogStream().println(var3.toString());
            }
         }
      }
   }

   public final void __m_a_a7421bf54c64(String var1) {
      if (this.__f_a_d3cc50451d4c != null) {
         this.__f_a_d3cc50451d4c.println(var1);
      }
   }

   public final String __m_a_5f9dc630722a(long var1) {
      if (this.__f_a_d48e192c878d != null && Recovered_b68981c32a9a.__f_q_bbeebd879e1d) {
         String var3 = null;
         if (var1 > this.__f_a_6da43b944e49) {
            try {
               String var4;
               if ((var4 = this.__f_a_d48e192c878d.readLine()) == null) {
                  Recovered_b68981c32a9a.__f_q_bbeebd879e1d = false;
               } else {
                  String[] var5;
                  if ((var5 = var4.split(":")) != null && var5.length > 1) {
                     this.__f_a_6da43b944e49 = Long.parseLong(var5[0]);
                     this.__f_b_388008bbb2ba = var5[1];
                     if (var1 == this.__f_a_6da43b944e49) {
                        var3 = this.__f_b_388008bbb2ba;
                        this.__m_a_da8c82d5d403();
                     }
                  }
               }
            } catch (IOException var6) {
            }
         } else if (var1 == this.__f_a_6da43b944e49) {
            var3 = this.__f_b_388008bbb2ba;
            this.__m_a_da8c82d5d403();
         }

         return var3;
      } else {
         return null;
      }
   }

   private void __m_a_da8c82d5d403() {
      try {
         String var1;
         if ((var1 = this.__f_a_d48e192c878d.readLine()) != null) {
            String[] var2;
            if ((var2 = var1.split(":")) != null && var2.length > 1) {
               this.__f_a_6da43b944e49 = Long.parseLong(var2[0]);
               this.__f_b_388008bbb2ba = var2[1];
            }

            return;
         }

         Recovered_b68981c32a9a.__f_q_bbeebd879e1d = false;
      } catch (IOException var3) {
      }
   }

   private static String __m_a_0e30dfc96608() {
      String var0 = Emulator.getAbsolutePath() + "/records/";
      File var1;
      if (!(var1 = new File(var0)).exists() || !var1.isDirectory()) {
         var1.mkdir();
      }

      return var0;
   }

   public static String __m_a_7b622a9996ce(String var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            return new BufferedReader(new FileReader(var0)).readLine();
         } catch (Exception var2) {
            return null;
         }
      }
   }
}
