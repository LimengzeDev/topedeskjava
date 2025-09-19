package com.tpln.view.jumpbook;

import android.app.Activity;
import android.content.Context;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.tpln.core.exts.ContextKt;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.router.provider.IReaderProvider;
import com.tpln.core.utils.function.FunctionsKt;
import com.tpln.view.R;
import com.tpln.view.dialog.CommonTipsDialog;
import com.tpln.view.utils.GkInterruptCallback;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a,\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"},
   d2 = {"jumpToBook", "", "Landroid/app/Activity;", "jumpBean", "Lcom/tpln/view/jumpbook/BookJumpBean;", "provider", "Lcom/tpln/core/router/provider/IReaderProvider;", "pos", "", "isGuide", "", "view_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class JumpToBookExtsKt {
   public static final void jumpToBook(Activity var0, BookJumpBean var1, IReaderProvider var2, int var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "jumpBean");
      int var5 = var1.getNextOperation();
      if (var5 != 1) {
         if (var5 != 2) {
            if (var5 == 3) {
               String var10;
               if (FunctionsKt.isPayBookOpen()) {
                  var10 = "/book/book_detail_pay";
               } else {
                  var10 = "/book/book_detail";
               }

               Context var6 = (Context)var0;
               Postcard var11 = ContextKt.navigation(var6, var10);
               if (var11 != null) {
                  var11 = var11.withString("articleId", var1.getBookId());
                  if (var11 != null) {
                     var11 = var11.withInt("pos", var3);
                     if (var11 != null) {
                        var11 = var11.withBoolean("isFromGuide", var4);
                        if (var11 != null) {
                           Postcard var9 = var11.withBoolean("gk", Intrinsics.areEqual((Object)var1.getStatus(), (Object)ControllStatus.Controll.INSTANCE));
                           if (var9 != null) {
                              var9.navigation(var6, (NavigationCallback)(new GkInterruptCallback(var0)));
                           }
                        }
                     }
                  }
               }
            }
         } else if (Intrinsics.areEqual((Object)var1.getStatus(), (Object)ControllStatus.Controll.INSTANCE)) {
            CommonTipsDialog var7 = (new CommonTipsDialog((Context)var0, true, false, false, true, false, 44, (DefaultConstructorMarker)null)).setDes(R.string.controll_book);
            var7.setRightDes(R.string.all_right);
            var7.setRightClick((Function0)null);
            var7.show();
         } else {
            String var8;
            if (var1.getEbookSource() == 1) {
               var8 = var1.getBookId();
            } else {
               String var12 = var1.getEbookId();
               var8 = var12;
               if (var12 == null) {
                  var8 = "";
               }
            }

            if (var8 != null && var2 != null) {
               var2.jumpToReadBook(var8, var1.getEbookSource());
            }
         }
      } else if (var1.getMessage() != null) {
         UIExtsKt.toast(var0, var1.getMessage(), 16);
      }

   }
}
