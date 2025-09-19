package io.netty.handler.codec.http;

import io.netty.util.concurrent.FastThreadLocal;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

@Deprecated
public final class HttpHeaderDateFormat extends SimpleDateFormat {
   private static final FastThreadLocal<HttpHeaderDateFormat> dateFormatThreadLocal = new FastThreadLocal<HttpHeaderDateFormat>() {
      protected HttpHeaderDateFormat initialValue() {
         return new HttpHeaderDateFormat();
      }
   };
   private static final long serialVersionUID = -925286159755905325L;
   private final SimpleDateFormat format1;
   private final SimpleDateFormat format2;

   private HttpHeaderDateFormat() {
      super("E, dd MMM yyyy HH:mm:ss z", Locale.ENGLISH);
      this.format1 = new HttpHeaderDateFormatObsolete1();
      this.format2 = new HttpHeaderDateFormatObsolete2();
      this.setTimeZone(TimeZone.getTimeZone("GMT"));
   }

   // $FF: synthetic method
   HttpHeaderDateFormat(Object var1) {
      this();
   }

   public static HttpHeaderDateFormat get() {
      return (HttpHeaderDateFormat)dateFormatThreadLocal.get();
   }

   public Date parse(String var1, ParsePosition var2) {
      Date var4 = super.parse(var1, var2);
      Date var3 = var4;
      if (var4 == null) {
         var3 = this.format1.parse(var1, var2);
      }

      var4 = var3;
      if (var3 == null) {
         var4 = this.format2.parse(var1, var2);
      }

      return var4;
   }

   private static final class HttpHeaderDateFormatObsolete1 extends SimpleDateFormat {
      private static final long serialVersionUID = -3178072504225114298L;

      HttpHeaderDateFormatObsolete1() {
         super("E, dd-MMM-yy HH:mm:ss z", Locale.ENGLISH);
         this.setTimeZone(TimeZone.getTimeZone("GMT"));
      }
   }

   private static final class HttpHeaderDateFormatObsolete2 extends SimpleDateFormat {
      private static final long serialVersionUID = 3010674519968303714L;

      HttpHeaderDateFormatObsolete2() {
         super("E MMM d HH:mm:ss yyyy", Locale.ENGLISH);
         this.setTimeZone(TimeZone.getTimeZone("GMT"));
      }
   }
}
