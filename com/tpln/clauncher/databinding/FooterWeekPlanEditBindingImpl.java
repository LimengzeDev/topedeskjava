package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;

public class FooterWeekPlanEditBindingImpl extends FooterWeekPlanEditBinding {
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
      var0.put(2131296609, 6);
      var0.put(2131297752, 7);
      var0.put(2131297565, 8);
      var0.put(2131296710, 9);
      var0.put(2131297388, 10);
      var0.put(2131296709, 11);
      var0.put(2131297387, 12);
      var0.put(2131297244, 13);
      var0.put(2131296743, 14);
      var0.put(2131297436, 15);
      var0.put(2131297741, 16);
      var0.put(2131296417, 17);
      var0.put(2131296732, 18);
      var0.put(2131297424, 19);
      var0.put(2131297739, 20);
   }

   public FooterWeekPlanEditBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 21, sIncludes, sViewsWithIds));
   }

   private FooterWeekPlanEditBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (ConstraintLayout)var3[17], (ConstraintLayout)var3[1], (Group)var3[6], (Group)var3[5], (ImageView)var3[11], (ImageView)var3[9], (ImageView)var3[18], (ImageView)var3[14], (LinearLayout)var3[0], (Space)var3[13], (TextView)var3[12], (TextView)var3[10], (TextView)var3[19], (TextView)var3[15], (TextView)var3[4], (TextView)var3[8], (TextView)var3[3], (View)var3[20], (View)var3[16], (View)var3[7], (View)var3[2]);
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
