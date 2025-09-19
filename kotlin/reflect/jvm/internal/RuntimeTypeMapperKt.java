package kotlin.reflect.jvm.internal;

import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;

@Metadata(
   d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"},
   d2 = {"signature", "", "Ljava/lang/reflect/Method;", "getSignature", "(Ljava/lang/reflect/Method;)Ljava/lang/String;", "kotlin-reflection"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class RuntimeTypeMapperKt {
   // $FF: synthetic method
   public static final String access$getSignature(Method var0) {
      return getSignature(var0);
   }

   private static final String getSignature(Method var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(var0.getName());
      Class[] var2 = var0.getParameterTypes();
      Intrinsics.checkNotNullExpressionValue(var2, "parameterTypes");
      var1.append(ArraysKt.joinToString$default((Object[])var2, (CharSequence)"", (CharSequence)"(", (CharSequence)")", 0, (CharSequence)null, (Function1)null.INSTANCE, 24, (Object)null));
      Class var3 = var0.getReturnType();
      Intrinsics.checkNotNullExpressionValue(var3, "returnType");
      var1.append(ReflectClassUtilKt.getDesc(var3));
      return var1.toString();
   }
}
