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

public class ActivitySetPrimaryPwdBindingImpl extends ActivitySetPrimaryPwdBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(R.id.rl_title, 1);
      var0.put(R.id.iv_back, 2);
      var0.put(R.id.tv_title, 3);
      var0.put(R.id.v_line, 4);
      var0.put(R.id.ll_content, 5);
      var0.put(R.id.ll_content_bg, 6);
      var0.put(R.id.rl_pwd, 7);
      var0.put(R.id.iv_psw, 8);
      var0.put(R.id.iv_set_psw_clear_one, 9);
      var0.put(R.id.iv_login_see_psw_one, 10);
      var0.put(R.id.et_login_forget_psw_one, 11);
      var0.put(R.id.tv_des, 12);
      var0.put(R.id.rl_new_pwd, 13);
      var0.put(R.id.iv_psw_two, 14);
      var0.put(R.id.iv_login_see_psw_two, 15);
      var0.put(R.id.iv_set_psw_clear_two, 16);
      var0.put(R.id.et_login_forget_psw_two, 17);
      var0.put(R.id.tv_pws_tips, 18);
      var0.put(R.id.layout_control, 19);
      var0.put(R.id.tv_login_set_psw_cancel, 20);
      var0.put(R.id.tv_login_set_psw_next, 21);
   }

   public ActivitySetPrimaryPwdBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 22, sIncludes, sViewsWithIds));
   }

   private ActivitySetPrimaryPwdBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (EditTextWithSouGouInput)var3[11], (EditTextWithSouGouInput)var3[17], (ImageView)var3[2], (ImageView)var3[10], (ImageView)var3[15], (ImageView)var3[8], (ImageView)var3[14], (ImageView)var3[9], (ImageView)var3[16], (RelativeLayout)var3[19], (LinearLayout)var3[5], (LinearLayout)var3[6], (RelativeLayout)var3[0], (RelativeLayout)var3[13], (RelativeLayout)var3[7], (RelativeLayout)var3[1], (TextView)var3[12], (TextView)var3[20], (TextView)var3[21], (TextView)var3[18], (TextView)var3[3], (View)var3[4]);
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
