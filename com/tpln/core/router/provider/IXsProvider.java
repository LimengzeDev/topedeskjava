package com.tpln.core.router.provider;

import com.alibaba.android.arouter.facade.template.IProvider;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\"\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&¨\u0006\u0011"},
   d2 = {"Lcom/tpln/core/router/provider/IXsProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "releaseResource", "", "setVadTime", "frontVadTime", "", "backVadTime", "startEvaluation", "text", "", "callback", "Lcom/tpln/core/router/provider/EngineResultCallback;", "enableRealTimeMode", "", "stopEvaluation", "stopEvaluationNeedResult", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface IXsProvider extends IProvider {
   void releaseResource();

   void setVadTime(long var1, long var3);

   void startEvaluation(String var1, EngineResultCallback var2);

   void startEvaluation(String var1, boolean var2, EngineResultCallback var3);

   void stopEvaluation();

   void stopEvaluationNeedResult();

   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DefaultImpls {
      // $FF: synthetic method
      public static void startEvaluation$default(IXsProvider var0, String var1, boolean var2, EngineResultCallback var3, int var4, Object var5) {
         if (var5 == null) {
            if ((var4 & 2) != 0) {
               var2 = false;
            }

            var0.startEvaluation(var1, var2, var3);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: startEvaluation");
         }
      }
   }
}
