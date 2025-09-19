package io.netty.channel.kqueue;

public final class KQueue {
   private static final Throwable UNAVAILABILITY_CAUSE;

   static {
      // $FF: Couldn't be decompiled
   }

   private KQueue() {
   }

   public static void ensureAvailability() {
      Throwable var0 = UNAVAILABILITY_CAUSE;
      if (var0 != null) {
         throw (Error)(new UnsatisfiedLinkError("failed to load the required native library")).initCause(var0);
      }
   }

   public static boolean isAvailable() {
      boolean var0;
      if (UNAVAILABILITY_CAUSE == null) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static Throwable unavailabilityCause() {
      return UNAVAILABILITY_CAUSE;
   }
}
