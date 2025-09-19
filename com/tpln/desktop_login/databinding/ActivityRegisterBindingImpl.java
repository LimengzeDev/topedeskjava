package com.tpln.desktop_login.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;
import com.tpln.view.widget.EditTextWithSouGouInput;

public class ActivityRegisterBindingImpl extends ActivityRegisterBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(R.id.ll_root, 1);
      var0.put(R.id.iv_login_back, 2);
      var0.put(R.id.ll_container, 3);
      var0.put(R.id.ll_phone, 4);
      var0.put(R.id.rl_register_name, 5);
      var0.put(R.id.iv_register_name, 6);
      var0.put(R.id.et_register_phone, 7);
      var0.put(R.id.rl_register_code, 8);
      var0.put(R.id.et_register_code, 9);
      var0.put(R.id.tv_register_getCode, 10);
      var0.put(R.id.rl_register_username, 11);
      var0.put(R.id.iv_register_username, 12);
      var0.put(R.id.et_register_username, 13);
      var0.put(R.id.rl_register_psw, 14);
      var0.put(R.id.iv_register_psw, 15);
      var0.put(R.id.et_register_psw, 16);
      var0.put(R.id.tv_register_psw_tips, 17);
      var0.put(R.id.rl_register_psw_check, 18);
      var0.put(R.id.iv_register_psw_check, 19);
      var0.put(R.id.et_register_psw_check, 20);
      var0.put(R.id.btn_register, 21);
   }

   public ActivityRegisterBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 22, sIncludes, sViewsWithIds));
   }

   private ActivityRegisterBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (TextView)var3[21], (EditTextWithSouGouInput)var3[9], (EditTextWithSouGouInput)var3[7], (EditTextWithSouGouInput)var3[16], (EditTextWithSouGouInput)var3[20], (EditTextWithSouGouInput)var3[13], (ImageView)var3[2], (ImageView)var3[6], (ImageView)var3[15], (ImageView)var3[19], (ImageView)var3[12], (LinearLayout)var3[3], (LinearLayout)var3[4], (LinearLayout)var3[1], (RelativeLayout)var3[8], (RelativeLayout)var3[5], (RelativeLayout)var3[14], (RelativeLayout)var3[18], (RelativeLayout)var3[11], (ScrollView)var3[0], (TextView)var3[10], (TextView)var3[17]);
      this.mDirtyFlags = -1L;
      this.scrollView.setTag((Object)null);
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
