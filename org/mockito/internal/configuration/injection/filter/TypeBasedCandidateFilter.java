package org.mockito.internal.configuration.injection.filter;

import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Stream;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.util.MockUtil;

public class TypeBasedCandidateFilter implements MockCandidateFilter {
   private final MockCandidateFilter next;

   public TypeBasedCandidateFilter(MockCandidateFilter var1) {
      this.next = var1;
   }

   private Stream<Type> getSuperTypes(Class<?> var1) {
      Stream var2 = Arrays.stream(var1.getGenericInterfaces());
      Type var3 = var1.getGenericSuperclass();
      return var3 != null ? Stream.concat(var2, Stream.of(var3)) : var2;
   }

   private boolean recurseOnTypeArguments(Field var1, Type[] var2, Type[] var3) {
      boolean var9 = true;

      for(int var5 = 0; var5 < var2.length; ++var5) {
         Type var11 = var2[var5];
         Type var10 = var3[var5];
         boolean var8;
         if (!(var11 instanceof TypeVariable)) {
            var8 = this.isCompatibleTypes(var11, var10, var1);
         } else {
            TypeVariable var14 = (TypeVariable)var11;
            Type var12 = var1.getGenericType();
            if (!(var12 instanceof ParameterizedType)) {
               var8 = this.getSuperTypes((Class)var12).anyMatch(new TypeBasedCandidateFilter$$ExternalSyntheticLambda2(this, var10, var1));
            } else {
               Type[] var13 = ((ParameterizedType)var12).getActualTypeArguments();
               TypeVariable[] var15 = var1.getType().getTypeParameters();
               byte var7 = -1;
               int var4 = 0;

               int var6;
               while(true) {
                  var6 = var7;
                  if (var4 >= var15.length) {
                     break;
                  }

                  if (var15[var4].equals(var14)) {
                     var6 = var4;
                     break;
                  }

                  ++var4;
               }

               var8 = this.isCompatibleTypes(var13[var6], var10, var1);
            }
         }

         var9 &= var8;
      }

      return var9;
   }

   public OngoingInjector filterCandidate(Collection<Object> var1, Field var2, List<Field> var3, Object var4, Field var5) {
      ArrayList var10 = new ArrayList();
      Iterator var13 = var1.iterator();

      while(true) {
         boolean var8 = var13.hasNext();
         boolean var7 = false;
         boolean var6;
         if (!var8) {
            if (var10.size() > 1) {
               var6 = true;
            } else {
               var6 = false;
            }

            OngoingInjector var14 = this.next.filterCandidate(var10, var2, var3, var4, var5);
            if (var6 && var14 == OngoingInjector.nop) {
               throw Reporter.moreThanOneMockCandidate(var2, var1);
            }

            return var14;
         }

         Object var9 = var13.next();
         if (var2.getType().isAssignableFrom(var9.getClass())) {
            Type var11 = MockUtil.getMockSettings(var9).getGenericTypeToMock();
            Type var12 = var2.getGenericType();
            var6 = var7;
            if (var12 != null) {
               var6 = var7;
               if (var11 != null) {
                  var6 = true;
               }
            }

            if (var6) {
               if (this.isCompatibleTypes(var12, var11, var5)) {
                  var10.add(var9);
               }
            } else {
               var10.add(var9);
            }
         }
      }
   }

   protected boolean isCompatibleTypes(Type var1, Type var2, Field var3) {
      boolean var4;
      if (var1 instanceof ParameterizedType) {
         if (var2 instanceof ParameterizedType) {
            if (var1.equals(var2)) {
               var4 = true;
            } else {
               ParameterizedType var5 = (ParameterizedType)var1;
               ParameterizedType var6 = (ParameterizedType)var2;
               var4 = this.recurseOnTypeArguments(var3, var5.getActualTypeArguments(), var6.getActualTypeArguments());
            }
         } else {
            var4 = this.getSuperTypes((Class)var2).anyMatch(new TypeBasedCandidateFilter$$ExternalSyntheticLambda0(this, var1, var3));
         }
      } else if (var1 instanceof WildcardType) {
         var4 = Arrays.stream(((WildcardType)var1).getUpperBounds()).anyMatch(new TypeBasedCandidateFilter$$ExternalSyntheticLambda1(this, var2, var3));
      } else if (var1 instanceof Class && var2 instanceof Class) {
         var4 = ((Class)var1).isAssignableFrom((Class)var2);
      } else {
         var4 = false;
      }

      return var4;
   }

   // $FF: synthetic method
   public boolean lambda$isCompatibleTypes$0$org_mockito_internal_configuration_injection_filter_TypeBasedCandidateFilter/* $FF was: lambda$isCompatibleTypes$0$org-mockito-internal-configuration-injection-filter-TypeBasedCandidateFilter*/(Type var1, Field var2, Type var3) {
      return this.isCompatibleTypes(var1, var3, var2);
   }

   // $FF: synthetic method
   public boolean lambda$isCompatibleTypes$1$org_mockito_internal_configuration_injection_filter_TypeBasedCandidateFilter/* $FF was: lambda$isCompatibleTypes$1$org-mockito-internal-configuration-injection-filter-TypeBasedCandidateFilter*/(Type var1, Field var2, Type var3) {
      return this.isCompatibleTypes(var3, var1, var2);
   }

   // $FF: synthetic method
   public boolean lambda$recurseOnTypeArguments$2$org_mockito_internal_configuration_injection_filter_TypeBasedCandidateFilter/* $FF was: lambda$recurseOnTypeArguments$2$org-mockito-internal-configuration-injection-filter-TypeBasedCandidateFilter*/(Type var1, Field var2, Type var3) {
      return this.isCompatibleTypes(var3, var1, var2);
   }
}
