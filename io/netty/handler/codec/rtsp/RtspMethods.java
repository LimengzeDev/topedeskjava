package io.netty.handler.codec.rtsp;

import io.netty.handler.codec.http.HttpMethod;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public final class RtspMethods {
   public static final HttpMethod ANNOUNCE;
   public static final HttpMethod DESCRIBE;
   public static final HttpMethod GET_PARAMETER;
   public static final HttpMethod OPTIONS;
   public static final HttpMethod PAUSE;
   public static final HttpMethod PLAY;
   public static final HttpMethod RECORD;
   public static final HttpMethod REDIRECT;
   public static final HttpMethod SETUP;
   public static final HttpMethod SET_PARAMETER;
   public static final HttpMethod TEARDOWN;
   private static final Map<String, HttpMethod> methodMap;

   static {
      HttpMethod var7 = HttpMethod.OPTIONS;
      OPTIONS = var7;
      HttpMethod var6 = new HttpMethod("DESCRIBE");
      DESCRIBE = var6;
      HttpMethod var10 = new HttpMethod("ANNOUNCE");
      ANNOUNCE = var10;
      HttpMethod var5 = new HttpMethod("SETUP");
      SETUP = var5;
      HttpMethod var1 = new HttpMethod("PLAY");
      PLAY = var1;
      HttpMethod var11 = new HttpMethod("PAUSE");
      PAUSE = var11;
      HttpMethod var0 = new HttpMethod("TEARDOWN");
      TEARDOWN = var0;
      HttpMethod var2 = new HttpMethod("GET_PARAMETER");
      GET_PARAMETER = var2;
      HttpMethod var3 = new HttpMethod("SET_PARAMETER");
      SET_PARAMETER = var3;
      HttpMethod var8 = new HttpMethod("REDIRECT");
      REDIRECT = var8;
      HttpMethod var9 = new HttpMethod("RECORD");
      RECORD = var9;
      HashMap var4 = new HashMap();
      methodMap = var4;
      var4.put(var6.toString(), var6);
      var4.put(var10.toString(), var10);
      var4.put(var2.toString(), var2);
      var4.put(var7.toString(), var7);
      var4.put(var11.toString(), var11);
      var4.put(var1.toString(), var1);
      var4.put(var9.toString(), var9);
      var4.put(var8.toString(), var8);
      var4.put(var5.toString(), var5);
      var4.put(var3.toString(), var3);
      var4.put(var0.toString(), var0);
   }

   private RtspMethods() {
   }

   public static HttpMethod valueOf(String var0) {
      Objects.requireNonNull(var0, "name");
      String var1 = var0.trim().toUpperCase();
      if (!var1.isEmpty()) {
         HttpMethod var2 = (HttpMethod)methodMap.get(var1);
         return var2 != null ? var2 : new HttpMethod(var1);
      } else {
         throw new IllegalArgumentException("empty name");
      }
   }
}
