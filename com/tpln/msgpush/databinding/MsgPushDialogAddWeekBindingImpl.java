package com.tpln.msgpush.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.msgpush.R;

public class MsgPushDialogAddWeekBindingImpl extends MsgPushDialogAddWeekBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final ConstraintLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(R.id.tv_title, 1);
      var0.put(R.id.iv_close, 2);
      var0.put(R.id.cl_week1, 3);
      var0.put(R.id.tv_week_title1, 4);
      var0.put(R.id.cb_week_1, 5);
      var0.put(R.id.cl_week2, 6);
      var0.put(R.id.tv_week_title2, 7);
      var0.put(R.id.cb_week_2, 8);
      var0.put(R.id.cl_week3, 9);
      var0.put(R.id.tv_week_title3, 10);
      var0.put(R.id.cb_week_3, 11);
      var0.put(R.id.cl_week4, 12);
      var0.put(R.id.tv_week_title4, 13);
      var0.put(R.id.cb_week_4, 14);
      var0.put(R.id.cl_week5, 15);
      var0.put(R.id.tv_week_title5, 16);
      var0.put(R.id.cb_week_5, 17);
      var0.put(R.id.cl_week6, 18);
      var0.put(R.id.tv_week_title6, 19);
      var0.put(R.id.cb_week_6, 20);
      var0.put(R.id.cl_week7, 21);
      var0.put(R.id.tv_week_title7, 22);
      var0.put(R.id.cb_week_7, 23);
      var0.put(R.id.btn_commit, 24);
   }

   public MsgPushDialogAddWeekBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 25, sIncludes, sViewsWithIds));
   }

   private MsgPushDialogAddWeekBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (Button)var3[24], (CheckBox)var3[5], (CheckBox)var3[8], (CheckBox)var3[11], (CheckBox)var3[14], (CheckBox)var3[17], (CheckBox)var3[20], (CheckBox)var3[23], (ConstraintLayout)var3[3], (ConstraintLayout)var3[6], (ConstraintLayout)var3[9], (ConstraintLayout)var3[12], (ConstraintLayout)var3[15], (ConstraintLayout)var3[18], (ConstraintLayout)var3[21], (ImageView)var3[2], (TextView)var3[1], (TextView)var3[4], (TextView)var3[7], (TextView)var3[10], (TextView)var3[13], (TextView)var3[16], (TextView)var3[19], (TextView)var3[22]);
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
