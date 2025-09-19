package com.alivc.conan;

public enum AlivcConanBusinessType {
   AlivcConanBusinessIlive,
   AlivcConanBusinessNone,
   AlivcConanBusinessPlayer,
   AlivcConanBusinessPusher,
   AlivcConanBusinessSvideo,
   AlivcConanBusinessWboard;

   private static final AlivcConanBusinessType[] b;
   private int a;

   static {
      AlivcConanBusinessType var3 = new AlivcConanBusinessType("AlivcConanBusinessNone", 0, 0);
      AlivcConanBusinessNone = var3;
      AlivcConanBusinessType var0 = new AlivcConanBusinessType("AlivcConanBusinessSvideo", 1, 1);
      AlivcConanBusinessSvideo = var0;
      AlivcConanBusinessType var1 = new AlivcConanBusinessType("AlivcConanBusinessPusher", 2, 2);
      AlivcConanBusinessPusher = var1;
      AlivcConanBusinessType var5 = new AlivcConanBusinessType("AlivcConanBusinessPlayer", 3, 3);
      AlivcConanBusinessPlayer = var5;
      AlivcConanBusinessType var4 = new AlivcConanBusinessType("AlivcConanBusinessIlive", 4, 4);
      AlivcConanBusinessIlive = var4;
      AlivcConanBusinessType var2 = new AlivcConanBusinessType("AlivcConanBusinessWboard", 5, 5);
      AlivcConanBusinessWboard = var2;
      b = new AlivcConanBusinessType[]{var3, var0, var1, var5, var4, var2};
   }

   private AlivcConanBusinessType(int var3) {
      this.a = var3;
   }

   public int getBizType() {
      return this.a;
   }
}
