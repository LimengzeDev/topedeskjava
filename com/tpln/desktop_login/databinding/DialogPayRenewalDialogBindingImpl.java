package com.tpln.desktop_login.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.desktop_login.R;

public class DialogPayRenewalDialogBindingImpl extends DialogPayRenewalDialogBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(R.id.tv_title, 1);
      var0.put(R.id.tv_content, 2);
      var0.put(R.id.tv_left_btn, 3);
      var0.put(R.id.tv_right_btn, 4);
      var0.put(R.id.tv_tip, 5);
      var0.put(R.id.group_expire_content, 6);
      var0.put(R.id.iv_qr_code, 7);
      var0.put(R.id.tv_qr_code_content, 8);
      var0.put(R.id.tv_qr_btn, 9);
      var0.put(R.id.group_qr_code_content, 10);
   }

   public DialogPayRenewalDialogBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 11, sIncludes, sViewsWithIds));
   }

   private DialogPayRenewalDialogBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (ConstraintLayout)var3[0], (Group)var3[6], (Group)var3[10], (ImageView)var3[7], (TextView)var3[2], (TextView)var3[3], (TextView)var3[9], (TextView)var3[8], (TextView)var3[4], (TextView)var3[5], (TextView)var3[1]);
      this.mDirtyFlags = -1L;
      this.clContent.setTag((Object)null);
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
