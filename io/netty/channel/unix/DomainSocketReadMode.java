package io.netty.channel.unix;

public enum DomainSocketReadMode {
   private static final DomainSocketReadMode[] $VALUES;
   BYTES,
   FILE_DESCRIPTORS;

   static {
      DomainSocketReadMode var1 = new DomainSocketReadMode("BYTES", 0);
      BYTES = var1;
      DomainSocketReadMode var0 = new DomainSocketReadMode("FILE_DESCRIPTORS", 1);
      FILE_DESCRIPTORS = var0;
      $VALUES = new DomainSocketReadMode[]{var1, var0};
   }
}
