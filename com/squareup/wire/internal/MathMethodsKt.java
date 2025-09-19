package com.squareup.wire.internal;

import kotlin.Metadata;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\b\u001a\u0018\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\u001a\u0018\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\u001a\u0018\u0010\b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\t"},
   d2 = {"NANOS_PER_SECOND", "", "addExactLong", "x", "y", "floorDivLong", "dividend", "divisor", "floorModLong", "wire-runtime"},
   k = 2,
   mv = {1, 4, 0}
)
public final class MathMethodsKt {
   public static final long NANOS_PER_SECOND = 1000000000L;

   public static final long addExactLong(long var0, long var2) {
      long var6 = var0 + var2;
      boolean var5 = true;
      boolean var4;
      if ((var2 ^ var0) < 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      if ((var0 ^ var6) < 0L) {
         var5 = false;
      }

      if (var4 | var5) {
         return var6;
      } else {
         throw (Throwable)(new ArithmeticException());
      }
   }

   public static final long floorDivLong(long var0, long var2) {
      long var6 = var0 / var2;
      if (var0 - var2 * var6 == 0L) {
         return var6;
      } else {
         long var4 = var6;
         if (((var0 ^ var2) >> 63 | 1L) < 0L) {
            var4 = var6 - 1L;
         }

         return var4;
      }
   }

   public static final long floorModLong(long var0, long var2) {
      long var4 = var0 % var2;
      if (var4 == 0L) {
         return 0L;
      } else {
         if (((var0 ^ var2) >> 63 | 1L) > 0L) {
            var0 = var4;
         } else {
            var0 = var4 + var2;
         }

         return var0;
      }
   }
}
