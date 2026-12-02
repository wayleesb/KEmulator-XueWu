package javax.microedition.m3g;

public abstract class IndexBuffer extends Object3D {
   int[] __f_a_28f5b604679c;

   public int getIndexCount() {
      return this.__f_a_28f5b604679c != null ? this.__f_a_28f5b604679c.length : 0;
   }

   public void getIndices(int[] var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (var1.length < this.getIndexCount()) {
         throw new IllegalArgumentException();
      } else {
         if (this.__f_a_28f5b604679c != null) {
            System.arraycopy(this.__f_a_28f5b604679c, 0, var1, 0, this.__f_a_28f5b604679c.length);
         }
      }
   }
}
