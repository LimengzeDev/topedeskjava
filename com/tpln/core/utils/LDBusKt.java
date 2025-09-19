package com.tpln.core.utils;

import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0006\u0010\u0000\u001a\u00020\u0001¨\u0006\u0002"},
   d2 = {"isMainThread", "", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class LDBusKt {
   public static final boolean isMainThread() {
      return Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread());
   }
}
