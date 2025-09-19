package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;

public class DialogSelectRepeatBindingImpl extends DialogSelectRepeatBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final ConstraintLayout mboundView0;

   static {
      ViewDataBinding.IncludedLayouts var0 = new ViewDataBinding.IncludedLayouts(8);
      sIncludes = var0;
      var0.setIncludes(0, new String[]{"layout_dialog_title"}, new int[]{1}, new int[]{2131493085});
      SparseIntArray var1 = new SparseIntArray();
      sViewsWithIds = var1;
      var1.put(2131297697, 2);
      var1.put(2131297500, 3);
      var1.put(2131297559, 4);
      var1.put(2131297562, 5);
      var1.put(2131297679, 6);
      var1.put(2131297161, 7);
   }

   public DialogSelectRepeatBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 8, sIncludes, sViewsWithIds));
   }

   private DialogSelectRepeatBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 1, (LayoutDialogTitleBinding)var3[1], (RecyclerView)var3[7], (TextView)var3[3], (TextView)var3[4], (TextView)var3[5], (View)var3[6], (View)var3[2]);
      this.mDirtyFlags = -1L;
      this.setContainedBinding(this.lTitle);
      ConstraintLayout var4 = (ConstraintLayout)var3[0];
      this.mboundView0 = var4;
      var4.setTag((Object)null);
      this.setRootTag(var2);
      this.invalidateAll();
   }

   private boolean onChangeLTitle(LayoutDialogTitleBinding param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   protected void executeBindings() {
      // $FF: Couldn't be decompiled
   }

   public boolean hasPendingBindings() {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label153: {
         try {
            if (this.mDirtyFlags != 0L) {
               return true;
            }
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label153;
         }

         try {
            ;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            break label153;
         }

         if (this.lTitle.hasPendingBindings()) {
            return true;
         }

         return false;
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
      return var1 != 0 ? false : this.onChangeLTitle((LayoutDialogTitleBinding)var2, var3);
   }

   public void setLifecycleOwner(LifecycleOwner var1) {
      super.setLifecycleOwner(var1);
      this.lTitle.setLifecycleOwner(var1);
   }

   public boolean setVariable(int var1, Object var2) {
      return true;
   }
}
