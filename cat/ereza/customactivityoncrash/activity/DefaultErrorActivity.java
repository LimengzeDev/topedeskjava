package cat.ereza.customactivityoncrash.activity;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.res.ResourcesCompat;
import cat.ereza.customactivityoncrash.CustomActivityOnCrash;
import cat.ereza.customactivityoncrash.R;
import cat.ereza.customactivityoncrash.config.CaocConfig;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;

public final class DefaultErrorActivity extends AppCompatActivity {
   private void copyErrorToClipboard() {
      String var2 = CustomActivityOnCrash.getAllErrorDetailsFromIntent(this, this.getIntent());
      ClipboardManager var1 = (ClipboardManager)this.getSystemService("clipboard");
      if (var1 != null) {
         var1.setPrimaryClip(ClipData.newPlainText(this.getString(R.string.customactivityoncrash_error_activity_error_details_clipboard_label), var2));
         Toast.makeText(this, R.string.customactivityoncrash_error_activity_error_details_copied, 0).show();
      }

   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      TypedArray var3 = this.obtainStyledAttributes(R.styleable.AppCompatTheme);
      if (!var3.hasValue(R.styleable.AppCompatTheme_windowActionBar)) {
         this.setTheme(R.style.Theme_AppCompat_Light_DarkActionBar);
      }

      var3.recycle();
      this.setContentView(R.layout.customactivityoncrash_default_error_activity);
      Button var2 = (Button)this.findViewById(R.id.customactivityoncrash_error_activity_restart_button);
      CaocConfig var4 = CustomActivityOnCrash.getConfigFromIntent(this.getIntent());
      if (var4 == null) {
         this.finish();
      } else {
         if (var4.isShowRestartButton() && var4.getRestartActivityClass() != null) {
            var2.setText(R.string.customactivityoncrash_error_activity_restart_app);
            var2.setOnClickListener(new View.OnClickListener(this, var4) {
               final DefaultErrorActivity this$0;
               final CaocConfig val$config;

               {
                  this.this$0 = var1;
                  this.val$config = var2;
               }

               public void onClick(View var1) {
                  CustomActivityOnCrash.restartApplication(this.this$0, this.val$config);
                  SensorsDataAutoTrackHelper.trackViewOnClick(var1);
               }
            });
         } else {
            var2.setOnClickListener(new View.OnClickListener(this, var4) {
               final DefaultErrorActivity this$0;
               final CaocConfig val$config;

               {
                  this.this$0 = var1;
                  this.val$config = var2;
               }

               public void onClick(View var1) {
                  CustomActivityOnCrash.closeApplication(this.this$0, this.val$config);
                  SensorsDataAutoTrackHelper.trackViewOnClick(var1);
               }
            });
         }

         var2 = (Button)this.findViewById(R.id.customactivityoncrash_error_activity_more_info_button);
         if (var4.isShowErrorDetails()) {
            var2.setOnClickListener(new View.OnClickListener(this) {
               final DefaultErrorActivity this$0;

               {
                  this.this$0 = var1;
               }

               public void onClick(View var1) {
                  AlertDialog.Builder var3 = (new AlertDialog.Builder(this.this$0)).setTitle(R.string.customactivityoncrash_error_activity_error_details_title);
                  DefaultErrorActivity var2 = this.this$0;
                  TextView var4 = (TextView)var3.setMessage(CustomActivityOnCrash.getAllErrorDetailsFromIntent(var2, var2.getIntent())).setPositiveButton(R.string.customactivityoncrash_error_activity_error_details_close, (DialogInterface.OnClickListener)null).setNeutralButton(R.string.customactivityoncrash_error_activity_error_details_copy, new DialogInterface.OnClickListener(this) {
                     final <undefinedtype> this$1;

                     {
                        this.this$1 = var1;
                     }

                     public void onClick(DialogInterface var1, int var2) {
                        this.this$1.this$0.copyErrorToClipboard();
                        SensorsDataAutoTrackHelper.trackDialog(var1, var2);
                     }
                  }).show().findViewById(16908299);
                  if (var4 != null) {
                     var4.setTextSize(0, this.this$0.getResources().getDimension(R.dimen.customactivityoncrash_error_activity_error_details_text_size));
                  }

                  SensorsDataAutoTrackHelper.trackViewOnClick(var1);
               }
            });
         } else {
            var2.setVisibility(8);
         }

         Integer var6 = var4.getErrorDrawable();
         ImageView var5 = (ImageView)this.findViewById(R.id.customactivityoncrash_error_activity_image);
         if (var6 != null) {
            var5.setImageDrawable(ResourcesCompat.getDrawable(this.getResources(), var6, this.getTheme()));
         }

      }
   }
}
