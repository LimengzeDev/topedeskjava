package okhttp3.internal.http;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u000b"},
   d2 = {"Lokhttp3/internal/http/HttpMethod;", "", "()V", "invalidatesCache", "", "method", "", "permitsRequestBody", "redirectsToGet", "redirectsWithBody", "requiresRequestBody", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class HttpMethod {
   public static final HttpMethod INSTANCE = new HttpMethod();

   private HttpMethod() {
   }

   @JvmStatic
   public static final boolean permitsRequestBody(String var0) {
      Intrinsics.checkNotNullParameter(var0, "method");
      boolean var1;
      if (!Intrinsics.areEqual(var0, "GET") && !Intrinsics.areEqual(var0, "HEAD")) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @JvmStatic
   public static final boolean requiresRequestBody(String var0) {
      Intrinsics.checkNotNullParameter(var0, "method");
      boolean var1;
      if (!Intrinsics.areEqual(var0, "POST") && !Intrinsics.areEqual(var0, "PUT") && !Intrinsics.areEqual(var0, "PATCH") && !Intrinsics.areEqual(var0, "PROPPATCH") && !Intrinsics.areEqual(var0, "REPORT")) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public final boolean invalidatesCache(String var1) {
      Intrinsics.checkNotNullParameter(var1, "method");
      boolean var2;
      if (!Intrinsics.areEqual(var1, "POST") && !Intrinsics.areEqual(var1, "PATCH") && !Intrinsics.areEqual(var1, "PUT") && !Intrinsics.areEqual(var1, "DELETE") && !Intrinsics.areEqual(var1, "MOVE")) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public final boolean redirectsToGet(String var1) {
      Intrinsics.checkNotNullParameter(var1, "method");
      return Intrinsics.areEqual(var1, "PROPFIND") ^ true;
   }

   public final boolean redirectsWithBody(String var1) {
      Intrinsics.checkNotNullParameter(var1, "method");
      return Intrinsics.areEqual(var1, "PROPFIND");
   }
}
