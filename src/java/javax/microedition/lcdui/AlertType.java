package javax.microedition.lcdui;

public class AlertType {
   public static final AlertType INFO = new AlertType(1);
   public static final AlertType WARNING = new AlertType(2);
   public static final AlertType ERROR = new AlertType(3);
   public static final AlertType ALARM = new AlertType(4);
   public static final AlertType CONFIRMATION = new AlertType(5);

   protected AlertType() {
   }

   AlertType(int var1) {
   }

   public boolean playSound(Display var1) {
      return false;
   }
}
