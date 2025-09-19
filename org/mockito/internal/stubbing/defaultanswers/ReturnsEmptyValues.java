package org.mockito.internal.stubbing.defaultanswers;

import java.io.Serializable;
import java.time.Duration;
import java.time.Period;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import org.mockito.internal.util.MockUtil;
import org.mockito.internal.util.ObjectMethodsGuru;
import org.mockito.internal.util.Primitives;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.mock.MockName;
import org.mockito.stubbing.Answer;

public class ReturnsEmptyValues implements Answer<Object>, Serializable {
   private static final long serialVersionUID = 1998191268711234347L;

   public Object answer(InvocationOnMock var1) {
      int var2;
      Object var3;
      if (ObjectMethodsGuru.isToStringMethod(var1.getMethod())) {
         var3 = var1.getMock();
         MockName var4 = MockUtil.getMockName(var3);
         if (var4.isDefault()) {
            String var5 = MockUtil.getMockSettings(var3).getTypeToMock().getSimpleName();
            var2 = var3.hashCode();
            StringBuilder var6 = new StringBuilder();
            var6.append("Mock for ");
            var6.append(var5);
            var6.append(", hashCode: ");
            var6.append(var2);
            return var6.toString();
         } else {
            return var4.toString();
         }
      } else if (ObjectMethodsGuru.isCompareToMethod(var1.getMethod())) {
         var3 = var1.getMock();
         var2 = 0;
         if (var3 != var1.getArgument(0)) {
            var2 = 1;
         }

         return var2;
      } else {
         return this.returnValueFor(var1.getMethod().getReturnType());
      }
   }

   Object returnValueFor(Class<?> var1) {
      if (Primitives.isPrimitiveOrWrapper(var1)) {
         return Primitives.defaultValue(var1);
      } else if (var1 == Iterable.class) {
         return new ArrayList(0);
      } else if (var1 == Collection.class) {
         return new LinkedList();
      } else if (var1 == Set.class) {
         return new HashSet();
      } else if (var1 == HashSet.class) {
         return new HashSet();
      } else if (var1 == SortedSet.class) {
         return new TreeSet();
      } else if (var1 == TreeSet.class) {
         return new TreeSet();
      } else if (var1 == LinkedHashSet.class) {
         return new LinkedHashSet();
      } else if (var1 == List.class) {
         return new LinkedList();
      } else if (var1 == LinkedList.class) {
         return new LinkedList();
      } else if (var1 == ArrayList.class) {
         return new ArrayList();
      } else if (var1 == Map.class) {
         return new HashMap();
      } else if (var1 == HashMap.class) {
         return new HashMap();
      } else if (var1 == SortedMap.class) {
         return new TreeMap();
      } else if (var1 == TreeMap.class) {
         return new TreeMap();
      } else if (var1 == LinkedHashMap.class) {
         return new LinkedHashMap();
      } else if (var1 == Optional.class) {
         return Optional.empty();
      } else if (var1 == OptionalDouble.class) {
         return OptionalDouble.empty();
      } else if (var1 == OptionalInt.class) {
         return OptionalInt.empty();
      } else if (var1 == OptionalLong.class) {
         return OptionalLong.empty();
      } else if (var1 == Stream.class) {
         return Stream.empty();
      } else if (var1 == DoubleStream.class) {
         return DoubleStream.empty();
      } else if (var1 == IntStream.class) {
         return IntStream.empty();
      } else if (var1 == LongStream.class) {
         return LongStream.empty();
      } else if (var1 == Duration.class) {
         return Duration.ZERO;
      } else {
         return var1 == Period.class ? Period.ZERO : null;
      }
   }
}
