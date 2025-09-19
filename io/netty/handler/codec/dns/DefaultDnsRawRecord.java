package io.netty.handler.codec.dns;

import io.netty.buffer.ByteBuf;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

public class DefaultDnsRawRecord extends AbstractDnsRecord implements DnsRawRecord {
   private final ByteBuf content;

   public DefaultDnsRawRecord(String var1, DnsRecordType var2, int var3, long var4, ByteBuf var6) {
      super(var1, var2, var3, var4);
      this.content = (ByteBuf)ObjectUtil.checkNotNull(var6, "content");
   }

   public DefaultDnsRawRecord(String var1, DnsRecordType var2, long var3, ByteBuf var5) {
      this(var1, var2, 1, var3, var5);
   }

   public ByteBuf content() {
      return this.content;
   }

   public DnsRawRecord copy() {
      return this.replace(this.content().copy());
   }

   public DnsRawRecord duplicate() {
      return this.replace(this.content().duplicate());
   }

   public int refCnt() {
      return this.content().refCnt();
   }

   public boolean release() {
      return this.content().release();
   }

   public boolean release(int var1) {
      return this.content().release(var1);
   }

   public DnsRawRecord replace(ByteBuf var1) {
      return new DefaultDnsRawRecord(this.name(), this.type(), this.dnsClass(), this.timeToLive(), var1);
   }

   public DnsRawRecord retain() {
      this.content().retain();
      return this;
   }

   public DnsRawRecord retain(int var1) {
      this.content().retain(var1);
      return this;
   }

   public DnsRawRecord retainedDuplicate() {
      return this.replace(this.content().retainedDuplicate());
   }

   public String toString() {
      StringBuilder var3 = new StringBuilder(64);
      var3.append(StringUtil.simpleClassName((Object)this));
      var3.append('(');
      DnsRecordType var2 = this.type();
      if (var2 != DnsRecordType.OPT) {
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
      } else {
         var3.append("OPT flags:");
         var3.append(this.timeToLive());
         var3.append(" udp:");
         var3.append(this.dnsClass());
      }

      var3.append(' ');
      var3.append(this.content().readableBytes());
      var3.append("B)");
      return var3.toString();
   }

   public DnsRawRecord touch() {
      this.content().touch();
      return this;
   }

   public DnsRawRecord touch(Object var1) {
      this.content().touch(var1);
      return this;
   }
}
