package org.mockito.internal.verification.argumentmatching;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import org.mockito.ArgumentMatcher;
import org.mockito.internal.matchers.ContainsExtraTypeInfo;

public class ArgumentMatchingTool {
   private ArgumentMatchingTool() {
   }

   public static List<Integer> getNotMatchingArgsIndexes(List<ArgumentMatcher> var0, Object[] var1) {
      if (var0.size() != var1.length) {
         return Collections.emptyList();
      } else {
         ArrayList var3 = new ArrayList();
         int var2 = 0;

         for(Iterator var4 = var0.iterator(); var4.hasNext(); ++var2) {
            if (!safelyMatches((ArgumentMatcher)var4.next(), var1[var2])) {
               var3.add(var2);
            }
         }

         return var3;
      }
   }

   public static Set<String> getNotMatchingArgsWithSameName(List<ArgumentMatcher> var0, Object[] var1) {
      HashMap var4 = new HashMap();
      Iterator var6 = var0.iterator();

      while(var6.hasNext()) {
         ArgumentMatcher var5 = (ArgumentMatcher)var6.next();
         if (var5 instanceof ContainsExtraTypeInfo) {
            Object var9 = ((ContainsExtraTypeInfo)var5).getWanted();
            if (var9 != null) {
               Class var10 = var9.getClass();
               ((Set)var4.computeIfAbsent(var10.getSimpleName(), ArgumentMatchingTool$$ExternalSyntheticLambda0.INSTANCE)).add(var10.getCanonicalName());
            }
         }
      }

      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Object var7 = var1[var2];
         if (var7 != null) {
            Class var8 = var7.getClass();
            ((Set)var4.computeIfAbsent(var8.getSimpleName(), ArgumentMatchingTool$$ExternalSyntheticLambda1.INSTANCE)).add(var8.getCanonicalName());
         }
      }

      return (Set)var4.entrySet().stream().filter(ArgumentMatchingTool$$ExternalSyntheticLambda3.INSTANCE).map(ArgumentMatchingTool$$ExternalSyntheticLambda2.INSTANCE).collect(Collectors.toSet());
   }

   public static Integer[] getSuspiciouslyNotMatchingArgsIndexes(List<ArgumentMatcher> var0, Object[] var1) {
      if (var0.size() != var1.length) {
         return new Integer[0];
      } else {
         LinkedList var3 = new LinkedList();
         Iterator var5 = var0.iterator();

         for(int var2 = 0; var5.hasNext(); ++var2) {
            ArgumentMatcher var4 = (ArgumentMatcher)var5.next();
            if (var4 instanceof ContainsExtraTypeInfo && !safelyMatches(var4, var1[var2]) && toStringEquals(var4, var1[var2]) && !((ContainsExtraTypeInfo)var4).typeMatches(var1[var2])) {
               var3.add(var2);
            }
         }

         return (Integer[])var3.toArray(new Integer[0]);
      }
   }

   // $FF: synthetic method
   static Set lambda$getNotMatchingArgsWithSameName$0(String var0) {
      return new HashSet();
   }

   // $FF: synthetic method
   static Set lambda$getNotMatchingArgsWithSameName$1(String var0) {
      return new HashSet();
   }

   // $FF: synthetic method
   static boolean lambda$getNotMatchingArgsWithSameName$2(Map.Entry var0) {
      int var1 = ((Set)var0.getValue()).size();
      boolean var2 = true;
      if (var1 <= 1) {
         var2 = false;
      }

      return var2;
   }

   // $FF: synthetic method
   static String lambda$getNotMatchingArgsWithSameName$3(Map.Entry var0) {
      return (String)var0.getKey();
   }

   private static boolean safelyMatches(ArgumentMatcher var0, Object var1) {
      try {
         boolean var2 = var0.matches(var1);
         return var2;
      } finally {
         ;
      }
   }

   private static boolean toStringEquals(ArgumentMatcher var0, Object var1) {
      return var0.toString().equals(String.valueOf(var1));
   }
}
