package com.tpln.core.router.provider;

import android.content.Context;
import com.alibaba.android.arouter.facade.template.IProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

@Metadata(
   d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001JF\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH&¨\u0006\u000f"},
   d2 = {"Lcom/tpln/core/router/provider/BookAssistProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "showTranslateDialog", "", "context", "Landroid/content/Context;", "bookId", "", "type", "", "content", "onDismiss", "Lkotlin/Function0;", "isHideTab", "", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface BookAssistProvider extends IProvider {
   void showTranslateDialog(Context var1, String var2, int var3, String var4, Function0<Unit> var5, boolean var6);

   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DefaultImpls {
      // $FF: synthetic method
      public static void showTranslateDialog$default(BookAssistProvider var0, Context var1, String var2, int var3, String var4, Function0 var5, boolean var6, int var7, Object var8) {
         if (var8 == null) {
            if ((var7 & 4) != 0) {
               var3 = 0;
            }

            if ((var7 & 8) != 0) {
               var4 = "";
            }

            if ((var7 & 16) != 0) {
               var5 = (Function0)null.INSTANCE;
            }

            if ((var7 & 32) != 0) {
               var6 = false;
            }

            var0.showTranslateDialog(var1, var2, var3, var4, var5, var6);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showTranslateDialog");
         }
      }
   }
}
