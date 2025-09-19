package org.mockito.internal.util.reflection;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SuperTypesLastSorter {
   private static final Comparator<Field> compareFieldsByName;

   static {
      compareFieldsByName = SuperTypesLastSorter$$ExternalSyntheticLambda0.INSTANCE;
   }

   private SuperTypesLastSorter() {
   }

   // $FF: synthetic method
   static int lambda$static$0(Field var0, Field var1) {
      return var0.getName().compareTo(var1.getName());
   }

   public static List<Field> sortSuperTypesLast(Collection<? extends Field> var0) {
      ArrayList var6 = new ArrayList(var0);
      Collections.sort(var6, compareFieldsByName);
      int var1 = 0;

      while(var1 < var6.size() - 1) {
         Field var7 = (Field)var6.get(var1);
         Class var9 = var7.getType();
         int var3 = var1 + 1;
         int var5 = var1;

         int var4;
         for(int var2 = var3; var2 < var6.size(); var5 = var4) {
            Class var8 = ((Field)var6.get(var2)).getType();
            var4 = var5;
            if (var9 != var8) {
               var4 = var5;
               if (var9.isAssignableFrom(var8)) {
                  var4 = var2;
               }
            }

            ++var2;
         }

         if (var5 == var1) {
            var1 = var3;
         } else {
            var6.remove(var1);
            var6.add(var5, var7);
         }
      }

      return var6;
   }
}
