package com.lzy.okgo.cookie.store;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

public class MemoryCookieStore implements CookieStore {
   private final Map<String, List<Cookie>> memoryCookies = new HashMap();

   public List<Cookie> getAllCookie() {
      synchronized(this){}

      Throwable var10000;
      label77: {
         Iterator var1;
         boolean var10001;
         ArrayList var3;
         try {
            var3 = new ArrayList();
            var1 = this.memoryCookies.keySet().iterator();
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label77;
         }

         while(true) {
            try {
               if (!var1.hasNext()) {
                  return var3;
               }

               String var2 = (String)var1.next();
               var3.addAll((Collection)this.memoryCookies.get(var2));
            } catch (Throwable var8) {
               var10000 = var8;
               var10001 = false;
               break;
            }
         }
      }

      Throwable var10 = var10000;
      throw var10;
   }

   public List<Cookie> getCookie(HttpUrl var1) {
      ArrayList var2 = new ArrayList();
      List var3 = (List)this.memoryCookies.get(var1.host());
      if (var3 != null) {
         var2.addAll(var3);
      }

      return var2;
   }

   public List<Cookie> loadCookie(HttpUrl var1) {
      synchronized(this){}

      Throwable var10000;
      label75: {
         boolean var10001;
         List var3;
         try {
            var3 = (List)this.memoryCookies.get(var1.host());
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label75;
         }

         Object var2 = var3;
         if (var3 != null) {
            return (List)var2;
         }

         label66:
         try {
            var2 = new ArrayList();
            this.memoryCookies.put(var1.host(), var2);
            return (List)var2;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label66;
         }
      }

      Throwable var10 = var10000;
      throw var10;
   }

   public boolean removeAllCookie() {
      synchronized(this){}

      try {
         this.memoryCookies.clear();
      } finally {
         ;
      }

      return true;
   }

   public boolean removeCookie(HttpUrl var1) {
      synchronized(this){}
      boolean var4 = false;

      Object var6;
      try {
         var4 = true;
         var6 = this.memoryCookies.remove(var1.host());
         var4 = false;
      } finally {
         if (var4) {
            ;
         }
      }

      boolean var2;
      if (var6 != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean removeCookie(HttpUrl var1, Cookie var2) {
      synchronized(this){}

      boolean var3;
      label91: {
         Throwable var10000;
         label96: {
            boolean var10001;
            List var10;
            try {
               var10 = (List)this.memoryCookies.get(var1.host());
            } catch (Throwable var9) {
               var10000 = var9;
               var10001 = false;
               break label96;
            }

            if (var2 == null) {
               break label91;
            }

            try {
               var3 = var10.remove(var2);
            } catch (Throwable var8) {
               var10000 = var8;
               var10001 = false;
               break label96;
            }

            if (var3) {
               var3 = true;
               return var3;
            }
            break label91;
         }

         Throwable var11 = var10000;
         throw var11;
      }

      var3 = false;
      return var3;
   }

   public void saveCookie(HttpUrl var1, List<Cookie> var2) {
      synchronized(this){}

      Throwable var10000;
      label235: {
         ArrayList var4;
         List var6;
         Iterator var7;
         boolean var10001;
         try {
            var6 = (List)this.memoryCookies.get(var1.host());
            var4 = new ArrayList();
            var7 = var2.iterator();
         } catch (Throwable var25) {
            var10000 = var25;
            var10001 = false;
            break label235;
         }

         label228:
         while(true) {
            Iterator var3;
            Cookie var28;
            try {
               if (!var7.hasNext()) {
                  break;
               }

               var28 = (Cookie)var7.next();
               var3 = var6.iterator();
            } catch (Throwable var27) {
               var10000 = var27;
               var10001 = false;
               break label235;
            }

            while(true) {
               try {
                  Cookie var5;
                  do {
                     if (!var3.hasNext()) {
                        continue label228;
                     }

                     var5 = (Cookie)var3.next();
                  } while(!var28.name().equals(var5.name()));

                  var4.add(var5);
               } catch (Throwable var26) {
                  var10000 = var26;
                  var10001 = false;
                  break label235;
               }
            }
         }

         label210:
         try {
            var6.removeAll(var4);
            var6.addAll(var2);
            return;
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label210;
         }
      }

      Throwable var29 = var10000;
      throw var29;
   }

   public void saveCookie(HttpUrl var1, Cookie var2) {
      synchronized(this){}

      Throwable var10000;
      label152: {
         Iterator var3;
         ArrayList var5;
         boolean var10001;
         List var18;
         try {
            var18 = (List)this.memoryCookies.get(var1.host());
            var5 = new ArrayList();
            var3 = var18.iterator();
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            break label152;
         }

         while(true) {
            try {
               if (!var3.hasNext()) {
                  break;
               }

               Cookie var4 = (Cookie)var3.next();
               if (var2.name().equals(var4.name())) {
                  var5.add(var4);
               }
            } catch (Throwable var17) {
               var10000 = var17;
               var10001 = false;
               break label152;
            }
         }

         label134:
         try {
            var18.removeAll(var5);
            var18.add(var2);
            return;
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label134;
         }
      }

      Throwable var19 = var10000;
      throw var19;
   }
}
