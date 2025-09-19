package io.netty.handler.codec.dns;

import io.netty.util.collection.IntObjectHashMap;
import java.util.HashMap;
import java.util.Map;

public class DnsRecordType implements Comparable<DnsRecordType> {
   public static final DnsRecordType A;
   public static final DnsRecordType AAAA;
   public static final DnsRecordType AFSDB;
   public static final DnsRecordType ANY;
   public static final DnsRecordType APL;
   public static final DnsRecordType AXFR;
   private static final Map<String, DnsRecordType> BY_NAME;
   private static final IntObjectHashMap<DnsRecordType> BY_TYPE;
   public static final DnsRecordType CAA;
   public static final DnsRecordType CERT;
   public static final DnsRecordType CNAME;
   public static final DnsRecordType DHCID;
   public static final DnsRecordType DLV;
   public static final DnsRecordType DNAME;
   public static final DnsRecordType DNSKEY;
   public static final DnsRecordType DS;
   private static final String EXPECTED;
   public static final DnsRecordType HIP;
   public static final DnsRecordType IPSECKEY;
   public static final DnsRecordType IXFR;
   public static final DnsRecordType KEY;
   public static final DnsRecordType KX;
   public static final DnsRecordType LOC;
   public static final DnsRecordType MX;
   public static final DnsRecordType NAPTR;
   public static final DnsRecordType NS;
   public static final DnsRecordType NSEC;
   public static final DnsRecordType NSEC3;
   public static final DnsRecordType NSEC3PARAM;
   public static final DnsRecordType OPT;
   public static final DnsRecordType PTR;
   public static final DnsRecordType RP;
   public static final DnsRecordType RRSIG;
   public static final DnsRecordType SIG;
   public static final DnsRecordType SOA;
   public static final DnsRecordType SPF;
   public static final DnsRecordType SRV;
   public static final DnsRecordType SSHFP;
   public static final DnsRecordType TA;
   public static final DnsRecordType TKEY;
   public static final DnsRecordType TLSA;
   public static final DnsRecordType TSIG;
   public static final DnsRecordType TXT;
   private final int intValue;
   private final String name;
   private String text;

   static {
      DnsRecordType var10 = new DnsRecordType(1, "A");
      A = var10;
      DnsRecordType var14 = new DnsRecordType(2, "NS");
      NS = var14;
      DnsRecordType var17 = new DnsRecordType(5, "CNAME");
      CNAME = var17;
      DnsRecordType var22 = new DnsRecordType(6, "SOA");
      SOA = var22;
      DnsRecordType var23 = new DnsRecordType(12, "PTR");
      PTR = var23;
      DnsRecordType var33 = new DnsRecordType(15, "MX");
      MX = var33;
      DnsRecordType var8 = new DnsRecordType(16, "TXT");
      TXT = var8;
      DnsRecordType var15 = new DnsRecordType(17, "RP");
      RP = var15;
      DnsRecordType var26 = new DnsRecordType(18, "AFSDB");
      AFSDB = var26;
      DnsRecordType var31 = new DnsRecordType(24, "SIG");
      SIG = var31;
      DnsRecordType var18 = new DnsRecordType(25, "KEY");
      KEY = var18;
      DnsRecordType var19 = new DnsRecordType(28, "AAAA");
      AAAA = var19;
      DnsRecordType var35 = new DnsRecordType(29, "LOC");
      LOC = var35;
      DnsRecordType var12 = new DnsRecordType(33, "SRV");
      SRV = var12;
      DnsRecordType var24 = new DnsRecordType(35, "NAPTR");
      NAPTR = var24;
      DnsRecordType var29 = new DnsRecordType(36, "KX");
      KX = var29;
      DnsRecordType var20 = new DnsRecordType(37, "CERT");
      CERT = var20;
      DnsRecordType var38 = new DnsRecordType(39, "DNAME");
      DNAME = var38;
      DnsRecordType var36 = new DnsRecordType(41, "OPT");
      OPT = var36;
      DnsRecordType var34 = new DnsRecordType(42, "APL");
      APL = var34;
      DnsRecordType var6 = new DnsRecordType(43, "DS");
      DS = var6;
      DnsRecordType var13 = new DnsRecordType(44, "SSHFP");
      SSHFP = var13;
      DnsRecordType var7 = new DnsRecordType(45, "IPSECKEY");
      IPSECKEY = var7;
      DnsRecordType var2 = new DnsRecordType(46, "RRSIG");
      RRSIG = var2;
      DnsRecordType var16 = new DnsRecordType(47, "NSEC");
      NSEC = var16;
      DnsRecordType var42 = new DnsRecordType(48, "DNSKEY");
      DNSKEY = var42;
      DnsRecordType var25 = new DnsRecordType(49, "DHCID");
      DHCID = var25;
      DnsRecordType var40 = new DnsRecordType(50, "NSEC3");
      NSEC3 = var40;
      DnsRecordType var37 = new DnsRecordType(51, "NSEC3PARAM");
      NSEC3PARAM = var37;
      DnsRecordType var30 = new DnsRecordType(52, "TLSA");
      TLSA = var30;
      DnsRecordType var1 = new DnsRecordType(55, "HIP");
      HIP = var1;
      DnsRecordType var28 = new DnsRecordType(99, "SPF");
      SPF = var28;
      DnsRecordType var5 = new DnsRecordType(249, "TKEY");
      TKEY = var5;
      DnsRecordType var39 = new DnsRecordType(250, "TSIG");
      TSIG = var39;
      DnsRecordType var41 = new DnsRecordType(251, "IXFR");
      IXFR = var41;
      DnsRecordType var27 = new DnsRecordType(252, "AXFR");
      AXFR = var27;
      DnsRecordType var3 = new DnsRecordType(255, "ANY");
      ANY = var3;
      DnsRecordType var4 = new DnsRecordType(257, "CAA");
      CAA = var4;
      DnsRecordType var11 = new DnsRecordType(32768, "TA");
      TA = var11;
      DnsRecordType var21 = new DnsRecordType(32769, "DLV");
      DLV = var21;
      BY_NAME = new HashMap();
      BY_TYPE = new IntObjectHashMap();
      StringBuilder var32 = new StringBuilder(512);
      var32.append(" (expected: ");

      for(int var0 = 0; var0 < 40; ++var0) {
         DnsRecordType var9 = (new DnsRecordType[]{var10, var14, var17, var22, var23, var33, var8, var15, var26, var31, var18, var19, var35, var12, var24, var29, var20, var38, var36, var34, var6, var13, var7, var2, var16, var42, var25, var40, var37, var30, var1, var28, var5, var39, var41, var27, var3, var4, var11, var21})[var0];
         BY_NAME.put(var9.name(), var9);
         BY_TYPE.put(var9.intValue(), var9);
         var32.append(var9.name());
         var32.append('(');
         var32.append(var9.intValue());
         var32.append("), ");
      }

      var32.setLength(var32.length() - 2);
      var32.append(')');
      EXPECTED = var32.toString();
   }

   private DnsRecordType(int var1) {
      this(var1, "UNKNOWN");
   }

   public DnsRecordType(int var1, String var2) {
      if (('\uffff' & var1) == var1) {
         this.intValue = var1;
         this.name = var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("intValue: ");
         var3.append(var1);
         var3.append(" (expected: 0 ~ 65535)");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public static DnsRecordType valueOf(int var0) {
      DnsRecordType var2 = (DnsRecordType)BY_TYPE.get(var0);
      DnsRecordType var1 = var2;
      if (var2 == null) {
         var1 = new DnsRecordType(var0);
      }

      return var1;
   }

   public static DnsRecordType valueOf(String var0) {
      DnsRecordType var1 = (DnsRecordType)BY_NAME.get(var0);
      if (var1 != null) {
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("name: ");
         var2.append(var0);
         var2.append(EXPECTED);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public int compareTo(DnsRecordType var1) {
      return this.intValue() - var1.intValue();
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof DnsRecordType && ((DnsRecordType)var1).intValue == this.intValue) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public int hashCode() {
      return this.intValue;
   }

   public int intValue() {
      return this.intValue;
   }

   public String name() {
      return this.name;
   }

   public String toString() {
      String var2 = this.text;
      String var1 = var2;
      if (var2 == null) {
         StringBuilder var3 = new StringBuilder();
         var3.append(this.name);
         var3.append('(');
         var3.append(this.intValue());
         var3.append(')');
         var1 = var3.toString();
         this.text = var1;
      }

      return var1;
   }
}
