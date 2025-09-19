package retrofit2.converter.moshi;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonWriter;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import retrofit2.Converter;

final class MoshiRequestBodyConverter<T> implements Converter<T, RequestBody> {
   private static final MediaType MEDIA_TYPE = MediaType.get("application/json; charset=UTF-8");
   private final JsonAdapter<T> adapter;

   MoshiRequestBodyConverter(JsonAdapter<T> var1) {
      this.adapter = var1;
   }

   public RequestBody convert(T var1) throws IOException {
      Buffer var2 = new Buffer();
      JsonWriter var3 = JsonWriter.of(var2);
      this.adapter.toJson(var3, var1);
      return RequestBody.create(MEDIA_TYPE, var2.readByteString());
   }
}
