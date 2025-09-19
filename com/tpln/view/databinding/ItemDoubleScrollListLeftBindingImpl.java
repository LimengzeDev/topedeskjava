package com.tpln.view.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.view.BR;
import com.tpln.view.doublescrolllist.DoubleScrollListItemEntity;

public class ItemDoubleScrollListLeftBindingImpl extends ItemDoubleScrollListLeftBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final ConstraintLayout mboundView0;
   private final LinearLayout mboundView1;
   private final ImageView mboundView3;

   public ItemDoubleScrollListLeftBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 4, sIncludes, sViewsWithIds));
   }

   private ItemDoubleScrollListLeftBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (TextView)var3[2]);
      this.mDirtyFlags = -1L;
      ConstraintLayout var4 = (ConstraintLayout)var3[0];
      this.mboundView0 = var4;
      var4.setTag((Object)null);
      LinearLayout var5 = (LinearLayout)var3[1];
      this.mboundView1 = var5;
      var5.setTag((Object)null);
      ImageView var6 = (ImageView)var3[3];
      this.mboundView3 = var6;
      var6.setTag((Object)null);
      this.tvItemDoubleScrollListLeft.setTag((Object)null);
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

   public void setItemDoubleScrollListLeft(DoubleScrollListItemEntity param1) {
      // $FF: Couldn't be decompiled
   }

   public boolean setVariable(int var1, Object var2) {
      boolean var3;
      if (BR.itemDoubleScrollListLeft == var1) {
         this.setItemDoubleScrollListLeft((DoubleScrollListItemEntity)var2);
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }
}
