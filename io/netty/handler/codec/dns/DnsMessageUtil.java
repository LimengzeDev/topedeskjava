package io.netty.handler.codec.dns;

import io.netty.channel.AddressedEnvelope;
import io.netty.util.internal.StringUtil;
import java.net.SocketAddress;

final class DnsMessageUtil {
   private DnsMessageUtil() {
   }

   private static StringBuilder appendAddresses(StringBuilder var0, DnsMessage var1) {
      if (!(var1 instanceof AddressedEnvelope)) {
         return var0;
      } else {
         AddressedEnvelope var2 = (AddressedEnvelope)var1;
         SocketAddress var3 = var2.sender();
         if (var3 != null) {
            var0.append("from: ");
            var0.append(var3);
            var0.append(", ");
         }

         var3 = var2.recipient();
         if (var3 != null) {
            var0.append("to: ");
            var0.append(var3);
            var0.append(", ");
         }

         return var0;
      }
   }

   private static void appendAllRecords(StringBuilder var0, DnsMessage var1) {
      appendRecords(var0, var1, DnsSection.QUESTION);
      appendRecords(var0, var1, DnsSection.ANSWER);
      appendRecords(var0, var1, DnsSection.AUTHORITY);
      appendRecords(var0, var1, DnsSection.ADDITIONAL);
   }

   static StringBuilder appendQuery(StringBuilder var0, DnsQuery var1) {
      appendQueryHeader(var0, var1);
      appendAllRecords(var0, var1);
      return var0;
   }

   private static void appendQueryHeader(StringBuilder var0, DnsQuery var1) {
      var0.append(StringUtil.simpleClassName((Object)var1));
      var0.append('(');
      StringBuilder var2 = appendAddresses(var0, var1);
      var2.append(var1.id());
      var2.append(", ");
      var2.append(var1.opCode());
      if (var1.isRecursionDesired()) {
         var0.append(", RD");
      }

      if (var1.z() != 0) {
         var0.append(", Z: ");
         var0.append(var1.z());
      }

      var0.append(')');
   }

   static StringBuilder appendRecordClass(StringBuilder var0, int var1) {
      var1 &= 65535;
      String var2;
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 != 4) {
                  if (var1 != 254) {
                     if (var1 != 255) {
                        var2 = null;
                     } else {
                        var2 = "ANY";
                     }
                  } else {
                     var2 = "NONE";
                  }
               } else {
                  var2 = "HESIOD";
               }
            } else {
               var2 = "CHAOS";
            }
         } else {
            var2 = "CSNET";
         }
      } else {
         var2 = "IN";
      }

      if (var2 != null) {
         var0.append(var2);
      } else {
         var0.append("UNKNOWN(");
         var0.append(var1);
         var0.append(')');
      }

      return var0;
   }

   private static void appendRecords(StringBuilder var0, DnsMessage var1, DnsSection var2) {
      int var4 = var1.count(var2);

      for(int var3 = 0; var3 < var4; ++var3) {
         var0.append(StringUtil.NEWLINE);
         var0.append('\t');
         var0.append(var1.recordAt(var2, var3));
      }

   }

   static StringBuilder appendResponse(StringBuilder var0, DnsResponse var1) {
      appendResponseHeader(var0, var1);
      appendAllRecords(var0, var1);
      return var0;
   }

   private static void appendResponseHeader(StringBuilder var0, DnsResponse var1) {
      var0.append(StringUtil.simpleClassName((Object)var1));
      var0.append('(');
      StringBuilder var5 = appendAddresses(var0, var1);
      var5.append(var1.id());
      var5.append(", ");
      var5.append(var1.opCode());
      var5.append(", ");
      var5.append(var1.code());
      var5.append(',');
      boolean var4 = var1.isRecursionDesired();
      boolean var3 = false;
      boolean var2;
      if (var4) {
         var0.append(" RD");
         var2 = false;
      } else {
         var2 = true;
      }

      if (var1.isAuthoritativeAnswer()) {
         var0.append(" AA");
         var2 = false;
      }

      if (var1.isTruncated()) {
         var0.append(" TC");
         var2 = false;
      }

      if (var1.isRecursionAvailable()) {
         var0.append(" RA");
         var2 = var3;
      }

      if (var1.z() != 0) {
         if (!var2) {
            var0.append(',');
         }

         var0.append(" Z: ");
         var0.append(var1.z());
      }

      if (var2) {
         var0.setCharAt(var0.length() - 1, ')');
      } else {
         var0.append(')');
      }

   }
}
