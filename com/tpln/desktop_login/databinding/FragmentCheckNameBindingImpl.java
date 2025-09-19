package com.tpln.desktop_login.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;
import com.tpln.view.widget.EditTextWithSouGouInput;
import com.tpln.view.widget.iv.round.RoundImageView;

public class FragmentCheckNameBindingImpl extends FragmentCheckNameBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final RelativeLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(R.id.rl_content, 1);
      var0.put(R.id.tv_check_name_title, 2);
      var0.put(R.id.rl_login_username, 3);
      var0.put(R.id.iv_login_phone, 4);
      var0.put(R.id.et_login_forget_psw_check_name, 5);
      var0.put(R.id.iv_login_name_clear, 6);
      var0.put(R.id.tv_check_name_tips1, 7);
      var0.put(R.id.et_login_forget_psw_code, 8);
      var0.put(R.id.iv_code, 9);
      var0.put(R.id.tv_login_check_name_next, 10);
      var0.put(R.id.iv_desktop_close, 11);
   }

   public FragmentCheckNameBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 12, sIncludes, sViewsWithIds));
   }

   private FragmentCheckNameBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (EditTextWithSouGouInput)var3[5], (EditTextWithSouGouInput)var3[8], (RoundImageView)var3[9], (ImageView)var3[11], (ImageView)var3[6], (ImageView)var3[4], (RelativeLayout)var3[1], (RelativeLayout)var3[3], (TextView)var3[7], (TextView)var3[2], (TextView)var3[10]);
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
