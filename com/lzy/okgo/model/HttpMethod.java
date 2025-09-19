package com.lzy.okgo.model;

public enum HttpMethod {
   private static final HttpMethod[] $VALUES;
   DELETE,
   GET,
   HEAD,
   OPTIONS,
   PATCH,
   POST,
   PUT,
   TRACE;

   private final String value;

   static {
      HttpMethod var4 = new HttpMethod("GET", 0, "GET");
      GET = var4;
      HttpMethod var5 = new HttpMethod("POST", 1, "POST");
      POST = var5;
      HttpMethod var0 = new HttpMethod("PUT", 2, "PUT");
      PUT = var0;
      HttpMethod var1 = new HttpMethod("DELETE", 3, "DELETE");
      DELETE = var1;
      HttpMethod var2 = new HttpMethod("HEAD", 4, "HEAD");
      HEAD = var2;
      HttpMethod var6 = new HttpMethod("PATCH", 5, "PATCH");
      PATCH = var6;
      HttpMethod var7 = new HttpMethod("OPTIONS", 6, "OPTIONS");
      OPTIONS = var7;
      HttpMethod var3 = new HttpMethod("TRACE", 7, "TRACE");
      TRACE = var3;
      $VALUES = new HttpMethod[]{var4, var5, var0, var1, var2, var6, var7, var3};
   }

   private HttpMethod(String var3) {
      this.value = var3;
   }

   public boolean hasBody() {
      int var1 = null.$SwitchMap$com$lzy$okgo$model$HttpMethod[this.ordinal()];
      return var1 == 1 || var1 == 2 || var1 == 3 || var1 == 4 || var1 == 5;
   }

   public String toString() {
      return this.value;
   }
}
