package com.tpln.core.utils.libffmpeg;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H&¨\u0006\b"},
   d2 = {"Lcom/tpln/core/utils/libffmpeg/OnTaskStatusListener;", "", "fail", "", "errorMsg", "", "success", "path", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface OnTaskStatusListener {
   void fail(String var1);

   void success(String var1);

   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DefaultImpls {
      // $FF: synthetic method
      public static void fail$default(OnTaskStatusListener var0, String var1, int var2, Object var3) {
         if (var3 == null) {
            if ((var2 & 1) != 0) {
               var1 = null;
            }

            var0.fail(var1);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
         }
      }
   }
}
