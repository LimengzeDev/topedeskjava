package io.netty.handler.codec.dns;

public interface DnsQuery extends DnsMessage {
   DnsQuery addRecord(DnsSection var1, int var2, DnsRecord var3);

   DnsQuery addRecord(DnsSection var1, DnsRecord var2);

   DnsQuery clear();

   DnsQuery clear(DnsSection var1);

   DnsQuery retain();

   DnsQuery retain(int var1);

   DnsQuery setId(int var1);

   DnsQuery setOpCode(DnsOpCode var1);

   DnsQuery setRecord(DnsSection var1, DnsRecord var2);

   DnsQuery setRecursionDesired(boolean var1);

   DnsQuery setZ(int var1);

   DnsQuery touch();

   DnsQuery touch(Object var1);
}
