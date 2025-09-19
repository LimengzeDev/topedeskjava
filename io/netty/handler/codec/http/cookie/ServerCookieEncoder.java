package io.netty.handler.codec.http.cookie;

import io.netty.handler.codec.DateFormatter;
import io.netty.util.internal.ObjectUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class ServerCookieEncoder extends CookieEncoder {
   public static final ServerCookieEncoder LAX = new ServerCookieEncoder(false);
   public static final ServerCookieEncoder STRICT = new ServerCookieEncoder(true);

   private ServerCookieEncoder(boolean var1) {
      super(var1);
   }

   private static List<String> dedup(List<String> var0, Map<String, Integer> var1) {
      boolean[] var4 = new boolean[var0.size()];

      for(Iterator var5 = var1.values().iterator(); var5.hasNext(); var4[(Integer)var5.next()] = true) {
      }

      ArrayList var6 = new ArrayList(var1.size());
      int var2 = 0;

      for(int var3 = var0.size(); var2 < var3; ++var2) {
         if (var4[var2]) {
            var6.add(var0.get(var2));
         }
      }

      return var6;
   }

   public String encode(Cookie var1) {
      String var3 = ((Cookie)ObjectUtil.checkNotNull(var1, "cookie")).name();
      String var2;
      if (var1.value() != null) {
         var2 = var1.value();
      } else {
         var2 = "";
      }

      this.validateCookie(var3, var2);
      StringBuilder var4 = CookieUtil.stringBuilder();
      if (var1.wrap()) {
         CookieUtil.addQuoted(var4, var3, var2);
      } else {
         CookieUtil.add(var4, var3, var2);
      }

      if (var1.maxAge() != Long.MIN_VALUE) {
         CookieUtil.add(var4, "Max-Age", var1.maxAge());
         Date var5 = new Date(var1.maxAge() * 1000L + System.currentTimeMillis());
         var4.append("Expires");
         var4.append('=');
         DateFormatter.append(var5, var4);
         var4.append(';');
         var4.append(' ');
      }

      if (var1.path() != null) {
         CookieUtil.add(var4, "Path", var1.path());
      }

      if (var1.domain() != null) {
         CookieUtil.add(var4, "Domain", var1.domain());
      }

      if (var1.isSecure()) {
         CookieUtil.add(var4, "Secure");
      }

      if (var1.isHttpOnly()) {
         CookieUtil.add(var4, "HTTPOnly");
      }

      return CookieUtil.stripTrailingSeparator(var4);
   }

   public String encode(String var1, String var2) {
      return this.encode((Cookie)(new DefaultCookie(var1, var2)));
   }

   public List<String> encode(Iterable<? extends Cookie> var1) {
      Iterator var5 = ((Iterable)ObjectUtil.checkNotNull(var1, "cookies")).iterator();
      if (!var5.hasNext()) {
         return Collections.emptyList();
      } else {
         ArrayList var6 = new ArrayList();
         Cookie var7 = (Cookie)var5.next();
         HashMap var8;
         if (this.strict && var5.hasNext()) {
            var8 = new HashMap();
         } else {
            var8 = null;
         }

         int var2;
         boolean var3;
         label38: {
            var6.add(this.encode(var7));
            if (var8 != null) {
               if (var8.put(var7.name(), 0) != null) {
                  var2 = 1;
                  var3 = true;
                  break label38;
               }

               var2 = 1;
            } else {
               var2 = 0;
            }

            var3 = false;
         }

         while(var5.hasNext()) {
            var7 = (Cookie)var5.next();
            var6.add(this.encode(var7));
            if (var8 != null) {
               boolean var4;
               if (var8.put(var7.name(), var2) != null) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               var3 |= var4;
               ++var2;
            }
         }

         Object var9 = var6;
         if (var3) {
            var9 = dedup(var6, var8);
         }

         return (List)var9;
      }
   }

   public List<String> encode(Collection<? extends Cookie> var1) {
      if (((Collection)ObjectUtil.checkNotNull(var1, "cookies")).isEmpty()) {
         return Collections.emptyList();
      } else {
         ArrayList var6 = new ArrayList(var1.size());
         HashMap var5;
         if (this.strict && var1.size() > 1) {
            var5 = new HashMap();
         } else {
            var5 = null;
         }

         Iterator var7 = var1.iterator();
         boolean var3 = false;
         int var2 = 0;

         while(var7.hasNext()) {
            Cookie var8 = (Cookie)var7.next();
            var6.add(this.encode(var8));
            if (var5 != null) {
               boolean var4;
               if (var5.put(var8.name(), var2) != null) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               var3 |= var4;
               ++var2;
            }
         }

         Object var9 = var6;
         if (var3) {
            var9 = dedup(var6, var5);
         }

         return (List)var9;
      }
   }

   public List<String> encode(Cookie... var1) {
      if (((Cookie[])ObjectUtil.checkNotNull(var1, "cookies")).length == 0) {
         return Collections.emptyList();
      } else {
         ArrayList var6 = new ArrayList(var1.length);
         HashMap var5;
         if (this.strict && var1.length > 1) {
            var5 = new HashMap();
         } else {
            var5 = null;
         }

         int var2 = 0;

         boolean var3;
         boolean var4;
         for(var3 = false; var2 < var1.length; var3 = var4) {
            Cookie var7 = var1[var2];
            var6.add(this.encode(var7));
            var4 = var3;
            if (var5 != null) {
               if (var5.put(var7.name(), var2) != null) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               var4 |= var3;
            }

            ++var2;
         }

         Object var8 = var6;
         if (var3) {
            var8 = dedup(var6, var5);
         }

         return (List)var8;
      }
   }
}
