package com.alibaba.sdk.android.crashdefend;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.crashdefend.a.b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

public class a {
   private static volatile com.alibaba.sdk.android.crashdefend.a a;
   private final Context b;
   private final com.alibaba.sdk.android.crashdefend.a.a c = new com.alibaba.sdk.android.crashdefend.a.a();
   private b d;
   private final ExecutorService e;
   private final Map<String, String> f = new HashMap();
   private final int[] g = new int[5];
   private final List<b> h = new ArrayList();

   private a(Context var1) {
      this.b = var1.getApplicationContext();
      this.e = (new com.alibaba.sdk.android.crashdefend.b.a()).a();

      for(int var2 = 0; var2 < 5; ++var2) {
         this.g[var2] = var2 * 5 + 5;
      }

      this.f.put("sdkId", "crashdefend");
      this.f.put("sdkVersion", "0.0.6");

      try {
         this.a();
         this.b();
      } catch (Exception var3) {
         Log.d("CrashDefend", var3.getMessage(), var3);
      }

   }

   // $FF: synthetic method
   static Context a(com.alibaba.sdk.android.crashdefend.a var0) {
      return var0.b;
   }

   public static com.alibaba.sdk.android.crashdefend.a a(Context var0) {
      if (a == null) {
         Class var1 = com.alibaba.sdk.android.crashdefend.a.class;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (a == null) {
                  com.alibaba.sdk.android.crashdefend.a var2 = new com.alibaba.sdk.android.crashdefend.a(var0);
                  a = var2;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return a;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var15 = var10000;

            try {
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      } else {
         return a;
      }
   }

   private void a() {
      if (com.alibaba.sdk.android.crashdefend.c.a.b(this.b, this.c, this.h)) {
         com.alibaba.sdk.android.crashdefend.a.a var1 = this.c;
         ++var1.a;
      } else {
         this.c.a = 1L;
      }

   }

   // $FF: synthetic method
   static void a(com.alibaba.sdk.android.crashdefend.a var0, b var1) {
      var0.c(var1);
   }

   private boolean a(b var1) {
      if (var1.d >= var1.c) {
         b var2 = this.d;
         if (var2 == null || !var2.a.equals(var1.a)) {
            return false;
         }

         var1.d = var1.c - 1;
      }

      var1.g = var1.f;
      return true;
   }

   private boolean a(b var1, CrashDefendCallback var2) {
      if (var1 != null && var2 != null) {
         Exception var10000;
         label82: {
            boolean var10001;
            try {
               if (TextUtils.isEmpty(var1.b) || TextUtils.isEmpty(var1.a)) {
                  return false;
               }
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break label82;
            }

            try {
               var1 = this.b(var1, var2);
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label82;
            }

            if (var1 == null) {
               return false;
            }

            boolean var3;
            try {
               var3 = this.a(var1);
               ++var1.d;
               com.alibaba.sdk.android.crashdefend.c.a.a(this.b, this.c, this.h);
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label82;
            }

            String var11;
            StringBuilder var12;
            if (var3) {
               try {
                  this.b(var1);
                  var12 = new StringBuilder();
                  var12.append("START:");
                  var12.append(var1.a);
                  var12.append(" --- limit:");
                  var12.append(var1.c);
                  var12.append("  count:");
                  var12.append(var1.d - 1);
                  var12.append("  restore:");
                  var12.append(var1.h);
                  var12.append("  startSerialNumber:");
                  var12.append(var1.g);
                  var12.append("  registerSerialNumber:");
                  var12.append(var1.f);
                  var11 = var12.toString();
               } catch (Exception var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label82;
               }
            } else {
               label83: {
                  try {
                     if (var1.h >= 5) {
                        var2.onSdkClosed(var1.h);
                        var12 = new StringBuilder();
                        var12.append("CLOSED: ");
                        var12.append(var1.a);
                        var12.append(" --- restored ");
                        var12.append(var1.h);
                        var12.append(", has more than retry limit, so closed it");
                        var11 = var12.toString();
                        break label83;
                     }
                  } catch (Exception var7) {
                     var10000 = var7;
                     var10001 = false;
                     break label82;
                  }

                  try {
                     var2.onSdkStop(var1.c, var1.d - 1, var1.h, var1.i);
                     var12 = new StringBuilder();
                     var12.append("STOP:");
                     var12.append(var1.a);
                     var12.append(" --- limit:");
                     var12.append(var1.c);
                     var12.append("  count:");
                     var12.append(var1.d - 1);
                     var12.append("  restore:");
                     var12.append(var1.h);
                     var12.append("  startSerialNumber:");
                     var12.append(var1.g);
                     var12.append("  registerSerialNumber:");
                     var12.append(var1.f);
                     var11 = var12.toString();
                  } catch (Exception var5) {
                     var10000 = var5;
                     var10001 = false;
                     break label82;
                  }
               }
            }

            try {
               com.alibaba.sdk.android.crashdefend.c.b.b("CrashDefend", var11);
               return true;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
            }
         }

         Exception var13 = var10000;
         Log.d("CrashDefend", var13.getMessage(), var13);
      }

      return false;
   }

   // $FF: synthetic method
   static com.alibaba.sdk.android.crashdefend.a.a b(com.alibaba.sdk.android.crashdefend.a var0) {
      return var0.c;
   }

   private b b(b var1, CrashDefendCallback var2) {
      synchronized(this){}

      Throwable var10000;
      label606: {
         int var3;
         boolean var10001;
         try {
            var3 = this.h.size();
         } catch (Throwable var59) {
            var10000 = var59;
            var10001 = false;
            break label606;
         }

         b var5 = null;
         b var4 = var5;
         if (var3 > 0) {
            label605: {
               Iterator var6;
               try {
                  var6 = this.h.iterator();
               } catch (Throwable var58) {
                  var10000 = var58;
                  var10001 = false;
                  break label606;
               }

               while(true) {
                  do {
                     var4 = var5;

                     try {
                        if (!var6.hasNext()) {
                           break label605;
                        }

                        var4 = (b)var6.next();
                     } catch (Throwable var60) {
                        var10000 = var60;
                        var10001 = false;
                        break label606;
                     }
                  } while(var4 == null);

                  try {
                     if (var4.a.equals(var1.a)) {
                        if (!var4.b.equals(var1.b)) {
                           var4.b = var1.b;
                           var4.c = var1.c;
                           var4.e = var1.e;
                           var4.d = 0;
                           var4.h = 0;
                           var4.i = 0L;
                        }
                        break;
                     }
                  } catch (Throwable var62) {
                     var10000 = var62;
                     var10001 = false;
                     break label606;
                  }
               }

               label583: {
                  try {
                     if (!var4.j) {
                        break label583;
                     }

                     StringBuilder var64 = new StringBuilder();
                     var64.append("SDK ");
                     var64.append(var1.a);
                     var64.append(" has been registered");
                     com.alibaba.sdk.android.crashdefend.c.b.b("CrashDefend", var64.toString());
                  } catch (Throwable var61) {
                     var10000 = var61;
                     var10001 = false;
                     break label606;
                  }

                  return null;
               }

               try {
                  var4.j = true;
                  var4.k = var2;
                  var4.f = this.c.a;
               } catch (Throwable var57) {
                  var10000 = var57;
                  var10001 = false;
                  break label606;
               }
            }
         }

         var5 = var4;
         if (var4 == null) {
            try {
               var5 = (b)var1.clone();
               var5.j = true;
               var5.k = var2;
               var5.d = 0;
               var5.f = this.c.a;
               this.h.add(var5);
            } catch (Throwable var56) {
               var10000 = var56;
               var10001 = false;
               break label606;
            }
         }

         return var5;
      }

      Throwable var63 = var10000;
      throw var63;
   }

   private void b() {
      this.d = null;
      ArrayList var7 = new ArrayList();
      List var6 = this.h;
      synchronized(var6){}

      Throwable var10000;
      boolean var10001;
      label1239: {
         Iterator var8;
         try {
            var8 = this.h.iterator();
         } catch (Throwable var139) {
            var10000 = var139;
            var10001 = false;
            break label1239;
         }

         label1238:
         while(true) {
            b var5;
            try {
               while(var8.hasNext()) {
                  var5 = (b)var8.next();
                  if (var5.d >= var5.c) {
                     var7.add(var5);
                  }
               }
            } catch (Throwable var140) {
               var10000 = var140;
               var10001 = false;
               break;
            }

            Iterator var141;
            try {
               var141 = var7.iterator();
            } catch (Throwable var136) {
               var10000 = var136;
               var10001 = false;
               break;
            }

            label1222:
            while(true) {
               while(true) {
                  b var145;
                  StringBuilder var146;
                  try {
                     if (!var141.hasNext()) {
                        break label1222;
                     }

                     var145 = (b)var141.next();
                     if (var145.h >= 5) {
                        var146 = new StringBuilder();
                        var146.append("SDK ");
                        var146.append(var145.a);
                        var146.append(" has been closed");
                        com.alibaba.sdk.android.crashdefend.c.b.b("CrashDefend", var146.toString());
                        continue;
                     }
                  } catch (Throwable var138) {
                     var10000 = var138;
                     var10001 = false;
                     break label1238;
                  }

                  label1210:
                  try {
                     long var1 = this.c.a - (long)this.g[var145.h];
                     long var3 = var145.g - var1 + 1L;
                     var146 = new StringBuilder();
                     var146.append("after restart ");
                     var146.append(var3);
                     var146.append(" times, sdk will be restore");
                     com.alibaba.sdk.android.crashdefend.c.b.a("CrashDefend", var146.toString());
                     var145.i = var3;
                     if (var145.g < var1) {
                        break label1210;
                     }
                     continue;
                  } catch (Throwable var137) {
                     var10000 = var137;
                     var10001 = false;
                     break label1238;
                  }

                  try {
                     this.d = var145;
                     break label1222;
                  } catch (Throwable var135) {
                     var10000 = var135;
                     var10001 = false;
                     break label1238;
                  }
               }
            }

            try {
               var5 = this.d;
            } catch (Throwable var134) {
               var10000 = var134;
               var10001 = false;
               break;
            }

            String var142;
            if (var5 == null) {
               var142 = "NO SDK restore";
            } else {
               try {
                  ++var5.h;
                  StringBuilder var143 = new StringBuilder();
                  var143.append(this.d.a);
                  var143.append(" will restore --- startSerialNumber:");
                  var143.append(this.d.g);
                  var143.append("   crashCount:");
                  var143.append(this.d.d);
                  var142 = var143.toString();
               } catch (Throwable var133) {
                  var10000 = var133;
                  var10001 = false;
                  break;
               }
            }

            try {
               com.alibaba.sdk.android.crashdefend.c.b.b("CrashDefend", var142);
            } catch (Throwable var132) {
               var10000 = var132;
               var10001 = false;
               break;
            }

            try {
               return;
            } catch (Throwable var131) {
               var10000 = var131;
               var10001 = false;
               break;
            }
         }
      }

      while(true) {
         Throwable var144 = var10000;

         try {
            throw var144;
         } catch (Throwable var130) {
            var10000 = var130;
            var10001 = false;
            continue;
         }
      }
   }

   private void b(b var1) {
      if (var1 != null) {
         this.d(var1);
         if (var1.k != null) {
            var1.k.onSdkStart(var1.c, var1.d - 1, var1.h);
         }

      }
   }

   // $FF: synthetic method
   static List c(com.alibaba.sdk.android.crashdefend.a var0) {
      return var0.h;
   }

   private void c(b var1) {
      if (var1 != null) {
         var1.d = 0;
         var1.h = 0;
      }
   }

   private void d(b var1) {
      if (var1 != null) {
         this.e.execute(new com.alibaba.sdk.android.crashdefend.a.a(this, var1, var1.e));
      }
   }

   public boolean a(String var1, String var2, int var3, int var4, CrashDefendCallback var5) {
      b var6 = new b();
      var6.a = var1;
      var6.b = var2;
      var6.c = var3;
      var6.e = var4;
      return this.a(var6, var5);
   }

   private class a implements Runnable {
      final com.alibaba.sdk.android.crashdefend.a a;
      private b b;
      private int c;

      a(com.alibaba.sdk.android.crashdefend.a var1, b var2, int var3) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
      }

      public void run() {
         // $FF: Couldn't be decompiled
      }
   }
}
