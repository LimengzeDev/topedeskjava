package io.netty.handler.codec.spdy;

public enum SpdyVersion {
   private static final SpdyVersion[] $VALUES;
   SPDY_3_1;

   private final int minorVersion;
   private final int version;

   static {
      SpdyVersion var0 = new SpdyVersion("SPDY_3_1", 0, 3, 1);
      SPDY_3_1 = var0;
      $VALUES = new SpdyVersion[]{var0};
   }

   private SpdyVersion(int var3, int var4) {
      this.version = var3;
      this.minorVersion = var4;
   }

   int getMinorVersion() {
      return this.minorVersion;
   }

   int getVersion() {
      return this.version;
   }
}
