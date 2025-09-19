package com.arthenica.ffmpegkit;

public enum Level {
   private static final Level[] $VALUES = $values();
   AV_LOG_DEBUG(48),
   AV_LOG_ERROR(16),
   AV_LOG_FATAL(8),
   AV_LOG_INFO(32),
   AV_LOG_PANIC(0),
   AV_LOG_QUIET(-8),
   AV_LOG_STDERR(-16),
   AV_LOG_TRACE(56),
   AV_LOG_VERBOSE(40),
   AV_LOG_WARNING(24);

   private final int value;

   // $FF: synthetic method
   private static Level[] $values() {
      return new Level[]{AV_LOG_STDERR, AV_LOG_QUIET, AV_LOG_PANIC, AV_LOG_FATAL, AV_LOG_ERROR, AV_LOG_WARNING, AV_LOG_INFO, AV_LOG_VERBOSE, AV_LOG_DEBUG, AV_LOG_TRACE};
   }

   private Level(int var3) {
      this.value = var3;
   }

   public static Level from(int var0) {
      Level var1 = AV_LOG_STDERR;
      if (var0 == var1.getValue()) {
         return var1;
      } else {
         var1 = AV_LOG_QUIET;
         if (var0 == var1.getValue()) {
            return var1;
         } else {
            var1 = AV_LOG_PANIC;
            if (var0 == var1.getValue()) {
               return var1;
            } else {
               var1 = AV_LOG_FATAL;
               if (var0 == var1.getValue()) {
                  return var1;
               } else {
                  var1 = AV_LOG_ERROR;
                  if (var0 == var1.getValue()) {
                     return var1;
                  } else {
                     var1 = AV_LOG_WARNING;
                     if (var0 == var1.getValue()) {
                        return var1;
                     } else {
                        var1 = AV_LOG_INFO;
                        if (var0 == var1.getValue()) {
                           return var1;
                        } else {
                           var1 = AV_LOG_VERBOSE;
                           if (var0 == var1.getValue()) {
                              return var1;
                           } else {
                              var1 = AV_LOG_DEBUG;
                              return var0 == var1.getValue() ? var1 : AV_LOG_TRACE;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public int getValue() {
      return this.value;
   }
}
