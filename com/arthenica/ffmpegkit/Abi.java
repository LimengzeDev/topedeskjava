package com.arthenica.ffmpegkit;

public enum Abi {
   private static final Abi[] $VALUES = $values();
   ABI_ARM("armeabi"),
   ABI_ARM64_V8A("arm64-v8a"),
   ABI_ARMV7A("armeabi-v7a"),
   ABI_ARMV7A_NEON("armeabi-v7a-neon"),
   ABI_UNKNOWN("unknown"),
   ABI_X86("x86"),
   ABI_X86_64("x86_64");

   private final String name;

   // $FF: synthetic method
   private static Abi[] $values() {
      return new Abi[]{ABI_ARMV7A_NEON, ABI_ARMV7A, ABI_ARM, ABI_X86, ABI_X86_64, ABI_ARM64_V8A, ABI_UNKNOWN};
   }

   private Abi(String var3) {
      this.name = var3;
   }

   public static Abi from(String var0) {
      if (var0 == null) {
         return ABI_UNKNOWN;
      } else {
         Abi var1 = ABI_ARM;
         if (var0.equals(var1.getName())) {
            return var1;
         } else {
            var1 = ABI_ARMV7A;
            if (var0.equals(var1.getName())) {
               return var1;
            } else {
               var1 = ABI_ARMV7A_NEON;
               if (var0.equals(var1.getName())) {
                  return var1;
               } else {
                  var1 = ABI_ARM64_V8A;
                  if (var0.equals(var1.getName())) {
                     return var1;
                  } else {
                     var1 = ABI_X86;
                     if (var0.equals(var1.getName())) {
                        return var1;
                     } else {
                        var1 = ABI_X86_64;
                        return var0.equals(var1.getName()) ? var1 : ABI_UNKNOWN;
                     }
                  }
               }
            }
         }
      }
   }

   public String getName() {
      return this.name;
   }
}
