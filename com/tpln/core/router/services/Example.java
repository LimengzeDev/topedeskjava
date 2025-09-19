package com.tpln.core.router.services;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.android.arouter.facade.Postcard;
import com.tpln.core.exts.ContextKt;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"},
   d2 = {"Lcom/tpln/core/router/services/Example;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "test", "", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class Example extends AppCompatActivity {
   public final void test() {
      Postcard var1 = ContextKt.navigation((Context)this, "login_main");
      if (var1 != null) {
         var1 = var1.withString("login_main_url", "value");
         if (var1 != null) {
            var1.navigation();
         }
      }

   }
}
