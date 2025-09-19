package org.mockito.internal.stubbing;

import org.mockito.quality.Strictness;
import org.mockito.stubbing.Stubbing;

public final class UnusedStubbingReporting {
   private UnusedStubbingReporting() {
   }

   public static boolean shouldBeReported(Stubbing var0) {
      boolean var1;
      if (!var0.wasUsed() && var0.getStrictness() != Strictness.LENIENT) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
