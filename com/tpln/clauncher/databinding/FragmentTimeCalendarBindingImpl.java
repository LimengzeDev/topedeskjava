package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.tpln.clauncher.view.PieChartView;
import com.tpln.clauncher.view.weekcalendar.view.WeekCalendar;

public class FragmentTimeCalendarBindingImpl extends FragmentTimeCalendarBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(2131297777, 1);
      var0.put(2131297072, 2);
      var0.put(2131296673, 3);
      var0.put(2131297623, 4);
      var0.put(2131297431, 5);
      var0.put(2131297624, 6);
      var0.put(2131297089, 7);
      var0.put(2131297437, 8);
      var0.put(2131296635, 9);
   }

   public FragmentTimeCalendarBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 10, sIncludes, sViewsWithIds));
   }

   private FragmentTimeCalendarBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (LottieAnimationView)var3[9], (ImageView)var3[3], (PieChartView)var3[2], (RecyclerView)var3[7], (ConstraintLayout)var3[0], (TextView)var3[5], (TextView)var3[8], (TextView)var3[4], (TextView)var3[6], (WeekCalendar)var3[1]);
      this.mDirtyFlags = -1L;
      this.rootLayout.setTag((Object)null);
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
