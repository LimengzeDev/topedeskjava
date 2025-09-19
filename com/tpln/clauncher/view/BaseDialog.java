package com.tpln.clauncher.view;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;

public class BaseDialog extends Dialog {
   private BaseDialog(Context var1) {
      super(var1);
   }

   private BaseDialog(Context var1, int var2) {
      super(var1, var2);
   }

   // $FF: synthetic method
   BaseDialog(Context var1, int var2, Object var3) {
      this(var1, var2);
   }

   public static class Builder {
      private View contentView;
      private Context context;
      private String message;
      private DialogInterface.OnClickListener negativeButtonClickListener;
      private String negativeButtonText;
      private DialogInterface.OnClickListener positiveButtonClickListener;
      private String positiveButtonText;
      private String title;

      public Builder(Context var1) {
         this.context = var1;
      }

      public BaseDialog create() {
         LayoutInflater var2 = (LayoutInflater)this.context.getSystemService("layout_inflater");
         BaseDialog var1 = new BaseDialog(this.context, 2131886331);
         View var3 = var2.inflate(2131492956, (ViewGroup)null);
         var1.addContentView(var3, new LinearLayout.LayoutParams(-1, -2));
         ((TextView)var3.findViewById(2131297322)).setText(this.title);
         if (this.positiveButtonText != null) {
            ((TextView)var3.findViewById(2131297076)).setText(this.positiveButtonText);
            if (this.positiveButtonClickListener != null) {
               ((TextView)var3.findViewById(2131297076)).setOnClickListener(new View.OnClickListener(this, var1) {
                  final Builder this$0;
                  final BaseDialog val$dialog;

                  {
                     this.this$0 = var1;
                     this.val$dialog = var2;
                  }

                  public void onClick(View var1) {
                     this.this$0.positiveButtonClickListener.onClick(this.val$dialog, -1);
                     SensorsDataAutoTrackHelper.trackViewOnClick(var1);
                  }
               });
            }
         } else {
            var3.findViewById(2131297076).setVisibility(8);
         }

         if (this.negativeButtonText != null) {
            ((TextView)var3.findViewById(2131297024)).setText(this.negativeButtonText);
            if (this.negativeButtonClickListener != null) {
               ((TextView)var3.findViewById(2131297024)).setOnClickListener(new View.OnClickListener(this, var1) {
                  final Builder this$0;
                  final BaseDialog val$dialog;

                  {
                     this.this$0 = var1;
                     this.val$dialog = var2;
                  }

                  public void onClick(View var1) {
                     this.this$0.negativeButtonClickListener.onClick(this.val$dialog, -2);
                     SensorsDataAutoTrackHelper.trackViewOnClick(var1);
                  }
               });
            }
         } else {
            var3.findViewById(2131297024).setVisibility(8);
         }

         if (this.message != null) {
            ((TextView)var3.findViewById(2131296483)).setText(this.message);
         } else if (this.contentView != null) {
            ((LinearLayout)var3.findViewById(2131296453)).removeAllViews();
            ((LinearLayout)var3.findViewById(2131296453)).addView(this.contentView, new LinearLayout.LayoutParams(-1, -1));
         }

         var1.setContentView(var3);
         return var1;
      }

      public Builder setContentView(View var1) {
         this.contentView = var1;
         return this;
      }

      public Builder setMessage(int var1) {
         this.message = (String)this.context.getText(var1);
         return this;
      }

      public Builder setMessage(String var1) {
         this.message = var1;
         return this;
      }

      public Builder setNegativeButton(int var1, DialogInterface.OnClickListener var2) {
         this.negativeButtonText = (String)this.context.getText(var1);
         this.negativeButtonClickListener = var2;
         return this;
      }

      public Builder setNegativeButton(String var1, DialogInterface.OnClickListener var2) {
         this.negativeButtonText = var1;
         this.negativeButtonClickListener = var2;
         return this;
      }

      public Builder setPositiveButton(int var1, DialogInterface.OnClickListener var2) {
         this.positiveButtonText = (String)this.context.getText(var1);
         this.positiveButtonClickListener = var2;
         return this;
      }

      public Builder setPositiveButton(String var1, DialogInterface.OnClickListener var2) {
         this.positiveButtonText = var1;
         this.positiveButtonClickListener = var2;
         return this;
      }

      public Builder setTitle(int var1) {
         this.title = (String)this.context.getText(var1);
         return this;
      }

      public Builder setTitle(String var1) {
         this.title = var1;
         return this;
      }
   }
}
