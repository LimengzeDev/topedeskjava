package io.netty.util.internal.shaded.org.jctools.util;

public interface PortableJvmInfo {
   int CACHE_LINE_SIZE = Integer.getInteger("jctools.cacheLineSize", 64);
   int CPUs;
   int RECOMENDED_OFFER_BATCH;
   int RECOMENDED_POLL_BATCH;

   static {
      int var0 = Runtime.getRuntime().availableProcessors();
      CPUs = var0;
      RECOMENDED_OFFER_BATCH = var0 * 4;
      RECOMENDED_POLL_BATCH = var0 * 4;
   }
}
