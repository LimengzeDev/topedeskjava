package com.alibaba.sdk.android.httpdns.ranking;

public class IPRankingBean {
   String hostName;
   int port;

   public IPRankingBean(String var1, int var2) {
      this.hostName = var1;
      this.port = var2;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         IPRankingBean var3 = (IPRankingBean)var1;
         if (this.port == var3.port) {
            String var4 = this.hostName;
            if (var4 != null && var4.equals(var3.hostName)) {
               return var2;
            }
         }

         var2 = false;
         return var2;
      } else {
         return false;
      }
   }

   public String getHostName() {
      return this.hostName;
   }

   public int getPort() {
      return this.port;
   }

   public int hashCode() {
      String var2 = this.hostName;
      int var1;
      if (var2 == null) {
         var1 = 0;
      } else {
         var1 = var2.hashCode();
      }

      return (var1 + 217) * 31 + this.port;
   }
}
