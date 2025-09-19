package io.netty.handler.codec.compression;

public enum ZlibWrapper {
   private static final ZlibWrapper[] $VALUES;
   GZIP,
   NONE,
   ZLIB,
   ZLIB_OR_NONE;

   static {
      ZlibWrapper var3 = new ZlibWrapper("ZLIB", 0);
      ZLIB = var3;
      ZlibWrapper var2 = new ZlibWrapper("GZIP", 1);
      GZIP = var2;
      ZlibWrapper var1 = new ZlibWrapper("NONE", 2);
      NONE = var1;
      ZlibWrapper var0 = new ZlibWrapper("ZLIB_OR_NONE", 3);
      ZLIB_OR_NONE = var0;
      $VALUES = new ZlibWrapper[]{var3, var2, var1, var0};
   }
}
