package org.mockito.internal.configuration;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.mockito.ScopedMock;
import org.mockito.internal.configuration.injection.scanner.InjectMocksScanner;
import org.mockito.internal.configuration.injection.scanner.MockScanner;
import org.mockito.internal.util.collections.Sets;
import org.mockito.plugins.AnnotationEngine;

public class InjectingAnnotationEngine implements AnnotationEngine {
   private final AnnotationEngine delegate = new IndependentAnnotationEngine();
   private final AnnotationEngine spyAnnotationEngine = new SpyAnnotationEngine();

   private AutoCloseable injectCloseableMocks(Object var1) {
      Class var2 = var1.getClass();
      HashSet var3 = new HashSet();

      Set var4;
      for(var4 = Sets.newMockSafeHashSet(); var2 != Object.class; var2 = var2.getSuperclass()) {
         (new InjectMocksScanner(var2)).addTo(var3);
         (new MockScanner(var1, var2)).addPreparedMocks(var4);
         this.onInjection(var1, var2, var3, var4);
      }

      (new DefaultInjectionEngine()).injectMocksOnFields(var3, var4, var1);
      return new InjectingAnnotationEngine$$ExternalSyntheticLambda1(var4);
   }

   // $FF: synthetic method
   static void lambda$injectCloseableMocks$1(Set var0) throws Exception {
      Iterator var1 = var0.iterator();

      while(var1.hasNext()) {
         Object var2 = var1.next();
         if (var2 instanceof ScopedMock) {
            ((ScopedMock)var2).closeOnDemand();
         }
      }

   }

   // $FF: synthetic method
   static void lambda$process$0(List var0) throws Exception {
      Iterator var1 = var0.iterator();

      while(var1.hasNext()) {
         ((AutoCloseable)var1.next()).close();
      }

   }

   private List<AutoCloseable> processIndependentAnnotations(Class<?> var1, Object var2) {
      ArrayList var3;
      for(var3 = new ArrayList(); var1 != Object.class; var1 = var1.getSuperclass()) {
         var3.add(this.delegate.process(var1, var2));
         var3.add(this.spyAnnotationEngine.process(var1, var2));
      }

      return var3;
   }

   private List<AutoCloseable> processInjectMocks(Class<?> var1, Object var2) {
      ArrayList var3;
      for(var3 = new ArrayList(); var1 != Object.class; var1 = var1.getSuperclass()) {
         var3.add(this.injectCloseableMocks(var2));
      }

      return var3;
   }

   @Deprecated
   public void injectMocks(Object var1) {
      try {
         this.injectCloseableMocks(var1).close();
      } catch (Exception var2) {
         throw new IllegalStateException(var2);
      }
   }

   protected void onInjection(Object var1, Class<?> var2, Set<Field> var3, Set<Object> var4) {
   }

   public AutoCloseable process(Class<?> var1, Object var2) {
      ArrayList var3 = new ArrayList();
      var3.addAll(this.processIndependentAnnotations(var2.getClass(), var2));
      var3.addAll(this.processInjectMocks(var2.getClass(), var2));
      return new InjectingAnnotationEngine$$ExternalSyntheticLambda0(var3);
   }
}
