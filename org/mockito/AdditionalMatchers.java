package org.mockito;

import org.mockito.internal.matchers.ArrayEquals;
import org.mockito.internal.matchers.CompareEqual;
import org.mockito.internal.matchers.EqualsWithDelta;
import org.mockito.internal.matchers.Find;
import org.mockito.internal.matchers.GreaterOrEqual;
import org.mockito.internal.matchers.GreaterThan;
import org.mockito.internal.matchers.LessOrEqual;
import org.mockito.internal.matchers.LessThan;
import org.mockito.internal.progress.ThreadSafeMockingProgress;

public final class AdditionalMatchers {
   private AdditionalMatchers() {
   }

   public static byte and(byte var0, byte var1) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportAnd();
      return 0;
   }

   public static char and(char var0, char var1) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportAnd();
      return '\u0000';
   }

   public static double and(double var0, double var2) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportAnd();
      return 0.0;
   }

   public static float and(float var0, float var1) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportAnd();
      return 0.0F;
   }

   public static int and(int var0, int var1) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportAnd();
      return 0;
   }

   public static long and(long var0, long var2) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportAnd();
      return 0L;
   }

   public static <T> T and(T var0, T var1) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportAnd();
      return null;
   }

   public static short and(short var0, short var1) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportAnd();
      return 0;
   }

   public static boolean and(boolean var0, boolean var1) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportAnd();
      return false;
   }

   public static byte[] aryEq(byte[] var0) {
      reportMatcher(new ArrayEquals(var0));
      return null;
   }

   public static char[] aryEq(char[] var0) {
      reportMatcher(new ArrayEquals(var0));
      return null;
   }

   public static double[] aryEq(double[] var0) {
      reportMatcher(new ArrayEquals(var0));
      return null;
   }

   public static float[] aryEq(float[] var0) {
      reportMatcher(new ArrayEquals(var0));
      return null;
   }

   public static int[] aryEq(int[] var0) {
      reportMatcher(new ArrayEquals(var0));
      return null;
   }

   public static long[] aryEq(long[] var0) {
      reportMatcher(new ArrayEquals(var0));
      return null;
   }

   public static <T> T[] aryEq(T[] var0) {
      reportMatcher(new ArrayEquals(var0));
      return null;
   }

   public static short[] aryEq(short[] var0) {
      reportMatcher(new ArrayEquals(var0));
      return null;
   }

   public static boolean[] aryEq(boolean[] var0) {
      reportMatcher(new ArrayEquals(var0));
      return null;
   }

   public static <T extends Comparable<T>> T cmpEq(T var0) {
      reportMatcher(new CompareEqual(var0));
      return null;
   }

   public static double eq(double var0, double var2) {
      reportMatcher(new EqualsWithDelta(var0, var2));
      return 0.0;
   }

   public static float eq(float var0, float var1) {
      reportMatcher(new EqualsWithDelta(var0, var1));
      return 0.0F;
   }

   public static String find(String var0) {
      reportMatcher(new Find(var0));
      return null;
   }

   public static byte geq(byte var0) {
      reportMatcher(new GreaterOrEqual(var0));
      return 0;
   }

   public static double geq(double var0) {
      reportMatcher(new GreaterOrEqual(var0));
      return 0.0;
   }

   public static float geq(float var0) {
      reportMatcher(new GreaterOrEqual(var0));
      return 0.0F;
   }

   public static int geq(int var0) {
      reportMatcher(new GreaterOrEqual(var0));
      return 0;
   }

   public static long geq(long var0) {
      reportMatcher(new GreaterOrEqual(var0));
      return 0L;
   }

   public static <T extends Comparable<T>> T geq(T var0) {
      reportMatcher(new GreaterOrEqual(var0));
      return null;
   }

   public static short geq(short var0) {
      reportMatcher(new GreaterOrEqual(var0));
      return 0;
   }

   public static byte gt(byte var0) {
      reportMatcher(new GreaterThan(var0));
      return 0;
   }

   public static double gt(double var0) {
      reportMatcher(new GreaterThan(var0));
      return 0.0;
   }

   public static float gt(float var0) {
      reportMatcher(new GreaterThan(var0));
      return 0.0F;
   }

   public static int gt(int var0) {
      reportMatcher(new GreaterThan(var0));
      return 0;
   }

   public static long gt(long var0) {
      reportMatcher(new GreaterThan(var0));
      return 0L;
   }

   public static <T extends Comparable<T>> T gt(T var0) {
      reportMatcher(new GreaterThan(var0));
      return null;
   }

   public static short gt(short var0) {
      reportMatcher(new GreaterThan(var0));
      return 0;
   }

   public static byte leq(byte var0) {
      reportMatcher(new LessOrEqual(var0));
      return 0;
   }

   public static double leq(double var0) {
      reportMatcher(new LessOrEqual(var0));
      return 0.0;
   }

   public static float leq(float var0) {
      reportMatcher(new LessOrEqual(var0));
      return 0.0F;
   }

   public static int leq(int var0) {
      reportMatcher(new LessOrEqual(var0));
      return 0;
   }

   public static long leq(long var0) {
      reportMatcher(new LessOrEqual(var0));
      return 0L;
   }

   public static <T extends Comparable<T>> T leq(T var0) {
      reportMatcher(new LessOrEqual(var0));
      return null;
   }

   public static short leq(short var0) {
      reportMatcher(new LessOrEqual(var0));
      return 0;
   }

   public static byte lt(byte var0) {
      reportMatcher(new LessThan(var0));
      return 0;
   }

   public static double lt(double var0) {
      reportMatcher(new LessThan(var0));
      return 0.0;
   }

   public static float lt(float var0) {
      reportMatcher(new LessThan(var0));
      return 0.0F;
   }

   public static int lt(int var0) {
      reportMatcher(new LessThan(var0));
      return 0;
   }

   public static long lt(long var0) {
      reportMatcher(new LessThan(var0));
      return 0L;
   }

   public static <T extends Comparable<T>> T lt(T var0) {
      reportMatcher(new LessThan(var0));
      return null;
   }

   public static short lt(short var0) {
      reportMatcher(new LessThan(var0));
      return 0;
   }

   public static byte not(byte var0) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportNot();
      return 0;
   }

   public static char not(char var0) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportNot();
      return '\u0000';
   }

   public static double not(double var0) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportNot();
      return 0.0;
   }

   public static float not(float var0) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportNot();
      return 0.0F;
   }

   public static int not(int var0) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportNot();
      return 0;
   }

   public static long not(long var0) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportNot();
      return 0L;
   }

   public static <T> T not(T var0) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportNot();
      return null;
   }

   public static short not(short var0) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportNot();
      return 0;
   }

   public static boolean not(boolean var0) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportNot();
      return false;
   }

   public static byte or(byte var0, byte var1) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportOr();
      return 0;
   }

   public static char or(char var0, char var1) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportOr();
      return '\u0000';
   }

   public static double or(double var0, double var2) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportOr();
      return 0.0;
   }

   public static float or(float var0, float var1) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportOr();
      return 0.0F;
   }

   public static int or(int var0, int var1) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportOr();
      return 0;
   }

   public static long or(long var0, long var2) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportOr();
      return 0L;
   }

   public static <T> T or(T var0, T var1) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportOr();
      return null;
   }

   public static short or(short var0, short var1) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportOr();
      return 0;
   }

   public static boolean or(boolean var0, boolean var1) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportOr();
      return false;
   }

   private static void reportMatcher(ArgumentMatcher<?> var0) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportMatcher(var0);
   }
}
