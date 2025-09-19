package com.tpln.desktop_login.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.BR;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.view.NoScrollViewPager;
import com.tpln.desktop_login.viewmodel.InfoSetViewModel;

public class ActivityInfoSetBindingImpl extends ActivityInfoSetBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(R.id.iv_infoset_back, 1);
      var0.put(R.id.rl_info_set_content, 2);
      var0.put(R.id.vp_info_set, 3);
      var0.put(R.id.tv_infoset_nextstep, 4);
      var0.put(R.id.iv_infoset_laststep, 5);
   }

   public ActivityInfoSetBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 6, sIncludes, sViewsWithIds));
   }

   private ActivityInfoSetBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (ImageView)var3[1], (ImageView)var3[5], (RelativeLayout)var3[2], (RelativeLayout)var3[0], (TextView)var3[4], (NoScrollViewPager)var3[3]);
      this.mDirtyFlags = -1L;
      this.rlInfoSetRoot.setTag((Object)null);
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

   public void setInfoSetViewModel(InfoSetViewModel var1) {
      this.mInfoSetViewModel = var1;
   }

   public boolean setVariable(int var1, Object var2) {
      boolean var3;
      if (BR.infoSetViewModel == var1) {
         this.setInfoSetViewModel((InfoSetViewModel)var2);
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }
}
