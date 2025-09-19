package io.netty.handler.codec.dns;

import io.netty.util.internal.ObjectUtil;

public class DnsResponseCode implements Comparable<DnsResponseCode> {
   public static final DnsResponseCode BADALG = new DnsResponseCode(21, "BADALG");
   public static final DnsResponseCode BADKEY = new DnsResponseCode(17, "BADKEY");
   public static final DnsResponseCode BADMODE = new DnsResponseCode(19, "BADMODE");
   public static final DnsResponseCode BADNAME = new DnsResponseCode(20, "BADNAME");
   public static final DnsResponseCode BADTIME = new DnsResponseCode(18, "BADTIME");
   public static final DnsResponseCode BADVERS_OR_BADSIG = new DnsResponseCode(16, "BADVERS_OR_BADSIG");
   public static final DnsResponseCode FORMERR = new DnsResponseCode(1, "FormErr");
   public static final DnsResponseCode NOERROR = new DnsResponseCode(0, "NoError");
   public static final DnsResponseCode NOTAUTH = new DnsResponseCode(9, "NotAuth");
   public static final DnsResponseCode NOTIMP = new DnsResponseCode(4, "NotImp");
   public static final DnsResponseCode NOTZONE = new DnsResponseCode(10, "NotZone");
   public static final DnsResponseCode NXDOMAIN = new DnsResponseCode(3, "NXDomain");
   public static final DnsResponseCode NXRRSET = new DnsResponseCode(8, "NXRRSet");
   public static final DnsResponseCode REFUSED = new DnsResponseCode(5, "Refused");
   public static final DnsResponseCode SERVFAIL = new DnsResponseCode(2, "ServFail");
   public static final DnsResponseCode YXDOMAIN = new DnsResponseCode(6, "YXDomain");
   public static final DnsResponseCode YXRRSET = new DnsResponseCode(7, "YXRRSet");
   private final int code;
   private final String name;
   private String text;

   private DnsResponseCode(int var1) {
      this(var1, "UNKNOWN");
   }

   public DnsResponseCode(int var1, String var2) {
      if (var1 >= 0 && var1 <= 65535) {
         this.code = var1;
         this.name = (String)ObjectUtil.checkNotNull(var2, "name");
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("code: ");
         var3.append(var1);
         var3.append(" (expected: 0 ~ 65535)");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public static DnsResponseCode valueOf(int var0) {
      switch (var0) {
         case 0:
            return NOERROR;
         case 1:
            return FORMERR;
         case 2:
            return SERVFAIL;
         case 3:
            return NXDOMAIN;
         case 4:
            return NOTIMP;
         case 5:
            return REFUSED;
         case 6:
            return YXDOMAIN;
         case 7:
            return YXRRSET;
         case 8:
            return NXRRSET;
         case 9:
            return NOTAUTH;
         case 10:
            return NOTZONE;
         default:
            switch (var0) {
               case 16:
                  return BADVERS_OR_BADSIG;
               case 17:
                  return BADKEY;
               case 18:
                  return BADTIME;
               case 19:
                  return BADMODE;
               case 20:
                  return BADNAME;
               case 21:
                  return BADALG;
               default:
                  return new DnsResponseCode(var0);
            }
      }
   }

   public int compareTo(DnsResponseCode var1) {
      return this.intValue() - var1.intValue();
   }

   public boolean equals(Object var1) {
      boolean var3 = var1 instanceof DnsResponseCode;
      boolean var2 = false;
      if (!var3) {
         return false;
      } else {
         if (this.intValue() == ((DnsResponseCode)var1).intValue()) {
            var2 = true;
         }

         return var2;
      }
   }

   public int hashCode() {
      return this.intValue();
   }

   public int intValue() {
      return this.code;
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
