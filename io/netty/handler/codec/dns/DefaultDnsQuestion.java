package io.netty.handler.codec.dns;

import io.netty.util.internal.StringUtil;

public class DefaultDnsQuestion extends AbstractDnsRecord implements DnsQuestion {
   public DefaultDnsQuestion(String var1, DnsRecordType var2) {
      super(var1, var2, 0L);
   }

   public DefaultDnsQuestion(String var1, DnsRecordType var2, int var3) {
      super(var1, var2, var3, 0L);
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder(64);
      var2.append(StringUtil.simpleClassName((Object)this));
      var2.append('(');
      var2.append(this.name());
      var2.append(' ');
      StringBuilder var1 = DnsMessageUtil.appendRecordClass(var2, this.dnsClass());
      var1.append(' ');
      var1.append(this.type().name());
      var1.append(')');
      return var2.toString();
   }
}
