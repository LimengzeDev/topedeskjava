package com.tpln.webview.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.webview.BR;
import com.tpln.webview.WVViewModel;

public class ActivityWebviewShowBindingImpl extends ActivityWebviewShowBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;

   public ActivityWebviewShowBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 1, sIncludes, sViewsWithIds));
   }

   private ActivityWebviewShowBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (LinearLayout)var3[0]);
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
      boolean var3;
      if (BR.vm == var1) {
         this.setVm((WVViewModel)var2);
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public void setVm(WVViewModel var1) {
      this.mVm = var1;
   }
}
