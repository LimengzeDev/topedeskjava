package com.tpln.desktop_login.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;
import com.tpln.view.widget.EditTextWithSouGouInput;

public class ActivityUnbindingMacBindingImpl extends ActivityUnbindingMacBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final ConstraintLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(R.id.iv_back, 1);
      var0.put(R.id.tv_title, 2);
      var0.put(R.id.v_header_info_bg, 3);
      var0.put(R.id.tv_mac, 4);
      var0.put(R.id.tv_mac_value, 5);
      var0.put(R.id.v_header_info_line, 6);
      var0.put(R.id.tv_school, 7);
      var0.put(R.id.tv_school_name, 8);
      var0.put(R.id.v_user_info_bg, 9);
      var0.put(R.id.v_phone_bg, 10);
      var0.put(R.id.et_phone_number, 11);
      var0.put(R.id.iv_phone_number, 12);
      var0.put(R.id.v_password_bg, 13);
      var0.put(R.id.et_password, 14);
      var0.put(R.id.iv_password, 15);
      var0.put(R.id.iv_password_states, 16);
      var0.put(R.id.iv_no_bing_mac, 17);
      var0.put(R.id.tv_no_bing_mac_tip, 18);
      var0.put(R.id.group_un_bing_mac, 19);
      var0.put(R.id.group_no_bing_mac, 20);
      var0.put(R.id.tv_un_bing_mac_btn, 21);
   }

   public ActivityUnbindingMacBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 22, sIncludes, sViewsWithIds));
   }

   private ActivityUnbindingMacBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (EditTextWithSouGouInput)var3[14], (EditTextWithSouGouInput)var3[11], (Group)var3[20], (Group)var3[19], (AppCompatImageView)var3[1], (AppCompatImageView)var3[17], (AppCompatImageView)var3[15], (AppCompatImageView)var3[16], (AppCompatImageView)var3[12], (AppCompatTextView)var3[4], (AppCompatTextView)var3[5], (AppCompatTextView)var3[18], (AppCompatTextView)var3[7], (AppCompatTextView)var3[8], (AppCompatTextView)var3[2], (AppCompatTextView)var3[21], (View)var3[3], (View)var3[6], (View)var3[13], (View)var3[10], (View)var3[9]);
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

   public boolean setVariable(int var1, Object var2) {
      return true;
   }
}
