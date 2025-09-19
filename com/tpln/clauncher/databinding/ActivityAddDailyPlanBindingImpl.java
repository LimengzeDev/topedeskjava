package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;

public class ActivityAddDailyPlanBindingImpl extends ActivityAddDailyPlanBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final ConstraintLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(2131296712, 4);
      var0.put(2131296819, 5);
      var0.put(2131297563, 6);
      var0.put(2131296751, 7);
      var0.put(2131297720, 8);
      var0.put(2131297433, 9);
      var0.put(2131296597, 10);
      var0.put(2131297514, 11);
      var0.put(2131297697, 12);
      var0.put(2131297513, 13);
      var0.put(2131297593, 14);
      var0.put(2131296659, 15);
      var0.put(2131296557, 16);
      var0.put(2131297614, 17);
      var0.put(2131297703, 18);
      var0.put(2131297704, 19);
      var0.put(2131297584, 20);
      var0.put(2131296812, 21);
      var0.put(2131297460, 22);
      var0.put(2131297511, 23);
      var0.put(2131296780, 24);
      var0.put(2131297372, 25);
      var0.put(2131296705, 26);
      var0.put(2131297678, 27);
      var0.put(2131297375, 28);
      var0.put(2131296704, 29);
      var0.put(2131297376, 30);
      var0.put(2131297373, 31);
      var0.put(2131296703, 32);
      var0.put(2131297374, 33);
      var0.put(2131296595, 34);
   }

   public ActivityAddDailyPlanBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 35, sIncludes, sViewsWithIds));
   }

   private ActivityAddDailyPlanBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (EditText)var3[16], (Group)var3[34], (Group)var3[10], (TextView)var3[15], (ImageView)var3[32], (ImageView)var3[29], (ImageView)var3[26], (ImageView)var3[4], (ImageView)var3[3], (ImageView)var3[7], (ImageView)var3[24], (ImageView)var3[21], (ImageView)var3[5], (ImageView)var3[2], (TextView)var3[25], (TextView)var3[31], (TextView)var3[33], (TextView)var3[28], (TextView)var3[30], (TextView)var3[9], (TextView)var3[22], (TextView)var3[23], (TextView)var3[13], (TextView)var3[11], (TextView)var3[6], (TextView)var3[20], (TextView)var3[14], (TextView)var3[17], (TextView)var3[1], (View)var3[27], (View)var3[12], (View)var3[18], (View)var3[19], (View)var3[8]);
      this.mDirtyFlags = -1L;
      this.ivEditSure.setTag((Object)null);
      this.ivSure.setTag((Object)null);
      ConstraintLayout var4 = (ConstraintLayout)var3[0];
      this.mboundView0 = var4;
      var4.setTag((Object)null);
      this.tvTitle.setTag((Object)null);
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

   public void setFrom(Integer param1) {
      // $FF: Couldn't be decompiled
   }

   public boolean setVariable(int var1, Object var2) {
      boolean var3;
      if (4 == var1) {
         this.setFrom((Integer)var2);
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }
}
