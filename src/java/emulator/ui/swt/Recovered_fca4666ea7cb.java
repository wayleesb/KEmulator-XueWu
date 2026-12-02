package emulator.ui.swt;

import javax.microedition.m3g.Group;
import javax.microedition.m3g.Node;
import org.eclipse.swt.widgets.Event;
import org.eclipse.swt.widgets.Listener;
import org.eclipse.swt.widgets.TreeItem;

final class Recovered_fca4666ea7cb implements Listener {
   Recovered_fca4666ea7cb(Recovered_e56392851117 var1) {
   }

   public final void handleEvent(Event var1) {
      TreeItem var2;
      TreeItem[] var3;
      if ((var3 = (var2 = (TreeItem)var1.item).getItems()).length == 1) {
         if (var3[0].getData() == null) {
            var3[0].dispose();
            if (var2.getData() instanceof Group) {
               Group var4 = (Group)var2.getData();

               for(int var5 = 0; var5 < var4.getChildCount(); ++var5) {
                  Node var6;
                  String var7;
                  var7 = (var7 = (var6 = var4.getChild(var5)).getClass().getName()).substring(var7.lastIndexOf(".") + 1);
                  TreeItem var8;
                  (var8 = new TreeItem(var2, 0)).setText(var7 + "_" + var6.getUserID());
                  var8.setData(var6);
                  if (var6 instanceof Group) {
                     new TreeItem(var8, 0);
                  }
               }
            }
         }
      }
   }
}
