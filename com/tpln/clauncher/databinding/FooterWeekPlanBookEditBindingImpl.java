package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;

public class FooterWeekPlanBookEditBindingImpl extends FooterWeekPlanBookEditBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(2131296423, 1);
      var0.put(2131297754, 2);
      var0.put(2131297567, 3);
      var0.put(2131297445, 4);
      var0.put(2131296615, 5);
      var0.put(2131296743, 6);
      var0.put(2131297436, 7);
      var0.put(2131297741, 8);
      var0.put(2131296417, 9);
      var0.put(2131296732, 10);
      var0.put(2131297424, 11);
      var0.put(2131297739, 12);
   }

   public FooterWeekPlanBookEditBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 13, sIncludes, sViewsWithIds));
   }

   private FooterWeekPlanBookEditBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (ConstraintLayout)var3[9], (ConstraintLayout)var3[1], (Group)var3[5], (ImageView)var3[10], (ImageView)var3[6], (FrameLayout)var3[0], (TextView)var3[11], (TextView)var3[7], (TextView)var3[4], (TextView)var3[3], (View)var3[12], (View)var3[8], (View)var3[2]);
      this.mDirtyFlags = -1L;
      this.llRoot.setTag((Object)null);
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
