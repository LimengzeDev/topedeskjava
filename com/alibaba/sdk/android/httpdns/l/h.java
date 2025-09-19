package com.alibaba.sdk.android.httpdns.l;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class h {
   private final g a = new g();
   private final Object a = new Object();
   private final HashMap<String, g> a = new HashMap();

   public g a(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         g var3 = (g)this.a.get(var1);
         g var2 = var3;
         if (var3 == null) {
            Object var4 = this.a;
            synchronized(var4){}

            Throwable var10000;
            boolean var10001;
            label237: {
               try {
                  var3 = (g)this.a.get(var1);
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label237;
               }

               var2 = var3;
               if (var3 == null) {
                  try {
                     var2 = new g();
                     this.a.put(var1, var2);
                  } catch (Throwable var23) {
                     var10000 = var23;
                     var10001 = false;
                     break label237;
                  }
               }

               label221:
               try {
                  return var2;
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label221;
               }
            }

            while(true) {
               Throwable var25 = var10000;

               try {
                  throw var25;
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  continue;
               }
            }
         } else {
            return var2;
         }
      } else {
         return this.a;
      }
   }

   public List<com.alibaba.sdk.android.httpdns.b.a> a() {
      ArrayList var3 = new ArrayList(this.a.a());
      if (this.a.size() > 0) {
         Object var1 = this.a;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label226: {
            Iterator var2;
            try {
               var2 = this.a.values().iterator();
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label226;
            }

            while(true) {
               try {
                  if (var2.hasNext()) {
                     var3.addAll(((g)var2.next()).a());
                     continue;
                  }
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break;
               }

               try {
                  return var3;
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break;
               }
            }
         }

         while(true) {
            Throwable var24 = var10000;

            try {
               throw var24;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               continue;
            }
         }
      } else {
         return var3;
      }
   }

   public List<com.alibaba.sdk.android.httpdns.b.a> a(List<String> var1) {
      ArrayList var4 = new ArrayList(this.a.a(var1));
      if (this.a.size() > 0) {
         Object var2 = this.a;
         synchronized(var2){}

         Throwable var10000;
         boolean var10001;
         label226: {
            Iterator var3;
            try {
               var3 = this.a.values().iterator();
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label226;
            }

            while(true) {
               try {
                  if (var3.hasNext()) {
                     var4.addAll(((g)var3.next()).a(var1));
                     continue;
                  }
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break;
               }

               try {
                  return var4;
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break;
               }
            }
         }

         while(true) {
            Throwable var25 = var10000;

            try {
               throw var25;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               continue;
            }
         }
      } else {
         return var4;
      }
   }
}
