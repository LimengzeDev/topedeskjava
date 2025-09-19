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
import com.tpln.view.widget.EditTextWithSouGouInput;

public class FragmentSetPasswordBindingImpl extends FragmentSetPasswordBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final RelativeLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(R.id.ll_content, 1);
      var0.put(R.id.rl_login_username, 2);
      var0.put(R.id.iv_mobile, 3);
      var0.put(R.id.et_login_forget_psw_one, 4);
      var0.put(R.id.iv_login_forget_psw_one, 5);
      var0.put(R.id.tv_pws_tip, 6);
      var0.put(R.id.rl_login_username_re, 7);
      var0.put(R.id.iv_mobile_tag, 8);
      var0.put(R.id.et_login_forget_psw_two, 9);
      var0.put(R.id.iv_login_forget_psw_two, 10);
      var0.put(R.id.tv_pws_error, 11);
      var0.put(R.id.tv_login_set_psw_next, 12);
      var0.put(R.id.iv_desktop_close, 13);
   }

   public FragmentSetPasswordBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 14, sIncludes, sViewsWithIds));
   }

   private FragmentSetPasswordBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (EditTextWithSouGouInput)var3[4], (EditTextWithSouGouInput)var3[9], (ImageView)var3[13], (ImageView)var3[5], (ImageView)var3[10], (ImageView)var3[3], (ImageView)var3[8], (LinearLayout)var3[1], (RelativeLayout)var3[2], (RelativeLayout)var3[7], (TextView)var3[12], (TextView)var3[11], (TextView)var3[6]);
      this.mDirtyFlags = -1L;
      RelativeLayout var4 = (RelativeLayout)var3[0];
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
      return true;
   }
}
