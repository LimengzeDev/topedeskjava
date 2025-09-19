package com.tpln.core.router.provider;

import android.app.Activity;
import com.alibaba.android.arouter.facade.template.IProvider;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u001a\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH&¨\u0006\t"},
   d2 = {"Lcom/tpln/core/router/provider/IHomeProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "saveEvaluationStatus", "", "toGuideOrMain", "activity", "Landroid/app/Activity;", "index", "", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface IHomeProvider extends IProvider {
   void saveEvaluationStatus();

   void toGuideOrMain(Activity var1, int var2);

   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DefaultImpls {
      // $FF: synthetic method
      public static void toGuideOrMain$default(IHomeProvider var0, Activity var1, int var2, int var3, Object var4) {
         if (var4 == null) {
            if ((var3 & 2) != 0) {
               var2 = 0;
            }

            var0.toGuideOrMain(var1, var2);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toGuideOrMain");
         }
      }
   }
}
