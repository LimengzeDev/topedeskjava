package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager2.widget.ViewPager2;
import com.tpln.clauncher.viewmodel.DailyPlanViewModel;

public class ActivityDailyPlanHomeBindingImpl extends ActivityDailyPlanHomeBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final ConstraintLayout mboundView0;
   private final Group mboundView1;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(2131297058, 2);
      var0.put(2131297625, 3);
      var0.put(2131297278, 4);
      var0.put(2131297524, 5);
      var0.put(2131297621, 6);
      var0.put(2131296661, 7);
   }

   public ActivityDailyPlanHomeBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 8, sIncludes, sViewsWithIds));
   }

   private ActivityDailyPlanHomeBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 1, (ImageView)var3[7], (ViewPager2)var3[2], (View)var3[4], (TextView)var3[5], (TextView)var3[6], (TextView)var3[3]);
      this.mDirtyFlags = -1L;
      ConstraintLayout var4 = (ConstraintLayout)var3[0];
      this.mboundView0 = var4;
      var4.setTag((Object)null);
      Group var5 = (Group)var3[1];
      this.mboundView1 = var5;
      var5.setTag((Object)null);
      this.setRootTag(var2);
      this.invalidateAll();
   }

   private boolean onChangeViewModelEditModel(MutableLiveData<Boolean> param1, int param2) {
      // $FF: Couldn't be decompiled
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
      return var1 != 0 ? false : this.onChangeViewModelEditModel((MutableLiveData)var2, var3);
   }

   public boolean setVariable(int var1, Object var2) {
      boolean var3;
      if (16 == var1) {
         this.setViewModel((DailyPlanViewModel)var2);
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public void setViewModel(DailyPlanViewModel param1) {
      // $FF: Couldn't be decompiled
   }
}
