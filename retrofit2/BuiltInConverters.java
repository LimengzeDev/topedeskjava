package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import javax.annotation.Nullable;
import kotlin.Unit;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.http.Streaming;

final class BuiltInConverters extends Converter.Factory {
   private boolean checkForKotlinUnit = true;

   @Nullable
   public Converter<?, RequestBody> requestBodyConverter(Type var1, Annotation[] var2, Annotation[] var3, Retrofit var4) {
      return RequestBody.class.isAssignableFrom(Utils.getRawType(var1)) ? BuiltInConverters.RequestBodyConverter.INSTANCE : null;
   }

   @Nullable
   public Converter<ResponseBody, ?> responseBodyConverter(Type var1, Annotation[] var2, Retrofit var3) {
      if (var1 == ResponseBody.class) {
         Object var6;
         if (Utils.isAnnotationPresent(var2, Streaming.class)) {
            var6 = BuiltInConverters.StreamingResponseBodyConverter.INSTANCE;
         } else {
            var6 = BuiltInConverters.BufferingResponseBodyConverter.INSTANCE;
         }

         return (Converter)var6;
      } else if (var1 == Void.class) {
         return BuiltInConverters.VoidResponseBodyConverter.INSTANCE;
      } else {
         if (this.checkForKotlinUnit && var1 == Unit.class) {
            try {
               UnitResponseBodyConverter var5 = BuiltInConverters.UnitResponseBodyConverter.INSTANCE;
               return var5;
            } catch (NoClassDefFoundError var4) {
               this.checkForKotlinUnit = false;
            }
         }

         return null;
      }
   }

   static final class BufferingResponseBodyConverter implements Converter<ResponseBody, ResponseBody> {
      static final BufferingResponseBodyConverter INSTANCE = new BufferingResponseBodyConverter();

      public ResponseBody convert(ResponseBody var1) throws IOException {
         ResponseBody var2;
         try {
            var2 = Utils.buffer(var1);
         } finally {
            var1.close();
         }

         return var2;
      }
   }

   static final class RequestBodyConverter implements Converter<RequestBody, RequestBody> {
      static final RequestBodyConverter INSTANCE = new RequestBodyConverter();

      public RequestBody convert(RequestBody var1) {
         return var1;
      }
   }

   static final class StreamingResponseBodyConverter implements Converter<ResponseBody, ResponseBody> {
      static final StreamingResponseBodyConverter INSTANCE = new StreamingResponseBodyConverter();

      public ResponseBody convert(ResponseBody var1) {
         return var1;
      }
   }

   static final class ToStringConverter implements Converter<Object, String> {
      static final ToStringConverter INSTANCE = new ToStringConverter();

      public String convert(Object var1) {
         return var1.toString();
      }
   }

   static final class UnitResponseBodyConverter implements Converter<ResponseBody, Unit> {
      static final UnitResponseBodyConverter INSTANCE = new UnitResponseBodyConverter();

      public Unit convert(ResponseBody var1) {
         var1.close();
         return Unit.INSTANCE;
      }
   }

   static final class VoidResponseBodyConverter implements Converter<ResponseBody, Void> {
      static final VoidResponseBodyConverter INSTANCE = new VoidResponseBodyConverter();

      public Void convert(ResponseBody var1) {
         var1.close();
         return null;
      }
   }
}
