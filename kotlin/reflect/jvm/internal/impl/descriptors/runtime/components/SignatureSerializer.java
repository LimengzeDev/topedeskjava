package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;

final class SignatureSerializer {
   public static final SignatureSerializer INSTANCE = new SignatureSerializer();

   private SignatureSerializer() {
   }

   public final String constructorDesc(Constructor<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "constructor");
      StringBuilder var4 = new StringBuilder();
      var4.append("(");
      Class[] var5 = var1.getParameterTypes();
      Intrinsics.checkNotNullExpressionValue(var5, "constructor.parameterTypes");
      int var3 = var5.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Class var6 = var5[var2];
         Intrinsics.checkNotNullExpressionValue(var6, "parameterType");
         var4.append(ReflectClassUtilKt.getDesc(var6));
      }

      var4.append(")V");
      String var7 = var4.toString();
      Intrinsics.checkNotNullExpressionValue(var7, "sb.toString()");
      return var7;
   }

   public final String fieldDesc(Field var1) {
      Intrinsics.checkNotNullParameter(var1, "field");
      Class var2 = var1.getType();
      Intrinsics.checkNotNullExpressionValue(var2, "field.type");
      return ReflectClassUtilKt.getDesc(var2);
   }

   public final String methodDesc(Method var1) {
      Intrinsics.checkNotNullParameter(var1, "method");
      StringBuilder var4 = new StringBuilder();
      var4.append("(");
      Class[] var6 = var1.getParameterTypes();
      Intrinsics.checkNotNullExpressionValue(var6, "method.parameterTypes");
      int var3 = var6.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Class var5 = var6[var2];
         Intrinsics.checkNotNullExpressionValue(var5, "parameterType");
         var4.append(ReflectClassUtilKt.getDesc(var5));
      }

      var4.append(")");
      Class var7 = var1.getReturnType();
      Intrinsics.checkNotNullExpressionValue(var7, "method.returnType");
      var4.append(ReflectClassUtilKt.getDesc(var7));
      String var8 = var4.toString();
      Intrinsics.checkNotNullExpressionValue(var8, "sb.toString()");
      return var8;
   }
}
