package com.tpln.desktop_login.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;
import com.tpln.view.widget.EditTextWithSouGouInput;
import com.tpln.view.widget.ShadowLayout;

public class ActivityChangePwdBindingImpl extends ActivityChangePwdBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(R.id.iv_back, 1);
      var0.put(R.id.tv_title, 2);
      var0.put(R.id.sl_layout, 3);
      var0.put(R.id.et_login_forget_psw_old, 4);
      var0.put(R.id.iv_set_psw_clear_old, 5);
      var0.put(R.id.iv_login_see_psw_old, 6);
      var0.put(R.id.et_login_forget_psw_one, 7);
      var0.put(R.id.iv_set_psw_clear_one, 8);
      var0.put(R.id.iv_login_see_psw_one, 9);
      var0.put(R.id.et_login_forget_psw_two, 10);
      var0.put(R.id.iv_set_psw_clear_two, 11);
      var0.put(R.id.iv_login_see_psw_two, 12);
      var0.put(R.id.tvLoginSetPswNext, 13);
   }

   public ActivityChangePwdBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 14, sIncludes, sViewsWithIds));
   }

   private ActivityChangePwdBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (ConstraintLayout)var3[0], (EditTextWithSouGouInput)var3[4], (EditTextWithSouGouInput)var3[7], (EditTextWithSouGouInput)var3[10], (ImageView)var3[1], (ImageView)var3[6], (ImageView)var3[9], (ImageView)var3[12], (ImageView)var3[5], (ImageView)var3[8], (ImageView)var3[11], (ShadowLayout)var3[3], (TextView)var3[13], (TextView)var3[2]);
      this.mDirtyFlags = -1L;
      this.clRoot.setTag((Object)null);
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
