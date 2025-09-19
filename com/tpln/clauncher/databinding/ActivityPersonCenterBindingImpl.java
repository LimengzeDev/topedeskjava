package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.clauncher.viewmodel.PersonCenterViewModel;

public class ActivityPersonCenterBindingImpl extends ActivityPersonCenterBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(2131297333, 1);
      var0.put(2131297355, 2);
      var0.put(2131297383, 3);
      var0.put(2131297587, 4);
      var0.put(2131297370, 5);
      var0.put(2131297451, 6);
      var0.put(2131296666, 7);
      var0.put(2131296359, 8);
      var0.put(2131297357, 9);
      var0.put(2131297676, 10);
      var0.put(2131297742, 11);
      var0.put(2131297359, 12);
      var0.put(2131297677, 13);
      var0.put(2131297467, 14);
      var0.put(2131297695, 15);
      var0.put(2131297535, 16);
      var0.put(2131297746, 17);
      var0.put(2131297448, 18);
      var0.put(2131297745, 19);
      var0.put(2131296902, 20);
      var0.put(2131297407, 21);
      var0.put(2131297406, 22);
      var0.put(2131297743, 23);
      var0.put(2131297413, 24);
      var0.put(2131297744, 25);
      var0.put(2131297356, 26);
      var0.put(2131297612, 27);
      var0.put(2131297611, 28);
      var0.put(2131297465, 29);
      var0.put(2131297230, 30);
   }

   public ActivityPersonCenterBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 31, sIncludes, sViewsWithIds));
   }

   private ActivityPersonCenterBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (FrameLayout)var3[8], (ImageView)var3[7], (LinearLayoutCompat)var3[20], (ConstraintLayout)var3[0], (FrameLayout)var3[30], (FrameLayout)var3[1], (TextView)var3[26], (TextView)var3[9], (TextView)var3[12], (TextView)var3[5], (TextView)var3[3], (TextView)var3[22], (TextView)var3[21], (TextView)var3[24], (TextView)var3[18], (TextView)var3[6], (TextView)var3[29], (TextView)var3[14], (TextView)var3[16], (TextView)var3[4], (TextView)var3[28], (View)var3[27], (TextView)var3[2], (View)var3[10], (View)var3[13], (View)var3[15], (View)var3[11], (View)var3[23], (View)var3[25], (View)var3[19], (View)var3[17]);
      this.mDirtyFlags = -1L;
      this.rootCl.setTag((Object)null);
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
      boolean var3;
      if (16 == var1) {
         this.setViewModel((PersonCenterViewModel)var2);
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public void setViewModel(PersonCenterViewModel var1) {
      this.mViewModel = var1;
   }
}
