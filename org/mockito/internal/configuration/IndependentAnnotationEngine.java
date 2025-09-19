package org.mockito.internal.configuration;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.ScopedMock;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.plugins.AnnotationEngine;
import org.mockito.plugins.MemberAccessor;

public class IndependentAnnotationEngine implements AnnotationEngine {
   private final Map<Class<? extends Annotation>, FieldAnnotationProcessor<?>> annotationProcessorMap = new HashMap();

   public IndependentAnnotationEngine() {
      this.registerAnnotationProcessor(Mock.class, new MockAnnotationProcessor());
      this.registerAnnotationProcessor(Captor.class, new CaptorAnnotationProcessor());
   }

   private Object createMockFor(Annotation var1, Field var2) {
      return this.forAnnotation(var1).process(var1, var2);
   }

   private <A extends Annotation> FieldAnnotationProcessor<A> forAnnotation(A var1) {
      return this.annotationProcessorMap.containsKey(var1.annotationType()) ? (FieldAnnotationProcessor)this.annotationProcessorMap.get(var1.annotationType()) : new FieldAnnotationProcessor<A>(this) {
         final IndependentAnnotationEngine this$0;

         {
            this.this$0 = var1;
         }

         public Object process(A var1, Field var2) {
            return null;
         }
      };
   }

   // $FF: synthetic method
   static void lambda$process$0(List var0) throws Exception {
      Iterator var1 = var0.iterator();

      while(var1.hasNext()) {
         ((ScopedMock)var1.next()).closeOnDemand();
      }

   }

   private <A extends Annotation> void registerAnnotationProcessor(Class<A> var1, FieldAnnotationProcessor<A> var2) {
      this.annotationProcessorMap.put(var1, var2);
   }

   public AutoCloseable process(Class<?> var1, Object var2) {
      ArrayList var9 = new ArrayList();
      Field[] var12 = var1.getDeclaredFields();
      int var5 = var12.length;

      for(int var3 = 0; var3 < var5; ++var3) {
         Field var10 = var12[var3];
         Annotation[] var13 = var10.getAnnotations();
         int var6 = var13.length;
         int var4 = 0;

         boolean var7;
         for(boolean var8 = false; var4 < var6; var8 = var7) {
            Annotation var16 = var13[var4];
            Object var14 = this.createMockFor(var16, var10);
            if (var14 instanceof ScopedMock) {
               var9.add((ScopedMock)var14);
            }

            var7 = var8;
            if (var14 != null) {
               this.throwIfAlreadyAssigned(var10, var8);
               MemberAccessor var11 = Plugins.getMemberAccessor();

               try {
                  var11.set(var10, var2, var14);
               } catch (Exception var15) {
                  Iterator var17 = var9.iterator();

                  while(var17.hasNext()) {
                     ((ScopedMock)var17.next()).close();
                  }

                  String var18 = var10.getName();
                  StringBuilder var19 = new StringBuilder();
                  var19.append("Problems setting field ");
                  var19.append(var18);
                  var19.append(" annotated with ");
                  var19.append(var16);
                  throw new MockitoException(var19.toString(), var15);
               }

               var7 = true;
            }

            ++var4;
         }
      }

      return new IndependentAnnotationEngine$$ExternalSyntheticLambda0(var9);
   }

   void throwIfAlreadyAssigned(Field var1, boolean var2) {
      if (var2) {
         throw Reporter.moreThanOneAnnotationNotAllowed(var1.getName());
      }
   }
}
