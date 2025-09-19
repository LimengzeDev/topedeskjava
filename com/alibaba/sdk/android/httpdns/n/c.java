package com.alibaba.sdk.android.httpdns.n;

import android.util.Pair;
import com.alibaba.sdk.android.httpdns.utils.CommonUtil;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class c implements Runnable {
   private final a a;
   private final String a;
   private final int[] a;
   private final String[] a;

   public c(String var1, String[] var2, int[] var3, a var4) {
      this.a = var1;
      this.a = var2;
      this.a = var3;
      this.a = var4;
   }

   private int a(String var1, int var2) {
      long var5 = System.currentTimeMillis();

      long var3;
      Socket var7;
      label151: {
         label138: {
            boolean var10001;
            try {
               var7 = new Socket();
            } catch (IOException var26) {
               var10001 = false;
               break label138;
            }

            try {
               InetSocketAddress var8 = new InetSocketAddress(var1, CommonUtil.getPort(var2, this.a));
               var7.connect(var8, 5000);
               var3 = System.currentTimeMillis();
               break label151;
            } catch (Throwable var25) {
               label144: {
                  Throwable var27 = var25;

                  try {
                     var7.close();
                  } catch (Throwable var24) {
                     Throwable var28 = var24;

                     label128:
                     try {
                        var27.addSuppressed(var28);
                        break label128;
                     } catch (IOException var23) {
                        var10001 = false;
                        break label144;
                     }
                  }

                  label126:
                  try {
                     throw var27;
                  } catch (IOException var22) {
                     var10001 = false;
                     break label126;
                  }
               }
            }
         }

         var3 = Long.MAX_VALUE;
         return var3 == Long.MAX_VALUE ? Integer.MAX_VALUE : (int)(var3 - var5);
      }

      try {
         var7.close();
      } catch (IOException var21) {
      }

      return var3 == Long.MAX_VALUE ? Integer.MAX_VALUE : (int)(var3 - var5);
   }

   private List<Pair<String, Integer>> a(String[] var1, int[] var2, int[] var3) {
      ArrayList var7 = new ArrayList();
      byte var6 = 0;

      int var4;
      for(var4 = 0; var4 < var1.length; ++var4) {
         String var8 = var1[var4];
         int var5;
         if (var2 != null && var4 < var2.length) {
            var5 = var2[var4];
         } else {
            var5 = -1;
         }

         var7.add(new Pair(new Pair(var8, var5), var3[var4]));
      }

      Collections.sort(var7, new Comparator<Pair<Pair<String, Integer>, Integer>>(this) {
         final c a;

         {
            this.a = var1;
         }

         public int a(Pair<Pair<String, Integer>, Integer> var1, Pair<Pair<String, Integer>, Integer> var2) {
            return (Integer)var1.second - (Integer)var2.second;
         }
      });
      ArrayList var9 = new ArrayList();

      for(var4 = var6; var4 < var7.size(); ++var4) {
         var9.add((Pair)((Pair)var7.get(var4)).first);
      }

      return var9;
   }

   public void run() {
      int[] var4 = new int[this.a.length];
      byte var3 = 0;
      int var1 = 0;

      while(true) {
         String[] var5 = this.a;
         if (var1 >= var5.length) {
            List var8 = this.a(var5, this.a, var4);
            var5 = new String[var8.size()];
            var4 = new int[var8.size()];

            for(var1 = var3; var1 != var8.size(); ++var1) {
               var5[var1] = (String)((Pair)var8.get(var1)).first;
               var4[var1] = (Integer)((Pair)var8.get(var1)).second;
            }

            a var9 = this.a;
            if (var9 != null) {
               if (this.a == null) {
                  var4 = null;
               }

               var9.a(var5, var4);
            }

            return;
         }

         String var6 = var5[var1];
         int[] var7 = this.a;
         int var2;
         if (var7 != null && var1 < var7.length) {
            var2 = var7[var1];
         } else {
            var2 = -1;
         }

         var4[var1] = this.a(var6, var2);
         ++var1;
      }
   }
}
