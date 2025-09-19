package com.google.common.cache;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Random;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import sun.misc.Unsafe;

abstract class Striped64 extends Number {
   static final int NCPU = Runtime.getRuntime().availableProcessors();
   private static final Unsafe UNSAFE;
   private static final long baseOffset;
   private static final long busyOffset;
   static final Random rng = new Random();
   static final ThreadLocal<int[]> threadHashCode = new ThreadLocal();
   transient volatile long base;
   transient volatile int busy;
   @NullableDecl
   transient volatile Cell[] cells;

   static {
      Exception var10000;
      label25: {
         Unsafe var0;
         boolean var10001;
         try {
            var0 = getUnsafe();
            UNSAFE = var0;
         } catch (Exception var3) {
            var10000 = var3;
            var10001 = false;
            break label25;
         }

         Class var1 = Striped64.class;

         try {
            baseOffset = var0.objectFieldOffset(var1.getDeclaredField("base"));
            busyOffset = var0.objectFieldOffset(var1.getDeclaredField("busy"));
            return;
         } catch (Exception var2) {
            var10000 = var2;
            var10001 = false;
         }
      }

      Exception var4 = var10000;
      throw new Error(var4);
   }

   private static Unsafe getUnsafe() {
      Unsafe var3;
      try {
         var3 = Unsafe.getUnsafe();
         return var3;
      } catch (SecurityException var2) {
         try {
            PrivilegedExceptionAction var0 = new PrivilegedExceptionAction<Unsafe>() {
               public Unsafe run() throws Exception {
                  Class var3 = Unsafe.class;
                  Field[] var4 = var3.getDeclaredFields();
                  int var2 = var4.length;

                  for(int var1 = 0; var1 < var2; ++var1) {
                     Field var5 = var4[var1];
                     var5.setAccessible(true);
                     Object var6 = var5.get((Object)null);
                     if (var3.isInstance(var6)) {
                        return (Unsafe)var3.cast(var6);
                     }
                  }

                  throw new NoSuchFieldError("the Unsafe");
               }
            };
            var3 = (Unsafe)AccessController.doPrivileged(var0);
            return var3;
         } catch (PrivilegedActionException var1) {
            throw new RuntimeException("Could not initialize intrinsics", var1.getCause());
         }
      }
   }

   final boolean casBase(long var1, long var3) {
      return UNSAFE.compareAndSwapLong(this, baseOffset, var1, var3);
   }

   final boolean casBusy() {
      return UNSAFE.compareAndSwapInt(this, busyOffset, 0, 1);
   }

   abstract long fn(long var1, long var3);

   final void internalReset(long var1) {
      Cell[] var5 = this.cells;
      this.base = var1;
      if (var5 != null) {
         int var4 = var5.length;

         for(int var3 = 0; var3 < var4; ++var3) {
            Cell var6 = var5[var3];
            if (var6 != null) {
               var6.value = var1;
            }
         }
      }

   }

   final void retryUpdate(long var1, int[] var3, boolean var4) {
      int var5;
      int var6;
      if (var3 == null) {
         ThreadLocal var12 = threadHashCode;
         var3 = new int[1];
         var12.set(var3);
         var6 = rng.nextInt();
         var5 = var6;
         if (var6 == 0) {
            var5 = 1;
         }

         var3[0] = var5;
      } else {
         var5 = var3[0];
      }

      int var7 = var5;
      boolean var58 = false;
      boolean var9 = var4;

      while(true) {
         Cell[] var59 = this.cells;
         long var10;
         Cell var13;
         Throwable var10000;
         boolean var10001;
         Throwable var56;
         boolean var57;
         if (var59 != null) {
            int var8 = var59.length;
            if (var8 > 0) {
               label1010: {
                  var13 = var59[var8 - 1 & var7];
                  if (var13 == null) {
                     if (this.busy == 0) {
                        var13 = new Cell(var1);
                        if (this.busy == 0 && this.casBusy()) {
                           label979: {
                              label978: {
                                 label1038: {
                                    try {
                                       var59 = this.cells;
                                    } catch (Throwable var51) {
                                       var10000 = var51;
                                       var10001 = false;
                                       break label1038;
                                    }

                                    if (var59 == null) {
                                       break label978;
                                    }

                                    try {
                                       var6 = var59.length;
                                    } catch (Throwable var50) {
                                       var10000 = var50;
                                       var10001 = false;
                                       break label1038;
                                    }

                                    if (var6 > 0) {
                                       var6 = var6 - 1 & var7;
                                       if (var59[var6] == null) {
                                          var59[var6] = var13;
                                          var57 = true;
                                          break label979;
                                       }
                                    }
                                    break label978;
                                 }

                                 var56 = var10000;
                                 this.busy = 0;
                                 throw var56;
                              }

                              var57 = false;
                           }

                           this.busy = 0;
                           if (var57) {
                              break;
                           }
                           continue;
                        }
                     }
                  } else {
                     if (!var9) {
                        var4 = true;
                        var57 = var58;
                        break label1010;
                     }

                     var10 = var13.value;
                     if (var13.cas(var10, this.fn(var10, var1))) {
                        break;
                     }

                     if (var8 < NCPU && this.cells == var59) {
                        if (!var58) {
                           var57 = true;
                           var4 = var9;
                        } else {
                           var4 = var9;
                           var57 = var58;
                           if (this.busy == 0) {
                              var4 = var9;
                              var57 = var58;
                              if (this.casBusy()) {
                                 label998: {
                                    label1040: {
                                       Cell[] var60;
                                       try {
                                          if (this.cells != var59) {
                                             break label998;
                                          }

                                          var60 = new Cell[var8 << 1];
                                       } catch (Throwable var53) {
                                          var10000 = var53;
                                          var10001 = false;
                                          break label1040;
                                       }

                                       for(var5 = 0; var5 < var8; ++var5) {
                                          var60[var5] = var59[var5];
                                       }

                                       label993:
                                       try {
                                          this.cells = var60;
                                          break label998;
                                       } catch (Throwable var52) {
                                          var10000 = var52;
                                          var10001 = false;
                                          break label993;
                                       }
                                    }

                                    var56 = var10000;
                                    this.busy = 0;
                                    throw var56;
                                 }

                                 this.busy = 0;
                                 var58 = false;
                                 continue;
                              }
                           }
                        }
                        break label1010;
                     }
                  }

                  var57 = false;
                  var4 = var9;
               }

               var5 = var7 ^ var7 << 13;
               var5 ^= var5 >>> 17;
               var7 = var5 ^ var5 << 5;
               var3[0] = var7;
               var9 = var4;
               var58 = var57;
               continue;
            }
         }

         if (this.busy == 0 && this.cells == var59 && this.casBusy()) {
            label1026: {
               label1025: {
                  label1041: {
                     try {
                        if (this.cells != var59) {
                           break label1041;
                        }

                        var59 = new Cell[2];
                        var13 = new Cell(var1);
                     } catch (Throwable var55) {
                        var10000 = var55;
                        var10001 = false;
                        break label1025;
                     }

                     var59[var7 & 1] = var13;

                     try {
                        this.cells = var59;
                     } catch (Throwable var54) {
                        var10000 = var54;
                        var10001 = false;
                        break label1025;
                     }

                     var57 = true;
                     break label1026;
                  }

                  var57 = false;
                  break label1026;
               }

               var56 = var10000;
               this.busy = 0;
               throw var56;
            }

            this.busy = 0;
            if (var57) {
               break;
            }
         } else {
            var10 = this.base;
            if (this.casBase(var10, this.fn(var10, var1))) {
               break;
            }
         }
      }

   }

   static final class Cell {
      private static final Unsafe UNSAFE;
      private static final long valueOffset;
      volatile long p0;
      volatile long p1;
      volatile long p2;
      volatile long p3;
      volatile long p4;
      volatile long p5;
      volatile long p6;
      volatile long q0;
      volatile long q1;
      volatile long q2;
      volatile long q3;
      volatile long q4;
      volatile long q5;
      volatile long q6;
      volatile long value;

      static {
         try {
            Unsafe var0 = Striped64.getUnsafe();
            UNSAFE = var0;
            valueOffset = var0.objectFieldOffset(Cell.class.getDeclaredField("value"));
         } catch (Exception var1) {
            throw new Error(var1);
         }
      }

      Cell(long var1) {
         this.value = var1;
      }

      final boolean cas(long var1, long var3) {
         return UNSAFE.compareAndSwapLong(this, valueOffset, var1, var3);
      }
   }
}
