package io.netty.handler.codec.http.cookie;

import io.netty.util.internal.InternalThreadLocalMap;
import io.netty.util.internal.ObjectUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;

public final class ClientCookieEncoder extends CookieEncoder {
   private static final Comparator<Cookie> COOKIE_COMPARATOR = new Comparator<Cookie>() {
      public int compare(Cookie var1, Cookie var2) {
         String var5 = var1.path();
         String var6 = var2.path();
         int var4 = Integer.MAX_VALUE;
         int var3;
         if (var5 == null) {
            var3 = Integer.MAX_VALUE;
         } else {
            var3 = var5.length();
         }

         if (var6 != null) {
            var4 = var6.length();
         }

         var3 = var4 - var3;
         return var3 != 0 ? var3 : -1;
      }
   };
   public static final ClientCookieEncoder LAX = new ClientCookieEncoder(false);
   public static final ClientCookieEncoder STRICT = new ClientCookieEncoder(true);

   private ClientCookieEncoder(boolean var1) {
      super(var1);
   }

   private void encode(StringBuilder var1, Cookie var2) {
      String var4 = var2.name();
      String var3;
      if (var2.value() != null) {
         var3 = var2.value();
      } else {
         var3 = "";
      }

      this.validateCookie(var4, var3);
      if (var2.wrap()) {
         CookieUtil.addQuoted(var1, var4, var3);
      } else {
         CookieUtil.add(var1, var4, var3);
      }

   }

   public String encode(Cookie var1) {
      StringBuilder var2 = CookieUtil.stringBuilder();
      this.encode(var2, (Cookie)ObjectUtil.checkNotNull(var1, "cookie"));
      return CookieUtil.stripTrailingSeparator(var2);
   }

   public String encode(Iterable<? extends Cookie> var1) {
      Iterator var4 = ((Iterable)ObjectUtil.checkNotNull(var1, "cookies")).iterator();
      if (!var4.hasNext()) {
         return null;
      } else {
         StringBuilder var7 = CookieUtil.stringBuilder();
         if (this.strict) {
            Cookie var6 = (Cookie)var4.next();
            if (!var4.hasNext()) {
               this.encode(var7, var6);
            } else {
               ArrayList var5 = InternalThreadLocalMap.get().arrayList();
               var5.add(var6);

               while(var4.hasNext()) {
                  var5.add(var4.next());
               }

               Cookie[] var8 = (Cookie[])var5.toArray(new Cookie[var5.size()]);
               Arrays.sort(var8, COOKIE_COMPARATOR);
               int var3 = var8.length;

               for(int var2 = 0; var2 < var3; ++var2) {
                  this.encode(var7, var8[var2]);
               }
            }
         } else {
            while(var4.hasNext()) {
               this.encode(var7, (Cookie)var4.next());
            }
         }

         return CookieUtil.stripTrailingSeparatorOrNull(var7);
      }
   }

   public String encode(String var1, String var2) {
      return this.encode((Cookie)(new DefaultCookie(var1, var2)));
   }

   public String encode(Collection<? extends Cookie> var1) {
      if (((Collection)ObjectUtil.checkNotNull(var1, "cookies")).isEmpty()) {
         return null;
      } else {
         StringBuilder var4 = CookieUtil.stringBuilder();
         if (this.strict) {
            if (var1.size() == 1) {
               this.encode(var4, (Cookie)var1.iterator().next());
            } else {
               Cookie[] var5 = (Cookie[])var1.toArray(new Cookie[var1.size()]);
               Arrays.sort(var5, COOKIE_COMPARATOR);
               int var3 = var5.length;

               for(int var2 = 0; var2 < var3; ++var2) {
                  this.encode(var4, var5[var2]);
               }
            }
         } else {
            Iterator var6 = var1.iterator();

            while(var6.hasNext()) {
               this.encode(var4, (Cookie)var6.next());
            }
         }

         return CookieUtil.stripTrailingSeparatorOrNull(var4);
      }
   }

   public String encode(Cookie... var1) {
      if (((Cookie[])ObjectUtil.checkNotNull(var1, "cookies")).length == 0) {
         return null;
      } else {
         StringBuilder var6 = CookieUtil.stringBuilder();
         boolean var5 = this.strict;
         int var3 = 0;
         int var2 = 0;
         if (var5) {
            if (var1.length == 1) {
               this.encode(var6, var1[0]);
            } else {
               var1 = (Cookie[])Arrays.copyOf(var1, var1.length);
               Arrays.sort(var1, COOKIE_COMPARATOR);

               for(var3 = var1.length; var2 < var3; ++var2) {
                  this.encode(var6, var1[var2]);
               }
            }
         } else {
            int var4 = var1.length;

            for(var2 = var3; var2 < var4; ++var2) {
               this.encode(var6, var1[var2]);
            }
         }

         return CookieUtil.stripTrailingSeparatorOrNull(var6);
      }
   }
}
