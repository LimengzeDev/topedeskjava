package org.mockito.internal.stubbing;

import org.mockito.mock.MockCreationSettings;
import org.mockito.quality.Strictness;
import org.mockito.stubbing.Stubbing;

public final class StrictnessSelector {
   private StrictnessSelector() {
   }

   public static Strictness determineStrictness(Stubbing var0, MockCreationSettings var1, Strictness var2) {
      if (var0 != null && var0.getStrictness() != null) {
         return var0.getStrictness();
      } else {
         return var1.getStrictness() != null ? var1.getStrictness() : var2;
      }
   }
}
