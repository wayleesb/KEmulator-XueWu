package javax.microedition.media.protocol;

import java.io.IOException;
import javax.microedition.media.Control;
import javax.microedition.media.Controllable;

public abstract class DataSource implements Controllable {
   private String __f_a_388008bbb2ba;

   public DataSource(String var1) {
      this.__f_a_388008bbb2ba = var1;
   }

   public abstract String getContentType();

   public abstract void connect() throws IOException;

   public abstract void disconnect();

   public abstract void start() throws IOException;

   public abstract void stop() throws IOException;

   public abstract SourceStream[] getStreams();

   public String getLocator() {
      return this.__f_a_388008bbb2ba;
   }

   public abstract Control getControl(String var1);

   public abstract Control[] getControls();
}
