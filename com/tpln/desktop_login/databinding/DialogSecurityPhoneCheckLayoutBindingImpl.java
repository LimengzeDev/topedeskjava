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
import com.tpln.view.NoShareEditText;
import com.tpln.view.widget.iv.round.RoundImageView;

public class DialogSecurityPhoneCheckLayoutBindingImpl extends DialogSecurityPhoneCheckLayoutBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final RelativeLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(R.id.rl_content, 1);
      var0.put(R.id.des, 2);
      var0.put(R.id.title, 3);
      var0.put(R.id.et_login_security_code, 4);
      var0.put(R.id.iv_code, 5);
      var0.put(R.id.ll_phone, 6);
      var0.put(R.id.iv_register_name, 7);
      var0.put(R.id.et_login_security_phone_num, 8);
      var0.put(R.id.tv_check_phone_num_tips, 9);
      var0.put(R.id.et_login_security_phone_code, 10);
      var0.put(R.id.tv_get_code, 11);
      var0.put(R.id.cancel, 12);
      var0.put(R.id.iv_desktop_close, 13);
   }

   public DialogSecurityPhoneCheckLayoutBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 14, sIncludes, sViewsWithIds));
   }

   private DialogSecurityPhoneCheckLayoutBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (TextView)var3[12], (TextView)var3[2], (NoShareEditText)var3[4], (NoShareEditText)var3[10], (NoShareEditText)var3[8], (RoundImageView)var3[5], (ImageView)var3[13], (ImageView)var3[7], (LinearLayout)var3[6], (RelativeLayout)var3[1], (TextView)var3[3], (TextView)var3[9], (TextView)var3[11]);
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
