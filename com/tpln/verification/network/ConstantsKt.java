package com.tpln.verification.network;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

@Metadata(
   d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\"\u001b\u0010\u0000\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0006"},
   d2 = {"urlDefault", "", "getUrlDefault", "()Ljava/lang/String;", "urlDefault$delegate", "Lkotlin/Lazy;", "verification_release"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class ConstantsKt {
   private static final Lazy urlDefault$delegate;

   static {
      urlDefault$delegate = LazyKt.lazy((Function0)null.INSTANCE);
   }

   public static final String getUrlDefault() {
      return (String)urlDefault$delegate.getValue();
   }
}
