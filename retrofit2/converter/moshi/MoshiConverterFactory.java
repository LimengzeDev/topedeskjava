package retrofit2.converter.moshi;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonQualifier;
import com.squareup.moshi.Moshi;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

public final class MoshiConverterFactory extends Converter.Factory {
   private final boolean failOnUnknown;
   private final boolean lenient;
   private final Moshi moshi;
   private final boolean serializeNulls;

   private MoshiConverterFactory(Moshi var1, boolean var2, boolean var3, boolean var4) {
      this.moshi = var1;
      this.lenient = var2;
      this.failOnUnknown = var3;
      this.serializeNulls = var4;
   }

   public static MoshiConverterFactory create() {
      return create((new Moshi.Builder()).build());
   }

   public static MoshiConverterFactory create(Moshi var0) {
      Objects.requireNonNull(var0, "moshi == null");
      return new MoshiConverterFactory(var0, false, false, false);
   }

   private static Set<? extends Annotation> jsonAnnotations(Annotation[] var0) {
      int var2 = var0.length;
      LinkedHashSet var3 = null;

      LinkedHashSet var4;
      for(int var1 = 0; var1 < var2; var3 = var4) {
         Annotation var5 = var0[var1];
         var4 = var3;
         if (var5.annotationType().isAnnotationPresent(JsonQualifier.class)) {
            var4 = var3;
            if (var3 == null) {
               var4 = new LinkedHashSet();
            }

            var4.add(var5);
         }

         ++var1;
      }

      Set var6;
      if (var3 != null) {
         var6 = Collections.unmodifiableSet(var3);
      } else {
         var6 = Collections.emptySet();
      }

      return var6;
   }

   public MoshiConverterFactory asLenient() {
      return new MoshiConverterFactory(this.moshi, true, this.failOnUnknown, this.serializeNulls);
   }

   public MoshiConverterFactory failOnUnknown() {
      return new MoshiConverterFactory(this.moshi, this.lenient, true, this.serializeNulls);
   }

   public Converter<?, RequestBody> requestBodyConverter(Type var1, Annotation[] var2, Annotation[] var3, Retrofit var4) {
      JsonAdapter var6 = this.moshi.adapter(var1, jsonAnnotations(var2));
      JsonAdapter var5 = var6;
      if (this.lenient) {
         var5 = var6.lenient();
      }

      var6 = var5;
      if (this.failOnUnknown) {
         var6 = var5.failOnUnknown();
      }

      var5 = var6;
      if (this.serializeNulls) {
         var5 = var6.serializeNulls();
      }

      return new MoshiRequestBodyConverter(var5);
   }

   public Converter<ResponseBody, ?> responseBodyConverter(Type var1, Annotation[] var2, Retrofit var3) {
      JsonAdapter var5 = this.moshi.adapter(var1, jsonAnnotations(var2));
      JsonAdapter var4 = var5;
      if (this.lenient) {
         var4 = var5.lenient();
      }

      var5 = var4;
      if (this.failOnUnknown) {
         var5 = var4.failOnUnknown();
      }

      var4 = var5;
      if (this.serializeNulls) {
         var4 = var5.serializeNulls();
      }

      return new MoshiResponseBodyConverter(var4);
   }

   public MoshiConverterFactory withNullSerialization() {
      return new MoshiConverterFactory(this.moshi, this.lenient, this.failOnUnknown, true);
   }
}
