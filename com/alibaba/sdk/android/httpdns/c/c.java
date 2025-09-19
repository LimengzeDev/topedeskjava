package com.alibaba.sdk.android.httpdns.c;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.util.Arrays;

public class c extends b implements d {
   private int a = 0;
   private long a = 0L;
   private final com.alibaba.sdk.android.httpdns.f.b a;
   private int b = 0;
   private int c = 0;
   private int d = 0;

   public c(com.alibaba.sdk.android.httpdns.f.b var1, String[] var2, int[] var3, String[] var4, int[] var5) {
      super(var2, var3, var4, var5, var1.d());
      this.a = var1;
   }

   private boolean a(String[] var1, int[] var2, String var3, int var4) {
      boolean var6 = false;
      if (var1 != null && var1.length != 0) {
         for(int var5 = 0; var5 != var1.length; ++var5) {
            if (TextUtils.equals(var1[var5], var3)) {
               if (var2 == null) {
                  if (var4 <= 0) {
                     var6 = true;
                  }

                  return var6;
               }

               if (var5 < var2.length) {
                  if (var2[var5] == var4) {
                     return true;
                  }
               } else if (var4 <= 0) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private boolean d(String var1, int var2) {
      String[] var6 = this.b();
      int[] var5 = this.b();
      boolean var4 = false;
      if (var6 == null) {
         return false;
      } else {
         boolean var3 = var4;
         if (var1.equals(var6[this.b])) {
            if (var5 != null && var5[this.b] != var2) {
               var3 = var4;
            } else {
               var2 = this.b + 1;
               this.b = var2;
               if (var2 >= var6.length) {
                  this.b = 0;
               }

               var3 = var4;
               if (this.b == this.a) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public int a() {
      int[] var2 = this.b();
      if (var2 != null) {
         int var1 = this.b;
         if (var1 < var2.length && var1 >= 0) {
            return CommonUtil.getPort(var2[var1], this.a.e());
         }
      }

      return CommonUtil.getPort(-1, this.a.e());
   }

   public void a(SharedPreferences.Editor var1) {
      var1.putString("serverIps", CommonUtil.translateStringArray(this.b()));
      var1.putString("ports", CommonUtil.translateIntArray(this.b()));
      var1.putInt("current", this.b);
      var1.putInt("last", this.a);
      var1.putString("serverIpsIpv6", CommonUtil.translateStringArray(this.a()));
      var1.putString("portsIpv6", CommonUtil.translateIntArray(this.a()));
      var1.putInt("currentIpv6", this.d);
      var1.putInt("lastIpv6", this.c);
      var1.putLong("servers_last_updated_time", this.a);
      var1.putString("server_region", this.a());
   }

   public void a(SharedPreferences var1) {
      String var3 = var1.getString("server_region", this.a());
      if (CommonUtil.regionEquals(var3, this.a())) {
         if (HttpDnsLog.a()) {
            StringBuilder var4 = new StringBuilder();
            var4.append("restore service ip of ");
            String var2;
            if (TextUtils.isEmpty(var3)) {
               var2 = "default";
            } else {
               var2 = var3;
            }

            var4.append(var2);
            HttpDnsLog.a(var4.toString());
         }

         this.a(var3, CommonUtil.parseStringArray(var1.getString("serverIps", CommonUtil.translateStringArray(this.b()))), CommonUtil.parsePorts(var1.getString("ports", CommonUtil.translateIntArray(this.b()))), CommonUtil.parseStringArray(var1.getString("serverIpsIpv6", CommonUtil.translateStringArray(this.a()))), CommonUtil.parsePorts(var1.getString("portsIpv6", CommonUtil.translateIntArray(this.a()))));
         this.a = var1.getLong("servers_last_updated_time", 0L);
      }

   }

   public void a(String[] var1, int[] var2) {
      synchronized(this){}

      Throwable var10000;
      label477: {
         String[] var5;
         int[] var6;
         String var7;
         boolean var10001;
         try {
            var5 = this.b();
            var6 = this.b();
            var7 = this.a();
            if (var5.length != var1.length) {
               if (HttpDnsLog.a()) {
                  StringBuilder var40 = new StringBuilder();
                  var40.append("abort rank server ip count changed, current ips: ");
                  var40.append(Arrays.toString(var5));
                  var40.append(", sorted ips: ");
                  var40.append(Arrays.toString(var1));
                  HttpDnsLog.a(var40.toString());
               }

               return;
            }
         } catch (Throwable var36) {
            var10000 = var36;
            var10001 = false;
            break label477;
         }

         int var3 = 0;

         while(true) {
            try {
               if (var3 == var1.length) {
                  break;
               }
            } catch (Throwable var38) {
               var10000 = var38;
               var10001 = false;
               break label477;
            }

            String var8 = var1[var3];
            int var4;
            if (var2 == null) {
               var4 = -1;
            } else {
               var4 = var2[var3];
            }

            try {
               if (!this.a(var5, var6, var8, var4)) {
                  if (HttpDnsLog.a()) {
                     StringBuilder var42 = new StringBuilder();
                     var42.append("abort rank server ip as changed, current ips: ");
                     var42.append(Arrays.toString(var5));
                     var42.append(", ports: ");
                     var42.append(Arrays.toString(var6));
                     var42.append(", sorted ips: ");
                     var42.append(Arrays.toString(var1));
                     var42.append(", ports: ");
                     var42.append(Arrays.toString(var2));
                     HttpDnsLog.a(var42.toString());
                  }

                  return;
               }
            } catch (Throwable var37) {
               var10000 = var37;
               var10001 = false;
               break label477;
            }

            ++var3;
         }

         try {
            if (HttpDnsLog.a()) {
               StringBuilder var41 = new StringBuilder();
               var41.append("update ranked server ips: ");
               var41.append(Arrays.toString(var1));
               var41.append(", ports: ");
               var41.append(Arrays.toString(var2));
               HttpDnsLog.a(var41.toString());
            }
         } catch (Throwable var35) {
            var10000 = var35;
            var10001 = false;
            break label477;
         }

         try {
            if (this.a(var7, var1, var2)) {
               this.a = 0;
               this.b = 0;
            }
         } catch (Throwable var34) {
            var10000 = var34;
            var10001 = false;
            break label477;
         }

         return;
      }

      Throwable var39 = var10000;
      throw var39;
   }

   public boolean a() {
      boolean var1;
      if (System.currentTimeMillis() - this.a >= 86400000L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean a(String var1, int var2) {
      String[] var5 = this.b();
      int[] var4 = this.b();
      if (var5 == null) {
         return false;
      } else if (var5[this.b].equals(var1) && (var4 == null || var4[this.b] == var2)) {
         int var3 = this.a;
         var2 = this.b;
         if (var3 != var2) {
            this.a = var2;
            this.a.a();
         }

         return true;
      } else {
         return false;
      }
   }

   public int b() {
      int[] var2 = this.a();
      if (var2 != null) {
         int var1 = this.d;
         if (var1 < var2.length && var1 >= 0) {
            return CommonUtil.getPort(var2[var1], this.a.e());
         }
      }

      return CommonUtil.getPort(-1, this.a.e());
   }

   public String b() {
      String[] var2 = this.b();
      if (var2 != null) {
         int var1 = this.b;
         if (var1 < var2.length && var1 >= 0) {
            return var2[var1];
         }
      }

      return null;
   }

   public void b(String[] var1, int[] var2) {
      synchronized(this){}

      Throwable var10000;
      label477: {
         String[] var5;
         int[] var6;
         boolean var10001;
         try {
            var5 = this.a();
            var6 = this.a();
            if (var5.length != var1.length) {
               if (HttpDnsLog.a()) {
                  StringBuilder var39 = new StringBuilder();
                  var39.append("abort rank server ip count changed, current ipv6s: ");
                  var39.append(Arrays.toString(var5));
                  var39.append(", sorted ipv6s: ");
                  var39.append(Arrays.toString(var1));
                  HttpDnsLog.a(var39.toString());
               }

               return;
            }
         } catch (Throwable var35) {
            var10000 = var35;
            var10001 = false;
            break label477;
         }

         int var3 = 0;

         while(true) {
            try {
               if (var3 == var1.length) {
                  break;
               }
            } catch (Throwable var37) {
               var10000 = var37;
               var10001 = false;
               break label477;
            }

            String var7 = var1[var3];
            int var4;
            if (var2 == null) {
               var4 = -1;
            } else {
               var4 = var2[var3];
            }

            try {
               if (!this.a(var5, var6, var7, var4)) {
                  if (HttpDnsLog.a()) {
                     StringBuilder var41 = new StringBuilder();
                     var41.append("abort rank server ip as changed, current ipv6s: ");
                     var41.append(Arrays.toString(var5));
                     var41.append(", ports: ");
                     var41.append(Arrays.toString(var6));
                     var41.append(", sorted ipv6s: ");
                     var41.append(Arrays.toString(var1));
                     var41.append(", ports: ");
                     var41.append(Arrays.toString(var2));
                     HttpDnsLog.a(var41.toString());
                  }

                  return;
               }
            } catch (Throwable var36) {
               var10000 = var36;
               var10001 = false;
               break label477;
            }

            ++var3;
         }

         try {
            if (HttpDnsLog.a()) {
               StringBuilder var40 = new StringBuilder();
               var40.append("update ranked server ipv6s: ");
               var40.append(Arrays.toString(var1));
               var40.append(", ports: ");
               var40.append(Arrays.toString(var2));
               HttpDnsLog.a(var40.toString());
            }
         } catch (Throwable var34) {
            var10000 = var34;
            var10001 = false;
            break label477;
         }

         try {
            if (this.a(var1, var2)) {
               this.c = 0;
               this.d = 0;
            }
         } catch (Throwable var33) {
            var10000 = var33;
            var10001 = false;
            break label477;
         }

         return;
      }

      Throwable var38 = var10000;
      throw var38;
   }

   public boolean b(String var1, int var2) {
      String[] var5 = this.a();
      int[] var4 = this.a();
      if (var5 == null) {
         return false;
      } else if (var5[this.d].equals(var1) && (var4 == null || var4[this.d] == var2)) {
         int var3 = this.c;
         var2 = this.d;
         if (var3 != var2) {
            this.c = var2;
            this.a.a();
         }

         return true;
      } else {
         return false;
      }
   }

   public boolean b(String var1, String[] var2, int[] var3, String[] var4, int[] var5) {
      synchronized(this){}

      boolean var6;
      boolean var7;
      boolean var8;
      label975: {
         Throwable var10000;
         label979: {
            String var9;
            boolean var10001;
            try {
               var9 = CommonUtil.fixRegion(var1);
            } catch (Throwable var119) {
               var10000 = var119;
               var10001 = false;
               break label979;
            }

            String[] var120;
            label970: {
               if (var2 != null) {
                  var120 = var2;

                  try {
                     if (var2.length != 0) {
                        break label970;
                     }
                  } catch (Throwable var118) {
                     var10000 = var118;
                     var10001 = false;
                     break label979;
                  }
               }

               try {
                  var120 = this.a.b().b();
                  var3 = this.a.b().b();
               } catch (Throwable var117) {
                  var10000 = var117;
                  var10001 = false;
                  break label979;
               }
            }

            label961: {
               if (var4 != null) {
                  var2 = var4;

                  try {
                     if (var4.length != 0) {
                        break label961;
                     }
                  } catch (Throwable var116) {
                     var10000 = var116;
                     var10001 = false;
                     break label979;
                  }
               }

               try {
                  var2 = this.a.b().a();
                  var5 = this.a.b().a();
               } catch (Throwable var115) {
                  var10000 = var115;
                  var10001 = false;
                  break label979;
               }
            }

            try {
               var8 = this.a(var9, var120, var3);
               var7 = this.a(var2, var5);
            } catch (Throwable var114) {
               var10000 = var114;
               var10001 = false;
               break label979;
            }

            var6 = false;
            if (var8) {
               try {
                  this.a = 0;
                  this.b = 0;
               } catch (Throwable var113) {
                  var10000 = var113;
                  var10001 = false;
                  break label979;
               }
            }

            if (var7) {
               try {
                  this.c = 0;
                  this.d = 0;
               } catch (Throwable var112) {
                  var10000 = var112;
                  var10001 = false;
                  break label979;
               }
            }

            try {
               if (CommonUtil.isSameServer(var120, var3, this.a.b().b(), this.a.b().b()) && CommonUtil.isSameServer(var2, var5, this.a.b().a(), this.a.b().a())) {
                  break label975;
               }
            } catch (Throwable var111) {
               var10000 = var111;
               var10001 = false;
               break label979;
            }

            label939:
            try {
               this.a = System.currentTimeMillis();
               this.a.a();
               break label975;
            } catch (Throwable var110) {
               var10000 = var110;
               var10001 = false;
               break label939;
            }
         }

         Throwable var121 = var10000;
         throw var121;
      }

      if (var8 || var7) {
         var6 = true;
      }

      return var6;
   }

   public String c() {
      String[] var2 = this.a();
      if (var2 != null) {
         int var1 = this.d;
         if (var1 < var2.length && var1 >= 0) {
            return var2[var1];
         }
      }

      return null;
   }

   public boolean c(String var1, int var2) {
      return this.d(var1, var2);
   }

   public boolean e(String var1, int var2) {
      String[] var6 = this.a();
      int[] var5 = this.a();
      boolean var4 = false;
      if (var6 == null) {
         return false;
      } else {
         boolean var3 = var4;
         if (var1.equals(var6[this.d])) {
            if (var5 != null && var5[this.d] != var2) {
               var3 = var4;
            } else {
               var2 = this.d + 1;
               this.d = var2;
               if (var2 >= var6.length) {
                  this.d = 0;
               }

               var3 = var4;
               if (this.d == this.c) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         if (!super.equals(var1)) {
            return false;
         } else {
            c var3 = (c)var1;
            if (this.a != var3.a || this.b != var3.b || this.c != var3.c || this.d != var3.d || this.a != var3.a || !this.a.equals(var3.a)) {
               var2 = false;
            }

            return var2;
         }
      } else {
         return false;
      }
   }

   public int hashCode() {
      return Arrays.hashCode(new Object[]{super.hashCode(), this.a, this.a, this.b, this.c, this.d, this.a});
   }
}
