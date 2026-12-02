package javax.microedition.lcdui;

public class Gauge extends Item {
   public static final int INDEFINITE = -1;
   public static final int CONTINUOUS_IDLE = 0;
   public static final int INCREMENTAL_IDLE = 1;
   public static final int CONTINUOUS_RUNNING = 2;
   public static final int INCREMENTAL_UPDATING = 3;

   public Gauge(String var1, boolean var2, int var3, int var4) {
      super(var1);
   }

   public void setLabel(String var1) {
   }

   public void setLayout(int var1) {
   }

   public void addCommand(Command var1) {
   }

   public void setItemCommandListener(ItemCommandListener var1) {
   }

   public void setPreferredSize(int var1, int var2) {
   }

   public void setDefaultCommand(Command var1) {
   }

   public void setValue(int var1) {
   }

   public int getValue() {
      return 0;
   }

   public void setMaxValue(int var1) {
   }

   public int getMaxValue() {
      return 0;
   }

   public boolean isInteractive() {
      return false;
   }

   protected void paint(Graphics var1) {
      super.paint(var1);
   }
}
