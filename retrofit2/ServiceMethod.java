package retrofit2;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import javax.annotation.Nullable;

abstract class ServiceMethod<T> {
   static <T> ServiceMethod<T> parseAnnotations(Retrofit var0, Method var1) {
      RequestFactory var3 = RequestFactory.parseAnnotations(var0, var1);
      Type var2 = var1.getGenericReturnType();
      if (!Utils.hasUnresolvableType(var2)) {
         if (var2 != Void.TYPE) {
            return HttpServiceMethod.parseAnnotations(var0, var1, var3);
         } else {
            throw Utils.methodError(var1, "Service methods cannot return void.");
         }
      } else {
         throw Utils.methodError(var1, "Method return type must not include a type variable or wildcard: %s", var2);
      }
   }

   @Nullable
   abstract T invoke(Object[] var1);
}
