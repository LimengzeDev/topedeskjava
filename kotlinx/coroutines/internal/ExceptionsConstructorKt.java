package kotlinx.coroutines.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CopyableThrowable;

@Metadata(
   d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a2\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005j\u0002`\u0007\"\b\b\u0000\u0010\b*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\b0\nH\u0002\u001a*\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005j\u0004\u0018\u0001`\u00072\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rH\u0002\u001a1\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005j\u0002`\u00072\u0014\b\u0004\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H\u0082\b\u001a!\u0010\u0010\u001a\u0004\u0018\u0001H\b\"\b\b\u0000\u0010\b*\u00020\u00062\u0006\u0010\u0011\u001a\u0002H\bH\u0000¢\u0006\u0002\u0010\u0012\u001a\u001b\u0010\u0013\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\n2\b\b\u0002\u0010\u0014\u001a\u00020\u0003H\u0082\u0010\u001a\u0018\u0010\u0015\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\u0016\u001a\u00020\u0003H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000*(\b\u0002\u0010\u0017\"\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¨\u0006\u0018"},
   d2 = {"ctorCache", "Lkotlinx/coroutines/internal/CtorCache;", "throwableFields", "", "createConstructor", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/Ctor;", "E", "clz", "Ljava/lang/Class;", "createSafeConstructor", "constructor", "Ljava/lang/reflect/Constructor;", "safeCtor", "block", "tryCopyException", "exception", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "fieldsCount", "accumulator", "fieldsCountOrDefault", "defaultValue", "Ctor", "kotlinx-coroutines-core"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class ExceptionsConstructorKt {
   private static final CtorCache ctorCache;
   private static final int throwableFields = fieldsCountOrDefault(Throwable.class, -1);

   static {
      boolean var2 = false;

      CtorCache var0;
      label32:
      try {
         var2 = true;
         if (FastServiceLoaderKt.getANDROID_DETECTED()) {
            var0 = (CtorCache)WeakMapCtorCache.INSTANCE;
            var2 = false;
         } else {
            var0 = (CtorCache)ClassValueCtorCache.INSTANCE;
            var2 = false;
         }
      } finally {
         if (var2) {
            var0 = (CtorCache)WeakMapCtorCache.INSTANCE;
            break label32;
         }
      }

      ctorCache = var0;
   }

   // $FF: synthetic method
   public static final Function1 access$createConstructor(Class var0) {
      return createConstructor(var0);
   }

   private static final <E extends Throwable> Function1<Throwable, Throwable> createConstructor(Class<E> var0) {
      Function1 var1 = (Function1)null.INSTANCE;
      if (throwableFields != fieldsCountOrDefault(var0, 0)) {
         return var1;
      } else {
         Iterator var3 = ArraysKt.sortedWith(var0.getConstructors(), (Comparator)(new Comparator() {
            public final int compare(T var1, T var2) {
               return ComparisonsKt.compareValues((Comparable)((Constructor)var2).getParameterTypes().length, (Comparable)((Constructor)var1).getParameterTypes().length);
            }
         })).iterator();

         Function1 var2;
         do {
            if (!var3.hasNext()) {
               return var1;
            }

            var2 = createSafeConstructor((Constructor)var3.next());
         } while(var2 == null);

         return var2;
      }
   }

   private static final Function1<Throwable, Throwable> createSafeConstructor(Constructor<?> var0) {
      Class[] var4 = var0.getParameterTypes();
      int var1 = var4.length;
      Object var3 = null;
      Function1 var2;
      if (var1 != 0) {
         if (var1 != 1) {
            if (var1 != 2) {
               var2 = (Function1)var3;
            } else {
               var2 = (Function1)var3;
               if (Intrinsics.areEqual((Object)var4[0], (Object)String.class)) {
                  var2 = (Function1)var3;
                  if (Intrinsics.areEqual((Object)var4[1], (Object)Throwable.class)) {
                     var2 = (Function1)(new Function1<Throwable, Throwable>(var0) {
                        final Constructor $constructor$inlined;

                        public {
                           this.$constructor$inlined = var1;
                        }

                        public final Throwable invoke(Throwable var1) {
                           Object var15;
                           label115: {
                              Throwable var10000;
                              label114: {
                                 boolean var10001;
                                 try {
                                    Result.Companion var2 = Result.Companion;
                                    var15 = this.$constructor$inlined.newInstance(var1.getMessage(), var1);
                                 } catch (Throwable var14) {
                                    var10000 = var14;
                                    var10001 = false;
                                    break label114;
                                 }

                                 if (var15 != null) {
                                    label110:
                                    try {
                                       var15 = Result.constructor-impl((Throwable)var15);
                                       break label115;
                                    } catch (Throwable var13) {
                                       var10000 = var13;
                                       var10001 = false;
                                       break label110;
                                    }
                                 } else {
                                    label107:
                                    try {
                                       NullPointerException var19 = new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                                       throw var19;
                                    } catch (Throwable var12) {
                                       var10000 = var12;
                                       var10001 = false;
                                       break label107;
                                    }
                                 }
                              }

                              Throwable var17 = var10000;
                              Result.Companion var16 = Result.Companion;
                              var15 = Result.constructor-impl(ResultKt.createFailure(var17));
                           }

                           Object var18 = var15;
                           if (Result.isFailure-impl(var15)) {
                              var18 = null;
                           }

                           return (Throwable)var18;
                        }
                     });
                  }
               }
            }
         } else {
            Class var5 = var4[0];
            if (Intrinsics.areEqual((Object)var5, (Object)Throwable.class)) {
               var2 = (Function1)(new Function1<Throwable, Throwable>(var0) {
                  final Constructor $constructor$inlined;

                  public {
                     this.$constructor$inlined = var1;
                  }

                  public final Throwable invoke(Throwable var1) {
                     Object var15;
                     label115: {
                        Throwable var10000;
                        label114: {
                           boolean var10001;
                           try {
                              Result.Companion var2 = Result.Companion;
                              var15 = this.$constructor$inlined.newInstance(var1);
                           } catch (Throwable var14) {
                              var10000 = var14;
                              var10001 = false;
                              break label114;
                           }

                           if (var15 != null) {
                              label110:
                              try {
                                 var15 = Result.constructor-impl((Throwable)var15);
                                 break label115;
                              } catch (Throwable var13) {
                                 var10000 = var13;
                                 var10001 = false;
                                 break label110;
                              }
                           } else {
                              label107:
                              try {
                                 NullPointerException var19 = new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                                 throw var19;
                              } catch (Throwable var12) {
                                 var10000 = var12;
                                 var10001 = false;
                                 break label107;
                              }
                           }
                        }

                        Throwable var17 = var10000;
                        Result.Companion var16 = Result.Companion;
                        var15 = Result.constructor-impl(ResultKt.createFailure(var17));
                     }

                     Object var18 = var15;
                     if (Result.isFailure-impl(var15)) {
                        var18 = null;
                     }

                     return (Throwable)var18;
                  }
               });
            } else {
               var2 = (Function1)var3;
               if (Intrinsics.areEqual((Object)var5, (Object)String.class)) {
                  var2 = (Function1)(new Function1<Throwable, Throwable>(var0) {
                     final Constructor $constructor$inlined;

                     public {
                        this.$constructor$inlined = var1;
                     }

                     public final Throwable invoke(Throwable var1) {
                        Object var15;
                        Object var17;
                        label115: {
                           Throwable var10000;
                           Throwable var19;
                           label114: {
                              boolean var10001;
                              try {
                                 Result.Companion var2 = Result.Companion;
                                 var17 = this.$constructor$inlined.newInstance(var1.getMessage());
                              } catch (Throwable var14) {
                                 var10000 = var14;
                                 var10001 = false;
                                 break label114;
                              }

                              if (var17 != null) {
                                 label110:
                                 try {
                                    var19 = (Throwable)var17;
                                    var19.initCause(var1);
                                    var15 = Result.constructor-impl(var19);
                                    break label115;
                                 } catch (Throwable var13) {
                                    var10000 = var13;
                                    var10001 = false;
                                    break label110;
                                 }
                              } else {
                                 label107:
                                 try {
                                    NullPointerException var18 = new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                                    throw var18;
                                 } catch (Throwable var12) {
                                    var10000 = var12;
                                    var10001 = false;
                                    break label107;
                                 }
                              }
                           }

                           var19 = var10000;
                           Result.Companion var16 = Result.Companion;
                           var15 = Result.constructor-impl(ResultKt.createFailure(var19));
                        }

                        var17 = var15;
                        if (Result.isFailure-impl(var15)) {
                           var17 = null;
                        }

                        return (Throwable)var17;
                     }
                  });
               }
            }
         }
      } else {
         var2 = (Function1)(new Function1<Throwable, Throwable>(var0) {
            final Constructor $constructor$inlined;

            public {
               this.$constructor$inlined = var1;
            }

            public final Throwable invoke(Throwable var1) {
               Object var15;
               Object var17;
               label115: {
                  Throwable var10000;
                  Throwable var19;
                  label114: {
                     boolean var10001;
                     try {
                        Result.Companion var2 = Result.Companion;
                        var17 = this.$constructor$inlined.newInstance();
                     } catch (Throwable var14) {
                        var10000 = var14;
                        var10001 = false;
                        break label114;
                     }

                     if (var17 != null) {
                        label110:
                        try {
                           var19 = (Throwable)var17;
                           var19.initCause(var1);
                           var15 = Result.constructor-impl(var19);
                           break label115;
                        } catch (Throwable var13) {
                           var10000 = var13;
                           var10001 = false;
                           break label110;
                        }
                     } else {
                        label107:
                        try {
                           NullPointerException var18 = new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                           throw var18;
                        } catch (Throwable var12) {
                           var10000 = var12;
                           var10001 = false;
                           break label107;
                        }
                     }
                  }

                  var19 = var10000;
                  Result.Companion var16 = Result.Companion;
                  var15 = Result.constructor-impl(ResultKt.createFailure(var19));
               }

               var17 = var15;
               if (Result.isFailure-impl(var15)) {
                  var17 = null;
               }

               return (Throwable)var17;
            }
         });
      }

      return var2;
   }

   private static final int fieldsCount(Class<?> var0, int var1) {
      int var2;
      Class var8;
      do {
         Field[] var6 = var0.getDeclaredFields();
         int var5 = var6.length;
         var2 = 0;
         int var3 = 0;

         while(var2 < var5) {
            Field var7 = var6[var2];
            int var4 = var2 + 1;
            var2 = var4;
            if (Modifier.isStatic(var7.getModifiers()) ^ true) {
               ++var3;
               var2 = var4;
            }
         }

         var2 = var1 + var3;
         var8 = var0.getSuperclass();
         var0 = var8;
         var1 = var2;
      } while(var8 != null);

      return var2;
   }

   // $FF: synthetic method
   static int fieldsCount$default(Class var0, int var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = 0;
      }

      return fieldsCount(var0, var1);
   }

   private static final int fieldsCountOrDefault(Class<?> var0, int var1) {
      JvmClassMappingKt.getKotlinClass(var0);

      Object var6;
      label32:
      try {
         Result.Companion var2 = Result.Companion;
         var6 = Result.constructor-impl(fieldsCount$default(var0, 0, 1, (Object)null));
      } catch (Throwable var4) {
         Result.Companion var5 = Result.Companion;
         var6 = Result.constructor-impl(ResultKt.createFailure(var4));
         break label32;
      }

      Object var7 = var6;
      if (Result.isFailure-impl(var6)) {
         var7 = var1;
      }

      return ((Number)var7).intValue();
   }

   private static final Function1<Throwable, Throwable> safeCtor(Function1<? super Throwable, ? extends Throwable> var0) {
      return (Function1)(new Function1<Throwable, Throwable>(var0) {
         final Function1<Throwable, Throwable> $block;

         public {
            this.$block = var1;
         }

         public final Throwable invoke(Throwable var1) {
            Function1 var2 = this.$block;

            Object var6;
            label32:
            try {
               Result.Companion var3 = Result.Companion;
               var6 = Result.constructor-impl((Throwable)var2.invoke(var1));
            } catch (Throwable var5) {
               Result.Companion var7 = Result.Companion;
               var6 = Result.constructor-impl(ResultKt.createFailure(var5));
               break label32;
            }

            Object var8 = var6;
            if (Result.isFailure-impl(var6)) {
               var8 = null;
            }

            return (Throwable)var8;
         }
      });
   }

   public static final <E extends Throwable> E tryCopyException(E var0) {
      if (var0 instanceof CopyableThrowable) {
         Object var5;
         label35:
         try {
            Result.Companion var1 = Result.Companion;
            var5 = Result.constructor-impl(((CopyableThrowable)var0).createCopy());
         } catch (Throwable var3) {
            Result.Companion var4 = Result.Companion;
            var5 = Result.constructor-impl(ResultKt.createFailure(var3));
            break label35;
         }

         Object var6 = var5;
         if (Result.isFailure-impl(var5)) {
            var6 = null;
         }

         return (Throwable)var6;
      } else {
         return (Throwable)ctorCache.get(var0.getClass()).invoke(var0);
      }
   }
}
