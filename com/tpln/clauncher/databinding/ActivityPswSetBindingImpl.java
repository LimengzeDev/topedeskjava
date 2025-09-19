package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.clauncher.viewmodel.PersonCenterViewModel;
import com.tpln.view.widget.ShadowLayout;

public class ActivityPswSetBindingImpl extends ActivityPswSetBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final ConstraintLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(2131296712, 1);
      var0.put(2131297625, 2);
      var0.put(2131297334, 3);
      var0.put(2131296793, 4);
      var0.put(2131297534, 5);
      var0.put(2131297585, 6);
      var0.put(2131297335, 7);
      var0.put(2131296797, 8);
      var0.put(2131297543, 9);
      var0.put(2131297586, 10);
   }

   public ActivityPswSetBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 11, sIncludes, sViewsWithIds));
   }

   private ActivityPswSetBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (ImageView)var3[1], (ImageView)var3[4], (ImageView)var3[8], (ShadowLayout)var3[3], (ShadowLayout)var3[7], (TextView)var3[5], (TextView)var3[9], (TextView)var3[6], (TextView)var3[10], (TextView)var3[2]);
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
      boolean var3;
      if (16 == var1) {
         this.setViewModel((PersonCenterViewModel)var2);
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public void setViewModel(PersonCenterViewModel var1) {
      this.mViewModel = var1;
   }
}
