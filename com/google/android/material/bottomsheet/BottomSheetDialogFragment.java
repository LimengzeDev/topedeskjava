package com.google.android.material.bottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatDialogFragment;

public class BottomSheetDialogFragment extends AppCompatDialogFragment {
   private boolean waitingForDismissAllowingStateLoss;

   private void dismissAfterAnimation() {
      if (this.waitingForDismissAllowingStateLoss) {
         super.dismissAllowingStateLoss();
      } else {
         super.dismiss();
      }

   }

   private void dismissWithAnimation(BottomSheetBehavior<?> var1, boolean var2) {
      this.waitingForDismissAllowingStateLoss = var2;
      if (var1.getState() == 5) {
         this.dismissAfterAnimation();
      } else {
         if (this.getDialog() instanceof BottomSheetDialog) {
            ((BottomSheetDialog)this.getDialog()).removeDefaultCallback();
         }

         var1.addBottomSheetCallback(new BottomSheetDismissCallback(this));
         var1.setState(5);
      }

   }

   private boolean tryDismissWithAnimation(boolean var1) {
      Dialog var2 = this.getDialog();
      if (var2 instanceof BottomSheetDialog) {
         BottomSheetDialog var3 = (BottomSheetDialog)var2;
         BottomSheetBehavior var4 = var3.getBehavior();
         if (var4.isHideable() && var3.getDismissWithAnimation()) {
            this.dismissWithAnimation(var4, var1);
            return true;
         }
      }

      return false;
   }

   public void dismiss() {
      if (!this.tryDismissWithAnimation(false)) {
         super.dismiss();
      }

   }

   public void dismissAllowingStateLoss() {
      if (!this.tryDismissWithAnimation(true)) {
         super.dismissAllowingStateLoss();
      }

   }

   public Dialog onCreateDialog(Bundle var1) {
      return new BottomSheetDialog(this.getContext(), this.getTheme());
   }

   private class BottomSheetDismissCallback extends BottomSheetBehavior.BottomSheetCallback {
      final BottomSheetDialogFragment this$0;

      private BottomSheetDismissCallback(BottomSheetDialogFragment var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      BottomSheetDismissCallback(BottomSheetDialogFragment var1, Object var2) {
         this(var1);
      }

      public void onSlide(View var1, float var2) {
      }

      public void onStateChanged(View var1, int var2) {
         if (var2 == 5) {
            this.this$0.dismissAfterAnimation();
         }

      }
   }
}
