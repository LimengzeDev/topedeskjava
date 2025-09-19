package org.mockito;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import org.mockito.internal.matchers.Any;
import org.mockito.internal.matchers.Contains;
import org.mockito.internal.matchers.EndsWith;
import org.mockito.internal.matchers.Equals;
import org.mockito.internal.matchers.InstanceOf;
import org.mockito.internal.matchers.Matches;
import org.mockito.internal.matchers.NotNull;
import org.mockito.internal.matchers.Null;
import org.mockito.internal.matchers.Same;
import org.mockito.internal.matchers.StartsWith;
import org.mockito.internal.matchers.apachecommons.ReflectionEquals;
import org.mockito.internal.progress.ThreadSafeMockingProgress;
import org.mockito.internal.util.Primitives;

public class ArgumentMatchers {
   public static <T> T any() {
      reportMatcher(Any.ANY);
      return null;
   }

   public static <T> T any(Class<T> var0) {
      String var2 = var0.getCanonicalName();
      StringBuilder var1 = new StringBuilder();
      var1.append("<any ");
      var1.append(var2);
      var1.append(">");
      reportMatcher(new InstanceOf(var0, var1.toString()));
      return Primitives.defaultValue(var0);
   }

   public static boolean anyBoolean() {
      reportMatcher(new InstanceOf(Boolean.class, "<any boolean>"));
      return false;
   }

   public static byte anyByte() {
      reportMatcher(new InstanceOf(Byte.class, "<any byte>"));
      return 0;
   }

   public static char anyChar() {
      reportMatcher(new InstanceOf(Character.class, "<any char>"));
      return '\u0000';
   }

   public static <T> Collection<T> anyCollection() {
      reportMatcher(new InstanceOf(Collection.class, "<any collection>"));
      return new ArrayList(0);
   }

   public static double anyDouble() {
      reportMatcher(new InstanceOf(Double.class, "<any double>"));
      return 0.0;
   }

   public static float anyFloat() {
      reportMatcher(new InstanceOf(Float.class, "<any float>"));
      return 0.0F;
   }

   public static int anyInt() {
      reportMatcher(new InstanceOf(Integer.class, "<any integer>"));
      return 0;
   }

   public static <T> Iterable<T> anyIterable() {
      reportMatcher(new InstanceOf(Iterable.class, "<any iterable>"));
      return new ArrayList(0);
   }

   public static <T> List<T> anyList() {
      reportMatcher(new InstanceOf(List.class, "<any List>"));
      return new ArrayList(0);
   }

   public static long anyLong() {
      reportMatcher(new InstanceOf(Long.class, "<any long>"));
      return 0L;
   }

   public static <K, V> Map<K, V> anyMap() {
      reportMatcher(new InstanceOf(Map.class, "<any map>"));
      return new HashMap(0);
   }

   public static <T> Set<T> anySet() {
      reportMatcher(new InstanceOf(Set.class, "<any set>"));
      return new HashSet(0);
   }

   public static short anyShort() {
      reportMatcher(new InstanceOf(Short.class, "<any short>"));
      return 0;
   }

   public static String anyString() {
      reportMatcher(new InstanceOf(String.class, "<any string>"));
      return "";
   }

   public static <T> T argThat(ArgumentMatcher<T> var0) {
      reportMatcher(var0);
      return null;
   }

   public static <T> T assertArg(Consumer<T> var0) {
      return argThat(new ArgumentMatchers$$ExternalSyntheticLambda0(var0));
   }

   public static boolean booleanThat(ArgumentMatcher<Boolean> var0) {
      reportMatcher(var0);
      return false;
   }

   public static byte byteThat(ArgumentMatcher<Byte> var0) {
      reportMatcher(var0);
      return 0;
   }

   public static char charThat(ArgumentMatcher<Character> var0) {
      reportMatcher(var0);
      return '\u0000';
   }

   public static String contains(String var0) {
      reportMatcher(new Contains(var0));
      return "";
   }

   public static double doubleThat(ArgumentMatcher<Double> var0) {
      reportMatcher(var0);
      return 0.0;
   }

   public static String endsWith(String var0) {
      reportMatcher(new EndsWith(var0));
      return "";
   }

   public static byte eq(byte var0) {
      reportMatcher(new Equals(var0));
      return 0;
   }

   public static char eq(char var0) {
      reportMatcher(new Equals(var0));
      return '\u0000';
   }

   public static double eq(double var0) {
      reportMatcher(new Equals(var0));
      return 0.0;
   }

   public static float eq(float var0) {
      reportMatcher(new Equals(var0));
      return 0.0F;
   }

   public static int eq(int var0) {
      reportMatcher(new Equals(var0));
      return 0;
   }

   public static long eq(long var0) {
      reportMatcher(new Equals(var0));
      return 0L;
   }

   public static <T> T eq(T var0) {
      reportMatcher(new Equals(var0));
      return var0 == null ? null : Primitives.defaultValue(var0.getClass());
   }

   public static short eq(short var0) {
      reportMatcher(new Equals(var0));
      return 0;
   }

   public static boolean eq(boolean var0) {
      reportMatcher(new Equals(var0));
      return false;
   }

   public static float floatThat(ArgumentMatcher<Float> var0) {
      reportMatcher(var0);
      return 0.0F;
   }

   public static int intThat(ArgumentMatcher<Integer> var0) {
      reportMatcher(var0);
      return 0;
   }

   public static <T> T isA(Class<T> var0) {
      reportMatcher(new InstanceOf(var0));
      return Primitives.defaultValue(var0);
   }

   public static <T> T isNotNull() {
      return notNull();
   }

   public static <T> T isNotNull(Class<T> var0) {
      return notNull(var0);
   }

   public static <T> T isNull() {
      reportMatcher(Null.NULL);
      return null;
   }

   public static <T> T isNull(Class<T> var0) {
      reportMatcher(new Null(var0));
      return null;
   }

   // $FF: synthetic method
   static boolean lambda$assertArg$0(Consumer var0, Object var1) {
      var0.accept(var1);
      return true;
   }

   public static long longThat(ArgumentMatcher<Long> var0) {
      reportMatcher(var0);
      return 0L;
   }

   public static String matches(String var0) {
      reportMatcher(new Matches(var0));
      return "";
   }

   public static String matches(Pattern var0) {
      reportMatcher(new Matches(var0));
      return "";
   }

   public static <T> T notNull() {
      reportMatcher(NotNull.NOT_NULL);
      return null;
   }

   public static <T> T notNull(Class<T> var0) {
      reportMatcher(new NotNull(var0));
      return null;
   }

   public static <T> T nullable(Class<T> var0) {
      AdditionalMatchers.or(isNull(), isA(var0));
      return Primitives.defaultValue(var0);
   }

   public static <T> T refEq(T var0, String... var1) {
      reportMatcher(new ReflectionEquals(var0, var1));
      return null;
   }

   private static void reportMatcher(ArgumentMatcher<?> var0) {
      ThreadSafeMockingProgress.mockingProgress().getArgumentMatcherStorage().reportMatcher(var0);
   }

   public static <T> T same(T var0) {
      reportMatcher(new Same(var0));
      return var0 == null ? null : Primitives.defaultValue(var0.getClass());
   }

   public static short shortThat(ArgumentMatcher<Short> var0) {
      reportMatcher(var0);
      return 0;
   }

   public static String startsWith(String var0) {
      reportMatcher(new StartsWith(var0));
      return "";
   }
}
