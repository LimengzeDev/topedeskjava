package okhttp3.internal.http;

import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;

@Metadata(
   d1 = {"\u0000+\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\n\u001a\u000e\u0010\f\u001a\u0004\u0018\u00010\r*\u00020\u0005H\u0000\u001a\f\u0010\u000e\u001a\u00020\u0005*\u00020\rH\u0000\"\u0018\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00050\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\"\u000e\u0010\u0007\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000\"\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000b¨\u0006\u000f"},
   d2 = {"BROWSER_COMPATIBLE_DATE_FORMATS", "", "Ljava/text/DateFormat;", "[Ljava/text/DateFormat;", "BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS", "", "[Ljava/lang/String;", "MAX_DATE", "", "STANDARD_DATE_FORMAT", "okhttp3/internal/http/DatesKt$STANDARD_DATE_FORMAT$1", "Lokhttp3/internal/http/DatesKt$STANDARD_DATE_FORMAT$1;", "toHttpDateOrNull", "Ljava/util/Date;", "toHttpDateString", "okhttp"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class DatesKt {
   private static final DateFormat[] BROWSER_COMPATIBLE_DATE_FORMATS;
   private static final String[] BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS;
   public static final long MAX_DATE = 253402300799999L;
   private static final <undefinedtype> STANDARD_DATE_FORMAT = new ThreadLocal<DateFormat>() {
      protected DateFormat initialValue() {
         SimpleDateFormat var1 = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
         var1.setLenient(false);
         var1.setTimeZone(Util.UTC);
         return (DateFormat)var1;
      }
   };

   static {
      String[] var0 = new String[]{"EEE, dd MMM yyyy HH:mm:ss zzz", "EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z"};
      BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS = var0;
      BROWSER_COMPATIBLE_DATE_FORMATS = new DateFormat[var0.length];
   }

   public static final Date toHttpDateOrNull(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (((CharSequence)var0).length() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         return null;
      } else {
         ParsePosition var7 = new ParsePosition(0);
         Date var4 = ((DateFormat)STANDARD_DATE_FORMAT.get()).parse(var0, var7);
         if (var7.getIndex() == var0.length()) {
            return var4;
         } else {
            String[] var6 = BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS;
            synchronized(var6){}

            Throwable var10000;
            label395: {
               int var2;
               boolean var10001;
               try {
                  var2 = var6.length;
               } catch (Throwable var38) {
                  var10000 = var38;
                  var10001 = false;
                  break label395;
               }

               for(int var41 = 0; var41 < var2; ++var41) {
                  DateFormat[] var8;
                  try {
                     var8 = BROWSER_COMPATIBLE_DATE_FORMATS;
                  } catch (Throwable var37) {
                     var10000 = var37;
                     var10001 = false;
                     break label395;
                  }

                  DateFormat var5 = var8[var41];
                  DateFormat var42 = var5;
                  if (var5 == null) {
                     try {
                        SimpleDateFormat var43 = new SimpleDateFormat(BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS[var41], Locale.US);
                        var43.setTimeZone(Util.UTC);
                        var42 = (DateFormat)var43;
                     } catch (Throwable var36) {
                        var10000 = var36;
                        var10001 = false;
                        break label395;
                     }

                     var8[var41] = var42;
                  }

                  int var3;
                  try {
                     var7.setIndex(0);
                     var4 = var42.parse(var0, var7);
                     var3 = var7.getIndex();
                  } catch (Throwable var35) {
                     var10000 = var35;
                     var10001 = false;
                     break label395;
                  }

                  if (var3 != 0) {
                     return var4;
                  }
               }

               label369:
               try {
                  Unit var40 = Unit.INSTANCE;
                  return null;
               } catch (Throwable var34) {
                  var10000 = var34;
                  var10001 = false;
                  break label369;
               }
            }

            Throwable var39 = var10000;
            throw var39;
         }
      }
   }

   public static final String toHttpDateString(Date var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      String var1 = ((DateFormat)STANDARD_DATE_FORMAT.get()).format(var0);
      Intrinsics.checkNotNullExpressionValue(var1, "STANDARD_DATE_FORMAT.get().format(this)");
      return var1;
   }
}
