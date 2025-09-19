package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

public class ItemWeekPlanEditBindingImpl extends ItemWeekPlanEditBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final FrameLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(2131296423, 1);
      var0.put(2131297751, 2);
      var0.put(2131297564, 3);
      var0.put(2131297528, 4);
      var0.put(2131296743, 5);
      var0.put(2131297436, 6);
      var0.put(2131297741, 7);
      var0.put(2131297154, 8);
      var0.put(2131297244, 9);
      var0.put(2131296417, 10);
      var0.put(2131296732, 11);
      var0.put(2131297424, 12);
      var0.put(2131297739, 13);
   }

   public ItemWeekPlanEditBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 14, sIncludes, sViewsWithIds));
   }

   private ItemWeekPlanEditBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (ConstraintLayout)var3[10], (ConstraintLayout)var3[1], (ImageView)var3[11], (ImageView)var3[5], (RecyclerView)var3[8], (Space)var3[9], (TextView)var3[12], (TextView)var3[6], (TextView)var3[4], (TextView)var3[3], (View)var3[13], (View)var3[7], (View)var3[2]);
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
