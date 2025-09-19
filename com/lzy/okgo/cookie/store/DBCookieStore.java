package com.lzy.okgo.cookie.store;

import android.content.Context;
import com.lzy.okgo.cookie.SerializableCookie;
import com.lzy.okgo.db.CookieManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

public class DBCookieStore implements CookieStore {
   private final Map<String, ConcurrentHashMap<String, Cookie>> cookies;

   public DBCookieStore(Context var1) {
      CookieManager.init(var1);
      this.cookies = new HashMap();
      Iterator var4 = CookieManager.getInstance().queryAll().iterator();

      while(var4.hasNext()) {
         SerializableCookie var2 = (SerializableCookie)var4.next();
         if (!this.cookies.containsKey(var2.host)) {
            this.cookies.put(var2.host, new ConcurrentHashMap());
         }

         Cookie var3 = var2.getCookie();
         ((ConcurrentHashMap)this.cookies.get(var2.host)).put(this.getCookieToken(var3), var3);
      }

   }

   private String getCookieToken(Cookie var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var1.name());
      var2.append("@");
      var2.append(var1.domain());
      return var2.toString();
   }

   private static boolean isCookieExpired(Cookie var0) {
      boolean var1;
      if (var0.expiresAt() < System.currentTimeMillis()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public List<Cookie> getAllCookie() {
      synchronized(this){}

      Throwable var10000;
      label77: {
         ArrayList var1;
         boolean var10001;
         Iterator var2;
         try {
            var1 = new ArrayList();
            var2 = this.cookies.keySet().iterator();
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label77;
         }

         while(true) {
            try {
               if (!var2.hasNext()) {
                  return var1;
               }

               String var3 = (String)var2.next();
               var1.addAll(((ConcurrentHashMap)this.cookies.get(var3)).values());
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
      synchronized(this){}

      Throwable var10000;
      label75: {
         boolean var10001;
         ArrayList var2;
         Map var9;
         try {
            var2 = new ArrayList();
            var9 = (Map)this.cookies.get(var1.host());
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label75;
         }

         if (var9 == null) {
            return var2;
         }

         label66:
         try {
            var2.addAll(var9.values());
            return var2;
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label66;
         }
      }

      Throwable var10 = var10000;
      throw var10;
   }

   public List<Cookie> loadCookie(HttpUrl var1) {
      synchronized(this){}

      Throwable var10000;
      label259: {
         boolean var2;
         ArrayList var5;
         boolean var10001;
         try {
            var5 = new ArrayList();
            var2 = this.cookies.containsKey(var1.host());
         } catch (Throwable var25) {
            var10000 = var25;
            var10001 = false;
            break label259;
         }

         if (!var2) {
            return var5;
         }

         Iterator var4;
         try {
            var4 = CookieManager.getInstance().query("host=?", new String[]{var1.host()}).iterator();
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label259;
         }

         label247:
         while(true) {
            while(true) {
               Cookie var3;
               label243: {
                  try {
                     if (var4.hasNext()) {
                        var3 = ((SerializableCookie)var4.next()).getCookie();
                        if (!isCookieExpired(var3)) {
                           break label243;
                        }

                        this.removeCookie(var1, var3);
                        continue;
                     }
                  } catch (Throwable var23) {
                     var10000 = var23;
                     var10001 = false;
                     break label247;
                  }

                  return var5;
               }

               try {
                  var5.add(var3);
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label247;
               }
            }
         }
      }

      Throwable var26 = var10000;
      throw var26;
   }

   public boolean removeAllCookie() {
      synchronized(this){}

      try {
         this.cookies.clear();
         CookieManager.getInstance().deleteAll();
      } finally {
         ;
      }

      return true;
   }

   public boolean removeCookie(HttpUrl var1) {
      synchronized(this){}

      Throwable var10000;
      label78: {
         boolean var10001;
         boolean var2;
         try {
            var2 = this.cookies.containsKey(var1.host());
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label78;
         }

         if (!var2) {
            return false;
         }

         try {
            this.cookies.remove(var1.host());
            String var10 = var1.host();
            CookieManager.getInstance().delete("host=?", new String[]{var10});
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label78;
         }

         return true;
      }

      Throwable var9 = var10000;
      throw var9;
   }

   public boolean removeCookie(HttpUrl var1, Cookie var2) {
      synchronized(this){}

      Throwable var10000;
      label140: {
         boolean var3;
         boolean var10001;
         try {
            var3 = this.cookies.containsKey(var1.host());
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            break label140;
         }

         if (!var3) {
            return false;
         }

         String var4;
         try {
            var4 = this.getCookieToken(var2);
            var3 = ((ConcurrentHashMap)this.cookies.get(var1.host())).containsKey(var4);
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label140;
         }

         if (!var3) {
            return false;
         }

         try {
            ((ConcurrentHashMap)this.cookies.get(var1.host())).remove(var4);
            var4 = var1.host();
            String var18 = var2.name();
            String var19 = var2.domain();
            CookieManager.getInstance().delete("host=? and name=? and domain=?", new String[]{var4, var18, var19});
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label140;
         }

         return true;
      }

      Throwable var17 = var10000;
      throw var17;
   }

   public void saveCookie(HttpUrl var1, List<Cookie> var2) {
      synchronized(this){}

      Throwable var10000;
      label77: {
         boolean var10001;
         Iterator var10;
         try {
            var10 = var2.iterator();
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label77;
         }

         while(true) {
            try {
               if (!var10.hasNext()) {
                  return;
               }

               this.saveCookie(var1, (Cookie)var10.next());
            } catch (Throwable var7) {
               var10000 = var7;
               var10001 = false;
               break;
            }
         }
      }

      Throwable var9 = var10000;
      throw var9;
   }

   public void saveCookie(HttpUrl var1, Cookie var2) {
      synchronized(this){}

      try {
         if (!this.cookies.containsKey(var1.host())) {
            Map var4 = this.cookies;
            String var5 = var1.host();
            ConcurrentHashMap var3 = new ConcurrentHashMap();
            var4.put(var5, var3);
         }

         if (isCookieExpired(var2)) {
            this.removeCookie(var1, var2);
         } else {
            ((ConcurrentHashMap)this.cookies.get(var1.host())).put(this.getCookieToken(var2), var2);
            SerializableCookie var8 = new SerializableCookie(var1.host(), var2);
            CookieManager.getInstance().replace(var8);
         }
      } finally {
         ;
      }

   }
}
