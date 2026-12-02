package javax.microedition.io;

import emulator.custom.Recovered_0b90e73295e6;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

final class Recovered_55216a36e3fa implements InputConnection {
   String __f_a_388008bbb2ba;

   Recovered_55216a36e3fa(String var1) {
      this.__f_a_388008bbb2ba = var1.substring("resource://".length());
   }

   public final DataInputStream openDataInputStream() throws IOException {
      return new DataInputStream(this.openInputStream());
   }

   public final InputStream openInputStream() throws IOException {
      return Recovered_0b90e73295e6.__m_a_9131ad99525f(this.__f_a_388008bbb2ba);
   }

   public final void close() {
   }
}
