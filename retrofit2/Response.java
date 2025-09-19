package retrofit2;

import javax.annotation.Nullable;
import okhttp3.Headers;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.ResponseBody;

public final class Response<T> {
   @Nullable
   private final T body;
   @Nullable
   private final ResponseBody errorBody;
   private final okhttp3.Response rawResponse;

   private Response(okhttp3.Response var1, @Nullable T var2, @Nullable ResponseBody var3) {
      this.rawResponse = var1;
      this.body = var2;
      this.errorBody = var3;
   }

   public static <T> Response<T> error(int var0, ResponseBody var1) {
      if (var0 >= 400) {
         return error(var1, (new okhttp3.Response.Builder()).code(var0).message("Response.error()").protocol(Protocol.HTTP_1_1).request((new Request.Builder()).url("http://localhost/").build()).build());
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("code < 400: ");
         var2.append(var0);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public static <T> Response<T> error(ResponseBody var0, okhttp3.Response var1) {
      Utils.checkNotNull(var0, "body == null");
      Utils.checkNotNull(var1, "rawResponse == null");
      if (!var1.isSuccessful()) {
         return new Response(var1, (Object)null, var0);
      } else {
         throw new IllegalArgumentException("rawResponse should not be successful response");
      }
   }

   public static <T> Response<T> success(int var0, @Nullable T var1) {
      if (var0 >= 200 && var0 < 300) {
         return success(var1, (new okhttp3.Response.Builder()).code(var0).message("Response.success()").protocol(Protocol.HTTP_1_1).request((new Request.Builder()).url("http://localhost/").build()).build());
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("code < 200 or >= 300: ");
         var2.append(var0);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public static <T> Response<T> success(@Nullable T var0) {
      return success(var0, (new okhttp3.Response.Builder()).code(200).message("OK").protocol(Protocol.HTTP_1_1).request((new Request.Builder()).url("http://localhost/").build()).build());
   }

   public static <T> Response<T> success(@Nullable T var0, Headers var1) {
      Utils.checkNotNull(var1, "headers == null");
      return success(var0, (new okhttp3.Response.Builder()).code(200).message("OK").protocol(Protocol.HTTP_1_1).headers(var1).request((new Request.Builder()).url("http://localhost/").build()).build());
   }

   public static <T> Response<T> success(@Nullable T var0, okhttp3.Response var1) {
      Utils.checkNotNull(var1, "rawResponse == null");
      if (var1.isSuccessful()) {
         return new Response(var1, var0, (ResponseBody)null);
      } else {
         throw new IllegalArgumentException("rawResponse must be successful response");
      }
   }

   @Nullable
   public T body() {
      return this.body;
   }

   public int code() {
      return this.rawResponse.code();
   }

   @Nullable
   public ResponseBody errorBody() {
      return this.errorBody;
   }

   public Headers headers() {
      return this.rawResponse.headers();
   }

   public boolean isSuccessful() {
      return this.rawResponse.isSuccessful();
   }

   public String message() {
      return this.rawResponse.message();
   }

   public okhttp3.Response raw() {
      return this.rawResponse;
   }

   public String toString() {
      return this.rawResponse.toString();
   }
}
