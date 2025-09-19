package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.MutableLiveData;
import com.tpln.clauncher.view.DailyPlanListView;
import com.tpln.clauncher.view.weekcalendar.view.WeekCalendar;
import com.tpln.clauncher.viewmodel.DailyPlanViewModel;

public class FragmentDailyPlanListBindingImpl extends FragmentDailyPlanListBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final ConstraintLayout mboundView0;
   private final ConstraintLayout mboundView1;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(2131297777, 2);
      var0.put(2131296470, 3);
      var0.put(2131296662, 4);
      var0.put(2131296389, 5);
      var0.put(2131296663, 6);
   }

   public FragmentDailyPlanListBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 7, sIncludes, sViewsWithIds));
   }

   private FragmentDailyPlanListBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 1, (CheckBox)var3[5], (DailyPlanListView)var3[3], (ImageView)var3[4], (ImageView)var3[6], (WeekCalendar)var3[2]);
      this.mDirtyFlags = -1L;
      ConstraintLayout var4 = (ConstraintLayout)var3[0];
      this.mboundView0 = var4;
      var4.setTag((Object)null);
      var4 = (ConstraintLayout)var3[1];
      this.mboundView1 = var4;
      var4.setTag((Object)null);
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
