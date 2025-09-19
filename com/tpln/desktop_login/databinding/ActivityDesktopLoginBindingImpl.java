package com.tpln.desktop_login.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.opensource.svgaplayer.SVGAImageView;
import com.tpln.desktop_login.BR;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.viewmodel.LoginViewModel;
import com.tpln.view.widget.EditTextWithSouGouInput;

public class ActivityDesktopLoginBindingImpl extends ActivityDesktopLoginBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final ConstraintLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(R.id.rl_skipLogin, 1);
      var0.put(R.id.svg_main_bg, 2);
      var0.put(R.id.tv_logo_text, 3);
      var0.put(R.id.tv_insure, 4);
      var0.put(R.id.tv_version, 5);
      var0.put(R.id.contact_us, 6);
      var0.put(R.id.iv_customer, 7);
      var0.put(R.id.tv_customer, 8);
      var0.put(R.id.rl_login, 9);
      var0.put(R.id.rl_login_username, 10);
      var0.put(R.id.iv_login_name, 11);
      var0.put(R.id.et_login_username, 12);
      var0.put(R.id.ll_clear, 13);
      var0.put(R.id.iv_login_name_clear, 14);
      var0.put(R.id.iv_down, 15);
      var0.put(R.id.rl_login_psw, 16);
      var0.put(R.id.iv_login_psw, 17);
      var0.put(R.id.et_login_psw, 18);
      var0.put(R.id.iv_login_psw_clear, 19);
      var0.put(R.id.iv_psw_visible, 20);
      var0.put(R.id.rl_netsetting, 21);
      var0.put(R.id.iv_login_net_setting, 22);
      var0.put(R.id.tv_login_net_setting, 23);
      var0.put(R.id.tv_login_net_check, 24);
      var0.put(R.id.tv_login_forgetPsw, 25);
      var0.put(R.id.btn_login, 26);
   }

   public ActivityDesktopLoginBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 27, sIncludes, sViewsWithIds));
   }

   private ActivityDesktopLoginBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (TextView)var3[26], (LinearLayout)var3[6], (EditTextWithSouGouInput)var3[18], (EditTextWithSouGouInput)var3[12], (ImageView)var3[7], (ImageView)var3[15], (ImageView)var3[11], (ImageView)var3[14], (ImageView)var3[22], (ImageView)var3[17], (ImageView)var3[19], (ImageView)var3[20], (LinearLayoutCompat)var3[13], (RelativeLayout)var3[9], (RelativeLayout)var3[16], (RelativeLayout)var3[10], (RelativeLayout)var3[21], (RelativeLayout)var3[1], (SVGAImageView)var3[2], (TextView)var3[8], (TextView)var3[4], (TextView)var3[25], (TextView)var3[24], (TextView)var3[23], (TextView)var3[3], (TextView)var3[5]);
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

   public void setLoginViewModel(LoginViewModel var1) {
      this.mLoginViewModel = var1;
   }

   public boolean setVariable(int var1, Object var2) {
      boolean var3;
      if (BR.loginViewModel == var1) {
         this.setLoginViewModel((LoginViewModel)var2);
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }
}
