package org.jsoup;

import java.io.IOException;

public class UnsupportedMimeTypeException extends IOException {
   private String mimeType;
   private String url;

   public UnsupportedMimeTypeException(String var1, String var2, String var3) {
      super(var1);
      this.mimeType = var2;
      this.url = var3;
   }

   public String getMimeType() {
      return this.mimeType;
   }

   public String getUrl() {
      return this.url;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(super.toString());
      var1.append(". Mimetype=");
      var1.append(this.mimeType);
      var1.append(", URL=");
      var1.append(this.url);
      return var1.toString();
   }
}
