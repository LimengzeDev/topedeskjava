package io.netty.handler.codec.dns;

public interface DnsResponse extends DnsMessage {
   DnsResponse addRecord(DnsSection var1, int var2, DnsRecord var3);

   DnsResponse addRecord(DnsSection var1, DnsRecord var2);

   DnsResponse clear();

   DnsResponse clear(DnsSection var1);

   DnsResponseCode code();

   boolean isAuthoritativeAnswer();

   boolean isRecursionAvailable();

   boolean isTruncated();

   DnsResponse retain();

   DnsResponse retain(int var1);

   DnsResponse setAuthoritativeAnswer(boolean var1);

   DnsResponse setCode(DnsResponseCode var1);

   DnsResponse setId(int var1);

   DnsResponse setOpCode(DnsOpCode var1);

   DnsResponse setRecord(DnsSection var1, DnsRecord var2);

   DnsResponse setRecursionAvailable(boolean var1);

   DnsResponse setRecursionDesired(boolean var1);

   DnsResponse setTruncated(boolean var1);

   DnsResponse setZ(int var1);

   DnsResponse touch();

   DnsResponse touch(Object var1);
}
