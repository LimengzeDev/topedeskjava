package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.util.CharsetUtil;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HttpVersion implements Comparable<HttpVersion> {
   public static final HttpVersion HTTP_1_0 = new HttpVersion("HTTP", 1, 0, false, true);
   private static final String HTTP_1_0_STRING = "HTTP/1.0";
   public static final HttpVersion HTTP_1_1 = new HttpVersion("HTTP", 1, 1, true, true);
   private static final String HTTP_1_1_STRING = "HTTP/1.1";
   private static final Pattern VERSION_PATTERN = Pattern.compile("(\\S+)/(\\d+)\\.(\\d+)");
   private final byte[] bytes;
   private final boolean keepAliveDefault;
   private final int majorVersion;
   private final int minorVersion;
   private final String protocolName;
   private final String text;

   public HttpVersion(String var1, int var2, int var3, boolean var4) {
      this(var1, var2, var3, var4, false);
   }

   private HttpVersion(String var1, int var2, int var3, boolean var4, boolean var5) {
      Objects.requireNonNull(var1, "protocolName");
      String var7 = var1.trim().toUpperCase();
      if (var7.isEmpty()) {
         throw new IllegalArgumentException("empty protocolName");
      } else {
         for(int var6 = 0; var6 < var7.length(); ++var6) {
            if (Character.isISOControl(var7.charAt(var6)) || Character.isWhitespace(var7.charAt(var6))) {
               throw new IllegalArgumentException("invalid character in protocolName");
            }
         }

         if (var2 >= 0) {
            if (var3 >= 0) {
               this.protocolName = var7;
               this.majorVersion = var2;
               this.minorVersion = var3;
               StringBuilder var8 = new StringBuilder();
               var8.append(var7);
               var8.append('/');
               var8.append(var2);
               var8.append('.');
               var8.append(var3);
               var1 = var8.toString();
               this.text = var1;
               this.keepAliveDefault = var4;
               if (var5) {
                  this.bytes = var1.getBytes(CharsetUtil.US_ASCII);
               } else {
                  this.bytes = null;
               }

            } else {
               throw new IllegalArgumentException("negative minorVersion");
            }
         } else {
            throw new IllegalArgumentException("negative majorVersion");
         }
      }
   }

   public HttpVersion(String var1, boolean var2) {
      Objects.requireNonNull(var1, "text");
      var1 = var1.trim().toUpperCase();
      if (!var1.isEmpty()) {
         Matcher var5 = VERSION_PATTERN.matcher(var1);
         StringBuilder var6;
         if (var5.matches()) {
            var1 = var5.group(1);
            this.protocolName = var1;
            int var4 = Integer.parseInt(var5.group(2));
            this.majorVersion = var4;
            int var3 = Integer.parseInt(var5.group(3));
            this.minorVersion = var3;
            var6 = new StringBuilder();
            var6.append(var1);
            var6.append('/');
            var6.append(var4);
            var6.append('.');
            var6.append(var3);
            this.text = var6.toString();
            this.keepAliveDefault = var2;
            this.bytes = null;
         } else {
            var6 = new StringBuilder();
            var6.append("invalid version format: ");
            var6.append(var1);
            throw new IllegalArgumentException(var6.toString());
         }
      } else {
         throw new IllegalArgumentException("empty text");
      }
   }

   public static HttpVersion valueOf(String var0) {
      Objects.requireNonNull(var0, "text");
      String var2 = var0.trim();
      if (!var2.isEmpty()) {
         HttpVersion var1 = version0(var2);
         HttpVersion var3 = var1;
         if (var1 == null) {
            var3 = new HttpVersion(var2, true);
         }

         return var3;
      } else {
         throw new IllegalArgumentException("text is empty (possibly HTTP/0.9)");
      }
   }

   private static HttpVersion version0(String var0) {
      if ("HTTP/1.1".equals(var0)) {
         return HTTP_1_1;
      } else {
         return "HTTP/1.0".equals(var0) ? HTTP_1_0 : null;
      }
   }

   public int compareTo(HttpVersion var1) {
      int var2 = this.protocolName().compareTo(var1.protocolName());
      if (var2 != 0) {
         return var2;
      } else {
         var2 = this.majorVersion() - var1.majorVersion();
         return var2 != 0 ? var2 : this.minorVersion() - var1.minorVersion();
      }
   }

   void encode(ByteBuf var1) {
      byte[] var2 = this.bytes;
      if (var2 == null) {
         var1.writeCharSequence(this.text, CharsetUtil.US_ASCII);
      } else {
         var1.writeBytes(var2);
      }

   }

   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof HttpVersion;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         HttpVersion var4 = (HttpVersion)var1;
         var2 = var3;
         if (this.minorVersion() == var4.minorVersion()) {
            var2 = var3;
            if (this.majorVersion() == var4.majorVersion()) {
               var2 = var3;
               if (this.protocolName().equals(var4.protocolName())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public int hashCode() {
      return (this.protocolName().hashCode() * 31 + this.majorVersion()) * 31 + this.minorVersion();
   }

   public boolean isKeepAliveDefault() {
      return this.keepAliveDefault;
   }

   public int majorVersion() {
      return this.majorVersion;
   }

   public int minorVersion() {
      return this.minorVersion;
   }

   public String protocolName() {
      return this.protocolName;
   }

   public String text() {
      return this.text;
   }

   public String toString() {
      return this.text();
   }
}
