package com.alibaba.sdk.android.httpdns.o;

import android.util.Log;
import java.util.Random;

public class a {
   private String a;

   private a() {
      Exception var10000;
      label40: {
         boolean var10001;
         char[] var2;
         Random var3;
         try {
            var3 = new Random();
            var2 = new char[12];
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label40;
         }

         for(int var1 = 0; var1 < 12; ++var1) {
            try {
               var2[var1] = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(var3.nextInt(62));
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label40;
            }
         }

         try {
            String var8 = new String(var2);
            this.a = var8;
            return;
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
         }
      }

      Exception var7 = var10000;
      Log.d("SessionTrackMgr", var7.getMessage(), var7);
   }

   // $FF: synthetic method
   a(Object var1) {
      this();
   }

   public static a a() {
      return a.b.a;
   }

   public String a() {
      return this.a;
   }

   private static final class b {
      private static final a a = new a();
   }
}
