package io.netty.handler.ssl;

interface OpenSslEngineMap {
   void add(ReferenceCountedOpenSslEngine var1);

   ReferenceCountedOpenSslEngine get(long var1);

   ReferenceCountedOpenSslEngine remove(long var1);
}
