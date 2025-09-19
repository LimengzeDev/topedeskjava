package com.alibaba.sdk.android.httpdns.h;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.i.d;
import com.alibaba.sdk.android.httpdns.i.e;
import com.alibaba.sdk.android.httpdns.i.f;
import com.alibaba.sdk.android.httpdns.i.h;
import com.alibaba.sdk.android.httpdns.k.i;
import com.alibaba.sdk.android.httpdns.k.k;
import com.alibaba.sdk.android.httpdns.l.j;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import java.security.MessageDigest;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

public class c {
   private static final ExecutorService a = com.alibaba.sdk.android.httpdns.p.c.c();
   private static final char[] a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
   private static final ExecutorService b = com.alibaba.sdk.android.httpdns.p.c.d();
   private int a = 0;
   private final Handler a;
   private com.alibaba.sdk.android.httpdns.f.b a;
   private String a = null;
   private ArrayDeque<Long> a = new ArrayDeque();
   private List<f> a = new ArrayList();
   private AtomicBoolean a = new AtomicBoolean(false);
   private boolean a = true;
   private AtomicBoolean b = new AtomicBoolean(false);
   private boolean b = false;

   public c(com.alibaba.sdk.android.httpdns.f.b var1, String var2) {
      this.a = var1;
      this.a = var2;
      if (var1.a() < 0.0F) {
         this.a.a(this.a());
      }

      if (HttpDnsLog.a()) {
         StringBuilder var3 = new StringBuilder();
         var3.append("observable: ");
         var3.append(this.a.a());
         HttpDnsLog.a(var3.toString());
      }

      HandlerThread var4 = new HandlerThread("httpdns_observable");
      var4.start();
      this.a = new Handler(this, var4.getLooper()) {
         final c a;

         {
            this.a = var1;
         }

         public void handleMessage(Message var1) {
            if (var1.what == 101) {
               this.a.a();
               if (this.a.a() || !this.a.a.isEmpty()) {
                  this.a.a.sendEmptyMessageDelayed(101, (long)this.a.a.a().b * 1000L);
               }
            }

         }
      };
   }

   private float a() {
      return (new Random(System.currentTimeMillis())).nextFloat();
   }

   private String a() {
      StringBuilder var3 = new StringBuilder();
      int var2 = Math.min(this.a.a().a, this.a.size());

      for(int var1 = 0; var1 != var2; ++var1) {
         var3.append(((f)this.a.get(var1)).toString());
         var3.append("\n");
      }

      return var3.toString();
   }

   private String a(String var1) {
      String var5 = this.a.a().a;
      if (TextUtils.isEmpty(var5)) {
         return null;
      } else {
         String var4 = var5;
         StringBuilder var6;
         if (!TextUtils.isEmpty(var5)) {
            var4 = var5;
            if (!var5.startsWith("http://")) {
               var4 = var5;
               if (!var5.startsWith("https://")) {
                  var6 = new StringBuilder();
                  var6.append("https://");
                  var6.append(var5);
                  var4 = var6.toString();
               }
            }
         }

         var5 = var4;
         StringBuilder var7;
         if (!var4.endsWith("/")) {
            var7 = new StringBuilder();
            var7.append(var4);
            var7.append("/");
            var5 = var7.toString();
         }

         var6 = new StringBuilder();
         var6.append(var5);
         var6.append(this.a.b());
         var6.append("/metrics");
         var5 = var6.toString();
         long var2 = System.currentTimeMillis();
         var6 = new StringBuilder();
         var6.append(var5);
         var6.append("?t=");
         var6.append(var2);
         var5 = var6.toString();
         var6 = new StringBuilder();
         var6.append(var5);
         var6.append("&ssk=");
         var6.append(TextUtils.isEmpty(this.a) ^ 1);
         var4 = var6.toString();
         var7 = new StringBuilder();
         var7.append(var4);
         var7.append(j.a(this.a));
         var4 = var7.toString();
         var7 = new StringBuilder();
         var7.append(this.b(var1));
         var7.append("-");
         if (TextUtils.isEmpty(this.a)) {
            var1 = this.a.b();
         } else {
            var1 = this.a;
         }

         var7.append(var1);
         var7.append("-");
         var7.append(var2);
         var1 = this.b(var7.toString());
         var7 = new StringBuilder();
         var7.append(var4);
         var7.append("&s=");
         var7.append(var1);
         return var7.toString();
      }
   }

   private Map<String, String> a(int var1) {
      HashMap var3 = new HashMap();
      var3.put("User-Agent", this.a.f());
      StringBuilder var2 = new StringBuilder();
      var2.append(com.alibaba.sdk.android.httpdns.o.a.a().a());
      var2.append("-");
      var2.append(var1);
      var3.put("X-HTTPDNS-REQUEST-ID", var2.toString());
      return var3;
   }

   private void a() {
      if (!TextUtils.isEmpty(this.a.a().a)) {
         if (!this.a.isEmpty()) {
            if (!this.b()) {
               this.a.clear();
               ++this.a;
            } else {
               long var3 = System.currentTimeMillis();
               if (!this.a(var3)) {
                  if (this.b.compareAndSet(false, true)) {
                     String var6 = this.a();
                     if (HttpDnsLog.a()) {
                        StringBuilder var5 = new StringBuilder();
                        var5.append("observable: ");
                        var5.append(var6);
                        HttpDnsLog.a(var5.toString());
                     }

                     int var2 = Math.min(this.a.a().a, this.a.size());

                     int var1;
                     for(var1 = 0; var1 != var2; ++var1) {
                        this.a.remove(0);
                     }

                     var1 = this.a++;
                     Map var7 = this.a(var1);
                     boolean var11 = false;

                     try {
                        var11 = true;
                        String var8 = this.a(var6);
                        if (TextUtils.isEmpty(var8)) {
                           return;
                        }

                        this.a.addLast(var3);
                        com.alibaba.sdk.android.httpdns.k.j var9 = new com.alibaba.sdk.android.httpdns.k.j<String>(this) {
                           final c a;

                           {
                              this.a = var1;
                           }

                           public String a(String var1, String var2) {
                              return var2;
                           }
                        };
                        b var13 = new b(var8, var9, var7, var6);
                        k var15 = new k(var13, 2);
                        ExecutorService var14 = b;
                        i var16 = new i<String>(this) {
                           final c a;

                           {
                              this.a = var1;
                           }

                           public void a(String var1) {
                              this.a.b.set(false);
                              this.a.a.removeMessages(101);
                              this.a.a.sendEmptyMessage(101);
                           }

                           public void a(Throwable var1) {
                              this.a.b.set(false);
                           }
                        };
                        com.alibaba.sdk.android.httpdns.k.f var17 = new com.alibaba.sdk.android.httpdns.k.f(var15, var16);
                        var14.execute(var17);
                        var11 = false;
                     } finally {
                        if (var11) {
                           this.b.set(false);
                           return;
                        }
                     }
                  }

               }
            }
         }
      }
   }

   private void a(f var1) {
      this.a.add(var1);
      if (this.a.size() >= 400) {
         h var6 = new h();
         var6.c(200);
         HashMap var9 = new HashMap();
         Iterator var8 = this.a.iterator();

         while(true) {
            boolean var4 = var8.hasNext();
            int var3 = 0;
            if (!var4) {
               int var2 = -1;
               Iterator var11 = var9.entrySet().iterator();

               while(var11.hasNext()) {
                  Map.Entry var12 = (Map.Entry)var11.next();
                  if ((Integer)var12.getValue() > var3) {
                     var3 = (Integer)var12.getValue();
                     var2 = (Integer)var12.getKey();
                  }
               }

               var6.d(var2);
               this.b((f)var6);
               if (HttpDnsLog.a()) {
                  HttpDnsLog.d("observable report rate exception.");
               }

               this.b = true;
               break;
            }

            f var7 = (f)var8.next();
            Integer var5 = (Integer)var9.get(var7.d());
            Integer var10 = var5;
            if (var5 == null) {
               var10 = 0;
            }

            var9.put(var7.d(), var10 + 1);
         }
      }

   }

   private boolean a() {
      boolean var1;
      if (this.a && this.a.a().a && (double)this.a.a() < this.a.a().a && !this.b) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private boolean a(long var1) {
      int var3 = this.a.a().c;
      int var4 = this.a.size();
      boolean var5 = false;
      if (var4 < var3) {
         return false;
      } else {
         while(this.a.size() > var3) {
            this.a.pollFirst();
         }

         Long var6 = (Long)this.a.peekFirst();
         if (var6 == null) {
            return false;
         } else {
            if (var1 - var6 < 60000L) {
               var5 = true;
            }

            return var5;
         }
      }
   }

   private String b(String var1) {
      byte[] var7 = MessageDigest.getInstance("MD5").digest(var1.getBytes("UTF-8"));
      StringBuilder var6 = new StringBuilder(var7.length * 2);
      int var3 = var7.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         byte var4 = var7[var2];
         char[] var5 = a;
         var6.append(var5[(var4 & 240) >>> 4]);
         var6.append(var5[var4 & 15]);
      }

      return var6.toString();
   }

   private void b() {
      if (this.a.size() >= this.a.a().a) {
         this.a.removeMessages(101);
         this.a.sendEmptyMessage(101);
      }

   }

   private boolean b() {
      boolean var1;
      if (this.a && !TextUtils.isEmpty(this.a.a().a)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void c(f var1) {
      this.a.post(new Runnable(this, var1) {
         final c a;
         final f a;

         {
            this.a = var1;
            this.a = var2;
         }

         public void run() {
            label40: {
               String var3;
               StringBuilder var5;
               if (this.a instanceof d) {
                  var3 = null;
                  int var1 = 0;

                  d var2;
                  while(true) {
                     var2 = var3;
                     if (var1 == this.a.a.size()) {
                        break;
                     }

                     f var4 = (f)this.a.a.get(var1);
                     if (var4 instanceof d) {
                        var2 = (d)var4;
                        if (var2.a(this.a)) {
                           break;
                        }
                     }

                     ++var1;
                  }

                  if (var2 != null) {
                     var2.a(this.a);
                     if (HttpDnsLog.a()) {
                        StringBuilder var6 = new StringBuilder();
                        var6.append("group event: ");
                        var6.append(var2.toString());
                        HttpDnsLog.a(var6.toString());
                     }

                     return;
                  }

                  if (!HttpDnsLog.a()) {
                     break label40;
                  }

                  var5 = new StringBuilder();
                  var3 = "add group event: ";
               } else {
                  if (!HttpDnsLog.a()) {
                     break label40;
                  }

                  var5 = new StringBuilder();
                  var3 = "add event: ";
               }

               var5.append(var3);
               var5.append(this.a.toString());
               HttpDnsLog.a(var5.toString());
            }

            this.a.a(this.a);
            this.a.b();
         }
      });
      if (this.a.compareAndSet(false, true)) {
         this.a.sendEmptyMessageDelayed(101, (long)this.a.a().b * 1000L);
      }

   }

   public void a(boolean var1) {
      this.a = var1;
   }

   public void b(f var1) {
      if (this.a()) {
         if (var1 != null) {
            if (var1 instanceof e) {
               try {
                  ExecutorService var3 = a;
                  Runnable var2 = new Runnable(this, var1) {
                     final c a;
                     final f a;

                     {
                        this.a = var1;
                        this.a = var2;
                     }

                     public void run() {
                        f var1 = this.a;
                        ((e)var1).a(var1.a());
                        this.a.c(this.a);
                     }
                  };
                  var3.execute(var2);
                  return;
               } catch (Exception var4) {
               }
            }

            this.c(var1);
         }
      }
   }
}
