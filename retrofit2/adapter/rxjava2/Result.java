package retrofit2.adapter.rxjava2;

import java.util.Objects;
import javax.annotation.Nullable;
import retrofit2.Response;

public final class Result<T> {
   @Nullable
   private final Throwable error;
   @Nullable
   private final Response<T> response;

   private Result(@Nullable Response<T> var1, @Nullable Throwable var2) {
      this.response = var1;
      this.error = var2;
   }

   public static <T> Result<T> error(Throwable var0) {
      Objects.requireNonNull(var0, "error == null");
      return new Result((Response)null, var0);
   }

   public static <T> Result<T> response(Response<T> var0) {
      Objects.requireNonNull(var0, "response == null");
      return new Result(var0, (Throwable)null);
   }

   @Nullable
   public Throwable error() {
      return this.error;
   }

   public boolean isError() {
      boolean var1;
      if (this.error != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Nullable
   public Response<T> response() {
      return this.response;
   }
}
