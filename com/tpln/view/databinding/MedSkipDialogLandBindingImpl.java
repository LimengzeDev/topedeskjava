package com.tpln.view.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.airbnb.lottie.LottieAnimationView;
import com.tpln.view.R;

public class MedSkipDialogLandBindingImpl extends MedSkipDialogLandBinding {
   private static final ViewDataBinding.IncludedLayouts sIncludes;
   private static final SparseIntArray sViewsWithIds;
   private long mDirtyFlags;
   private final LinearLayout mboundView0;

   static {
      SparseIntArray var0 = new SparseIntArray();
      sViewsWithIds = var0;
      var0.put(R.id.waveHandLottie1, 1);
      var0.put(R.id.waveHandLottie2, 2);
      var0.put(R.id.waveHandLottie3, 3);
      var0.put(R.id.iv_dialog_bg, 4);
      var0.put(R.id.tvTitle, 5);
      var0.put(R.id.rlBottomBtns, 6);
      var0.put(R.id.ivSingleSkip, 7);
      var0.put(R.id.ivSkipAll, 8);
      var0.put(R.id.ivContinue, 9);
      var0.put(R.id.llSingleSkipTip, 10);
      var0.put(R.id.tvSingleSkip, 11);
      var0.put(R.id.ivSingleSkipNext, 12);
      var0.put(R.id.llSingleSkipTipLottie, 13);
      var0.put(R.id.llSkipAllTip, 14);
      var0.put(R.id.tvSkipAll, 15);
      var0.put(R.id.ivSkipAllNext, 16);
      var0.put(R.id.llSkipAllTipLottie, 17);
      var0.put(R.id.llContinueTip, 18);
      var0.put(R.id.tvContinue, 19);
      var0.put(R.id.ivContinueNext, 20);
      var0.put(R.id.llContinueTipLottie, 21);
   }

   public MedSkipDialogLandBindingImpl(DataBindingComponent var1, View var2) {
      this(var1, var2, mapBindings(var1, var2, 22, sIncludes, sViewsWithIds));
   }

   private MedSkipDialogLandBindingImpl(DataBindingComponent var1, View var2, Object[] var3) {
      super(var1, var2, 0, (ImageView)var3[9], (ImageView)var3[20], (ImageView)var3[4], (ImageView)var3[7], (ImageView)var3[12], (ImageView)var3[8], (ImageView)var3[16], (RelativeLayout)var3[18], (LottieAnimationView)var3[21], (RelativeLayout)var3[10], (LottieAnimationView)var3[13], (RelativeLayout)var3[14], (LottieAnimationView)var3[17], (RelativeLayout)var3[6], (TextView)var3[19], (TextView)var3[11], (TextView)var3[15], (TextView)var3[5], (LottieAnimationView)var3[1], (LottieAnimationView)var3[2], (LottieAnimationView)var3[3]);
      this.mDirtyFlags = -1L;
      LinearLayout var4 = (LinearLayout)var3[0];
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
