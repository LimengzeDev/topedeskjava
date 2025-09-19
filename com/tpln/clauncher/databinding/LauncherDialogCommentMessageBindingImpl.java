package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;

public class LauncherDialogCommentMessageBindingImpl extends LauncherDialogCommentMessageBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final ConstraintLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(2131296610, 1);
      var0.put(2131296611, 2);
      var0.put(2131297815, 3);
      var0.put(2131297698, 4);
      var0.put(2131297622, 5);
      var0.put(2131297699, 6);
      var0.put(2131297498, 7);
      var0.put(2131296754, 8);
      var0.put(2131297625, 9);
      var0.put(2131296721, 10);
      var0.put(2131297697, 11);
      var0.put(2131297529, 12);
      var0.put(2131297495, 13);
      var0.put(2131297646, 14);
      var0.put(2131297651, 15);
      var0.put(2131297644, 16);
      var0.put(2131297652, 17);
      var0.put(2131297485, 18);
   }

   public LauncherDialogCommentMessageBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 19, sIncludes, sViewsWithIds));
   }

   private LauncherDialogCommentMessageBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (Group)var3[1], (Group)var3[2], (ImageView)var3[10], (ImageView)var3[8], (TextView)var3[18], (TextView)var3[13], (TextView)var3[7], (TextView)var3[12], (TextView)var3[5], (TextView)var3[9], (TextView)var3[16], (TextView)var3[14], (TextView)var3[15], (TextView)var3[17], (View)var3[11], (View)var3[4], (View)var3[6], (XRecyclerView)var3[3]);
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
