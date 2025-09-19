package org.mockito.internal.debugging;

import java.util.function.Function;
import org.mockito.exceptions.stacktrace.StackTraceCleaner;

// $FF: synthetic class
public final class LocationImpl$$ExternalSyntheticLambda3 implements Function {
   public static final LocationImpl$$ExternalSyntheticLambda3 INSTANCE = new LocationImpl$$ExternalSyntheticLambda3();

   // $FF: synthetic method
   private LocationImpl$$ExternalSyntheticLambda3() {
   }

   public final Object apply(Object var1) {
      return ((StackTraceCleaner.StackFrameMetadata)var1).getClassName();
   }
}
