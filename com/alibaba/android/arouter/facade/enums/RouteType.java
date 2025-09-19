package com.alibaba.android.arouter.facade.enums;

public enum RouteType {
   private static final RouteType[] $VALUES;
   ACTIVITY,
   BOARDCAST,
   CONTENT_PROVIDER,
   FRAGMENT,
   METHOD,
   PROVIDER,
   SERVICE,
   UNKNOWN;

   String className;
   int id;

   static {
      RouteType var0 = new RouteType("ACTIVITY", 0, 0, "android.app.Activity");
      ACTIVITY = var0;
      RouteType var6 = new RouteType("SERVICE", 1, 1, "android.app.Service");
      SERVICE = var6;
      RouteType var1 = new RouteType("PROVIDER", 2, 2, "com.alibaba.android.arouter.facade.template.IProvider");
      PROVIDER = var1;
      RouteType var2 = new RouteType("CONTENT_PROVIDER", 3, -1, "android.app.ContentProvider");
      CONTENT_PROVIDER = var2;
      RouteType var7 = new RouteType("BOARDCAST", 4, -1, "");
      BOARDCAST = var7;
      RouteType var3 = new RouteType("METHOD", 5, -1, "");
      METHOD = var3;
      RouteType var4 = new RouteType("FRAGMENT", 6, -1, "android.app.Fragment");
      FRAGMENT = var4;
      RouteType var5 = new RouteType("UNKNOWN", 7, -1, "Unknown route type");
      UNKNOWN = var5;
      $VALUES = new RouteType[]{var0, var6, var1, var2, var7, var3, var4, var5};
   }

   private RouteType(int var3, String var4) {
      this.id = var3;
      this.className = var4;
   }

   public static RouteType parse(String var0) {
      RouteType[] var4 = values();
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         RouteType var3 = var4[var1];
         if (var3.getClassName().equals(var0)) {
            return var3;
         }
      }

      return UNKNOWN;
   }

   public String getClassName() {
      return this.className;
   }

   public int getId() {
      return this.id;
   }

   public RouteType setClassName(String var1) {
      this.className = var1;
      return this;
   }

   public RouteType setId(int var1) {
      this.id = var1;
      return this;
   }
}
