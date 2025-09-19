package org.jsoup;

import java.io.IOException;

public class HttpStatusException extends IOException {
   private int statusCode;
   private String url;

   public HttpStatusException(String var1, int var2, String var3) {
      super(var1);
      this.statusCode = var2;
      this.url = var3;
   }

   public int getStatusCode() {
      return this.statusCode;
   }

   public String getUrl() {
      return this.url;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(super.toString());
      var1.append(". Status=");
      var1.append(this.statusCode);
      var1.append(", URL=");
      var1.append(this.url);
      return var1.toString();
   }
}
