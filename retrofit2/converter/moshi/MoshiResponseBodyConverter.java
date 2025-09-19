package retrofit2.converter.moshi;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonDataException;
import com.squareup.moshi.JsonReader;
import com.squareup.moshi.JsonReader.Token;
import java.io.IOException;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.ByteString;
import retrofit2.Converter;

final class MoshiResponseBodyConverter<T> implements Converter<ResponseBody, T> {
   private static final ByteString UTF8_BOM = ByteString.decodeHex("EFBBBF");
   private final JsonAdapter<T> adapter;

   MoshiResponseBodyConverter(JsonAdapter<T> var1) {
      this.adapter = var1;
   }

   public T convert(ResponseBody var1) throws IOException {
      BufferedSource var3 = var1.source();

      Throwable var10000;
      label132: {
         boolean var10001;
         try {
            ByteString var2 = UTF8_BOM;
            if (var3.rangeEquals(0L, var2)) {
               var3.skip((long)var2.size());
            }
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            break label132;
         }

         JsonReader.Token var4;
         Object var17;
         JsonReader.Token var21;
         try {
            JsonReader var20 = JsonReader.of(var3);
            var17 = this.adapter.fromJson(var20);
            var4 = var20.peek();
            var21 = Token.END_DOCUMENT;
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label132;
         }

         if (var4 == var21) {
            var1.close();
            return var17;
         }

         label120:
         try {
            JsonDataException var19 = new JsonDataException("JSON document was not fully consumed.");
            throw var19;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label120;
         }
      }

      Throwable var18 = var10000;
      var1.close();
      throw var18;
   }
}
