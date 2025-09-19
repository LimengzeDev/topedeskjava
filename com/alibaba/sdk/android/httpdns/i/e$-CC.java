package com.alibaba.sdk.android.httpdns.i;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.ArrayList;

// $FF: synthetic class
public final class e$-CC {
   public static void $default$a(e var0, String var1) {
      boolean var10001;
      InetAddress[] var8;
      try {
         var8 = InetAddress.getAllByName(var1);
      } catch (Exception var19) {
         var10001 = false;
         return;
      }

      if (var8 != null) {
         int var4;
         ArrayList var6;
         ArrayList var7;
         try {
            if (var8.length <= 0) {
               return;
            }

            var6 = new ArrayList();
            var7 = new ArrayList();
            var4 = var8.length;
         } catch (Exception var18) {
            var10001 = false;
            return;
         }

         byte var3 = 0;

         int var2;
         for(var2 = 0; var2 < var4; ++var2) {
            InetAddress var20 = var8[var2];

            ArrayList var5;
            label144: {
               label125: {
                  try {
                     if (!(var20 instanceof Inet4Address)) {
                        break label125;
                     }

                     var1 = var20.getHostAddress();
                  } catch (Exception var17) {
                     var10001 = false;
                     return;
                  }

                  var5 = var6;
                  break label144;
               }

               try {
                  if (!(var20 instanceof Inet6Address)) {
                     continue;
                  }

                  var1 = var20.getHostAddress();
               } catch (Exception var16) {
                  var10001 = false;
                  return;
               }

               var5 = var7;
            }

            try {
               var5.add(var1);
            } catch (Exception var15) {
               var10001 = false;
               return;
            }
         }

         StringBuilder var21;
         try {
            var21 = new StringBuilder();
            var4 = var0.a();
         } catch (Exception var14) {
            var10001 = false;
            return;
         }

         if ((var4 & 1) == 1) {
            var2 = 0;

            while(true) {
               try {
                  if (var2 == var6.size()) {
                     break;
                  }

                  var21.append((String)var6.get(var2));
                  if (var2 != var6.size() - 1) {
                     var21.append(",");
                  }
               } catch (Exception var13) {
                  var10001 = false;
                  return;
               }

               ++var2;
            }
         }

         if ((var4 & 2) == 2) {
            var2 = var3;

            label147: {
               try {
                  if (var7.isEmpty()) {
                     break label147;
                  }
               } catch (Exception var11) {
                  var10001 = false;
                  return;
               }

               var2 = var3;

               try {
                  if (var21.length() <= 0) {
                     break label147;
                  }

                  var21.append(";");
               } catch (Exception var10) {
                  var10001 = false;
                  return;
               }

               var2 = var3;
            }

            while(true) {
               try {
                  if (var2 == var7.size()) {
                     break;
                  }

                  var21.append((String)var7.get(var2));
                  if (var2 != var7.size() - 1) {
                     var21.append(",");
                  }
               } catch (Exception var12) {
                  var10001 = false;
                  return;
               }

               ++var2;
            }
         }

         try {
            if (var0 instanceof f) {
               ((f)var0).d(var21.toString());
            }
         } catch (Exception var9) {
            var10001 = false;
         }
      }

   }
}
