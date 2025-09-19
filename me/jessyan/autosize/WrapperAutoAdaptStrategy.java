package me.jessyan.autosize;

import android.app.Activity;

public class WrapperAutoAdaptStrategy implements AutoAdaptStrategy {
   private final AutoAdaptStrategy mAutoAdaptStrategy;

   public WrapperAutoAdaptStrategy(AutoAdaptStrategy var1) {
      this.mAutoAdaptStrategy = var1;
   }

   public void applyAdapt(Object var1, Activity var2) {
      onAdaptListener var4 = AutoSizeConfig.getInstance().getOnAdaptListener();
      if (var4 != null) {
         var4.onAdaptBefore(var1, var2);
      }

      AutoAdaptStrategy var3 = this.mAutoAdaptStrategy;
      if (var3 != null) {
         var3.applyAdapt(var1, var2);
      }

      if (var4 != null) {
         var4.onAdaptAfter(var1, var2);
      }

   }
}
