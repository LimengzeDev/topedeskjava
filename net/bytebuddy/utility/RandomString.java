package net.bytebuddy.utility;

import java.util.Random;
import net.bytebuddy.utility.nullability.MaybeNull;

public class RandomString {
   public static final int DEFAULT_LENGTH = 8;
   private static final int KEY_BITS;
   private static final char[] SYMBOL;
   private final int length;
   private final Random random;

   static {
      StringBuilder var3 = new StringBuilder();

      char var0;
      for(var0 = '0'; var0 <= '9'; ++var0) {
         var3.append(var0);
      }

      for(var0 = 'a'; var0 <= 'z'; ++var0) {
         var3.append(var0);
      }

      for(var0 = 'A'; var0 <= 'Z'; ++var0) {
         var3.append(var0);
      }

      char[] var4 = var3.toString().toCharArray();
      SYMBOL = var4;
      int var2 = 32 - Integer.numberOfLeadingZeros(var4.length);
      byte var1;
      if (Integer.bitCount(var4.length) == var2) {
         var1 = 0;
      } else {
         var1 = 1;
      }

      KEY_BITS = var2 - var1;
   }

   public RandomString() {
      this(8);
   }

   public RandomString(int var1) {
      this(var1, new Random());
   }

   public RandomString(int var1, Random var2) {
      if (var1 > 0) {
         this.length = var1;
         this.random = var2;
      } else {
         throw new IllegalArgumentException("A random string's length cannot be zero or negative");
      }
   }

   public static String hashOf(int var0) {
      int var1 = KEY_BITS;
      int var3 = 32 / var1;
      int var2 = 0;
      byte var6;
      if (32 % var1 == 0) {
         var6 = 0;
      } else {
         var6 = 1;
      }

      var3 += var6;
      char[] var4 = new char[var3];

      for(var1 = var2; var1 < var3; ++var1) {
         char[] var5 = SYMBOL;
         var2 = KEY_BITS;
         var4[var1] = var5[-1 >>> 32 - var2 & var0 >>> var1 * var2];
      }

      return new String(var4);
   }

   public static String hashOf(@MaybeNull Object var0) {
      int var1;
      if (var0 == null) {
         var1 = 0;
      } else {
         var1 = var0.getClass().hashCode();
         var1 ^= System.identityHashCode(var0);
      }

      return hashOf(var1);
   }

   public static String make() {
      return make(8);
   }

   public static String make(int var0) {
      return (new RandomString(var0)).nextString();
   }

   public String nextString() {
      char[] var3 = new char[this.length];

      for(int var1 = 0; var1 < this.length; ++var1) {
         char[] var2 = SYMBOL;
         var3[var1] = var2[this.random.nextInt(var2.length)];
      }

      return new String(var3);
   }
}
