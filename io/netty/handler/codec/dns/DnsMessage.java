package io.netty.handler.codec.dns;

import io.netty.util.ReferenceCounted;

public interface DnsMessage extends ReferenceCounted {
   DnsMessage addRecord(DnsSection var1, int var2, DnsRecord var3);

   DnsMessage addRecord(DnsSection var1, DnsRecord var2);

   DnsMessage clear();

   DnsMessage clear(DnsSection var1);

   int count();

   int count(DnsSection var1);

   int id();

   boolean isRecursionDesired();

   DnsOpCode opCode();

   <T extends DnsRecord> T recordAt(DnsSection var1);

   <T extends DnsRecord> T recordAt(DnsSection var1, int var2);

   <T extends DnsRecord> T removeRecord(DnsSection var1, int var2);

   DnsMessage retain();

   DnsMessage retain(int var1);

   DnsMessage setId(int var1);

   DnsMessage setOpCode(DnsOpCode var1);

   DnsMessage setRecord(DnsSection var1, DnsRecord var2);

   <T extends DnsRecord> T setRecord(DnsSection var1, int var2, DnsRecord var3);

   DnsMessage setRecursionDesired(boolean var1);

   DnsMessage setZ(int var1);

   DnsMessage touch();

   DnsMessage touch(Object var1);

   int z();
}
