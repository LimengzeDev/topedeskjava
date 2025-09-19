package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

public class FragmentPlanWeekBindingImpl extends FragmentPlanWeekBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final ConstraintLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(2131296621, 1);
      var0.put(2131296745, 2);
      var0.put(2131296746, 3);
      var0.put(2131296849, 4);
      var0.put(2131297650, 5);
      var0.put(2131296852, 6);
      var0.put(2131297648, 7);
      var0.put(2131296847, 8);
      var0.put(2131297653, 9);
      var0.put(2131296724, 10);
      var0.put(2131296726, 11);
      var0.put(2131297707, 12);
      var0.put(2131297748, 13);
      var0.put(2131297649, 14);
      var0.put(2131296791, 15);
      var0.put(2131297272, 16);
      var0.put(2131296831, 17);
      var0.put(2131297602, 18);
      var0.put(2131296829, 19);
      var0.put(2131296834, 20);
      var0.put(2131297604, 21);
      var0.put(2131296624, 22);
      var0.put(2131296832, 23);
      var0.put(2131297605, 24);
      var0.put(2131297166, 25);
      var0.put(2131297155, 26);
      var0.put(2131296622, 27);
      var0.put(2131296875, 28);
      var0.put(2131296836, 29);
      var0.put(2131297603, 30);
      var0.put(2131296830, 31);
      var0.put(2131296835, 32);
      var0.put(2131297606, 33);
      var0.put(2131297756, 34);
      var0.put(2131296625, 35);
      var0.put(2131296833, 36);
      var0.put(2131297607, 37);
      var0.put(2131297167, 38);
      var0.put(2131297156, 39);
      var0.put(2131297245, 40);
   }

   public FragmentPlanWeekBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 41, sIncludes, sViewsWithIds));
   }

   private FragmentPlanWeekBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (Group)var3[1], (Group)var3[27], (Group)var3[22], (Group)var3[35], (ImageView)var3[10], (ImageView)var3[11], (ImageView)var3[2], (ImageView)var3[3], (ImageView)var3[15], (ImageView)var3[19], (ImageView)var3[31], (ImageView)var3[17], (ImageView)var3[23], (ImageView)var3[36], (ImageView)var3[20], (ImageView)var3[32], (ImageView)var3[29], (ImageView)var3[8], (ImageView)var3[4], (ImageView)var3[6], (Layer)var3[28], (RecyclerView)var3[26], (RecyclerView)var3[39], (SeekBar)var3[25], (SeekBar)var3[38], (Space)var3[40], (NestedScrollView)var3[16], (TextView)var3[18], (TextView)var3[30], (TextView)var3[21], (TextView)var3[24], (TextView)var3[33], (TextView)var3[37], (TextView)var3[7], (TextView)var3[14], (TextView)var3[5], (TextView)var3[9], (View)var3[12], (View)var3[13], (View)var3[34]);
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
