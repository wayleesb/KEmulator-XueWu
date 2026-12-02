package javax.microedition.m3g;

import java.util.Vector;

public abstract class Object3D implements Cloneable {
   int __f_a_a83dd0ccbffe = 0;
   Object __f_a_7fd512f142a6 = null;
   Vector __f_a_9710203407b8 = new Vector();
   Vector __f_b_9710203407b8 = new Vector();

   Object3D() {
   }

   public final int animate(int var1) {
      int var2 = this.animation(var1);

      for(int var3 = 0; var3 < this.__f_b_9710203407b8.size(); ++var3) {
         var2 = Math.min(var2, ((Object3D)this.__f_b_9710203407b8.get(var3)).animate(var1));
      }

      return var2;
   }

   protected final int animation(int var1) {
      int var2 = 2147483647;
      int var3 = 0;

      while(var3 < this.__f_a_9710203407b8.size()) {
         AnimationTrack var4;
         int var5 = (var4 = (AnimationTrack)this.__f_a_9710203407b8.elementAt(var3)).getTargetProperty();
         float[] var6 = new float[var4.getKeyframeSequence().getComponentCount()];
         float[] var7 = new float[2];
         float var8 = 0.0F;

         do {
            var4.getContribution(var1, var6, var7);
            var8 += var7[0];
            var2 = Math.min(var2, (int)var7[1]);
            ++var3;
         } while(var3 != this.__f_a_9710203407b8.size() && (var4 = (AnimationTrack)this.__f_a_9710203407b8.elementAt(var3)).getTargetProperty() == var5);

         if (var8 > 0.0F) {
            this.updateProperty(var5, var6);
         }
      }

      return var2;
   }

   protected void updateProperty(int var1, float[] var2) {
      throw new Error("Invalid animation target property!");
   }

   public final Object3D duplicate() {
      Object3D var1 = this.duplicateObject();
      if (this instanceof Node) {
         Node var2;
         (var2 = (Node)this).updateAlignReferences();
         var2.clearAlignReferences();
      }

      return var1;
   }

   protected Object3D duplicateObject() {
      Object3D var1 = null;

      try {
         (var1 = (Object3D)this.clone()).__f_b_9710203407b8 = (Vector)this.__f_b_9710203407b8.clone();
         var1.__f_a_9710203407b8 = (Vector)this.__f_a_9710203407b8.clone();
      } catch (Exception var3) {
      }

      return var1;
   }

   public Object3D find(int var1) {
      if (this.__f_a_a83dd0ccbffe == var1) {
         return this;
      } else {
         Object3D var2 = null;
         int var3 = 0;

         while(var3 < this.__f_b_9710203407b8.size() && (var2 = ((Object3D)this.__f_b_9710203407b8.get(var3)).find(var1)) == null) {
            ++var3;
         }

         return var2;
      }
   }

   public int getReferences(Object3D[] var1) {
      if (var1 != null && var1.length < this.getReferences(null)) {
         throw new IllegalArgumentException();
      } else {
         if (var1 != null) {
            for(int var2 = 0; var2 < this.__f_b_9710203407b8.size(); ++var2) {
               var1[var2] = (Object3D)this.__f_b_9710203407b8.get(var2);
            }
         }

         return this.__f_b_9710203407b8.size();
      }
   }

   public void setUserID(int var1) {
      this.__f_a_a83dd0ccbffe = var1;
   }

   public int getUserID() {
      return this.__f_a_a83dd0ccbffe;
   }

   public void setUserObject(Object var1) {
      this.__f_a_7fd512f142a6 = var1;
   }

   public Object getUserObject() {
      return this.__f_a_7fd512f142a6;
   }

   public void addAnimationTrack(AnimationTrack var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (!this.__f_a_9710203407b8.contains(var1) && var1.checkCompatible(this)) {
         int var2 = var1.getKeyframeSequence().getComponentCount();
         int var3 = var1.getTargetProperty();

         for(int var4 = 0; var4 < this.__f_a_9710203407b8.size(); ++var4) {
            AnimationTrack var5;
            if ((var5 = (AnimationTrack)this.__f_a_9710203407b8.get(var4)).getTargetProperty() > var3) {
               this.__f_a_9710203407b8.insertElementAt(var1, var4);
               this.addReference(var1);
               return;
            }

            if (var5.getTargetProperty() == var3 && var5.getKeyframeSequence().getComponentCount() != var2) {
               throw new IllegalArgumentException();
            }
         }

         this.__f_a_9710203407b8.addElement(var1);
         this.addReference(var1);
      } else {
         throw new IllegalArgumentException();
      }
   }

   public AnimationTrack getAnimationTrack(int var1) {
      if (var1 >= 0 && var1 < this.__f_a_9710203407b8.size()) {
         return (AnimationTrack)this.__f_a_9710203407b8.elementAt(var1);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public void removeAnimationTrack(AnimationTrack var1) {
      if (this.__f_a_9710203407b8.contains(var1)) {
         this.__f_a_9710203407b8.remove(var1);
         this.removeReference(var1);
      }
   }

   public int getAnimationTrackCount() {
      return this.__f_a_9710203407b8.size();
   }

   protected void addReference(Object3D var1) {
      if (var1 != null) {
         this.__f_b_9710203407b8.add(var1);
      }
   }

   protected void removeReference(Object3D var1) {
      if (var1 != null) {
         this.__f_b_9710203407b8.remove(var1);
      }
   }
}
