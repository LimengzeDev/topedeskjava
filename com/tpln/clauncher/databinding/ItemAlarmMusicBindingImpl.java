package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.clauncher.bean.AlarmTime;
import com.tpln.clauncher.bean.RingtoneDeleGate;

public class ItemAlarmMusicBindingImpl extends ItemAlarmMusicBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(2131297493, 1);
   }

   public ItemAlarmMusicBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 2, sIncludes, sViewsWithIds));
   }

   private ItemAlarmMusicBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (ConstraintLayout)var3[0], (TextView)var3[1]);
      this.mDirtyFlags = -1L;
      this.clPlan.setTag((Object)null);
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

   public void setAlarmBean(AlarmTime var1) {
      this.mAlarmBean = var1;
   }

   public void setRingtoneBean(RingtoneDeleGate var1) {
      this.mRingtoneBean = var1;
   }

   public boolean setVariable(int var1, Object var2) {
      boolean var3 = true;
      if (14 == var1) {
         this.setRingtoneBean((RingtoneDeleGate)var2);
      } else if (1 == var1) {
         this.setAlarmBean((AlarmTime)var2);
      } else {
         var3 = false;
      }

      return var3;
   }
}
