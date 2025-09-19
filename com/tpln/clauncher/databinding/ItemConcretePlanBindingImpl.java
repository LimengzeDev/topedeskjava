package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.clauncher.bean.HistoryPlan;
import com.tpln.clauncher.bean.Icon;
import com.tpln.clauncher.bean.Plan;

public class ItemConcretePlanBindingImpl extends ItemConcretePlanBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(2131296786, 1);
      var0.put(2131296790, 2);
      var0.put(2131297525, 3);
   }

   public ItemConcretePlanBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 4, sIncludes, sViewsWithIds));
   }

   private ItemConcretePlanBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (ConstraintLayout)var3[0], (ImageView)var3[1], (ImageView)var3[2], (TextView)var3[3]);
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

   public void setBean(Plan var1) {
      this.mBean = var1;
   }

   public void setHistoryBean(HistoryPlan var1) {
      this.mHistoryBean = var1;
   }

   public void setIconBean(Icon var1) {
      this.mIconBean = var1;
   }

   public boolean setVariable(int var1, Object var2) {
      boolean var3;
      if (5 == var1) {
         this.setHistoryBean((HistoryPlan)var2);
      } else if (6 == var1) {
         this.setIconBean((Icon)var2);
      } else {
         if (2 != var1) {
            var3 = false;
            return var3;
         }

         this.setBean((Plan)var2);
      }

      var3 = true;
      return var3;
   }
}
