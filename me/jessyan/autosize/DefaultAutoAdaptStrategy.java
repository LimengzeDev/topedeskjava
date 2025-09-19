package me.jessyan.autosize;

import android.app.Activity;
import java.util.Locale;
import me.jessyan.autosize.external.ExternalAdaptInfo;
import me.jessyan.autosize.internal.CancelAdapt;
import me.jessyan.autosize.internal.CustomAdapt;
import me.jessyan.autosize.utils.AutoSizeLog;

public class DefaultAutoAdaptStrategy implements AutoAdaptStrategy {
   public void applyAdapt(Object var1, Activity var2) {
      if (AutoSizeConfig.getInstance().getExternalAdaptManager().isRun()) {
         if (AutoSizeConfig.getInstance().getExternalAdaptManager().isCancelAdapt(var1.getClass())) {
            AutoSizeLog.w(String.format(Locale.ENGLISH, "%s canceled the adaptation!", var1.getClass().getName()));
            AutoSize.cancelAdapt(var2);
            return;
         }

         ExternalAdaptInfo var3 = AutoSizeConfig.getInstance().getExternalAdaptManager().getExternalAdaptInfoOfActivity(var1.getClass());
         if (var3 != null) {
            AutoSizeLog.d(String.format(Locale.ENGLISH, "%s used %s for adaptation!", var1.getClass().getName(), ExternalAdaptInfo.class.getName()));
            AutoSize.autoConvertDensityOfExternalAdaptInfo(var2, var3);
            return;
         }
      }

      if (var1 instanceof CancelAdapt) {
         AutoSizeLog.w(String.format(Locale.ENGLISH, "%s canceled the adaptation!", var1.getClass().getName()));
         AutoSize.cancelAdapt(var2);
      } else {
         if (var1 instanceof CustomAdapt) {
            AutoSizeLog.d(String.format(Locale.ENGLISH, "%s implemented by %s!", var1.getClass().getName(), CustomAdapt.class.getName()));
            AutoSize.autoConvertDensityOfCustomAdapt(var2, (CustomAdapt)var1);
         } else {
            AutoSizeLog.d(String.format(Locale.ENGLISH, "%s used the global configuration.", var1.getClass().getName()));
            AutoSize.autoConvertDensityOfGlobal(var2);
         }

      }
   }
}
