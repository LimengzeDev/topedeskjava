package org.mockito.internal.util.reflection;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.util.Checks;

public abstract class GenericMetadataSupport {
   protected Map<TypeVariable<?>, Type> contextualActualTypeParameters = new HashMap();

   private BoundedType boundsOf(TypeVariable<?> var1) {
      return (BoundedType)(var1.getBounds()[0] instanceof TypeVariable ? this.boundsOf((TypeVariable)var1.getBounds()[0]) : new TypeVarBoundedType(var1));
   }

   private BoundedType boundsOf(WildcardType var1) {
      WildCardBoundedType var2 = new WildCardBoundedType(var1);
      return (BoundedType)(var2.firstBound() instanceof TypeVariable ? this.boundsOf((TypeVariable)var2.firstBound()) : var2);
   }

   public static GenericMetadataSupport inferFrom(Type var0) {
      Checks.checkNotNull(var0, "type");
      if (var0 instanceof Class) {
         return new FromClassGenericMetadataSupport((Class)var0);
      } else if (var0 instanceof ParameterizedType) {
         return new FromParameterizedTypeGenericMetadataSupport((ParameterizedType)var0);
      } else {
         String var2 = var0.getClass().getCanonicalName();
         StringBuilder var1 = new StringBuilder();
         var1.append("Type meta-data for this Type (");
         var1.append(var2);
         var1.append(") is not supported : ");
         var1.append(var0);
         throw new MockitoException(var1.toString());
      }
   }

   private void registerTypeVariableIfNotPresent(TypeVariable<?> var1) {
      if (!this.contextualActualTypeParameters.containsKey(var1)) {
         this.contextualActualTypeParameters.put(var1, this.boundsOf(var1));
      }

   }

   private GenericMetadataSupport resolveGenericType(Type var1, Method var2) {
      if (var1 instanceof Class) {
         return new NotGenericReturnTypeSupport(this, var1);
      } else if (var1 instanceof ParameterizedType) {
         return new ParameterizedReturnType(this, var2.getTypeParameters(), (ParameterizedType)var1);
      } else if (var1 instanceof TypeVariable) {
         return new TypeVariableReturnType(this, var2.getTypeParameters(), (TypeVariable)var1);
      } else {
         String var3 = var1.getClass().getCanonicalName();
         String var4 = var2.toGenericString();
         StringBuilder var5 = new StringBuilder();
         var5.append("Ouch, it shouldn't happen, type '");
         var5.append(var3);
         var5.append("' on method : '");
         var5.append(var4);
         var5.append("' is not supported : ");
         var5.append(var1);
         throw new MockitoException(var5.toString());
      }
   }

   public Map<TypeVariable<?>, Type> actualTypeArguments() {
      TypeVariable[] var4 = this.rawType().getTypeParameters();
      LinkedHashMap var3 = new LinkedHashMap();
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         TypeVariable var5 = var4[var1];
         var3.put(var5, this.getActualTypeArgumentFor(var5));
      }

      return var3;
   }

   public List<Type> extraInterfaces() {
      return Collections.emptyList();
   }

   protected Class<?> extractRawTypeOf(Type var1) {
      if (var1 instanceof Class) {
         return (Class)var1;
      } else if (var1 instanceof ParameterizedType) {
         return (Class)((ParameterizedType)var1).getRawType();
      } else if (var1 instanceof BoundedType) {
         return this.extractRawTypeOf(((BoundedType)var1).firstBound());
      } else if (var1 instanceof TypeVariable) {
         return this.extractRawTypeOf((Type)this.contextualActualTypeParameters.get(var1));
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Raw extraction not supported for : '");
         var2.append(var1);
         var2.append("'");
         throw new MockitoException(var2.toString());
      }
   }

   protected Type getActualTypeArgumentFor(TypeVariable<?> var1) {
      Type var2 = (Type)this.contextualActualTypeParameters.get(var1);
      Type var3 = var2;
      if (var2 instanceof TypeVariable) {
         var3 = this.getActualTypeArgumentFor((TypeVariable)var2);
      }

      return var3;
   }

   public boolean hasRawExtraInterfaces() {
      boolean var1;
      if (this.rawExtraInterfaces().length > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public Class<?>[] rawExtraInterfaces() {
      return new Class[0];
   }

   public abstract Class<?> rawType();

   protected void registerAllTypeVariables(Type var1) {
      LinkedList var3 = new LinkedList();
      HashSet var2 = new HashSet();
      var3.add(var1);

      while(!var3.isEmpty()) {
         var1 = (Type)var3.poll();
         if (var1 != null && !var2.contains(var1)) {
            this.registerTypeVariablesOn(var1);
            var2.add(var1);
            Class var4 = this.extractRawTypeOf(var1);
            var3.add(var4.getGenericSuperclass());
            var3.addAll(Arrays.asList(var4.getGenericInterfaces()));
         }
      }

   }

   protected void registerTypeParametersOn(TypeVariable<?>[] var1) {
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         this.registerTypeVariableIfNotPresent(var1[var2]);
      }

   }

   protected void registerTypeVariablesOn(Type var1) {
      if (var1 instanceof ParameterizedType) {
         ParameterizedType var3 = (ParameterizedType)var1;
         TypeVariable[] var6 = ((Class)var3.getRawType()).getTypeParameters();
         Type[] var7 = var3.getActualTypeArguments();

         for(int var2 = 0; var2 < var7.length; ++var2) {
            TypeVariable var5 = var6[var2];
            Type var4 = var7[var2];
            if (var4 instanceof TypeVariable) {
               this.registerTypeVariableIfNotPresent((TypeVariable)var4);
               if (this.contextualActualTypeParameters.containsKey(var5)) {
                  continue;
               }
            }

            if (var4 instanceof WildcardType) {
               this.contextualActualTypeParameters.put(var5, this.boundsOf((WildcardType)var4));
            } else if (var5 != var4) {
               this.contextualActualTypeParameters.put(var5, var4);
            }
         }

      }
   }

   public GenericMetadataSupport resolveGenericReturnType(Method var1) {
      Type var3 = var1.getGenericReturnType();

      int var2;
      for(var2 = 0; var3 instanceof GenericArrayType; var3 = ((GenericArrayType)var3).getGenericComponentType()) {
         ++var2;
      }

      GenericMetadataSupport var4 = this.resolveGenericType(var3, var1);
      return (GenericMetadataSupport)(var2 == 0 ? var4 : new GenericArrayReturnType(var4, var2));
   }

   public interface BoundedType extends Type {
      Type firstBound();

      Type[] interfaceBounds();
   }

   private static class FromClassGenericMetadataSupport extends GenericMetadataSupport {
      private final Class<?> clazz;

      public FromClassGenericMetadataSupport(Class<?> var1) {
         this.clazz = var1;
         this.registerTypeParametersOn(var1.getTypeParameters());
         this.registerAllTypeVariables(var1);
      }

      public Class<?> rawType() {
         return this.clazz;
      }
   }

   private static class FromParameterizedTypeGenericMetadataSupport extends GenericMetadataSupport {
      private final ParameterizedType parameterizedType;

      public FromParameterizedTypeGenericMetadataSupport(ParameterizedType var1) {
         this.parameterizedType = var1;
         this.readActualTypeParameters();
      }

      private void readActualTypeParameters() {
         this.registerAllTypeVariables(this.parameterizedType);
      }

      public Class<?> rawType() {
         return (Class)this.parameterizedType.getRawType();
      }
   }

   private static class GenericArrayReturnType extends GenericMetadataSupport {
      private final int arity;
      private final GenericMetadataSupport genericArrayType;

      public GenericArrayReturnType(GenericMetadataSupport var1, int var2) {
         this.genericArrayType = var1;
         this.arity = var2;
      }

      public Class<?> rawType() {
         Class var3 = this.genericArrayType.rawType();
         StringBuilder var2 = new StringBuilder();

         for(int var1 = 0; var1 < this.arity; ++var1) {
            var2.append("[");
         }

         try {
            var2.append("L");
            var2.append(var3.getName());
            var2.append(";");
            Class var5 = Class.forName(var2.toString(), false, var3.getClassLoader());
            return var5;
         } catch (ClassNotFoundException var4) {
            throw new IllegalStateException("This was not supposed to happen.", var4);
         }
      }
   }

   private static class NotGenericReturnTypeSupport extends GenericMetadataSupport {
      private final Class<?> returnType;

      public NotGenericReturnTypeSupport(GenericMetadataSupport var1, Type var2) {
         Class var3 = (Class)var2;
         this.returnType = var3;
         this.contextualActualTypeParameters = var1.contextualActualTypeParameters;
         this.registerAllTypeVariables(var3);
      }

      public Class<?> rawType() {
         return this.returnType;
      }
   }

   private static class ParameterizedReturnType extends GenericMetadataSupport {
      private final ParameterizedType parameterizedType;
      private final TypeVariable<?>[] typeParameters;

      public ParameterizedReturnType(GenericMetadataSupport var1, TypeVariable<?>[] var2, ParameterizedType var3) {
         this.parameterizedType = var3;
         this.typeParameters = var2;
         this.contextualActualTypeParameters = var1.contextualActualTypeParameters;
         this.readTypeParameters();
         this.readTypeVariables();
      }

      private void readTypeParameters() {
         this.registerTypeParametersOn(this.typeParameters);
      }

      private void readTypeVariables() {
         this.registerTypeVariablesOn(this.parameterizedType);
      }

      public Class<?> rawType() {
         return (Class)this.parameterizedType.getRawType();
      }
   }

   public static class TypeVarBoundedType implements BoundedType {
      private final TypeVariable<?> typeVariable;

      public TypeVarBoundedType(TypeVariable<?> var1) {
         this.typeVariable = var1;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else {
            return var1 != null && this.getClass() == var1.getClass() ? this.typeVariable.equals(((TypeVarBoundedType)var1).typeVariable) : false;
         }
      }

      public Type firstBound() {
         return this.typeVariable.getBounds()[0];
      }

      public int hashCode() {
         return this.typeVariable.hashCode();
      }

      public Type[] interfaceBounds() {
         Type[] var1 = new Type[this.typeVariable.getBounds().length - 1];
         System.arraycopy(this.typeVariable.getBounds(), 1, var1, 0, this.typeVariable.getBounds().length - 1);
         return var1;
      }

      public String toString() {
         Type var1 = this.firstBound();
         String var3 = Arrays.deepToString(this.interfaceBounds());
         StringBuilder var2 = new StringBuilder();
         var2.append("{firstBound=");
         var2.append(var1);
         var2.append(", interfaceBounds=");
         var2.append(var3);
         var2.append("}");
         return var2.toString();
      }

      public TypeVariable<?> typeVariable() {
         return this.typeVariable;
      }
   }

   private static class TypeVariableReturnType extends GenericMetadataSupport {
      private List<Type> extraInterfaces;
      private Class<?> rawType;
      private final TypeVariable<?>[] typeParameters;
      private final TypeVariable<?> typeVariable;

      public TypeVariableReturnType(GenericMetadataSupport var1, TypeVariable<?>[] var2, TypeVariable<?> var3) {
         this.typeParameters = var2;
         this.typeVariable = var3;
         this.contextualActualTypeParameters = var1.contextualActualTypeParameters;
         this.readTypeParameters();
         this.readTypeVariables();
      }

      private Type extractActualBoundedTypeOf(Type var1) {
         if (var1 instanceof TypeVariable) {
            return this.extractActualBoundedTypeOf((Type)this.contextualActualTypeParameters.get(var1));
         } else if (var1 instanceof BoundedType) {
            Type var2 = this.extractActualBoundedTypeOf(((BoundedType)var1).firstBound());
            return !(var2 instanceof BoundedType) ? var1 : var2;
         } else {
            return var1;
         }
      }

      private void readTypeParameters() {
         this.registerTypeParametersOn(this.typeParameters);
      }

      private void readTypeVariables() {
         Type[] var3 = this.typeVariable.getBounds();
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            this.registerTypeVariablesOn(var3[var1]);
         }

         this.registerTypeParametersOn(new TypeVariable[]{this.typeVariable});
         this.registerTypeVariablesOn(this.getActualTypeArgumentFor(this.typeVariable));
      }

      public List<Type> extraInterfaces() {
         List var1 = this.extraInterfaces;
         if (var1 != null) {
            return var1;
         } else {
            Type var3 = this.extractActualBoundedTypeOf(this.typeVariable);
            if (var3 instanceof BoundedType) {
               var1 = Arrays.asList(((BoundedType)var3).interfaceBounds());
               this.extraInterfaces = var1;
               return var1;
            } else if (var3 instanceof ParameterizedType) {
               var1 = Collections.singletonList(var3);
               this.extraInterfaces = var1;
               return var1;
            } else if (var3 instanceof Class) {
               var1 = Collections.emptyList();
               this.extraInterfaces = var1;
               return var1;
            } else {
               TypeVariable var4 = this.typeVariable;
               StringBuilder var2 = new StringBuilder();
               var2.append("Cannot extract extra-interfaces from '");
               var2.append(var4);
               var2.append("' : '");
               var2.append(var3);
               var2.append("'");
               throw new MockitoException(var2.toString());
            }
         }
      }

      public Class<?>[] rawExtraInterfaces() {
         List var2 = this.extraInterfaces();
         ArrayList var1 = new ArrayList();
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            Class var4 = this.extractRawTypeOf((Type)var3.next());
            if (!this.rawType().equals(var4)) {
               var1.add(var4);
            }
         }

         return (Class[])var1.toArray(new Class[var1.size()]);
      }

      public Class<?> rawType() {
         if (this.rawType == null) {
            this.rawType = this.extractRawTypeOf(this.typeVariable);
         }

         return this.rawType;
      }
   }

   public static class WildCardBoundedType implements BoundedType {
      private final WildcardType wildcard;

      public WildCardBoundedType(WildcardType var1) {
         this.wildcard = var1;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else {
            return var1 != null && this.getClass() == var1.getClass() ? this.wildcard.equals(((TypeVarBoundedType)var1).typeVariable) : false;
         }
      }

      public Type firstBound() {
         Type[] var2 = this.wildcard.getLowerBounds();
         Type[] var1 = this.wildcard.getUpperBounds();
         Type var3;
         if (var2.length != 0) {
            var3 = var2[0];
         } else {
            var3 = var1[0];
         }

         return var3;
      }

      public int hashCode() {
         return this.wildcard.hashCode();
      }

      public Type[] interfaceBounds() {
         return new Type[0];
      }

      public String toString() {
         Type var2 = this.firstBound();
         StringBuilder var1 = new StringBuilder();
         var1.append("{firstBound=");
         var1.append(var2);
         var1.append(", interfaceBounds=[]}");
         return var1.toString();
      }

      public WildcardType wildCard() {
         return this.wildcard;
      }
   }
}
