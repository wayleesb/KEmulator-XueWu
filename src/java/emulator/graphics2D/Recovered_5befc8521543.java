package emulator.graphics2D;

import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.image.BufferedImage;
import java.io.IOException;

final class Recovered_5befc8521543 implements Transferable {
   private BufferedImage __f_a_238d330cfaae;

   public Recovered_5befc8521543(BufferedImage var1) {
      this.__f_a_238d330cfaae = var1;
   }

   public final DataFlavor[] getTransferDataFlavors() {
      return new DataFlavor[]{DataFlavor.imageFlavor};
   }

   public final boolean isDataFlavorSupported(DataFlavor var1) {
      return DataFlavor.imageFlavor.equals(var1);
   }

   public final Object getTransferData(DataFlavor var1) throws UnsupportedFlavorException, IOException {
      if (!DataFlavor.imageFlavor.equals(var1)) {
         throw new UnsupportedFlavorException(var1);
      } else {
         return this.__f_a_238d330cfaae;
      }
   }
}
