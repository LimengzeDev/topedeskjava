package com.sensorsdata.analytics.android.sdk.visual.view;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Toast;
import com.sensorsdata.analytics.android.sdk.R;
import com.sensorsdata.analytics.android.sdk.SALog;

public class PairingCodeEditDialog extends Dialog {
   private static final String TAG = "SA.PairingCodeEditDialog";
   private Context mContext;

   public PairingCodeEditDialog(Context var1) {
      super(var1);
      this.mContext = var1;
   }

   private int dip2px(Context var1, float var2) {
      return (int)(var2 * var1.getResources().getDisplayMetrics().density + 0.5F);
   }

   private boolean isActivityFinishingOrDestroyed(Context var1) {
      Activity var2 = (Activity)var1;
      if (var2.isFinishing()) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Activity is finish,name=");
         var3.append(var2.getClass().getName());
         SALog.i("SA.PairingCodeEditDialog", var3.toString());
         return true;
      } else {
         return VERSION.SDK_INT >= 17 ? var2.isDestroyed() : false;
      }
   }

   private boolean isLiving() {
      Context var1 = this.mContext;
      if (var1 == null) {
         return false;
      } else {
         return !(var1 instanceof Activity) || !this.isActivityFinishingOrDestroyed(var1);
      }
   }

   public void dismiss() {
      if (Looper.myLooper() != Looper.getMainLooper()) {
         Context var1 = this.mContext;
         if (var1 instanceof Activity && this.isActivityFinishingOrDestroyed(var1)) {
            SALog.i("SA.PairingCodeEditDialog", "Activity is finish");
            return;
         }
      }

      if (this.isShowing()) {
         try {
            SALog.i("SA.PairingCodeEditDialog", "isShowing() == true, dismiss");
            super.dismiss();
         } catch (IllegalArgumentException var2) {
            SALog.printStackTrace(var2);
         }
      }

   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.setContentView(R.layout.sensors_analytics_verification_code);
      Window var3 = this.getWindow();
      if (var3 != null) {
         WindowManager.LayoutParams var2 = var3.getAttributes();
         var2.width = this.dip2px(this.getContext(), 350.0F);
         var3.setAttributes(var2);
         GradientDrawable var5 = new GradientDrawable();
         var5.setShape(0);
         var5.setColor(-1);
         var5.setCornerRadius((float)this.dip2px(this.getContext(), 7.0F));
         var3.setBackgroundDrawable(var5);
         var3.setSoftInputMode(4);
      }

      PairingCodeEditText var4 = (PairingCodeEditText)this.findViewById(R.id.sensors_analytics_pairing_code);
      var4.setOnPairingCodeChangedListener(new IPairingCodeInterface.OnPairingCodeChangedListener(this, var4) {
         final PairingCodeEditDialog this$0;
         final PairingCodeEditText val$pairingCodeEditText;

         {
            this.this$0 = var1;
            this.val$pairingCodeEditText = var2;
         }

         public void onInputCompleted(CharSequence var1) {
            if (TextUtils.isEmpty(var1)) {
               SALog.i("SA.PairingCodeEditDialog", "onCreate | dialog input content is null and return");
            } else {
               (new PairingCodeRequestHelper()).verifyPairingCodeRequest(this.this$0.mContext, var1.toString(), new PairingCodeRequestHelper.IApiCallback(this) {
                  final <undefinedtype> this$1;

                  {
                     this.this$1 = var1;
                  }

                  public void onFailure(String var1) {
                     this.this$1.val$pairingCodeEditText.clearText();
                     if (!TextUtils.isEmpty(var1)) {
                        Toast.makeText(this.this$1.this$0.mContext, var1, 1).show();
                     }

                  }

                  public void onSuccess() {
                     this.this$1.val$pairingCodeEditText.postDelayed(new Runnable(this) {
                        final <undefinedtype> this$2;

                        {
                           this.this$2 = var1;
                        }

                        public void run() {
                           this.this$2.this$1.val$pairingCodeEditText.hiddenKeyBord();
                           this.this$2.this$1.this$0.dismiss();
                        }
                     }, 300L);
                  }
               });
            }
         }

         public void onPairingCodeChanged(CharSequence var1, int var2, int var3, int var4) {
         }
      });
   }

   public void show() {
      if (!this.isLiving()) {
         SALog.i("SA.PairingCodeEditDialog", "Activity is finish");
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("show:");
         var1.append(this.mContext);
         SALog.i("SA.PairingCodeEditDialog", var1.toString());
         super.show();
      }

   }
}
