package okhttp3.internal;

import java.net.IDN;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.Buffer;

@Metadata(
   d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a0\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0002\u001a\"\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u001a\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\f\u0010\r\u001a\u00020\u0001*\u00020\u0003H\u0002\u001a\f\u0010\u000e\u001a\u0004\u0018\u00010\u0003*\u00020\u0003¨\u0006\u000f"},
   d2 = {"decodeIpv4Suffix", "", "input", "", "pos", "", "limit", "address", "", "addressOffset", "decodeIpv6", "Ljava/net/InetAddress;", "inet6AddressToAscii", "containsInvalidHostnameAsciiCodes", "toCanonicalHost", "okhttp"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class HostnamesKt {
   private static final boolean containsInvalidHostnameAsciiCodes(String var0) {
      int var3 = var0.length();

      for(int var2 = 0; var2 < var3; ++var2) {
         char var1 = var0.charAt(var2);
         if (Intrinsics.compare(var1, 31) <= 0 || Intrinsics.compare(var1, 127) >= 0) {
            return true;
         }

         if (StringsKt.indexOf$default((CharSequence)" #%/:?@[\\]", var1, 0, false, 6, (Object)null) != -1) {
            return true;
         }
      }

      return false;
   }

   private static final boolean decodeIpv4Suffix(String var0, int var1, int var2, byte[] var3, int var4) {
      int var6 = var4;
      int var5 = var1;

      while(true) {
         boolean var9 = false;
         if (var5 >= var2) {
            if (var6 == var4 + 4) {
               var9 = true;
            }

            return var9;
         }

         if (var6 == var3.length) {
            return false;
         }

         var1 = var5;
         if (var6 != var4) {
            if (var0.charAt(var5) != '.') {
               return false;
            }

            var1 = var5 + 1;
         }

         var5 = var1;

         int var7;
         for(var7 = 0; var5 < var2; ++var5) {
            char var8 = var0.charAt(var5);
            if (Intrinsics.compare(var8, 48) < 0 || Intrinsics.compare(var8, 57) > 0) {
               break;
            }

            if (var7 == 0 && var1 != var5) {
               return false;
            }

            var7 = var7 * 10 + var8 - 48;
            if (var7 > 255) {
               return false;
            }
         }

         if (var5 - var1 == 0) {
            return false;
         }

         var3[var6] = (byte)var7;
         ++var6;
      }
   }

   private static final InetAddress decodeIpv6(String var0, int var1, int var2) {
      byte[] var9 = new byte[16];
      int var3 = 0;
      int var4 = -1;
      int var6 = -1;
      int var5 = var1;

      int var7;
      while(true) {
         var1 = var3;
         var7 = var4;
         if (var5 >= var2) {
            break;
         }

         if (var3 == 16) {
            return null;
         }

         var7 = var5 + 2;
         if (var7 <= var2 && StringsKt.startsWith$default(var0, "::", var5, false, 4, (Object)null)) {
            if (var4 != -1) {
               return null;
            }

            var1 = var3 + 2;
            if (var7 == var2) {
               var7 = var1;
               break;
            }

            var4 = var1;
            var5 = var1;
            var1 = var7;
         } else {
            var1 = var5;
            if (var3 != 0) {
               if (!StringsKt.startsWith$default(var0, ":", var5, false, 4, (Object)null)) {
                  if (!StringsKt.startsWith$default(var0, ".", var5, false, 4, (Object)null)) {
                     return null;
                  }

                  if (!decodeIpv4Suffix(var0, var6, var2, var9, var3 - 2)) {
                     return null;
                  }

                  var1 = var3 + 2;
                  var7 = var4;
                  break;
               }

               var1 = var5 + 1;
            }

            var5 = var3;
         }

         var3 = var1;

         for(var6 = 0; var3 < var2; ++var3) {
            var7 = Util.parseHexDigit(var0.charAt(var3));
            if (var7 == -1) {
               break;
            }

            var6 = (var6 << 4) + var7;
         }

         var7 = var3 - var1;
         if (var7 == 0 || var7 > 4) {
            return null;
         }

         int var8 = var5 + 1;
         var9[var5] = (byte)(var6 >>> 8 & 255);
         var7 = var8 + 1;
         var9[var8] = (byte)(var6 & 255);
         var5 = var3;
         var3 = var7;
         var6 = var1;
      }

      if (var1 != 16) {
         if (var7 == -1) {
            return null;
         }

         var2 = var1 - var7;
         System.arraycopy(var9, var7, var9, 16 - var2, var2);
         Arrays.fill(var9, var7, 16 - var1 + var7, (byte)0);
      }

      return InetAddress.getByAddress(var9);
   }

   private static final String inet6AddressToAscii(byte[] var0) {
      byte var7 = 0;
      int var3 = -1;
      int var1 = 0;

      int var2;
      int var4;
      for(var2 = 0; var1 < var0.length; var2 = var4) {
         int var5;
         for(var5 = var1; var5 < 16 && var0[var5] == 0 && var0[var5 + 1] == 0; var5 += 2) {
         }

         int var8 = var5 - var1;
         int var6 = var3;
         var4 = var2;
         if (var8 > var2) {
            var6 = var3;
            var4 = var2;
            if (var8 >= 4) {
               var4 = var8;
               var6 = var1;
            }
         }

         var1 = var5 + 2;
         var3 = var6;
      }

      Buffer var9 = new Buffer();
      var1 = var7;

      while(var1 < var0.length) {
         if (var1 == var3) {
            var9.writeByte(58);
            var4 = var1 + var2;
            var1 = var4;
            if (var4 == 16) {
               var9.writeByte(58);
               var1 = var4;
            }
         } else {
            if (var1 > 0) {
               var9.writeByte(58);
            }

            var9.writeHexadecimalUnsignedLong((long)(Util.and((byte)var0[var1], 255) << 8 | Util.and((byte)var0[var1 + 1], 255)));
            var1 += 2;
         }
      }

      return var9.readUtf8();
   }

   public static final String toCanonicalHost(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      CharSequence var4 = (CharSequence)var0;
      CharSequence var3 = (CharSequence)":";
      boolean var1 = false;
      InetAddress var2 = null;
      if (StringsKt.contains$default(var4, var3, false, 2, (Object)null)) {
         if (StringsKt.startsWith$default(var0, "[", false, 2, (Object)null) && StringsKt.endsWith$default(var0, "]", false, 2, (Object)null)) {
            var2 = decodeIpv6(var0, 1, var0.length() - 1);
         } else {
            var2 = decodeIpv6(var0, 0, var0.length());
         }

         if (var2 == null) {
            return null;
         } else {
            byte[] var11 = var2.getAddress();
            if (var11.length == 16) {
               Intrinsics.checkNotNullExpressionValue(var11, "address");
               return inet6AddressToAscii(var11);
            } else if (var11.length == 4) {
               return var2.getHostAddress();
            } else {
               StringBuilder var10 = new StringBuilder();
               var10.append("Invalid IPv6 address: '");
               var10.append(var0);
               var10.append('\'');
               throw new AssertionError(var10.toString());
            }
         }
      } else {
         label79: {
            label68: {
               boolean var10001;
               try {
                  String var9 = IDN.toASCII(var0);
                  Intrinsics.checkNotNullExpressionValue(var9, "toASCII(host)");
                  Locale var8 = Locale.US;
                  Intrinsics.checkNotNullExpressionValue(var8, "US");
                  var0 = var9.toLowerCase(var8);
                  Intrinsics.checkNotNullExpressionValue(var0, "this as java.lang.String).toLowerCase(locale)");
               } catch (IllegalArgumentException var7) {
                  var10001 = false;
                  break label68;
               }

               label56: {
                  try {
                     if (((CharSequence)var0).length() != 0) {
                        break label56;
                     }
                  } catch (IllegalArgumentException var6) {
                     var10001 = false;
                     break label68;
                  }

                  var1 = true;
               }

               if (var1) {
                  return null;
               }

               try {
                  if (!containsInvalidHostnameAsciiCodes(var0)) {
                     return var0;
                  }

                  var0 = (String)null;
                  break label79;
               } catch (IllegalArgumentException var5) {
                  var10001 = false;
               }
            }

            var0 = var2;
            return var0;
         }

         var0 = var2;
         return var0;
      }
   }
}
