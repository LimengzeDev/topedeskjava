package com.lzy.okgo.cookie;

import com.lzy.okgo.cookie.store.CookieStore;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.HttpUrl;

public class CookieJarImpl implements CookieJar {
   private CookieStore cookieStore;

   public CookieJarImpl(CookieStore var1) {
      if (var1 != null) {
         this.cookieStore = var1;
      } else {
         throw new IllegalArgumentException("cookieStore can not be null!");
      }
   }

   public CookieStore getCookieStore() {
      return this.cookieStore;
   }

   public List<Cookie> loadForRequest(HttpUrl var1) {
      synchronized(this){}

      List var4;
      try {
         var4 = this.cookieStore.loadCookie(var1);
      } finally {
         ;
      }

      return var4;
   }

   public void saveFromResponse(HttpUrl var1, List<Cookie> var2) {
      synchronized(this){}

      try {
         this.cookieStore.saveCookie(var1, var2);
      } finally {
         ;
      }

   }
}
