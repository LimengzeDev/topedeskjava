package com.tpln.msgpush.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.msgpush.R;

public class MsgPushDialogDisturbAddEditBindingImpl extends MsgPushDialogDisturbAddEditBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final ConstraintLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(R.id.tv_title, 1);
      var0.put(R.id.iv_close, 2);
      var0.put(R.id.cl_repeat, 3);
      var0.put(R.id.tv_repeat_title, 4);
      var0.put(R.id.tv_repeat_content, 5);
      var0.put(R.id.cl_start, 6);
      var0.put(R.id.tv_start_title, 7);
      var0.put(R.id.tv_start_content, 8);
      var0.put(R.id.cl_end, 9);
      var0.put(R.id.tv_end_title, 10);
      var0.put(R.id.tv_end_content, 11);
      var0.put(R.id.btn_delete, 12);
      var0.put(R.id.btn_commit, 13);
   }

   public MsgPushDialogDisturbAddEditBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 14, sIncludes, sViewsWithIds));
   }

   private MsgPushDialogDisturbAddEditBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (Button)var3[13], (Button)var3[12], (ConstraintLayout)var3[9], (ConstraintLayout)var3[3], (ConstraintLayout)var3[6], (ImageView)var3[2], (TextView)var3[11], (TextView)var3[10], (TextView)var3[5], (TextView)var3[4], (TextView)var3[8], (TextView)var3[7], (TextView)var3[1]);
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
