package org.mockito.internal.debugging;

import org.mockito.invocation.Location;

public class Localized<T> {
   private final Location location;
   private final T object;

   public Localized(T var1) {
      this.object = var1;
      this.location = LocationFactory.create();
   }

   public Location getLocation() {
      return this.location;
   }

   public T getObject() {
      return this.object;
   }
}
