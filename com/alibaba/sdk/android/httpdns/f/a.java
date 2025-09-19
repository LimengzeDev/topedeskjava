package com.alibaba.sdk.android.httpdns.f;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class a {
   private final b a = new b();
   private final Object a = new Object();
   private final HashMap<String, b> a = new HashMap();

   private b a(String var1) {
      b var2;
      if (var1 != null && !var1.isEmpty()) {
         b var3 = (b)this.a.get(var1);
         var2 = var3;
         if (var3 == null) {
            Object var4 = this.a;
            synchronized(var4){}

            Throwable var10000;
            boolean var10001;
            label237: {
               try {
                  var3 = (b)this.a.get(var1);
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label237;
               }

               var2 = var3;
               if (var3 == null) {
                  try {
                     var2 = new b();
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
         }
      } else {
         var2 = this.a;
      }

      return var2;
   }

   public void a(String var1, RequestIpType var2, String var3) {
      this.a(var3).a(var1, var2);
   }

   public boolean a(String var1, RequestIpType var2, String var3) {
      return this.a(var3).a(var1, var2);
   }

   public boolean a(String var1, RequestIpType var2, String var3, long var4, TimeUnit var6) {
      return this.a(var3).a(var1, var2, var4, var6);
   }

   private static class b {
      private final Object a;
      private final HashMap<String, CountDownLatch> a;
      private final HashSet<String> a;
      private final HashMap<String, CountDownLatch> b;
      private final HashSet<String> b;
      private final HashMap<String, CountDownLatch> c;
      private final HashSet<String> c;

      private b() {
         this.a = new HashSet();
         this.b = new HashSet();
         this.c = new HashSet();
         this.a = new HashMap();
         this.b = new HashMap();
         this.c = new HashMap();
         this.a = new Object();
      }

      // $FF: synthetic method
      b(Object var1) {
         this();
      }

      private CountDownLatch a(String var1, RequestIpType var2) {
         int var3 = null.a[var2.ordinal()];
         HashMap var4;
         if (var3 != 1) {
            if (var3 != 2) {
               if (var3 != 3) {
                  return null;
               }

               var4 = this.c;
            } else {
               var4 = this.b;
            }
         } else {
            var4 = this.a;
         }

         return (CountDownLatch)var4.get(var1);
      }

      private void a(String var1, HashMap<String, CountDownLatch> var2) {
         CountDownLatch var3 = (CountDownLatch)var2.get(var1);
         if (var3 != null) {
            var3.countDown();
         }

      }

      private void b(String var1, HashMap<String, CountDownLatch> var2) {
         var2.put(var1, new CountDownLatch(1));
      }

      public void a(String var1, RequestIpType var2) {
         int var3 = null.a[var2.ordinal()];
         HashMap var4;
         if (var3 != 1) {
            if (var3 != 2) {
               if (var3 != 3) {
                  return;
               }

               this.c.remove(var1);
               var4 = this.c;
            } else {
               this.b.remove(var1);
               var4 = this.b;
            }
         } else {
            this.a.remove(var1);
            var4 = this.a;
         }

         this.a(var1, var4);
      }

      public boolean a(String var1, RequestIpType var2) {
         Throwable var10000;
         boolean var10001;
         Throwable var93;
         Object var94;
         if (var2 == RequestIpType.both) {
            if (this.c.contains(var1)) {
               return false;
            } else {
               var94 = this.a;
               synchronized(var94){}

               label1038: {
                  try {
                     if (this.c.contains(var1)) {
                        return false;
                     }
                  } catch (Throwable var88) {
                     var10000 = var88;
                     var10001 = false;
                     break label1038;
                  }

                  label1032:
                  try {
                     this.c.add(var1);
                     this.b(var1, this.c);
                     return true;
                  } catch (Throwable var87) {
                     var10000 = var87;
                     var10001 = false;
                     break label1032;
                  }
               }

               while(true) {
                  var93 = var10000;

                  try {
                     throw var93;
                  } catch (Throwable var84) {
                     var10000 = var84;
                     var10001 = false;
                     continue;
                  }
               }
            }
         } else if (var2 == RequestIpType.v4) {
            if (this.a.contains(var1)) {
               return false;
            } else {
               var94 = this.a;
               synchronized(var94){}

               label1052: {
                  try {
                     if (this.a.contains(var1)) {
                        return false;
                     }
                  } catch (Throwable var90) {
                     var10000 = var90;
                     var10001 = false;
                     break label1052;
                  }

                  label1046:
                  try {
                     this.a.add(var1);
                     this.b(var1, this.a);
                     return true;
                  } catch (Throwable var89) {
                     var10000 = var89;
                     var10001 = false;
                     break label1046;
                  }
               }

               while(true) {
                  var93 = var10000;

                  try {
                     throw var93;
                  } catch (Throwable var85) {
                     var10000 = var85;
                     var10001 = false;
                     continue;
                  }
               }
            }
         } else if (var2 != RequestIpType.v6) {
            return false;
         } else if (this.b.contains(var1)) {
            return false;
         } else {
            var94 = this.a;
            synchronized(var94){}

            label1065: {
               try {
                  if (this.b.contains(var1)) {
                     return false;
                  }
               } catch (Throwable var92) {
                  var10000 = var92;
                  var10001 = false;
                  break label1065;
               }

               label1059:
               try {
                  this.b.add(var1);
                  this.b(var1, this.b);
                  return true;
               } catch (Throwable var91) {
                  var10000 = var91;
                  var10001 = false;
                  break label1059;
               }
            }

            while(true) {
               var93 = var10000;

               try {
                  throw var93;
               } catch (Throwable var86) {
                  var10000 = var86;
                  var10001 = false;
                  continue;
               }
            }
         }
      }

      public boolean a(String var1, RequestIpType var2, long var3, TimeUnit var5) {
         CountDownLatch var6 = this.a(var1, var2);
         return var6 != null ? var6.await(var3, var5) : true;
      }
   }
}
