package io.netty.handler.codec.http;

import io.netty.util.internal.ObjectUtil;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;

public class QueryStringEncoder {
   private final String charsetName;
   private boolean hasParams;
   private final StringBuilder uriBuilder;

   public QueryStringEncoder(String var1) {
      this(var1, HttpConstants.DEFAULT_CHARSET);
   }

   public QueryStringEncoder(String var1, Charset var2) {
      this.uriBuilder = new StringBuilder(var1);
      this.charsetName = var2.name();
   }

   private static void appendComponent(String var0, String var1, StringBuilder var2) {
      try {
         var0 = URLEncoder.encode(var0, var1);
      } catch (UnsupportedEncodingException var6) {
         throw new UnsupportedCharsetException(var1);
      }

      int var4 = var0.indexOf(43);
      if (var4 == -1) {
         var2.append(var0);
      } else {
         var2.append(var0, 0, var4);
         var2.append("%20");
         int var5 = var0.length();

         while(true) {
            ++var4;
            if (var4 >= var5) {
               return;
            }

            char var3 = var0.charAt(var4);
            if (var3 != '+') {
               var2.append(var3);
            } else {
               var2.append("%20");
            }
         }
      }
   }

   public void addParam(String var1, String var2) {
      ObjectUtil.checkNotNull(var1, "name");
      if (this.hasParams) {
         this.uriBuilder.append('&');
      } else {
         this.uriBuilder.append('?');
         this.hasParams = true;
      }

      appendComponent(var1, this.charsetName, this.uriBuilder);
      if (var2 != null) {
         this.uriBuilder.append('=');
         appendComponent(var2, this.charsetName, this.uriBuilder);
      }

   }

   public String toString() {
      return this.uriBuilder.toString();
   }

   public URI toUri() throws URISyntaxException {
      return new URI(this.toString());
   }
}
