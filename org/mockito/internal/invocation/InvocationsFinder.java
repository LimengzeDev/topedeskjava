package org.mockito.internal.invocation;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.mockito.internal.verification.api.InOrderContext;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.Location;
import org.mockito.invocation.MatchableInvocation;

public class InvocationsFinder {
   private InvocationsFinder() {
   }

   public static List<Invocation> findAllMatchingUnverifiedChunks(List<Invocation> var0, MatchableInvocation var1, InOrderContext var2) {
      Stream var3 = removeVerifiedInOrder(var0, var2).stream();
      Objects.requireNonNull(var1);
      return (List)var3.filter(new InvocationsFinder$$ExternalSyntheticLambda1(var1)).collect(Collectors.toList());
   }

   public static Invocation findFirstMatchingUnverifiedInvocation(List<Invocation> var0, MatchableInvocation var1, InOrderContext var2) {
      Iterator var3 = removeVerifiedInOrder(var0, var2).iterator();

      Invocation var4;
      do {
         if (!var3.hasNext()) {
            return null;
         }

         var4 = (Invocation)var3.next();
      } while(!var1.matches(var4));

      return var4;
   }

   public static Invocation findFirstUnverified(List<Invocation> var0) {
      return findFirstUnverified(var0, (Object)null);
   }

   static Invocation findFirstUnverified(List<Invocation> var0, Object var1) {
      Iterator var3 = var0.iterator();

      boolean var2;
      Invocation var4;
      do {
         if (!var3.hasNext()) {
            return null;
         }

         var4 = (Invocation)var3.next();
         if (var1 != null && var1 != var4.getMock()) {
            var2 = false;
         } else {
            var2 = true;
         }
      } while(var4.isVerified() || !var2);

      return var4;
   }

   public static Invocation findFirstUnverifiedInOrder(InOrderContext var0, List<Invocation> var1) {
      Iterator var3 = var1.iterator();

      label20:
      while(true) {
         Invocation var4 = null;

         while(var3.hasNext()) {
            Invocation var2 = (Invocation)var3.next();
            if (var0.isVerified(var2)) {
               continue label20;
            }

            if (var4 == null) {
               var4 = var2;
            }
         }

         return var4;
      }
   }

   public static List<Invocation> findInvocations(List<Invocation> var0, MatchableInvocation var1) {
      Stream var2 = var0.stream();
      Objects.requireNonNull(var1);
      return (List)var2.filter(new InvocationsFinder$$ExternalSyntheticLambda1(var1)).collect(Collectors.toList());
   }

   public static List<Invocation> findMatchingChunk(List<Invocation> var0, MatchableInvocation var1, int var2, InOrderContext var3) {
      List var4 = getFirstMatchingChunk(var1, removeVerifiedInOrder(var0, var3));
      return var2 != var4.size() ? findAllMatchingUnverifiedChunks(var0, var1, var3) : var4;
   }

   public static Invocation findPreviousVerifiedInOrder(List<Invocation> var0, InOrderContext var1) {
      Stream var2 = var0.stream();
      Objects.requireNonNull(var1);
      var0 = (List)var2.filter(new InvocationsFinder$$ExternalSyntheticLambda0(var1)).collect(Collectors.toList());
      return var0.isEmpty() ? null : (Invocation)var0.get(var0.size() - 1);
   }

   public static Invocation findSimilarInvocation(List<Invocation> var0, MatchableInvocation var1) {
      Iterator var4 = var0.iterator();
      Invocation var5 = null;

      while(var4.hasNext()) {
         Invocation var3 = (Invocation)var4.next();
         if (var1.hasSimilarMethod(var3)) {
            Invocation var2 = var5;
            if (var5 == null) {
               var2 = var3;
            }

            var5 = var2;
            if (var1.hasSameMethod(var3)) {
               return var3;
            }
         }
      }

      return var5;
   }

   public static List<Location> getAllLocations(List<Invocation> var0) {
      LinkedList var1 = new LinkedList();
      Iterator var2 = var0.iterator();

      while(var2.hasNext()) {
         var1.add(((Invocation)var2.next()).getLocation());
      }

      return var1;
   }

   private static List<Invocation> getFirstMatchingChunk(MatchableInvocation var0, List<Invocation> var1) {
      LinkedList var2 = new LinkedList();
      Iterator var4 = var1.iterator();

      while(var4.hasNext()) {
         Invocation var3 = (Invocation)var4.next();
         if (var0.matches(var3)) {
            var2.add(var3);
         } else if (!var2.isEmpty()) {
            break;
         }
      }

      return var2;
   }

   public static Location getLastLocation(List<Invocation> var0) {
      return var0.isEmpty() ? null : ((Invocation)var0.get(var0.size() - 1)).getLocation();
   }

   private static List<Invocation> removeVerifiedInOrder(List<Invocation> var0, InOrderContext var1) {
      LinkedList var2 = new LinkedList();
      Iterator var3 = var0.iterator();

      while(var3.hasNext()) {
         Invocation var4 = (Invocation)var3.next();
         if (var1.isVerified(var4)) {
            var2.clear();
         } else {
            var2.add(var4);
         }
      }

      return var2;
   }
}
