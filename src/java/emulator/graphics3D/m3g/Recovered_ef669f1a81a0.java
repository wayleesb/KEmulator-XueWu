package emulator.graphics3D.m3g;

import java.io.IOException;
import java.io.InputStream;

public class Recovered_ef669f1a81a0 extends InputStream {
   private InputStream __f_a_5c929562d03f;
   private int __f_a_a83dd0ccbffe;

   public int read() throws IOException {
      ++this.__f_a_a83dd0ccbffe;
      return this.__f_a_5c929562d03f.read();
   }

   public final void __m_a_da8c82d5d403() {
      this.__f_a_a83dd0ccbffe = 0;
   }

   public final int __m_a_8abf5c68719e() {
      return this.__f_a_a83dd0ccbffe;
   }

   public int available() throws IOException {
      return this.__f_a_5c929562d03f.available();
   }

   public void close() throws IOException {
      this.__f_a_5c929562d03f.close();
   }

   public Recovered_ef669f1a81a0(InputStream var1) {
      this.__f_a_5c929562d03f = var1;
      this.__m_a_da8c82d5d403();
   }
}
