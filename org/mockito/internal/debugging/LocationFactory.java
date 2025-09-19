package org.mockito.internal.debugging;

import org.mockito.invocation.Location;

public final class LocationFactory {
   private static final Factory factory = createLocationFactory();

   private LocationFactory() {
   }

   public static Location create() {
      return create(false);
   }

   public static Location create(boolean var0) {
      return factory.create(var0);
   }

   private static Factory createLocationFactory() {
      try {
         Class.forName("java.lang.StackWalker");
         DefaultLocationFactory var0 = new DefaultLocationFactory((LocationFactory$DefaultLocationFactory-IA)null);
         return var0;
      } catch (ClassNotFoundException var1) {
         return new Java8LocationFactory((LocationFactory$Java8LocationFactory-IA)null);
      }
   }

   private static final class DefaultLocationFactory implements Factory {
      private DefaultLocationFactory() {
      }

      // $FF: synthetic method
      DefaultLocationFactory(LocationFactory$DefaultLocationFactory-IA var1) {
         this();
      }

      public Location create(boolean var1) {
         return new LocationImpl(var1);
      }
   }

   private interface Factory {
      Location create(boolean var1);
   }

   private static final class Java8LocationFactory implements Factory {
      private Java8LocationFactory() {
      }

      // $FF: synthetic method
      Java8LocationFactory(LocationFactory$Java8LocationFactory-IA var1) {
         this();
      }

      public Location create(boolean var1) {
         return new Java8LocationImpl(new Throwable(), var1);
      }
   }
}
