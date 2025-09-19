package org.mockito.internal.matchers;

import org.mockito.ArgumentMatcher;
import org.mockito.internal.debugging.LocationFactory;
import org.mockito.invocation.Location;

public class LocalizedMatcher {
   private final Location location;
   private final ArgumentMatcher<?> matcher;

   public LocalizedMatcher(ArgumentMatcher<?> var1) {
      this.matcher = var1;
      this.location = LocationFactory.create();
   }

   public Location getLocation() {
      return this.location;
   }

   public ArgumentMatcher<?> getMatcher() {
      return this.matcher;
   }
}
