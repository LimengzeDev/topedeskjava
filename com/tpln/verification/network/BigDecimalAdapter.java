package com.tpln.verification.network;

import com.squareup.moshi.FromJson;
import com.squareup.moshi.ToJson;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\b"},
   d2 = {"Lcom/tpln/verification/network/BigDecimalAdapter;", "", "()V", "fromJson", "Ljava/math/BigDecimal;", "bigDecimal", "", "toJson", "verification_release"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class BigDecimalAdapter {
   @FromJson
   public final BigDecimal fromJson(String var1) {
      Intrinsics.checkNotNullParameter(var1, "bigDecimal");
      return new BigDecimal(var1);
   }

   @ToJson
   public final String toJson(BigDecimal var1) {
      Intrinsics.checkNotNullParameter(var1, "bigDecimal");
      String var2 = var1.toPlainString();
      Intrinsics.checkNotNullExpressionValue(var2, "bigDecimal.toPlainString()");
      return var2;
   }
}
