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

public class LayoutAddWeekPlanEngBindingImpl extends LayoutAddWeekPlanEngBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final FrameLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(2131296623, 1);
      var0.put(2131296875, 2);
      var0.put(2131296876, 3);
      var0.put(2131296836, 4);
      var0.put(2131297603, 5);
      var0.put(2131297606, 6);
      var0.put(2131297156, 7);
      var0.put(2131296868, 8);
      var0.put(2131297731, 9);
      var0.put(2131297367, 10);
      var0.put(2131297599, 11);
      var0.put(2131297725, 12);
      var0.put(2131296604, 13);
      var0.put(2131296869, 14);
      var0.put(2131297732, 15);
      var0.put(2131297368, 16);
      var0.put(2131297600, 17);
      var0.put(2131297726, 18);
      var0.put(2131296608, 19);
      var0.put(2131296870, 20);
      var0.put(2131297733, 21);
      var0.put(2131297369, 22);
      var0.put(2131297601, 23);
      var0.put(2131297727, 24);
      var0.put(2131297736, 25);
   }

   public LayoutAddWeekPlanEngBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 26, sIncludes, sViewsWithIds));
   }

   private LayoutAddWeekPlanEngBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (Group)var3[13], (Group)var3[19], (Group)var3[1], (ImageView)var3[4], (Layer)var3[8], (Layer)var3[14], (Layer)var3[20], (Layer)var3[2], (Layer)var3[3], (SlideDeleteRecyclerView)var3[7], (TextView)var3[10], (TextView)var3[16], (TextView)var3[22], (ImageView)var3[11], (ImageView)var3[17], (ImageView)var3[23], (TextView)var3[5], (TextView)var3[6], (View)var3[12], (View)var3[18], (View)var3[24], (View)var3[9], (View)var3[15], (View)var3[21], (View)var3[25]);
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
