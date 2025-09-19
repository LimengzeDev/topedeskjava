package com.google.common.primitives;

import com.google.common.base.Converter;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class Shorts {
   public static final int BYTES = 2;
   public static final short MAX_POWER_OF_TWO = 16384;

   private Shorts() {
   }

   public static List<Short> asList(short... var0) {
      return (List)(var0.length == 0 ? Collections.emptyList() : new ShortArrayAsList(var0));
   }

   public static short checkedCast(long var0) {
      short var2 = (short)((int)var0);
      boolean var3;
      if ((long)var2 == var0) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3, "Out of range: %s", var0);
      return var2;
   }

   public static int compare(short var0, short var1) {
      return var0 - var1;
   }

   public static short[] concat(short[]... var0) {
      int var3 = var0.length;
      int var2 = 0;

      int var1;
      for(var1 = 0; var2 < var3; ++var2) {
         var1 += var0[var2].length;
      }

      short[] var5 = new short[var1];
      var3 = var0.length;
      var1 = 0;

      for(var2 = 0; var1 < var3; ++var1) {
         short[] var4 = var0[var1];
         System.arraycopy(var4, 0, var5, var2, var4.length);
         var2 += var4.length;
      }

      return var5;
   }

   public static short constrainToRange(short var0, short var1, short var2) {
      boolean var3;
      if (var1 <= var2) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3, "min (%s) must be less than or equal to max (%s)", var1, var2);
      if (var0 < var1) {
         var0 = var1;
      } else if (var0 >= var2) {
         var0 = var2;
      }

      return var0;
   }

   public static boolean contains(short[] var0, short var1) {
      int var3 = var0.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         if (var0[var2] == var1) {
            return true;
         }
      }

      return false;
   }

   public static short[] ensureCapacity(short[] var0, int var1, int var2) {
      boolean var4 = true;
      boolean var3;
      if (var1 >= 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3, "Invalid minLength: %s", var1);
      if (var2 >= 0) {
         var3 = var4;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3, "Invalid padding: %s", var2);
      short[] var5 = var0;
      if (var0.length < var1) {
         var5 = Arrays.copyOf(var0, var1 + var2);
      }

      return var5;
   }

   public static short fromByteArray(byte[] var0) {
      boolean var1;
      if (var0.length >= 2) {
         var1 = true;
      } else {
         var1 = false;
      }

      Preconditions.checkArgument(var1, "array too small: %s < %s", var0.length, 2);
      return fromBytes(var0[0], var0[1]);
   }

   public static short fromBytes(byte var0, byte var1) {
      return (short)(var0 << 8 | var1 & 255);
   }

   public static int hashCode(short var0) {
      return var0;
   }

   public static int indexOf(short[] var0, short var1) {
      return indexOf(var0, var1, 0, var0.length);
   }

   private static int indexOf(short[] var0, short var1, int var2, int var3) {
      while(var2 < var3) {
         if (var0[var2] == var1) {
            return var2;
         }

         ++var2;
      }

      return -1;
   }

   public static int indexOf(short[] var0, short[] var1) {
      Preconditions.checkNotNull(var0, "array");
      Preconditions.checkNotNull(var1, "target");
      if (var1.length == 0) {
         return 0;
      } else {
         label27:
         for(int var2 = 0; var2 < var0.length - var1.length + 1; ++var2) {
            for(int var3 = 0; var3 < var1.length; ++var3) {
               if (var0[var2 + var3] != var1[var3]) {
                  continue label27;
               }
            }

            return var2;
         }

         return -1;
      }
   }

   public static String join(String var0, short... var1) {
      Preconditions.checkNotNull(var0);
      if (var1.length == 0) {
         return "";
      } else {
         StringBuilder var3 = new StringBuilder(var1.length * 6);
         var3.append(var1[0]);

         for(int var2 = 1; var2 < var1.length; ++var2) {
            var3.append(var0);
            var3.append(var1[var2]);
         }

         return var3.toString();
      }
   }

   public static int lastIndexOf(short[] var0, short var1) {
      return lastIndexOf(var0, var1, 0, var0.length);
   }

   private static int lastIndexOf(short[] var0, short var1, int var2, int var3) {
      --var3;

      while(var3 >= var2) {
         if (var0[var3] == var1) {
            return var3;
         }

         --var3;
      }

      return -1;
   }

   public static Comparator<short[]> lexicographicalComparator() {
      return Shorts.LexicographicalComparator.INSTANCE;
   }

   public static short max(short... var0) {
      int var4 = var0.length;
      int var3 = 1;
      boolean var5;
      if (var4 > 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkArgument(var5);

      short var1;
      short var2;
      for(var2 = var0[0]; var3 < var0.length; var2 = var1) {
         var1 = var2;
         if (var0[var3] > var2) {
            var1 = var0[var3];
         }

         ++var3;
      }

      return var2;
   }

   public static short min(short... var0) {
      int var4 = var0.length;
      int var3 = 1;
      boolean var5;
      if (var4 > 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkArgument(var5);

      short var1;
      short var2;
      for(var2 = var0[0]; var3 < var0.length; var2 = var1) {
         var1 = var2;
         if (var0[var3] < var2) {
            var1 = var0[var3];
         }

         ++var3;
      }

      return var2;
   }

   public static void reverse(short[] var0) {
      Preconditions.checkNotNull(var0);
      reverse(var0, 0, var0.length);
   }

   public static void reverse(short[] var0, int var1, int var2) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkPositionIndexes(var1, var2, var0.length);
      --var2;

      while(var1 < var2) {
         short var3 = var0[var1];
         var0[var1] = var0[var2];
         var0[var2] = var3;
         ++var1;
         --var2;
      }

   }

   public static short saturatedCast(long var0) {
      if (var0 > 32767L) {
         return 32767;
      } else {
         return var0 < -32768L ? Short.MIN_VALUE : (short)((int)var0);
      }
   }

   public static void sortDescending(short[] var0) {
      Preconditions.checkNotNull(var0);
      sortDescending(var0, 0, var0.length);
   }

   public static void sortDescending(short[] var0, int var1, int var2) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkPositionIndexes(var1, var2, var0.length);
      Arrays.sort(var0, var1, var2);
      reverse(var0, var1, var2);
   }

   public static Converter<String, Short> stringConverter() {
      return Shorts.ShortConverter.INSTANCE;
   }

   public static short[] toArray(Collection<? extends Number> var0) {
      if (var0 instanceof ShortArrayAsList) {
         return ((ShortArrayAsList)var0).toShortArray();
      } else {
         Object[] var3 = var0.toArray();
         int var2 = var3.length;
         short[] var4 = new short[var2];

         for(int var1 = 0; var1 < var2; ++var1) {
            var4[var1] = ((Number)Preconditions.checkNotNull(var3[var1])).shortValue();
         }

         return var4;
      }
   }

   public static byte[] toByteArray(short var0) {
      return new byte[]{(byte)(var0 >> 8), (byte)var0};
   }

   private static enum LexicographicalComparator implements Comparator<short[]> {
      private static final LexicographicalComparator[] $VALUES;
      INSTANCE;

      static {
         LexicographicalComparator var0 = new LexicographicalComparator("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new LexicographicalComparator[]{var0};
      }

      public int compare(short[] var1, short[] var2) {
         int var4 = Math.min(var1.length, var2.length);

         for(int var3 = 0; var3 < var4; ++var3) {
            int var5 = Shorts.compare(var1[var3], var2[var3]);
            if (var5 != 0) {
               return var5;
            }
         }

         return var1.length - var2.length;
      }

      public String toString() {
         return "Shorts.lexicographicalComparator()";
      }
   }

   private static class ShortArrayAsList extends AbstractList<Short> implements RandomAccess, Serializable {
      private static final long serialVersionUID = 0L;
      final short[] array;
      final int end;
      final int start;

      ShortArrayAsList(short[] var1) {
         this(var1, 0, var1.length);
      }

      ShortArrayAsList(short[] var1, int var2, int var3) {
         this.array = var1;
         this.start = var2;
         this.end = var3;
      }

      public boolean contains(@NullableDecl Object var1) {
         boolean var2;
         if (var1 instanceof Short && Shorts.indexOf(this.array, (Short)var1, this.start, this.end) != -1) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public boolean equals(@NullableDecl Object var1) {
         if (var1 == this) {
            return true;
         } else if (var1 instanceof ShortArrayAsList) {
            ShortArrayAsList var4 = (ShortArrayAsList)var1;
            int var3 = this.size();
            if (var4.size() != var3) {
               return false;
            } else {
               for(int var2 = 0; var2 < var3; ++var2) {
                  if (this.array[this.start + var2] != var4.array[var4.start + var2]) {
                     return false;
                  }
               }

               return true;
            }
         } else {
            return super.equals(var1);
         }
      }

      public Short get(int var1) {
         Preconditions.checkElementIndex(var1, this.size());
         return this.array[this.start + var1];
      }

      public int hashCode() {
         int var2 = this.start;

         int var1;
         for(var1 = 1; var2 < this.end; ++var2) {
            var1 = var1 * 31 + Shorts.hashCode(this.array[var2]);
         }

         return var1;
      }

      public int indexOf(@NullableDecl Object var1) {
         if (var1 instanceof Short) {
            int var2 = Shorts.indexOf(this.array, (Short)var1, this.start, this.end);
            if (var2 >= 0) {
               return var2 - this.start;
            }
         }

         return -1;
      }

      public boolean isEmpty() {
         return false;
      }

      public int lastIndexOf(@NullableDecl Object var1) {
         if (var1 instanceof Short) {
            int var2 = Shorts.lastIndexOf(this.array, (Short)var1, this.start, this.end);
            if (var2 >= 0) {
               return var2 - this.start;
            }
         }

         return -1;
      }

      public Short set(int var1, Short var2) {
         Preconditions.checkElementIndex(var1, this.size());
         short[] var5 = this.array;
         int var4 = this.start;
         short var3 = var5[var4 + var1];
         var5[var4 + var1] = (Short)Preconditions.checkNotNull(var2);
         return var3;
      }

      public int size() {
         return this.end - this.start;
      }

      public List<Short> subList(int var1, int var2) {
         Preconditions.checkPositionIndexes(var1, var2, this.size());
         if (var1 == var2) {
            return Collections.emptyList();
         } else {
            short[] var4 = this.array;
            int var3 = this.start;
            return new ShortArrayAsList(var4, var1 + var3, var3 + var2);
         }
      }

      short[] toShortArray() {
         return Arrays.copyOfRange(this.array, this.start, this.end);
      }

      public String toString() {
         StringBuilder var2 = new StringBuilder(this.size() * 6);
         var2.append('[');
         var2.append(this.array[this.start]);
         int var1 = this.start;

         while(true) {
            ++var1;
            if (var1 >= this.end) {
               var2.append(']');
               return var2.toString();
            }

            var2.append(", ");
            var2.append(this.array[var1]);
         }
      }
   }

   private static final class ShortConverter extends Converter<String, Short> implements Serializable {
      static final ShortConverter INSTANCE = new ShortConverter();
      private static final long serialVersionUID = 1L;

      private Object readResolve() {
         return INSTANCE;
      }

      protected String doBackward(Short var1) {
         return var1.toString();
      }

      protected Short doForward(String var1) {
         return Short.decode(var1);
      }

      public String toString() {
         return "Shorts.stringConverter()";
      }
   }
}
