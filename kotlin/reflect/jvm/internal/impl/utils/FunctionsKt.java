package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

public final class FunctionsKt {
   private static final Function1<Object, Object> ALWAYS_NULL;
   private static final Function1<Object, Boolean> ALWAYS_TRUE;
   private static final Function1<Object, Unit> DO_NOTHING;
   private static final Function2<Object, Object, Unit> DO_NOTHING_2;
   private static final Function3<Object, Object, Object, Unit> DO_NOTHING_3;
   private static final Function1<Object, Object> IDENTITY;

   static {
      IDENTITY = (Function1)null.INSTANCE;
      ALWAYS_TRUE = (Function1)null.INSTANCE;
      ALWAYS_NULL = (Function1)null.INSTANCE;
      DO_NOTHING = (Function1)null.INSTANCE;
      DO_NOTHING_2 = (Function2)null.INSTANCE;
      DO_NOTHING_3 = (Function3)null.INSTANCE;
   }

   public static final <T> Function1<T, Boolean> alwaysTrue() {
      return ALWAYS_TRUE;
   }

   public static final Function3<Object, Object, Object, Unit> getDO_NOTHING_3() {
      return DO_NOTHING_3;
   }
}
