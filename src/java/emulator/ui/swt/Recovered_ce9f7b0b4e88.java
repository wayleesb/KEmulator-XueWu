package emulator.ui.swt;

import java.io.PrintStream;

final class Recovered_ce9f7b0b4e88 extends PrintStream {
   PrintStream __f_a_d3cc50451d4c;
   private final Recovered_a549625f9179 __f_a_faff144c16ff;

   Recovered_ce9f7b0b4e88(Recovered_a549625f9179 var1) {
      super(System.out, true);
      this.__f_a_faff144c16ff = var1;
      this.__f_a_d3cc50451d4c = System.out;
      System.setOut(this);
      System.setErr(this);
   }

   public final void print(String var1) {
      this.__f_a_faff144c16ff.__f_a_faff144c16ff.print(">>" + var1);
      this.__f_a_d3cc50451d4c.print(var1);
   }

   public final void println(String var1) {
      this.__f_a_faff144c16ff.__f_a_faff144c16ff.println(">>" + var1);
      this.__f_a_d3cc50451d4c.println(var1);
   }

   public final void print(Object var1) {
      this.__f_a_faff144c16ff.__f_a_faff144c16ff.print(">>" + var1);
      this.__f_a_d3cc50451d4c.print(var1);
   }

   public final void println(Object var1) {
      this.__f_a_faff144c16ff.__f_a_faff144c16ff.println(">>" + var1);
      this.__f_a_d3cc50451d4c.println(var1);
   }

   public final void println() {
      this.__f_a_faff144c16ff.__f_a_faff144c16ff.println(">>");
      this.__f_a_d3cc50451d4c.println();
   }

   public final void __m_a_a7421bf54c64(String var1) {
      this.__f_a_d3cc50451d4c.println(var1);
   }
}
