package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

public class DialogPlantContentAdjustBindingImpl extends DialogPlantContentAdjustBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final ConstraintLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(2131297396, 1);
      var0.put(2131297625, 2);
      var0.put(2131297412, 3);
      var0.put(2131297719, 4);
      var0.put(2131297414, 5);
      var0.put(2131297696, 6);
      var0.put(2131297712, 7);
      var0.put(2131297582, 8);
      var0.put(2131297157, 9);
      var0.put(2131297633, 10);
      var0.put(2131297160, 11);
   }

   public DialogPlantContentAdjustBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 12, sIncludes, sViewsWithIds));
   }

   private DialogPlantContentAdjustBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (RecyclerView)var3[9], (RecyclerView)var3[11], (TextView)var3[1], (TextView)var3[3], (TextView)var3[5], (TextView)var3[8], (TextView)var3[2], (TextView)var3[10], (View)var3[6], (View)var3[7], (View)var3[4]);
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
