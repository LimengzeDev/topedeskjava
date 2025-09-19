package io.netty.handler.codec.dns;

import io.netty.util.internal.StringUtil;

public abstract class AbstractDnsOptPseudoRrRecord extends AbstractDnsRecord implements DnsOptPseudoRecord {
   protected AbstractDnsOptPseudoRrRecord(int var1) {
      super("", DnsRecordType.OPT, var1, 0L);
   }

   protected AbstractDnsOptPseudoRrRecord(int var1, int var2, int var3) {
      super("", DnsRecordType.OPT, var1, packIntoLong(var2, var3));
   }

   private static long packIntoLong(int var0, int var1) {
      return (long)((var0 & 255) << 24 | (var1 & 255) << 16 | 0 | 0) & 4294967295L;
   }

   public int extendedRcode() {
      return (short)((int)this.timeToLive() >> 24 & 255);
   }

   public int flags() {
      return (short)((short)((int)this.timeToLive()) & 255);
   }

   public String toString() {
      return this.toStringBuilder().toString();
   }

   final StringBuilder toStringBuilder() {
      StringBuilder var1 = new StringBuilder(64);
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append('(');
      var1.append("OPT flags:");
      var1.append(this.flags());
      var1.append(" version:");
      var1.append(this.version());
      var1.append(" extendedRecode:");
      var1.append(this.extendedRcode());
      var1.append(" udp:");
      var1.append(this.dnsClass());
      var1.append(')');
      return var1;
   }

   public int version() {
      return (short)((int)this.timeToLive() >> 16 & 255);
   }
}
