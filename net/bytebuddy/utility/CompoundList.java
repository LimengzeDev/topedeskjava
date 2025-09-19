package net.bytebuddy.utility;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CompoundList {
   private CompoundList() {
      throw new UnsupportedOperationException("This class is a utility class and not supposed to be instantiated");
   }

   public static <S> List<S> of(S var0, List<? extends S> var1) {
      if (var1.isEmpty()) {
         return Collections.singletonList(var0);
      } else {
         ArrayList var2 = new ArrayList(var1.size() + 1);
         var2.add(var0);
         var2.addAll(var1);
         return var2;
      }
   }

   public static <S> List<S> of(List<? extends S> var0, S var1) {
      if (var0.isEmpty()) {
         return Collections.singletonList(var1);
      } else {
         ArrayList var2 = new ArrayList(var0.size() + 1);
         var2.addAll(var0);
         var2.add(var1);
         return var2;
      }
   }

   public static <S> List<S> of(List<? extends S> var0, List<? extends S> var1) {
      ArrayList var2 = new ArrayList(var0.size() + var1.size());
      var2.addAll(var0);
      var2.addAll(var1);
      return var2;
   }

   public static <S> List<S> of(List<? extends S> var0, List<? extends S> var1, List<? extends S> var2) {
      ArrayList var3 = new ArrayList(var0.size() + var1.size() + var2.size());
      var3.addAll(var0);
      var3.addAll(var1);
      var3.addAll(var2);
      return var3;
   }
}
