package retrofit2;

import javax.annotation.Nullable;

public class HttpException extends RuntimeException {
   private final int code;
   private final String message;
   private final transient Response<?> response;

   public HttpException(Response<?> var1) {
      super(getMessage(var1));
      this.code = var1.code();
      this.message = var1.message();
      this.response = var1;
   }

   private static String getMessage(Response<?> var0) {
      Utils.checkNotNull(var0, "response == null");
      StringBuilder var1 = new StringBuilder();
      var1.append("HTTP ");
      var1.append(var0.code());
      var1.append(" ");
      var1.append(var0.message());
      return var1.toString();
   }

   public int code() {
      return this.code;
   }

   public String message() {
      return this.message;
   }

   @Nullable
   public Response<?> response() {
      return this.response;
   }
}
