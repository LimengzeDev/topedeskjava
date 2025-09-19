package androidx.transition;

import android.os.Build.VERSION;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;

class GhostViewHolder extends FrameLayout {
   private boolean mAttached;
   private ViewGroup mParent;

   GhostViewHolder(ViewGroup var1) {
      super(var1.getContext());
      this.setClipChildren(false);
      this.mParent = var1;
      var1.setTag(R.id.ghost_view_holder, this);
      ViewGroupUtils.getOverlay(this.mParent).add(this);
      this.mAttached = true;
   }

   static GhostViewHolder getHolder(ViewGroup var0) {
      return (GhostViewHolder)var0.getTag(R.id.ghost_view_holder);
   }

   private int getInsertIndex(ArrayList<View> var1) {
      ArrayList var5 = new ArrayList();
      int var2 = this.getChildCount() - 1;

      int var3;
      for(var3 = 0; var3 <= var2; var5.clear()) {
         int var4 = (var3 + var2) / 2;
         getParents(((GhostViewPort)this.getChildAt(var4)).mView, var5);
         if (isOnTop(var1, var5)) {
            var3 = var4 + 1;
         } else {
            var2 = var4 - 1;
         }
      }

      return var3;
   }

   private static void getParents(View var0, ArrayList<View> var1) {
      ViewParent var2 = var0.getParent();
      if (var2 instanceof ViewGroup) {
         getParents((View)var2, var1);
      }

      var1.add(var0);
   }

   private static boolean isOnTop(View var0, View var1) {
      ViewGroup var7 = (ViewGroup)var0.getParent();
      int var3 = var7.getChildCount();
      int var2 = VERSION.SDK_INT;
      boolean var4 = false;
      boolean var5 = false;
      if (var2 >= 21 && var0.getZ() != var1.getZ()) {
         var4 = var5;
         if (var0.getZ() > var1.getZ()) {
            var4 = true;
         }

         return var4;
      } else {
         var2 = 0;

         while(true) {
            if (var2 < var3) {
               View var6 = var7.getChildAt(ViewGroupUtils.getChildDrawingOrder(var7, var2));
               if (var6 == var0) {
                  break;
               }

               if (var6 != var1) {
                  ++var2;
                  continue;
               }
            }

            var4 = true;
            break;
         }

         return var4;
      }
   }

   private static boolean isOnTop(ArrayList<View> var0, ArrayList<View> var1) {
      boolean var6 = var0.isEmpty();
      boolean var5 = true;
      boolean var4 = var5;
      if (!var6) {
         var4 = var5;
         if (!var1.isEmpty()) {
            if (var0.get(0) != var1.get(0)) {
               var4 = var5;
            } else {
               int var3 = Math.min(var0.size(), var1.size());

               for(int var2 = 1; var2 < var3; ++var2) {
                  View var7 = (View)var0.get(var2);
                  View var8 = (View)var1.get(var2);
                  if (var7 != var8) {
                     return isOnTop(var7, var8);
                  }
               }

               if (var1.size() == var3) {
                  var4 = var5;
               } else {
                  var4 = false;
               }
            }
         }
      }

      return var4;
   }

   void addGhostView(GhostViewPort var1) {
      ArrayList var3 = new ArrayList();
      getParents(var1.mView, var3);
      int var2 = this.getInsertIndex(var3);
      if (var2 >= 0 && var2 < this.getChildCount()) {
         this.addView(var1, var2);
      } else {
         this.addView(var1);
      }

   }

   public void onViewAdded(View var1) {
      if (this.mAttached) {
         super.onViewAdded(var1);
      } else {
         throw new IllegalStateException("This GhostViewHolder is detached!");
      }
   }

   public void onViewRemoved(View var1) {
      super.onViewRemoved(var1);
      if (this.getChildCount() == 1 && this.getChildAt(0) == var1 || this.getChildCount() == 0) {
         this.mParent.setTag(R.id.ghost_view_holder, (Object)null);
         ViewGroupUtils.getOverlay(this.mParent).remove(this);
         this.mAttached = false;
      }

   }

   void popToOverlayTop() {
      if (this.mAttached) {
         ViewGroupUtils.getOverlay(this.mParent).remove(this);
         ViewGroupUtils.getOverlay(this.mParent).add(this);
      } else {
         throw new IllegalStateException("This GhostViewHolder is detached!");
      }
   }
}
