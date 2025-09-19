package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;

public class ActivityAddReadingWeekPlanBindingImpl extends ActivityAddReadingWeekPlanBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final ConstraintLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(2131296712, 1);
      var0.put(2131297625, 2);
      var0.put(2131296837, 3);
      var0.put(2131296927, 4);
      var0.put(2131297499, 5);
      var0.put(2131296420, 6);
      var0.put(2131297751, 7);
      var0.put(2131297444, 8);
      var0.put(2131296749, 9);
      var0.put(2131297446, 10);
      var0.put(2131297447, 11);
      var0.put(2131296540, 12);
      var0.put(2131297752, 13);
      var0.put(2131297386, 14);
      var0.put(2131296799, 15);
      var0.put(2131297548, 16);
      var0.put(2131297618, 17);
      var0.put(2131297619, 18);
      var0.put(2131297620, 19);
      var0.put(2131297549, 20);
      var0.put(2131296560, 21);
      var0.put(2131297550, 22);
      var0.put(2131296559, 23);
      var0.put(2131296798, 24);
      var0.put(2131297546, 25);
      var0.put(2131297547, 26);
      var0.put(2131296558, 27);
      var0.put(2131296776, 28);
      var0.put(2131297502, 29);
      var0.put(2131297503, 30);
      var0.put(2131296553, 31);
   }

   public ActivityAddReadingWeekPlanBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 32, sIncludes, sViewsWithIds));
   }

   private ActivityAddReadingWeekPlanBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (ConstraintLayout)var3[6], (EditText)var3[12], (EditText)var3[31], (EditText)var3[27], (EditText)var3[23], (EditText)var3[21], (ImageView)var3[1], (ImageView)var3[9], (ImageView)var3[28], (ImageView)var3[24], (ImageView)var3[15], (ImageView)var3[3], (LinearLayout)var3[4], (TextView)var3[14], (TextView)var3[8], (TextView)var3[10], (TextView)var3[11], (TextView)var3[5], (TextView)var3[29], (TextView)var3[30], (TextView)var3[25], (TextView)var3[26], (TextView)var3[16], (TextView)var3[20], (TextView)var3[22], (TextView)var3[17], (TextView)var3[18], (TextView)var3[19], (TextView)var3[2], (View)var3[7], (View)var3[13]);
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
