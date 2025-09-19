package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.clauncher.view.SlideDeleteRecyclerView;

public class LayoutAddWeekPlanTextwinBindingImpl extends LayoutAddWeekPlanTextwinBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final FrameLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(2131296831, 1);
      var0.put(2131297602, 2);
      var0.put(2131297155, 3);
      var0.put(2131296865, 4);
      var0.put(2131297728, 5);
      var0.put(2131297364, 6);
      var0.put(2131297596, 7);
      var0.put(2131297722, 8);
      var0.put(2131296605, 9);
      var0.put(2131296867, 10);
      var0.put(2131297730, 11);
      var0.put(2131297366, 12);
      var0.put(2131297598, 13);
      var0.put(2131297724, 14);
      var0.put(2131296866, 15);
      var0.put(2131297729, 16);
      var0.put(2131297365, 17);
      var0.put(2131297597, 18);
      var0.put(2131297723, 19);
      var0.put(2131296606, 20);
   }

   public LayoutAddWeekPlanTextwinBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 21, sIncludes, sViewsWithIds));
   }

   private LayoutAddWeekPlanTextwinBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (Group)var3[9], (Group)var3[20], (ImageView)var3[1], (Layer)var3[4], (Layer)var3[15], (Layer)var3[10], (SlideDeleteRecyclerView)var3[3], (TextView)var3[6], (TextView)var3[17], (TextView)var3[12], (ImageView)var3[7], (ImageView)var3[18], (ImageView)var3[13], (TextView)var3[2], (View)var3[8], (View)var3[19], (View)var3[14], (View)var3[5], (View)var3[16], (View)var3[11]);
      this.mDirtyFlags = -1L;
      FrameLayout var4 = (FrameLayout)var3[0];
      this.mboundView0 = var4;
      var4.setTag((Object)null);
      this.setRootTag(var2);
      this.invalidateAll();
   }

   protected void executeBindings() {
      // $FF: Couldn't be decompiled
   }

   public boolean hasPendingBindings() {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label123: {
         try {
            if (this.mDirtyFlags != 0L) {
               return true;
            }
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label123;
         }

         label117:
         try {
            return false;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            break label117;
         }
      }

      while(true) {
         Throwable var1 = var10000;

         try {
            throw var1;
         } catch (Throwable var11) {
            var10000 = var11;
            var10001 = false;
            continue;
         }
      }
   }

   public void invalidateAll() {
      // $FF: Couldn't be decompiled
   }

   protected boolean onFieldChange(int var1, Object var2, int var3) {
      return false;
   }

   public boolean setVariable(int var1, Object var2) {
      return true;
   }
}
