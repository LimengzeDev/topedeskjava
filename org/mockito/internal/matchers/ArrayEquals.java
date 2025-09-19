package org.mockito.internal.matchers;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ArrayEquals extends Equals {
   public ArrayEquals(Object var1) {
      super(var1);
   }

   private String appendArray(Object[] var1) {
      StringBuilder var3 = new StringBuilder("[");

      for(int var2 = 0; var2 < var1.length; ++var2) {
         var3.append(new Equals(var1[var2]));
         if (var2 != var1.length - 1) {
            var3.append(", ");
         }
      }

      var3.append("]");
      return var3.toString();
   }

   public static Object[] createObjectArray(Object var0) {
      if (var0 instanceof Object[]) {
         return (Object[])var0;
      } else {
         Object[] var2 = new Object[Array.getLength(var0)];

         for(int var1 = 0; var1 < Array.getLength(var0); ++var1) {
            var2[var1] = Array.get(var0, var1);
         }

         return var2;
      }
   }

   public boolean matches(Object var1) {
      Object var2 = this.getWanted();
      if (var2 != null && var1 != null) {
         if (var2 instanceof boolean[] && var1 instanceof boolean[]) {
            return Arrays.equals((boolean[])var2, (boolean[])var1);
         } else if (var2 instanceof byte[] && var1 instanceof byte[]) {
            return Arrays.equals((byte[])var2, (byte[])var1);
         } else if (var2 instanceof char[] && var1 instanceof char[]) {
            return Arrays.equals((char[])var2, (char[])var1);
         } else if (var2 instanceof double[] && var1 instanceof double[]) {
            return Arrays.equals((double[])var2, (double[])var1);
         } else if (var2 instanceof float[] && var1 instanceof float[]) {
            return Arrays.equals((float[])var2, (float[])var1);
         } else if (var2 instanceof int[] && var1 instanceof int[]) {
            return Arrays.equals((int[])var2, (int[])var1);
         } else if (var2 instanceof long[] && var1 instanceof long[]) {
            return Arrays.equals((long[])var2, (long[])var1);
         } else if (var2 instanceof short[] && var1 instanceof short[]) {
            return Arrays.equals((short[])var2, (short[])var1);
         } else {
            return var2 instanceof Object[] && var1 instanceof Object[] ? Arrays.equals((Object[])var2, (Object[])var1) : false;
         }
      } else {
         return super.matches(var1);
      }
   }

   public String toString() {
      return this.getWanted() != null && this.getWanted().getClass().isArray() ? this.appendArray(createObjectArray(this.getWanted())) : super.toString();
   }
}
