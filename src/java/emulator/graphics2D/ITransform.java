package emulator.graphics2D;

public interface ITransform {
   ITransform newTransform(int var1, int var2, int var3, int var4, int var5, int var6);

   void transform(ITransform var1);

   void transform(float[] var1, int var2, float[] var3, int var4, int var5);
}
