package javax.microedition.midlet;

import emulator.Emulator;
import javax.microedition.io.ConnectionNotFoundException;

public abstract class MIDlet {
   public MIDlet() {
      Emulator.setMIDlet(this);
   }

   public int checkPermission(String var1) {
      return 1;
   }

   public String getAppProperty(String var1) {
      return Emulator.getEmulator().getAppProperty(var1);
   }

   public void notifyDestroyed() {
      Emulator.getEmulator().getLogStream().println("Notify Destroyed");
      Emulator.notifyDestroyed();
      Emulator.getEmulator().getLogStream().println("Exiting Emulator");
      System.exit(0);
   }

   public void notifyPaused() {
   }

   public boolean platformRequest(String var1) throws ConnectionNotFoundException {
      try {
         String var2 = "rundll32 url.dll,FileProtocolHandler " + var1;
         Runtime.getRuntime().exec(var2);
         return false;
      } catch (Exception var3) {
         throw new ConnectionNotFoundException(var1);
      }
   }

   public void resumeRequest() {
   }

   protected abstract void destroyApp(boolean var1) throws MIDletStateChangeException;

   protected abstract void startApp() throws MIDletStateChangeException;

   protected abstract void pauseApp();

   public void invokeDestroyApp(boolean var1) {
      try {
         this.destroyApp(var1);
      } catch (Exception var3) {
      }

      this.notifyDestroyed();
   }

   public void invokeStartApp() {
      try {
         this.startApp();
      } catch (MIDletStateChangeException var2) {
      }
   }

   public void invokePauseApp() {
      this.pauseApp();
   }
}
