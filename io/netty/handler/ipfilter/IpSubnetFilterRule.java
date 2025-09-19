package io.netty.handler.ipfilter;

import io.netty.util.internal.SocketUtils;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.Objects;

public final class IpSubnetFilterRule implements IpFilterRule {
   private final IpFilterRule filterRule;

   public IpSubnetFilterRule(String var1, int var2, IpFilterRuleType var3) {
      try {
         this.filterRule = selectFilterRule(SocketUtils.addressByName(var1), var2, var3);
      } catch (UnknownHostException var4) {
         throw new IllegalArgumentException("ipAddress", var4);
      }
   }

   public IpSubnetFilterRule(InetAddress var1, int var2, IpFilterRuleType var3) {
      this.filterRule = selectFilterRule(var1, var2, var3);
   }

   private static IpFilterRule selectFilterRule(InetAddress var0, int var1, IpFilterRuleType var2) {
      Objects.requireNonNull(var0, "ipAddress");
      Objects.requireNonNull(var2, "ruleType");
      if (var0 instanceof Inet4Address) {
         return new Ip4SubnetFilterRule((Inet4Address)var0, var1, var2);
      } else if (var0 instanceof Inet6Address) {
         return new Ip6SubnetFilterRule((Inet6Address)var0, var1, var2);
      } else {
         throw new IllegalArgumentException("Only IPv4 and IPv6 addresses are supported");
      }
   }

   public boolean matches(InetSocketAddress var1) {
      return this.filterRule.matches(var1);
   }

   public IpFilterRuleType ruleType() {
      return this.filterRule.ruleType();
   }

   private static final class Ip4SubnetFilterRule implements IpFilterRule {
      static final boolean $assertionsDisabled = false;
      private final int networkAddress;
      private final IpFilterRuleType ruleType;
      private final int subnetMask;

      private Ip4SubnetFilterRule(Inet4Address var1, int var2, IpFilterRuleType var3) {
         if (var2 >= 0 && var2 <= 32) {
            var2 = prefixToSubnetMask(var2);
            this.subnetMask = var2;
            this.networkAddress = ipToInt(var1) & var2;
            this.ruleType = var3;
         } else {
            throw new IllegalArgumentException(String.format("IPv4 requires the subnet prefix to be in range of [0,32]. The prefix was: %d", var2));
         }
      }

      // $FF: synthetic method
      Ip4SubnetFilterRule(Inet4Address var1, int var2, IpFilterRuleType var3, Object var4) {
         this(var1, var2, var3);
      }

      private static int ipToInt(Inet4Address var0) {
         byte[] var4 = var0.getAddress();
         byte var2 = var4[0];
         byte var1 = var4[1];
         byte var3 = var4[2];
         return var4[3] & 255 | (var2 & 255) << 24 | (var1 & 255) << 16 | (var3 & 255) << 8;
      }

      private static int prefixToSubnetMask(int var0) {
         return (int)(-1L & -1L << 32 - var0);
      }

      public boolean matches(InetSocketAddress var1) {
         InetAddress var5 = var1.getAddress();
         boolean var4 = var5 instanceof Inet4Address;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var2 = var3;
            if ((ipToInt((Inet4Address)var5) & this.subnetMask) == this.networkAddress) {
               var2 = true;
            }
         }

         return var2;
      }

      public IpFilterRuleType ruleType() {
         return this.ruleType;
      }
   }

   private static final class Ip6SubnetFilterRule implements IpFilterRule {
      static final boolean $assertionsDisabled = false;
      private static final BigInteger MINUS_ONE = BigInteger.valueOf(-1L);
      private final BigInteger networkAddress;
      private final IpFilterRuleType ruleType;
      private final BigInteger subnetMask;

      private Ip6SubnetFilterRule(Inet6Address var1, int var2, IpFilterRuleType var3) {
         if (var2 >= 0 && var2 <= 128) {
            BigInteger var4 = prefixToSubnetMask(var2);
            this.subnetMask = var4;
            this.networkAddress = ipToInt(var1).and(var4);
            this.ruleType = var3;
         } else {
            throw new IllegalArgumentException(String.format("IPv6 requires the subnet prefix to be in range of [0,128]. The prefix was: %d", var2));
         }
      }

      // $FF: synthetic method
      Ip6SubnetFilterRule(Inet6Address var1, int var2, IpFilterRuleType var3, Object var4) {
         this(var1, var2, var3);
      }

      private static BigInteger ipToInt(Inet6Address var0) {
         return new BigInteger(var0.getAddress());
      }

      private static BigInteger prefixToSubnetMask(int var0) {
         return MINUS_ONE.shiftLeft(128 - var0);
      }

      public boolean matches(InetSocketAddress var1) {
         InetAddress var2 = var1.getAddress();
         return var2 instanceof Inet6Address ? ipToInt((Inet6Address)var2).and(this.subnetMask).equals(this.networkAddress) : false;
      }

      public IpFilterRuleType ruleType() {
         return this.ruleType;
      }
   }
}
