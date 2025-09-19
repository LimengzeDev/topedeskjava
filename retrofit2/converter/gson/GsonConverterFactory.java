package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Objects;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

public final class GsonConverterFactory extends Converter.Factory {
   private final Gson gson;

   private GsonConverterFactory(Gson var1) {
      this.gson = var1;
   }

   public static GsonConverterFactory create() {
      return create(new Gson());
   }

   public static GsonConverterFactory create(Gson var0) {
      Objects.requireNonNull(var0, "gson == null");
      return new GsonConverterFactory(var0);
   }

   public Converter<?, RequestBody> requestBodyConverter(Type var1, Annotation[] var2, Annotation[] var3, Retrofit var4) {
      TypeAdapter var5 = this.gson.getAdapter(TypeToken.get(var1));
      return new GsonRequestBodyConverter(this.gson, var5);
   }

   public Converter<ResponseBody, ?> responseBodyConverter(Type var1, Annotation[] var2, Retrofit var3) {
      TypeAdapter var4 = this.gson.getAdapter(TypeToken.get(var1));
      return new GsonResponseBodyConverter(this.gson, var4);
   }
}
