package org.mockito.internal.configuration.injection;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.configuration.injection.filter.MockCandidateFilter;
import org.mockito.internal.configuration.injection.filter.NameBasedCandidateFilter;
import org.mockito.internal.configuration.injection.filter.TerminalMockCandidateFilter;
import org.mockito.internal.configuration.injection.filter.TypeBasedCandidateFilter;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.util.collections.Sets;
import org.mockito.internal.util.reflection.FieldInitializationReport;
import org.mockito.internal.util.reflection.FieldInitializer;
import org.mockito.internal.util.reflection.SuperTypesLastSorter;

public class PropertyAndSetterInjection extends MockInjectionStrategy {
   private final MockCandidateFilter mockCandidateFilter = new TypeBasedCandidateFilter(new NameBasedCandidateFilter(new TerminalMockCandidateFilter()));

   private FieldInitializationReport initializeInjectMocksField(Field var1, Object var2) {
      try {
         FieldInitializer var3 = new FieldInitializer(var2, var1);
         FieldInitializationReport var5 = var3.initialize();
         return var5;
      } catch (MockitoException var4) {
         if (var4.getCause() instanceof InvocationTargetException) {
            throw Reporter.fieldInitialisationThrewException(var1, var4.getCause().getCause());
         } else {
            throw Reporter.cannotInitializeForInjectMocksAnnotation(var1.getName(), var4.getMessage());
         }
      }
   }

   private boolean injectMockCandidates(Class<?> var1, Object var2, Field var3, Set<Object> var4) {
      List var6 = this.orderedInstanceFieldsFrom(var1);
      boolean var5 = this.injectMockCandidatesOnFields(var4, var2, var3, false, var6);
      return this.injectMockCandidatesOnFields(var4, var2, var3, var5, var6) | var5;
   }

   private boolean injectMockCandidatesOnFields(Set<Object> var1, Object var2, Field var3, boolean var4, List<Field> var5) {
      Iterator var6 = var5.iterator();

      while(var6.hasNext()) {
         Field var7 = (Field)var6.next();
         Object var8 = this.mockCandidateFilter.filterCandidate(var1, var7, var5, var2, var3).thenInject();
         if (var8 != null) {
            var4 |= true;
            var1.remove(var8);
            var6.remove();
         }
      }

      return var4;
   }

   // $FF: synthetic method
   static boolean lambda$orderedInstanceFieldsFrom$0(Field var0) {
      boolean var1;
      if (!Modifier.isFinal(var0.getModifiers()) && !Modifier.isStatic(var0.getModifiers())) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private List<Field> orderedInstanceFieldsFrom(Class<?> var1) {
      return SuperTypesLastSorter.sortSuperTypesLast((Collection)Arrays.stream(var1.getDeclaredFields()).filter(PropertyAndSetterInjection$$ExternalSyntheticLambda0.INSTANCE).collect(Collectors.toList()));
   }

   public boolean processInjection(Field var1, Object var2, Set<Object> var3) {
      FieldInitializationReport var5 = this.initializeInjectMocksField(var1, var2);
      Class var7 = var5.fieldClass();
      Object var6 = var5.fieldInstance();

      boolean var4;
      for(var4 = false; var7 != Object.class; var7 = var7.getSuperclass()) {
         var4 |= this.injectMockCandidates(var7, var6, var1, Sets.newMockSafeHashSet((Iterable)var3));
      }

      return var4;
   }
}
