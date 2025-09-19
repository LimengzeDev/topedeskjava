package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;

public class LauncherDialogTimeSelectorBindingImpl extends LauncherDialogTimeSelectorBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final FrameLayout mboundView0;
   private final LinearLayout mboundView1;

   static {
      ViewDataBinding.IncludedLayouts var0 = new ViewDataBinding.IncludedLayouts(13);
      sIncludes = var0;
      var0.setIncludes(1, new String[]{"launcher_item_time_month", "launcher_item_time_month", "launcher_item_time_month"}, new int[]{2, 3, 4}, new int[]{2131493076, 2131493076, 2131493076});
      SparseIntArray var1 = new SparseIntArray();
      sViewsWithIds = var1;
      var1.put(2131297396, 5);
      var1.put(2131297625, 6);
      var1.put(2131297412, 7);
      var1.put(2131297717, 8);
      var1.put(2131297034, 9);
      var1.put(2131297557, 10);
      var1.put(2131297583, 11);
      var1.put(2131296811, 12);
   }

   public LauncherDialogTimeSelectorBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 13, sIncludes, sViewsWithIds));
   }

   private LauncherDialogTimeSelectorBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 3, (ImageView)var3[12], (NestedScrollView)var3[9], (TextView)var3[5], (TextView)var3[7], (TextView)var3[10], (TextView)var3[11], (TextView)var3[6], (LauncherItemTimeMonthBinding)var3[2], (LauncherItemTimeMonthBinding)var3[3], (LauncherItemTimeMonthBinding)var3[4], (View)var3[8]);
      this.mDirtyFlags = -1L;
      FrameLayout var4 = (FrameLayout)var3[0];
      this.mboundView0 = var4;
      var4.setTag((Object)null);
      LinearLayout var5 = (LinearLayout)var3[1];
      this.mboundView1 = var5;
      var5.setTag((Object)null);
      this.setContainedBinding(this.vMonthFirst);
      this.setContainedBinding(this.vMonthSecond);
      this.setContainedBinding(this.vMonthThird);
      this.setRootTag(var2);
      this.invalidateAll();
   }

   private boolean onChangeVMonthFirst(LauncherItemTimeMonthBinding param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   private boolean onChangeVMonthSecond(LauncherItemTimeMonthBinding param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   private boolean onChangeVMonthThird(LauncherItemTimeMonthBinding param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   protected void executeBindings() {
      // $FF: Couldn't be decompiled
   }

   public boolean hasPendingBindings() {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label185: {
         try {
            if (this.mDirtyFlags != 0L) {
               return true;
            }
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label185;
         }

         try {
            ;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            break label185;
         }

         if (this.vMonthFirst.hasPendingBindings()) {
            return true;
         }

         if (this.vMonthSecond.hasPendingBindings()) {
            return true;
         }

         if (this.vMonthThird.hasPendingBindings()) {
            return true;
         }

         return false;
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
      if (var1 != 0) {
         if (var1 != 1) {
            return var1 != 2 ? false : this.onChangeVMonthThird((LauncherItemTimeMonthBinding)var2, var3);
         } else {
            return this.onChangeVMonthSecond((LauncherItemTimeMonthBinding)var2, var3);
         }
      } else {
         return this.onChangeVMonthFirst((LauncherItemTimeMonthBinding)var2, var3);
      }
   }

   public void setLifecycleOwner(LifecycleOwner var1) {
      super.setLifecycleOwner(var1);
      this.vMonthFirst.setLifecycleOwner(var1);
      this.vMonthSecond.setLifecycleOwner(var1);
      this.vMonthThird.setLifecycleOwner(var1);
   }

   public boolean setVariable(int var1, Object var2) {
      return true;
   }
}
