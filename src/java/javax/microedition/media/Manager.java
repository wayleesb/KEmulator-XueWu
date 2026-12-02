package javax.microedition.media;

import emulator.custom.Recovered_0b90e73295e6;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.io.Connector;
import javax.microedition.io.InputConnection;

public class Manager {
   public static final String TONE_DEVICE_LOCATOR = "device://tone";
   public static final String CONTENT_TYPE_UNKNOWN = "unknown";
   public static final String CONTENT_TYPE_MIDI = "audio/midi";
   public static final String CONTENT_TYPE_XMIDI = "audio/x-midi";
   public static final String CONTENT_TYPE_XWAVE = "audio/x-wav";
   public static final String CONTENT_TYPE_WAVE = "audio/wav";
   public static final String CONTENT_TYPE_TONE = "audio/x-tone-seq";
   public static final String CONTENT_TYPE_AMR = "audio/amr";
   public static final String PROTOCOL_FILE = "file";
   public static final String PROTOCOL_HTTP = "http";
   static TimeBase __f_a_7f930a7a9096;

   public static Player createPlayer(InputStream var0, String var1) throws IOException, MediaException {
      if (var0 == null) {
         throw new IllegalArgumentException();
      } else {
         byte[] var2 = Recovered_0b90e73295e6.__m_a_26473517d71c(var0);
         return new PlayerImpl(new ByteArrayInputStream(var2), var1);
      }
   }

   public static Player createPlayer(String var0) throws IOException, MediaException {
      if (var0.startsWith("device://tone")) {
         return new ToneImpl();
      } else {
         return var0.indexOf(58) != -1
            ? createPlayer(((InputConnection)Connector.open(var0)).openInputStream(), "unknown")
            : createPlayer(Recovered_0b90e73295e6.__m_a_9131ad99525f(var0), "unknown");
      }
   }

   public static String[] getSupportedContentTypes(String var0) {
      return new String[]{"audio/midi", "audio/x-midi", "audio/x-wav", "audio/wav", "audio/x-tone-seq", "audio/amr"};
   }

   public static String[] getSupportedProtocols(String var0) {
      return new String[]{"device://tone"};
   }

   public static void playTone(int var0, int var1, int var2) throws MediaException {
   }

   public static TimeBase getSystemTimeBase() {
      if (__f_a_7f930a7a9096 == null) {
         __f_a_7f930a7a9096 = new Recovered_5a2ca2711da9();
      }

      return __f_a_7f930a7a9096;
   }
}
