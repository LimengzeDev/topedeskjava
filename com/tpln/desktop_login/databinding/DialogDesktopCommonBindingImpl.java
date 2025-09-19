package com.tpln.desktop_login.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;

public class DialogDesktopCommonBindingImpl extends DialogDesktopCommonBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(R.id.ll_dr_choose_title, 1);
      var0.put(R.id.tv_dr_choose_title, 2);
      var0.put(R.id.dialog_desktop_tvTitle, 3);
      var0.put(R.id.dialog_desktop_tvsmall, 4);
      var0.put(R.id.dialog_desktop_left, 5);
      var0.put(R.id.dialog_desktop_right, 6);
      var0.put(R.id.dialog_desktop_tvConfirm, 7);
      var0.put(R.id.iv_close_right, 8);
   }

   public DialogDesktopCommonBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 9, sIncludes, sViewsWithIds));
   }

   private DialogDesktopCommonBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (TextView)var3[5], (TextView)var3[6], (TextView)var3[7], (TextView)var3[3], (TextView)var3[4], (ImageView)var3[8], (LinearLayout)var3[1], (RelativeLayout)var3[0], (TextView)var3[2]);
      this.mDirtyFlags = -1L;
      this.rlContent.setTag((Object)null);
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
