package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.Converter;

final class GsonResponseBodyConverter<T> implements Converter<ResponseBody, T> {
   private final TypeAdapter<T> adapter;
   private final Gson gson;

   GsonResponseBodyConverter(Gson var1, TypeAdapter<T> var2) {
      this.gson = var1;
      this.adapter = var2;
   }

   public T convert(ResponseBody var1) throws IOException {
      JsonReader var3 = this.gson.newJsonReader(var1.charStream());

      Throwable var10000;
      label72: {
         boolean var10001;
         Object var2;
         JsonToken var4;
         JsonToken var13;
         try {
            var2 = this.adapter.read(var3);
            var4 = var3.peek();
            var13 = JsonToken.END_DOCUMENT;
         } catch (Throwable var10) {
            var10000 = var10;
            var10001 = false;
            break label72;
         }

         if (var4 == var13) {
            var1.close();
            return var2;
         }

         label63:
         try {
            JsonIOException var12 = new JsonIOException("JSON document was not fully consumed.");
            throw var12;
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label63;
         }
      }

      Throwable var11 = var10000;
      var1.close();
      throw var11;
   }
}
