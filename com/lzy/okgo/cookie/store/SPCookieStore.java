package com.lzy.okgo.cookie.store;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.lzy.okgo.cookie.SerializableCookie;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

public class SPCookieStore implements CookieStore {
   private static final String COOKIE_NAME_PREFIX = "cookie_";
   private static final String COOKIE_PREFS = "okgo_cookie";
   private final SharedPreferences cookiePrefs;
   private final Map<String, ConcurrentHashMap<String, Cookie>> cookies;

   public SPCookieStore(Context var1) {
      SharedPreferences var9 = var1.getSharedPreferences("okgo_cookie", 0);
      this.cookiePrefs = var9;
      this.cookies = new HashMap();
      Iterator var10 = var9.getAll().entrySet().iterator();

      while(true) {
         Map.Entry var5;
         do {
            do {
               if (!var10.hasNext()) {
                  return;
               }

               var5 = (Map.Entry)var10.next();
            } while(var5.getValue() == null);
         } while(((String)var5.getKey()).startsWith("cookie_"));

         String[] var6 = TextUtils.split((String)var5.getValue(), ",");
         int var3 = var6.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            String var4 = var6[var2];
            SharedPreferences var8 = this.cookiePrefs;
            StringBuilder var7 = new StringBuilder();
            var7.append("cookie_");
            var7.append(var4);
            String var11 = var8.getString(var7.toString(), (String)null);
            if (var11 != null) {
               Cookie var12 = SerializableCookie.decodeCookie(var11);
               if (var12 != null) {
                  if (!this.cookies.containsKey(var5.getKey())) {
                     this.cookies.put(var5.getKey(), new ConcurrentHashMap());
                  }

                  ((ConcurrentHashMap)this.cookies.get(var5.getKey())).put(var4, var12);
               }
            }
         }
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

   private void saveCookie(HttpUrl var1, Cookie var2, String var3) {
      ((ConcurrentHashMap)this.cookies.get(var1.host())).put(var3, var2);
      SharedPreferences.Editor var4 = this.cookiePrefs.edit();
      var4.putString(var1.host(), TextUtils.join(",", ((ConcurrentHashMap)this.cookies.get(var1.host())).keySet()));
      StringBuilder var5 = new StringBuilder();
      var5.append("cookie_");
      var5.append(var3);
      var4.putString(var5.toString(), SerializableCookie.encodeCookie(var1.host(), var2));
      var4.apply();
   }

   public List<Cookie> getAllCookie() {
      synchronized(this){}

      Throwable var10000;
      label77: {
         boolean var10001;
         ArrayList var2;
         Iterator var3;
         try {
            var2 = new ArrayList();
            var3 = this.cookies.keySet().iterator();
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label77;
         }

         while(true) {
            try {
               if (!var3.hasNext()) {
                  return var2;
               }

               String var10 = (String)var3.next();
               var2.addAll(((ConcurrentHashMap)this.cookies.get(var10)).values());
            } catch (Throwable var8) {
               var10000 = var8;
               var10001 = false;
               break;
            }
         }
      }

      Throwable var1 = var10000;
      throw var1;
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
         ArrayList var3;
         boolean var10001;
         try {
            var3 = new ArrayList();
            var2 = this.cookies.containsKey(var1.host());
         } catch (Throwable var25) {
            var10000 = var25;
            var10001 = false;
            break label259;
         }

         if (!var2) {
            return var3;
         }

         Iterator var4;
         try {
            var4 = ((ConcurrentHashMap)this.cookies.get(var1.host())).values().iterator();
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label259;
         }

         label247:
         while(true) {
            while(true) {
               Cookie var5;
               label243: {
                  try {
                     if (var4.hasNext()) {
                        var5 = (Cookie)var4.next();
                        if (!isCookieExpired(var5)) {
                           break label243;
                        }

                        this.removeCookie(var1, var5);
                        continue;
                     }
                  } catch (Throwable var23) {
                     var10000 = var23;
                     var10001 = false;
                     break label247;
                  }

                  return var3;
               }

               try {
                  var3.add(var5);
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
         SharedPreferences.Editor var1 = this.cookiePrefs.edit();
         var1.clear();
         var1.apply();
      } finally {
         ;
      }

      return true;
   }

   public boolean removeCookie(HttpUrl var1) {
      synchronized(this){}

      Throwable var10000;
      label229: {
         boolean var2;
         boolean var10001;
         try {
            var2 = this.cookies.containsKey(var1.host());
         } catch (Throwable var27) {
            var10000 = var27;
            var10001 = false;
            break label229;
         }

         if (!var2) {
            return false;
         }

         SharedPreferences.Editor var3;
         Iterator var29;
         try {
            Set var4 = ((ConcurrentHashMap)this.cookies.remove(var1.host())).keySet();
            var3 = this.cookiePrefs.edit();
            var29 = var4.iterator();
         } catch (Throwable var25) {
            var10000 = var25;
            var10001 = false;
            break label229;
         }

         while(true) {
            try {
               if (!var29.hasNext()) {
                  break;
               }

               String var5 = (String)var29.next();
               SharedPreferences var6 = this.cookiePrefs;
               StringBuilder var7 = new StringBuilder();
               var7.append("cookie_");
               var7.append(var5);
               if (var6.contains(var7.toString())) {
                  StringBuilder var30 = new StringBuilder();
                  var30.append("cookie_");
                  var30.append(var5);
                  var3.remove(var30.toString());
               }
            } catch (Throwable var26) {
               var10000 = var26;
               var10001 = false;
               break label229;
            }
         }

         try {
            var3.remove(var1.host());
            var3.apply();
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label229;
         }

         return true;
      }

      Throwable var28 = var10000;
      throw var28;
   }

   public boolean removeCookie(HttpUrl var1, Cookie var2) {
      synchronized(this){}

      Throwable var10000;
      label220: {
         boolean var3;
         boolean var10001;
         try {
            var3 = this.cookies.containsKey(var1.host());
         } catch (Throwable var26) {
            var10000 = var26;
            var10001 = false;
            break label220;
         }

         if (!var3) {
            return false;
         }

         String var4;
         try {
            var4 = this.getCookieToken(var2);
            var3 = ((ConcurrentHashMap)this.cookies.get(var1.host())).containsKey(var4);
         } catch (Throwable var25) {
            var10000 = var25;
            var10001 = false;
            break label220;
         }

         if (!var3) {
            return false;
         }

         SharedPreferences.Editor var28;
         try {
            ((ConcurrentHashMap)this.cookies.get(var1.host())).remove(var4);
            var28 = this.cookiePrefs.edit();
            SharedPreferences var5 = this.cookiePrefs;
            StringBuilder var6 = new StringBuilder();
            var6.append("cookie_");
            var6.append(var4);
            if (var5.contains(var6.toString())) {
               StringBuilder var29 = new StringBuilder();
               var29.append("cookie_");
               var29.append(var4);
               var28.remove(var29.toString());
            }
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label220;
         }

         try {
            var28.putString(var1.host(), TextUtils.join(",", ((ConcurrentHashMap)this.cookies.get(var1.host())).keySet()));
            var28.apply();
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label220;
         }

         return true;
      }

      Throwable var27 = var10000;
      throw var27;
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
            String var3 = var1.host();
            ConcurrentHashMap var5 = new ConcurrentHashMap();
            var4.put(var3, var5);
         }

         if (isCookieExpired(var2)) {
            this.removeCookie(var1, var2);
         } else {
            this.saveCookie(var1, var2, this.getCookieToken(var2));
         }
      } finally {
         ;
      }

   }
}
