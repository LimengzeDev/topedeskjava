package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import javax.annotation.Nullable;
import okhttp3.ResponseBody;

final class OptionalConverterFactory extends Converter.Factory {
   static final Converter.Factory INSTANCE = new OptionalConverterFactory();

   @Nullable
   public Converter<ResponseBody, ?> responseBodyConverter(Type var1, Annotation[] var2, Retrofit var3) {
      return getRawType(var1) != Optional.class ? null : new OptionalConverter(var3.responseBodyConverter(getParameterUpperBound(0, (ParameterizedType)var1), var2));
   }

   static final class OptionalConverter<T> implements Converter<ResponseBody, Optional<T>> {
      final Converter<ResponseBody, T> delegate;

      OptionalConverter(Converter<ResponseBody, T> var1) {
         this.delegate = var1;
      }

      public Optional<T> convert(ResponseBody var1) throws IOException {
         return Optional.ofNullable(this.delegate.convert(var1));
      }
   }
}
