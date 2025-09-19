package io.netty.handler.ssl;

public enum SslProvider {
   private static final SslProvider[] $VALUES;
   JDK,
   OPENSSL,
   OPENSSL_REFCNT;

   static {
      SslProvider var2 = new SslProvider("JDK", 0);
      JDK = var2;
      SslProvider var0 = new SslProvider("OPENSSL", 1);
      OPENSSL = var0;
      SslProvider var1 = new SslProvider("OPENSSL_REFCNT", 2);
      OPENSSL_REFCNT = var1;
      $VALUES = new SslProvider[]{var2, var0, var1};
   }
}
