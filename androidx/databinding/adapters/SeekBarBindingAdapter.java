package androidx.databinding.adapters;

import android.widget.SeekBar;
import androidx.databinding.InverseBindingListener;

public class SeekBarBindingAdapter {
   public static void setOnSeekBarChangeListener(SeekBar var0, OnStartTrackingTouch var1, OnStopTrackingTouch var2, OnProgressChanged var3, InverseBindingListener var4) {
      if (var1 == null && var2 == null && var3 == null && var4 == null) {
         var0.setOnSeekBarChangeListener((SeekBar.OnSeekBarChangeListener)null);
      } else {
         var0.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(var3, var4, var1, var2) {
            final InverseBindingListener val$attrChanged;
            final OnProgressChanged val$progressChanged;
            final OnStartTrackingTouch val$start;
            final OnStopTrackingTouch val$stop;

            {
               this.val$progressChanged = var1;
               this.val$attrChanged = var2;
               this.val$start = var3;
               this.val$stop = var4;
            }

            public void onProgressChanged(SeekBar var1, int var2, boolean var3) {
               OnProgressChanged var4 = this.val$progressChanged;
               if (var4 != null) {
                  var4.onProgressChanged(var1, var2, var3);
               }

               InverseBindingListener var5 = this.val$attrChanged;
               if (var5 != null) {
                  var5.onChange();
               }

            }

            public void onStartTrackingTouch(SeekBar var1) {
               OnStartTrackingTouch var2 = this.val$start;
               if (var2 != null) {
                  var2.onStartTrackingTouch(var1);
               }

            }

            public void onStopTrackingTouch(SeekBar var1) {
               OnStopTrackingTouch var2 = this.val$stop;
               if (var2 != null) {
                  var2.onStopTrackingTouch(var1);
               }

            }
         });
      }

   }

   public static void setProgress(SeekBar var0, int var1) {
      if (var1 != var0.getProgress()) {
         var0.setProgress(var1);
      }

   }

   public interface OnProgressChanged {
      void onProgressChanged(SeekBar var1, int var2, boolean var3);
   }

   public interface OnStartTrackingTouch {
      void onStartTrackingTouch(SeekBar var1);
   }

   public interface OnStopTrackingTouch {
      void onStopTrackingTouch(SeekBar var1);
   }
}
