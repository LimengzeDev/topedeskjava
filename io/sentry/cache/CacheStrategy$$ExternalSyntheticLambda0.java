package io.sentry.cache;

import java.io.File;
import java.util.Comparator;

// $FF: synthetic class
public final class CacheStrategy$$ExternalSyntheticLambda0 implements Comparator {
   public static final CacheStrategy$$ExternalSyntheticLambda0 INSTANCE = new CacheStrategy$$ExternalSyntheticLambda0();

   // $FF: synthetic method
   private CacheStrategy$$ExternalSyntheticLambda0() {
   }

   public final int compare(Object var1, Object var2) {
      return CacheStrategy.lambda$sortFilesOldestToNewest$0((File)var1, (File)var2);
   }
}
