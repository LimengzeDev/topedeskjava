package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;

public class LauncherDialogWeekPlantConfirmBindingImpl extends LauncherDialogWeekPlantConfirmBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(2131296861, 1);
      var0.put(2131297625, 2);
      var0.put(2131296714, 3);
      var0.put(2131296773, 4);
      var0.put(2131297494, 5);
      var0.put(2131297414, 6);
      var0.put(2131296769, 7);
      var0.put(2131296800, 8);
      var0.put(2131296617, 9);
      var0.put(2131296862, 10);
   }

   public LauncherDialogWeekPlantConfirmBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 11, sIncludes, sViewsWithIds));
   }

   private LauncherDialogWeekPlantConfirmBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (ConstraintLayout)var3[0], (Group)var3[9], (ImageView)var3[3], (ImageView)var3[7], (ImageView)var3[4], (ImageView)var3[8], (LottieAnimationView)var3[1], (LottieAnimationView)var3[10], (TextView)var3[6], (TextView)var3[5], (TextView)var3[2]);
      this.mDirtyFlags = -1L;
      this.clContent.setTag((Object)null);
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
