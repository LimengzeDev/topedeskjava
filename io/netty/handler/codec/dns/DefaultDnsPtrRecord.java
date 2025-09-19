package io.netty.handler.codec.dns;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

public class DefaultDnsPtrRecord extends AbstractDnsRecord implements DnsPtrRecord {
   private final String hostname;

   public DefaultDnsPtrRecord(String var1, int var2, long var3, String var5) {
      super(var1, DnsRecordType.PTR, var2, var3);
      this.hostname = (String)ObjectUtil.checkNotNull(var5, "hostname");
   }

   public String hostname() {
      return this.hostname;
   }

   public String toString() {
      StringBuilder var3 = new StringBuilder(64);
      var3.append(StringUtil.simpleClassName((Object)this));
      var3.append('(');
      DnsRecordType var2 = this.type();
      String var1;
      if (this.name().isEmpty()) {
         var1 = "<root>";
      } else {
         var1 = this.name();
      }

      var3.append(var1);
      var3.append(' ');
      var3.append(this.timeToLive());
      var3.append(' ');
      StringBuilder var4 = DnsMessageUtil.appendRecordClass(var3, this.dnsClass());
      var4.append(' ');
      var4.append(var2.name());
      var3.append(' ');
      var3.append(this.hostname);
      return var3.toString();
   }
}
