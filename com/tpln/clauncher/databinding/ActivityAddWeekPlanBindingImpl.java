package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;

public class ActivityAddWeekPlanBindingImpl extends ActivityAddWeekPlanBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final ConstraintLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(2131296712, 1);
      var0.put(2131297625, 2);
      var0.put(2131296724, 3);
      var0.put(2131296726, 4);
      var0.put(2131296837, 5);
      var0.put(2131297035, 6);
      var0.put(2131296619, 7);
      var0.put(2131296871, 8);
      var0.put(2131297515, 9);
      var0.put(2131296785, 10);
      var0.put(2131297516, 11);
      var0.put(2131296613, 12);
      var0.put(2131296874, 13);
      var0.put(2131296787, 14);
      var0.put(2131297519, 15);
      var0.put(2131297521, 16);
      var0.put(2131296788, 17);
      var0.put(2131297738, 18);
      var0.put(2131296872, 19);
      var0.put(2131296873, 20);
      var0.put(2131296789, 21);
      var0.put(2131297520, 22);
      var0.put(2131297517, 23);
      var0.put(2131297518, 24);
      var0.put(2131297242, 25);
      var0.put(2131297749, 26);
      var0.put(2131297246, 27);
      var0.put(2131297522, 28);
      var0.put(2131297523, 29);
      var0.put(2131297737, 30);
      var0.put(2131296612, 31);
      var0.put(2131296923, 32);
      var0.put(2131297504, 33);
      var0.put(2131296777, 34);
      var0.put(2131296585, 35);
   }

   public ActivityAddWeekPlanBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 36, sIncludes, sViewsWithIds));
   }

   private ActivityAddWeekPlanBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (FrameLayout)var3[35], (Group)var3[31], (Group)var3[12], (Group)var3[7], (ImageView)var3[1], (ImageView)var3[3], (ImageView)var3[4], (ImageView)var3[34], (ImageView)var3[10], (ImageView)var3[14], (ImageView)var3[17], (ImageView)var3[21], (ImageView)var3[5], (Layer)var3[8], (Layer)var3[19], (Layer)var3[20], (Layer)var3[13], (LinearLayout)var3[32], (NestedScrollView)var3[6], (Space)var3[25], (Space)var3[27], (TextView)var3[33], (TextView)var3[9], (TextView)var3[11], (TextView)var3[23], (TextView)var3[24], (TextView)var3[15], (TextView)var3[22], (TextView)var3[16], (TextView)var3[28], (TextView)var3[29], (TextView)var3[2], (View)var3[30], (View)var3[18], (View)var3[26]);
      this.mDirtyFlags = -1L;
      ConstraintLayout var4 = (ConstraintLayout)var3[0];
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
