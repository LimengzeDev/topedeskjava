package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;

public interface Converter<F, T> {
   @Nullable
   T convert(F var1) throws IOException;

   public abstract static class Factory {
      protected static Type getParameterUpperBound(int var0, ParameterizedType var1) {
         return Utils.getParameterUpperBound(var0, var1);
      }

      protected static Class<?> getRawType(Type var0) {
         return Utils.getRawType(var0);
      }

      @Nullable
      public Converter<?, RequestBody> requestBodyConverter(Type var1, Annotation[] var2, Annotation[] var3, Retrofit var4) {
         return null;
      }

      @Nullable
      public Converter<ResponseBody, ?> responseBodyConverter(Type var1, Annotation[] var2, Retrofit var3) {
         return null;
      }

      @Nullable
      public Converter<?, String> stringConverter(Type var1, Annotation[] var2, Retrofit var3) {
         return null;
      }
   }
}
