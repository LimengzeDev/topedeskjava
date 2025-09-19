package com.alibaba.sdk.android.httpdns.j;

import com.alibaba.sdk.android.httpdns.ranking.IPRankingBean;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

public class c implements Runnable {
   private final com.alibaba.sdk.android.httpdns.j.a a;
   private final a a;
   private final IPRankingBean a;
   private final String a;
   private final String[] a;

   public c(a var1, String var2, String[] var3, IPRankingBean var4, com.alibaba.sdk.android.httpdns.j.a var5) {
      this.a = var1;
      this.a = var2;
      this.a = var3;
      this.a = var4;
      this.a = var5;
   }

   private int a(String var1, int var2) {
      long var5 = System.currentTimeMillis();

      long var3;
      IOException var28;
      label149: {
         Socket var7;
         label148: {
            IOException var10000;
            label147: {
               boolean var10001;
               try {
                  var7 = this.a.a();
               } catch (IOException var26) {
                  var10000 = var26;
                  var10001 = false;
                  break label147;
               }

               try {
                  InetSocketAddress var8 = new InetSocketAddress(var1, var2);
                  var7.connect(var8, 5000);
                  var3 = System.currentTimeMillis();
                  break label148;
               } catch (Throwable var25) {
                  label142: {
                     Throwable var27 = var25;
                     if (var7 != null) {
                        try {
                           var7.close();
                        } catch (Throwable var24) {
                           Throwable var29 = var24;

                           label137:
                           try {
                              var27.addSuppressed(var29);
                              break label137;
                           } catch (IOException var23) {
                              var10000 = var23;
                              var10001 = false;
                              break label142;
                           }
                        }
                     }

                     label131:
                     try {
                        throw var27;
                     } catch (IOException var21) {
                        var10000 = var21;
                        var10001 = false;
                        break label131;
                     }
                  }
               }
            }

            var28 = var10000;
            var3 = Long.MAX_VALUE;
            break label149;
         }

         try {
            var7.close();
            return var3 == Long.MAX_VALUE ? Integer.MAX_VALUE : (int)(var3 - var5);
         } catch (IOException var22) {
            var28 = var22;
         }
      }

      var28.printStackTrace();
      return var3 == Long.MAX_VALUE ? Integer.MAX_VALUE : (int)(var3 - var5);
   }

   public void run() {
      int[] var2 = new int[this.a.length];
      int var1 = 0;

      while(true) {
         String[] var3 = this.a;
         if (var1 >= var3.length) {
            var3 = CommonUtil.sortIpsWithSpeeds(var3, var2);
            com.alibaba.sdk.android.httpdns.j.a var4 = this.a;
            if (var4 != null) {
               var4.a(this.a, var3);
            }

            return;
         }

         var2[var1] = this.a(var3[var1], this.a.getPort());
         ++var1;
      }
   }

   public interface a {
      Socket a();
   }
}
