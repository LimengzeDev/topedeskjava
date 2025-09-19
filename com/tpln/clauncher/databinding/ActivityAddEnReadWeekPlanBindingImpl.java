package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;

public class ActivityAddEnReadWeekPlanBindingImpl extends ActivityAddEnReadWeekPlanBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final ConstraintLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(2131296712, 1);
      var0.put(2131297625, 2);
      var0.put(2131296837, 3);
      var0.put(2131296927, 4);
      var0.put(2131297499, 5);
      var0.put(2131297752, 6);
      var0.put(2131297386, 7);
      var0.put(2131296799, 8);
      var0.put(2131297548, 9);
      var0.put(2131297618, 10);
      var0.put(2131297619, 11);
      var0.put(2131297620, 12);
      var0.put(2131297549, 13);
      var0.put(2131296560, 14);
      var0.put(2131297550, 15);
      var0.put(2131296559, 16);
      var0.put(2131296798, 17);
      var0.put(2131297546, 18);
      var0.put(2131297547, 19);
      var0.put(2131296558, 20);
   }

   public ActivityAddEnReadWeekPlanBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 21, sIncludes, sViewsWithIds));
   }

   private ActivityAddEnReadWeekPlanBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (EditText)var3[20], (EditText)var3[16], (EditText)var3[14], (ImageView)var3[1], (ImageView)var3[17], (ImageView)var3[8], (ImageView)var3[3], (LinearLayout)var3[4], (TextView)var3[7], (TextView)var3[5], (TextView)var3[18], (TextView)var3[19], (TextView)var3[9], (TextView)var3[13], (TextView)var3[15], (TextView)var3[10], (TextView)var3[11], (TextView)var3[12], (TextView)var3[2], (View)var3[6]);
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
