package com.tpln.clauncher.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.tabs.TabLayout;

public class FragmentApplicationBindingImpl extends FragmentApplicationBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final ConstraintLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(2131296421, 1);
      var0.put(2131296666, 2);
      var0.put(2131296667, 3);
      var0.put(2131297635, 4);
      var0.put(2131296423, 5);
      var0.put(2131296424, 6);
      var0.put(2131296700, 7);
      var0.put(2131296701, 8);
      var0.put(2131296607, 9);
      var0.put(2131297363, 10);
      var0.put(2131296792, 11);
      var0.put(2131296463, 12);
      var0.put(2131296504, 13);
      var0.put(2131297088, 14);
      var0.put(2131296628, 15);
      var0.put(2131296630, 16);
      var0.put(2131296629, 17);
      var0.put(2131296631, 18);
      var0.put(2131296632, 19);
      var0.put(2131297410, 20);
      var0.put(2131296728, 21);
      var0.put(2131296727, 22);
      var0.put(2131296848, 23);
      var0.put(2131297719, 24);
      var0.put(2131297414, 25);
      var0.put(2131297697, 26);
      var0.put(2131297646, 27);
      var0.put(2131297647, 28);
      var0.put(2131296730, 29);
      var0.put(2131297689, 30);
      var0.put(2131296850, 31);
      var0.put(2131296720, 32);
      var0.put(2131297403, 33);
      var0.put(2131296845, 34);
      var0.put(2131296719, 35);
      var0.put(2131297404, 36);
      var0.put(2131297188, 37);
      var0.put(2131297688, 38);
      var0.put(2131296748, 39);
      var0.put(2131297441, 40);
      var0.put(2131296747, 41);
      var0.put(2131296846, 42);
      var0.put(2131297442, 43);
      var0.put(2131297189, 44);
      var0.put(2131296851, 45);
      var0.put(2131297545, 46);
      var0.put(2131297281, 47);
      var0.put(2131297095, 48);
   }

   public FragmentApplicationBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 49, sIncludes, sViewsWithIds));
   }

   private FragmentApplicationBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (ConstraintLayout)var3[1], (ConstraintLayout)var3[5], (ImageView)var3[6], (ConstraintLayout)var3[12], (View)var3[13], (Group)var3[9], (Group)var3[15], (Group)var3[17], (Group)var3[16], (Group)var3[18], (Group)var3[19], (ImageView)var3[2], (ImageView)var3[3], (ImageView)var3[7], (ImageView)var3[8], (ImageView)var3[35], (ImageView)var3[32], (ImageView)var3[22], (ImageView)var3[21], (ImageView)var3[29], (ImageView)var3[41], (ImageView)var3[39], (ImageView)var3[11], (ImageView)var3[34], (ImageView)var3[42], (ImageView)var3[23], (ImageView)var3[31], (ImageView)var3[45], (RecyclerView)var3[14], (RecyclerView)var3[48], (SeekBar)var3[37], (SeekBar)var3[44], (TabLayout)var3[47], (TextView)var3[10], (TextView)var3[33], (TextView)var3[36], (TextView)var3[20], (TextView)var3[25], (TextView)var3[40], (TextView)var3[43], (TextView)var3[46], (TextView)var3[4], (TextView)var3[27], (TextView)var3[28], (View)var3[38], (View)var3[30], (View)var3[26], (View)var3[24]);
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
