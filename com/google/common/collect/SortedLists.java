package com.google.common.collect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

final class SortedLists {
   private SortedLists() {
   }

   public static <E, K extends Comparable> int binarySearch(List<E> var0, Function<? super E, K> var1, @NullableDecl K var2, KeyPresentBehavior var3, KeyAbsentBehavior var4) {
      return binarySearch(var0, var1, var2, Ordering.natural(), var3, var4);
   }

   public static <E, K> int binarySearch(List<E> var0, Function<? super E, K> var1, @NullableDecl K var2, Comparator<? super K> var3, KeyPresentBehavior var4, KeyAbsentBehavior var5) {
      return binarySearch(Lists.transform(var0, var1), var2, var3, var4, var5);
   }

   public static <E extends Comparable> int binarySearch(List<? extends E> var0, E var1, KeyPresentBehavior var2, KeyAbsentBehavior var3) {
      Preconditions.checkNotNull(var1);
      return binarySearch(var0, (Object)var1, (Comparator)Ordering.natural(), var2, var3);
   }

   public static <E> int binarySearch(List<? extends E> var0, @NullableDecl E var1, Comparator<? super E> var2, KeyPresentBehavior var3, KeyAbsentBehavior var4) {
      Preconditions.checkNotNull(var2);
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var3);
      Preconditions.checkNotNull(var4);
      Object var9 = var0;
      if (!(var0 instanceof RandomAccess)) {
         var9 = Lists.newArrayList((Iterable)var0);
      }

      int var6 = 0;
      int var5 = ((List)var9).size() - 1;

      while(var6 <= var5) {
         int var8 = var6 + var5 >>> 1;
         int var7 = var2.compare(var1, ((List)var9).get(var8));
         if (var7 < 0) {
            var5 = var8 - 1;
         } else {
            if (var7 <= 0) {
               return var6 + var3.resultIndex(var2, var1, ((List)var9).subList(var6, var5 + 1), var8 - var6);
            }

            var6 = var8 + 1;
         }
      }

      return var4.resultIndex(var6);
   }

   static enum KeyAbsentBehavior {
      private static final KeyAbsentBehavior[] $VALUES;
      INVERTED_INSERTION_INDEX,
      NEXT_HIGHER,
      NEXT_LOWER;

      static {
         KeyAbsentBehavior var0 = new KeyAbsentBehavior("NEXT_LOWER", 0) {
            int resultIndex(int var1) {
               return var1 - 1;
            }
         };
         NEXT_LOWER = var0;
         KeyAbsentBehavior var1 = new KeyAbsentBehavior("NEXT_HIGHER", 1) {
            public int resultIndex(int var1) {
               return var1;
            }
         };
         NEXT_HIGHER = var1;
         KeyAbsentBehavior var2 = new KeyAbsentBehavior("INVERTED_INSERTION_INDEX", 2) {
            public int resultIndex(int var1) {
               return ~var1;
            }
         };
         INVERTED_INSERTION_INDEX = var2;
         $VALUES = new KeyAbsentBehavior[]{var0, var1, var2};
      }

      private KeyAbsentBehavior() {
      }

      // $FF: synthetic method
      KeyAbsentBehavior(Object var3) {
         this();
      }

      abstract int resultIndex(int var1);
   }

   static enum KeyPresentBehavior {
      private static final KeyPresentBehavior[] $VALUES;
      ANY_PRESENT,
      FIRST_AFTER,
      FIRST_PRESENT,
      LAST_BEFORE,
      LAST_PRESENT;

      static {
         KeyPresentBehavior var3 = new KeyPresentBehavior("ANY_PRESENT", 0) {
            <E> int resultIndex(Comparator<? super E> var1, E var2, List<? extends E> var3, int var4) {
               return var4;
            }
         };
         ANY_PRESENT = var3;
         KeyPresentBehavior var1 = new KeyPresentBehavior("LAST_PRESENT", 1) {
            <E> int resultIndex(Comparator<? super E> var1, E var2, List<? extends E> var3, int var4) {
               int var5 = var3.size() - 1;

               while(var4 < var5) {
                  int var6 = var4 + var5 + 1 >>> 1;
                  if (var1.compare(var3.get(var6), var2) > 0) {
                     var5 = var6 - 1;
                  } else {
                     var4 = var6;
                  }
               }

               return var4;
            }
         };
         LAST_PRESENT = var1;
         KeyPresentBehavior var0 = new KeyPresentBehavior("FIRST_PRESENT", 2) {
            <E> int resultIndex(Comparator<? super E> var1, E var2, List<? extends E> var3, int var4) {
               int var5 = 0;

               while(var5 < var4) {
                  int var6 = var5 + var4 >>> 1;
                  if (var1.compare(var3.get(var6), var2) < 0) {
                     var5 = var6 + 1;
                  } else {
                     var4 = var6;
                  }
               }

               return var5;
            }
         };
         FIRST_PRESENT = var0;
         KeyPresentBehavior var4 = new KeyPresentBehavior("FIRST_AFTER", 3) {
            public <E> int resultIndex(Comparator<? super E> var1, E var2, List<? extends E> var3, int var4) {
               return LAST_PRESENT.resultIndex(var1, var2, var3, var4) + 1;
            }
         };
         FIRST_AFTER = var4;
         KeyPresentBehavior var2 = new KeyPresentBehavior("LAST_BEFORE", 4) {
            public <E> int resultIndex(Comparator<? super E> var1, E var2, List<? extends E> var3, int var4) {
               return FIRST_PRESENT.resultIndex(var1, var2, var3, var4) - 1;
            }
         };
         LAST_BEFORE = var2;
         $VALUES = new KeyPresentBehavior[]{var3, var1, var0, var4, var2};
      }

      private KeyPresentBehavior() {
      }

      // $FF: synthetic method
      KeyPresentBehavior(Object var3) {
         this();
      }

      abstract <E> int resultIndex(Comparator<? super E> var1, E var2, List<? extends E> var3, int var4);
   }
}
