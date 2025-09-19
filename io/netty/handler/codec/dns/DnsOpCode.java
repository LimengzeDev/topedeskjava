package io.netty.handler.codec.dns;

import io.netty.util.internal.ObjectUtil;

public class DnsOpCode implements Comparable<DnsOpCode> {
   public static final DnsOpCode IQUERY = new DnsOpCode(1, "IQUERY");
   public static final DnsOpCode NOTIFY = new DnsOpCode(4, "NOTIFY");
   public static final DnsOpCode QUERY = new DnsOpCode(0, "QUERY");
   public static final DnsOpCode STATUS = new DnsOpCode(2, "STATUS");
   public static final DnsOpCode UPDATE = new DnsOpCode(5, "UPDATE");
   private final byte byteValue;
   private final String name;
   private String text;

   private DnsOpCode(int var1) {
      this(var1, "UNKNOWN");
   }

   public DnsOpCode(int var1, String var2) {
      this.byteValue = (byte)var1;
      this.name = (String)ObjectUtil.checkNotNull(var2, "name");
   }

   public static DnsOpCode valueOf(int var0) {
      if (var0 != 0) {
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 4) {
                  return var0 != 5 ? new DnsOpCode(var0) : UPDATE;
               } else {
                  return NOTIFY;
               }
            } else {
               return STATUS;
            }
         } else {
            return IQUERY;
         }
      } else {
         return QUERY;
      }
   }

   public byte byteValue() {
      return this.byteValue;
   }

   public int compareTo(DnsOpCode var1) {
      return this.byteValue - var1.byteValue;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof DnsOpCode)) {
         return false;
      } else {
         if (this.byteValue != ((DnsOpCode)var1).byteValue) {
            var2 = false;
         }

         return var2;
      }
   }

   public int hashCode() {
      return this.byteValue;
   }

   public String toString() {
      String var2 = this.text;
      String var1 = var2;
      if (var2 == null) {
         StringBuilder var3 = new StringBuilder();
         var3.append(this.name);
         var3.append('(');
         var3.append(this.byteValue & 255);
         var3.append(')');
         var1 = var3.toString();
         this.text = var1;
      }

      return var1;
   }
}
