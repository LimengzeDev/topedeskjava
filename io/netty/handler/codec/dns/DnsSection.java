package io.netty.handler.codec.dns;

public enum DnsSection {
   private static final DnsSection[] $VALUES;
   ADDITIONAL,
   ANSWER,
   AUTHORITY,
   QUESTION;

   static {
      DnsSection var1 = new DnsSection("QUESTION", 0);
      QUESTION = var1;
      DnsSection var2 = new DnsSection("ANSWER", 1);
      ANSWER = var2;
      DnsSection var0 = new DnsSection("AUTHORITY", 2);
      AUTHORITY = var0;
      DnsSection var3 = new DnsSection("ADDITIONAL", 3);
      ADDITIONAL = var3;
      $VALUES = new DnsSection[]{var1, var2, var0, var3};
   }
}
