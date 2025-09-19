package io.netty.resolver;

public enum ResolvedAddressTypes {
   private static final ResolvedAddressTypes[] $VALUES;
   IPV4_ONLY,
   IPV4_PREFERRED,
   IPV6_ONLY,
   IPV6_PREFERRED;

   static {
      ResolvedAddressTypes var1 = new ResolvedAddressTypes("IPV4_ONLY", 0);
      IPV4_ONLY = var1;
      ResolvedAddressTypes var3 = new ResolvedAddressTypes("IPV6_ONLY", 1);
      IPV6_ONLY = var3;
      ResolvedAddressTypes var0 = new ResolvedAddressTypes("IPV4_PREFERRED", 2);
      IPV4_PREFERRED = var0;
      ResolvedAddressTypes var2 = new ResolvedAddressTypes("IPV6_PREFERRED", 3);
      IPV6_PREFERRED = var2;
      $VALUES = new ResolvedAddressTypes[]{var1, var3, var0, var2};
   }
}
