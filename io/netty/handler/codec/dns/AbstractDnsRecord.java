package io.netty.handler.codec.dns;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.net.IDN;

public abstract class AbstractDnsRecord implements DnsRecord {
   private final short dnsClass;
   private int hashCode;
   private final String name;
   private final long timeToLive;
   private final DnsRecordType type;

   protected AbstractDnsRecord(String var1, DnsRecordType var2, int var3, long var4) {
      if (var4 >= 0L) {
         this.name = appendTrailingDot(IDN.toASCII((String)ObjectUtil.checkNotNull(var1, "name")));
         this.type = (DnsRecordType)ObjectUtil.checkNotNull(var2, "type");
         this.dnsClass = (short)var3;
         this.timeToLive = var4;
      } else {
         StringBuilder var6 = new StringBuilder();
         var6.append("timeToLive: ");
         var6.append(var4);
         var6.append(" (expected: >= 0)");
         throw new IllegalArgumentException(var6.toString());
      }
   }

   protected AbstractDnsRecord(String var1, DnsRecordType var2, long var3) {
      this(var1, var2, 1, var3);
   }

   private static String appendTrailingDot(String var0) {
      String var1 = var0;
      if (var0.length() > 0) {
         var1 = var0;
         if (var0.charAt(var0.length() - 1) != '.') {
            StringBuilder var2 = new StringBuilder();
            var2.append(var0);
            var2.append('.');
            var1 = var2.toString();
         }
      }

      return var1;
   }

   public int dnsClass() {
      return this.dnsClass & '\uffff';
   }

   public boolean equals(Object var1) {
      boolean var3 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof DnsRecord)) {
         return false;
      } else {
         DnsRecord var4 = (DnsRecord)var1;
         int var2 = this.hashCode;
         if (var2 != 0 && var2 != var4.hashCode()) {
            return false;
         } else {
            if (this.type().intValue() != var4.type().intValue() || this.dnsClass() != var4.dnsClass() || !this.name().equals(var4.name())) {
               var3 = false;
            }

            return var3;
         }
      }
   }

   public int hashCode() {
      int var1 = this.hashCode;
      if (var1 != 0) {
         return var1;
      } else {
         var1 = this.name.hashCode() * 31 + this.type().intValue() * 31 + this.dnsClass();
         this.hashCode = var1;
         return var1;
      }
   }

   public String name() {
      return this.name;
   }

   public long timeToLive() {
      return this.timeToLive;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(64);
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append('(');
      var1.append(this.name());
      var1.append(' ');
      var1.append(this.timeToLive());
      var1.append(' ');
      StringBuilder var2 = DnsMessageUtil.appendRecordClass(var1, this.dnsClass());
      var2.append(' ');
      var2.append(this.type().name());
      var2.append(')');
      return var1.toString();
   }

   public DnsRecordType type() {
      return this.type;
   }
}
