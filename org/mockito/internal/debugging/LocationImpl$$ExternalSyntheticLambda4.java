package org.mockito.internal.debugging;

import java.util.function.Predicate;
import org.mockito.exceptions.stacktrace.StackTraceCleaner;

// $FF: synthetic class
public final class LocationImpl$$ExternalSyntheticLambda4 implements Predicate {
   public final StackTraceCleaner f$0;

   // $FF: synthetic method
   public LocationImpl$$ExternalSyntheticLambda4(StackTraceCleaner var1) {
      this.f$0 = var1;
   }

   public final boolean test(Object var1) {
      return this.f$0.isIn((StackTraceCleaner.StackFrameMetadata)var1);
   }
}
