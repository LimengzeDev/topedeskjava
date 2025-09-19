package com.alibaba.sdk.android.logger.a;

import android.util.Log;
import com.alibaba.sdk.android.logger.IObjectLogFormat;
import java.util.HashMap;

public class a {
   private HashMap<Class, IObjectLogFormat> a = new HashMap();

   public String a(Object var1) {
      if (var1 == null) {
         return "null";
      } else {
         boolean var11 = var1 instanceof Object[];
         byte var4 = 0;
         byte var7 = 0;
         byte var6 = 0;
         byte var9 = 0;
         byte var5 = 0;
         byte var3 = 0;
         byte var8 = 0;
         int var2 = 0;
         byte var10 = 0;
         StringBuilder var23;
         if (var11) {
            var23 = new StringBuilder();
            Object[] var21 = (Object[])var1;
            var23.append("[");

            for(var2 = var10; var2 < var21.length; ++var2) {
               if (var2 != 0) {
                  var23.append(", ");
               }

               var23.append(this.a(var21[var2]));
            }

            var23.append("]");
            return var23.toString();
         } else if (var1 instanceof short[]) {
            var23 = new StringBuilder();
            short[] var20 = (short[])var1;
            var23.append("[");

            for(var2 = var4; var2 < var20.length; ++var2) {
               if (var2 != 0) {
                  var23.append(", ");
               }

               var23.append(var20[var2]);
            }

            var23.append("]");
            return var23.toString();
         } else if (var1 instanceof int[]) {
            var23 = new StringBuilder();
            int[] var19 = (int[])var1;
            var23.append("[");

            for(var2 = var7; var2 < var19.length; ++var2) {
               if (var2 != 0) {
                  var23.append(", ");
               }

               var23.append(var19[var2]);
            }

            var23.append("]");
            return var23.toString();
         } else if (var1 instanceof long[]) {
            var23 = new StringBuilder();
            long[] var18 = (long[])var1;
            var23.append("[");

            for(var2 = var6; var2 < var18.length; ++var2) {
               if (var2 != 0) {
                  var23.append(", ");
               }

               var23.append(var18[var2]);
            }

            var23.append("]");
            return var23.toString();
         } else if (var1 instanceof boolean[]) {
            var23 = new StringBuilder();
            boolean[] var17 = (boolean[])var1;
            var23.append("[");

            for(var2 = var9; var2 < var17.length; ++var2) {
               if (var2 != 0) {
                  var23.append(", ");
               }

               var23.append(var17[var2]);
            }

            var23.append("]");
            return var23.toString();
         } else if (var1 instanceof char[]) {
            var23 = new StringBuilder();
            char[] var16 = (char[])var1;
            var23.append("[");

            for(var2 = var5; var2 < var16.length; ++var2) {
               if (var2 != 0) {
                  var23.append(", ");
               }

               var23.append(var16[var2]);
            }

            var23.append("]");
            return var23.toString();
         } else if (var1 instanceof float[]) {
            var23 = new StringBuilder();
            float[] var15 = (float[])var1;
            var23.append("[");

            for(var2 = var3; var2 < var15.length; ++var2) {
               if (var2 != 0) {
                  var23.append(", ");
               }

               var23.append(var15[var2]);
            }

            var23.append("]");
            return var23.toString();
         } else if (var1 instanceof double[]) {
            var23 = new StringBuilder();
            double[] var14 = (double[])var1;
            var23.append("[");

            for(var2 = var8; var2 < var14.length; ++var2) {
               if (var2 != 0) {
                  var23.append(", ");
               }

               var23.append(var14[var2]);
            }

            var23.append("]");
            return var23.toString();
         } else if (var1 instanceof byte[]) {
            var23 = new StringBuilder();
            byte[] var13 = (byte[])var1;
            var23.append("[");

            while(var2 < var13.length) {
               if (var2 != 0) {
                  var23.append(", ");
               }

               var23.append(var13[var2]);
               ++var2;
            }

            var23.append("]");
            return var23.toString();
         } else if (var1 instanceof Throwable) {
            return Log.getStackTraceString((Throwable)var1);
         } else {
            Class var12 = var1.getClass();
            IObjectLogFormat var22 = (IObjectLogFormat)this.a.get(var12);
            return var22 != null ? var22.format(var1) : var1.toString();
         }
      }
   }

   public <T> void a(Class<T> var1, IObjectLogFormat<T> var2) {
      this.a.put(var1, var2);
   }
}
