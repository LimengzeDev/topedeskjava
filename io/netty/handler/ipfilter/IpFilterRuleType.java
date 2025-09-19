package io.netty.handler.ipfilter;

public enum IpFilterRuleType {
   private static final IpFilterRuleType[] $VALUES;
   ACCEPT,
   REJECT;

   static {
      IpFilterRuleType var0 = new IpFilterRuleType("ACCEPT", 0);
      ACCEPT = var0;
      IpFilterRuleType var1 = new IpFilterRuleType("REJECT", 1);
      REJECT = var1;
      $VALUES = new IpFilterRuleType[]{var0, var1};
   }
}
