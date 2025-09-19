package org.mockito.hamcrest;

import org.hamcrest.Matcher;
import org.mockito.internal.hamcrest.HamcrestArgumentMatcher;
import org.mockito.internal.hamcrest.MatcherGenericTypeExtractor;
import org.mockito.internal.progress.ThreadSafeMockingProgress;
import org.mockito.internal.util.Primitives;

public final class MockitoHamcrest {
   private MockitoHamcrest() {
   }

   public static <T> T argThat(Matcher<T> var0) {
      reportMatcher(var0);
      return Primitives.defaultValue(MatcherGenericTypeExtractor.genericTypeOfMatcher(var0.getClass()));
   }

   public static <T> T argThat(Matcher<T> var0, Class<T> var1) {
      reportMatcher(var0, var1);
      return Primitives.defaultValue(MatcherGenericTypeExtractor.genericTypeOfMatcher(var0.getClass()));
   }

   public static boolean booleanThat(Matcher<Boolean> var0) {
      reportMatcher(var0);
      return false;
   }

   public static byte byteThat(Matcher<Byte> var0) {
      reportMatcher(var0);
      return 0;
   }

   public static char charThat(Matcher<Character> var0) {
      reportMatcher(var0);
      return '\u0000';
   }

   public static double doubleThat(Matcher<Double> var0) {
      reportMatcher(var0);
      return 0.0;
   }

   public static float floatThat(Matcher<Float> var0) {
      reportMatcher(var0);
      return 0.0F;
   }

   public static int intThat(Matcher<Integer> var0) {
      reportMatcher(var0);
      return 0;
   }

   public static long longThat(Matcher<Long> var0) {
      reportMatcher(var0);
      return 0L;
   }

   private static <T> void reportMatcher(Matcher<T> var0) {
      reportMatcher(new HamcrestArgumentMatcher(var0));
   }

   private static <T> void reportMatcher(Matcher<T> var0, Class<T> var1) {
      reportMatcher(new HamcrestArgumentMatcher(var0, var1));
   }

   private static <T> void reportMatcher(HamcrestArgumentMatcher<T> var0) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportMatcher(var0);
   }

   public static short shortThat(Matcher<Short> var0) {
      reportMatcher(var0);
      return 0;
   }
}
