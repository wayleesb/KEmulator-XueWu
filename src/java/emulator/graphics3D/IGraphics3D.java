package emulator.graphics3D;

import java.util.Hashtable;
import javax.microedition.lcdui.Graphics;
import javax.microedition.m3g.Appearance;
import javax.microedition.m3g.IndexBuffer;
import javax.microedition.m3g.Node;
import javax.microedition.m3g.Transform;
import javax.microedition.m3g.VertexBuffer;
import javax.microedition.m3g.World;

public interface IGraphics3D {
   void setHints(int var1);

   int getHints();

   void enableDepthBuffer(boolean var1);

   boolean isDepthBufferEnabled();

   void bindTarget(Object var1);

   void releaseTarget();

   void setViewport(int var1, int var2, int var3, int var4);

   void setDepthRange(float var1, float var2);

   void clearBackgound(Object var1);

   Hashtable getProperties();

   void render(VertexBuffer var1, IndexBuffer var2, Appearance var3, Transform var4, int var5);

   void render(Node var1, Transform var2);

   void render(World var1);

   void v3bind(Graphics var1);

   void v3release(Graphics var1);

   void v3flush();
}
