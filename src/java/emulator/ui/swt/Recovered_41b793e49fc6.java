package emulator.ui.swt;

import emulator.Emulator;
import emulator.Recovered_b68981c32a9a;
import org.eclipse.swt.dnd.DropTargetAdapter;
import org.eclipse.swt.dnd.DropTargetEvent;
import org.eclipse.swt.dnd.FileTransfer;

final class Recovered_41b793e49fc6 extends DropTargetAdapter {
   Recovered_41b793e49fc6(Recovered_c1aea3247ce9 var1) {
   }

   public final void dragEnter(DropTargetEvent var1) {
      if (var1.detail == 16) {
         var1.detail = (var1.operations & 1) != 0 ? 1 : 0;
      }
   }

   public final void dragOver(DropTargetEvent var1) {
      var1.feedback = 9;
   }

   public final void drop(DropTargetEvent var1) {
      String[] var2;
      if (FileTransfer.getInstance().isSupportedType(var1.currentDataType) && (var2 = (String[])var1.data).length > 0 && var2[0].endsWith(".jar")) {
         Emulator.loadGame(var2[0], Recovered_b68981c32a9a.__f_a_a83dd0ccbffe, Recovered_b68981c32a9a.__f_b_a83dd0ccbffe, false);
      }
   }
}
