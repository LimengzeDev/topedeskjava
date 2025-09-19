package retrofit2.converter.gson;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import retrofit2.Converter;

final class GsonRequestBodyConverter<T> implements Converter<T, RequestBody> {
   private static final MediaType MEDIA_TYPE = MediaType.get("application/json; charset=UTF-8");
   private static final Charset UTF_8 = Charset.forName("UTF-8");
   private final TypeAdapter<T> adapter;
   private final Gson gson;

   GsonRequestBodyConverter(Gson var1, TypeAdapter<T> var2) {
      this.gson = var1;
      this.adapter = var2;
   }

   public RequestBody convert(T var1) throws IOException {
      Buffer var2 = new Buffer();
      OutputStreamWriter var3 = new OutputStreamWriter(var2.outputStream(), UTF_8);
      JsonWriter var4 = this.gson.newJsonWriter(var3);
      this.adapter.write(var4, var1);
      var4.close();
      return RequestBody.create(MEDIA_TYPE, var2.readByteString());
   }
}
