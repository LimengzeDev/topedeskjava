package com.tpln.view.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Chronometer;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.view.BR;
import com.tpln.view.R;
import com.tpln.view.widget.note.WaveView;

public class UserLetterFragmentRecordingBindingImpl extends UserLetterFragmentRecordingBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private OnClickListenerImpl mListenerOnClickAndroidViewViewOnClickListener;
   private final RelativeLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(R.id.wave_view, 4);
      var0.put(R.id.chronometer, 5);
   }

   public UserLetterFragmentRecordingBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 6, sIncludes, sViewsWithIds));
   }

   private UserLetterFragmentRecordingBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (Chronometer)var3[5], (ImageView)var3[1], (TextView)var3[3], (TextView)var3[2], (WaveView)var3[4]);
      this.mDirtyFlags = -1L;
      this.ivRecordingControl.setTag((Object)null);
      RelativeLayout var4 = (RelativeLayout)var3[0];
      this.mboundView0 = var4;
      var4.setTag((Object)null);
      this.tvRecordingOver.setTag((Object)null);
      this.tvRecordingRetry.setTag((Object)null);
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

   public void setListener(View.OnClickListener param1) {
      // $FF: Couldn't be decompiled
   }

   public boolean setVariable(int var1, Object var2) {
      boolean var3;
      if (BR.listener == var1) {
         this.setListener((View.OnClickListener)var2);
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public static class OnClickListenerImpl implements View.OnClickListener {
      private View.OnClickListener value;

      public void onClick(View var1) {
         this.value.onClick(var1);
         SensorsDataAutoTrackHelper.trackViewOnClick(var1);
      }

      public OnClickListenerImpl setValue(View.OnClickListener var1) {
         this.value = var1;
         OnClickListenerImpl var2;
         if (var1 == null) {
            var2 = null;
         } else {
            var2 = this;
         }

         return var2;
      }
   }
}
