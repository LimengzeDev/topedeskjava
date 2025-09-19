package okhttp3.internal.http2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.Util;
import okio.ByteString;

@Metadata(
   d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000bJ\u0015\u0010\"\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u000bH\u0000¢\u0006\u0002\b#J.\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000bR\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0014\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000¨\u0006)"},
   d2 = {"Lokhttp3/internal/http2/Http2;", "", "()V", "BINARY", "", "", "[Ljava/lang/String;", "CONNECTION_PREFACE", "Lokio/ByteString;", "FLAGS", "FLAG_ACK", "", "FLAG_COMPRESSED", "FLAG_END_HEADERS", "FLAG_END_PUSH_PROMISE", "FLAG_END_STREAM", "FLAG_NONE", "FLAG_PADDED", "FLAG_PRIORITY", "FRAME_NAMES", "INITIAL_MAX_FRAME_SIZE", "TYPE_CONTINUATION", "TYPE_DATA", "TYPE_GOAWAY", "TYPE_HEADERS", "TYPE_PING", "TYPE_PRIORITY", "TYPE_PUSH_PROMISE", "TYPE_RST_STREAM", "TYPE_SETTINGS", "TYPE_WINDOW_UPDATE", "formatFlags", "type", "flags", "formattedType", "formattedType$okhttp", "frameLog", "inbound", "", "streamId", "length", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class Http2 {
   private static final String[] BINARY;
   public static final ByteString CONNECTION_PREFACE;
   private static final String[] FLAGS;
   public static final int FLAG_ACK = 1;
   public static final int FLAG_COMPRESSED = 32;
   public static final int FLAG_END_HEADERS = 4;
   public static final int FLAG_END_PUSH_PROMISE = 4;
   public static final int FLAG_END_STREAM = 1;
   public static final int FLAG_NONE = 0;
   public static final int FLAG_PADDED = 8;
   public static final int FLAG_PRIORITY = 32;
   private static final String[] FRAME_NAMES;
   public static final int INITIAL_MAX_FRAME_SIZE = 16384;
   public static final Http2 INSTANCE = new Http2();
   public static final int TYPE_CONTINUATION = 9;
   public static final int TYPE_DATA = 0;
   public static final int TYPE_GOAWAY = 7;
   public static final int TYPE_HEADERS = 1;
   public static final int TYPE_PING = 6;
   public static final int TYPE_PRIORITY = 2;
   public static final int TYPE_PUSH_PROMISE = 5;
   public static final int TYPE_RST_STREAM = 3;
   public static final int TYPE_SETTINGS = 4;
   public static final int TYPE_WINDOW_UPDATE = 8;

   static {
      CONNECTION_PREFACE = ByteString.Companion.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
      FRAME_NAMES = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
      FLAGS = new String[64];
      String[] var7 = new String[256];
      byte var2 = 0;

      int var0;
      for(var0 = 0; var0 < 256; ++var0) {
         String var6 = Integer.toBinaryString(var0);
         Intrinsics.checkNotNullExpressionValue(var6, "toBinaryString(it)");
         var7[var0] = StringsKt.replace$default(Util.format("%8s", var6), ' ', '0', false, 4, (Object)null);
      }

      BINARY = var7;
      var7 = FLAGS;
      var7[0] = "";
      var7[1] = "END_STREAM";
      int[] var9 = new int[]{1};
      var7[8] = "PADDED";

      int var1;
      for(var0 = 0; var0 < 1; var7[var1 | 8] = Intrinsics.stringPlus(var7[var1], "|PADDED")) {
         var1 = var9[var0];
         ++var0;
         var7 = FLAGS;
      }

      var7 = FLAGS;
      var7[4] = "END_HEADERS";
      var7[32] = "PRIORITY";
      var7[36] = "END_HEADERS|PRIORITY";
      var1 = 0;

      while(var1 < 3) {
         int var4 = (new int[]{4, 32, 36})[var1];
         int var3 = var1 + 1;
         var0 = 0;

         while(true) {
            var1 = var3;
            if (var0 >= 1) {
               break;
            }

            var1 = var9[var0];
            ++var0;
            var7 = FLAGS;
            int var5 = var1 | var4;
            StringBuilder var8 = new StringBuilder();
            var8.append(var7[var1]);
            var8.append('|');
            var8.append(var7[var4]);
            var7[var5] = var8.toString();
            var8 = new StringBuilder();
            var8.append(var7[var1]);
            var8.append('|');
            var8.append(var7[var4]);
            var8.append("|PADDED");
            var7[var5 | 8] = var8.toString();
         }
      }

      var1 = FLAGS.length;

      for(var0 = var2; var0 < var1; ++var0) {
         String[] var10 = FLAGS;
         if (var10[var0] == null) {
            var10[var0] = BINARY[var0];
         }
      }

   }

   private Http2() {
   }

   public final String formatFlags(int var1, int var2) {
      if (var2 == 0) {
         return "";
      } else {
         if (var1 != 2 && var1 != 3) {
            String var5;
            if (var1 == 4 || var1 == 6) {
               if (var2 == 1) {
                  var5 = "ACK";
               } else {
                  var5 = BINARY[var2];
               }

               return var5;
            }

            if (var1 != 7 && var1 != 8) {
               String[] var3 = FLAGS;
               if (var2 < var3.length) {
                  var5 = var3[var2];
                  Intrinsics.checkNotNull(var5);
               } else {
                  var5 = BINARY[var2];
               }

               String var4 = var5;
               if (var1 == 5 && (var2 & 4) != 0) {
                  var5 = StringsKt.replace$default(var5, "HEADERS", "PUSH_PROMISE", false, 4, (Object)null);
               } else {
                  var5 = var5;
                  if (var1 == 0) {
                     var5 = var4;
                     if ((var2 & 32) != 0) {
                        var5 = StringsKt.replace$default(var4, "PRIORITY", "COMPRESSED", false, 4, (Object)null);
                     }
                  }
               }

               return var5;
            }
         }

         return BINARY[var2];
      }
   }

   public final String formattedType$okhttp(int var1) {
      String[] var2 = FRAME_NAMES;
      String var3;
      if (var1 < var2.length) {
         var3 = var2[var1];
      } else {
         var3 = Util.format("0x%02x", var1);
      }

      return var3;
   }

   public final String frameLog(boolean var1, int var2, int var3, int var4, int var5) {
      String var7 = this.formattedType$okhttp(var4);
      String var8 = this.formatFlags(var4, var5);
      String var6;
      if (var1) {
         var6 = "<<";
      } else {
         var6 = ">>";
      }

      return Util.format("%s 0x%08x %5d %-13s %s", var6, var2, var3, var7, var8);
   }
}
