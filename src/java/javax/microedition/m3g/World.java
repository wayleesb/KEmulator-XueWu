package javax.microedition.m3g;

public class World extends Group {
   private Background __f_a_d0200a815cd7 = null;
   private Camera __f_a_23ebd5e86ddb = null;

   public void setBackground(Background var1) {
      this.removeReference(this.__f_a_d0200a815cd7);
      this.__f_a_d0200a815cd7 = var1;
      this.addReference(this.__f_a_d0200a815cd7);
   }

   public Background getBackground() {
      return this.__f_a_d0200a815cd7;
   }

   public void setActiveCamera(Camera var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else {
         this.removeReference(this.__f_a_23ebd5e86ddb);
         this.__f_a_23ebd5e86ddb = var1;
         this.addReference(this.__f_a_23ebd5e86ddb);
      }
   }

   public Camera getActiveCamera() {
      return this.__f_a_23ebd5e86ddb;
   }

   protected void updateAlignReferences() {
      super.updateAlignReferences();
      if (this.__f_a_23ebd5e86ddb != null
         && this.__f_a_23ebd5e86ddb.m_duplicatedNode != null
         && this.__f_a_23ebd5e86ddb.m_duplicatedNode.isDescendantOf(super.m_duplicatedNode)) {
         ((World)super.m_duplicatedNode).__f_a_23ebd5e86ddb = (Camera)this.__f_a_23ebd5e86ddb.m_duplicatedNode;
      }
   }
}
