package com.tpln.network.constants;

import com.tpln.network.entity.HostEntity;
import com.tpln.network.retrofit.HostChangeInterceptor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0010\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0001¨\u0006\u0003"},
   d2 = {"getDomain", "", "key", "network_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class NetworkExtsKt {
   public static final String getDomain(String var0) {
      Intrinsics.checkNotNullParameter(var0, "key");
      HostEntity var2 = (HostEntity)HostChangeInterceptor.Companion.getDomainMap$network_release().get(var0);
      if (var2 != null) {
         String var1 = var2.getHost();
         var0 = var1;
         if (var1 != null) {
            return var0;
         }
      }

      var0 = "";
      return var0;
   }

   // $FF: synthetic method
   public static String getDomain$default(String var0, int var1, Object var2) {
      if ((var1 & 1) != 0) {
         var0 = "base";
      }

      return getDomain(var0);
   }
}
