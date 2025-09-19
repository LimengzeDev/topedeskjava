package net.bytebuddy.description.type;

import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.CachedReturnPlugin;
import net.bytebuddy.description.ByteCodeElement;
import net.bytebuddy.description.TypeVariableSource;
import net.bytebuddy.description.annotation.AnnotationList;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.jar.asm.Type;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.FilterableList;
import net.bytebuddy.utility.JavaConstant;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface TypeList extends FilterableList<TypeDescription, TypeList> {
   @AlwaysNull
   String[] NO_INTERFACES;
   @AlwaysNull
   TypeList UNDEFINED;

   int getStackSize();

   @MaybeNull
   String[] toInternalNames();

   public abstract static class AbstractBase extends FilterableList.AbstractBase<TypeDescription, TypeList> implements TypeList {
      public int getStackSize() {
         return StackSize.of((Collection)this);
      }

      @MaybeNull
      public String[] toInternalNames() {
         int var2 = this.size();
         String[] var3 = new String[var2];
         Iterator var4 = this.iterator();

         for(int var1 = 0; var4.hasNext(); ++var1) {
            var3[var1] = ((TypeDescription)var4.next()).getInternalName();
         }

         if (var2 == 0) {
            var3 = NO_INTERFACES;
         }

         return var3;
      }

      protected TypeList wrap(List<TypeDescription> var1) {
         return new Explicit(var1);
      }
   }

   public static class Empty extends FilterableList.Empty<TypeDescription, TypeList> implements TypeList {
      public int getStackSize() {
         return 0;
      }

      public String[] toInternalNames() {
         return NO_INTERFACES;
      }
   }

   public static class Explicit extends AbstractBase {
      private final List<? extends TypeDescription> typeDescriptions;

      public Explicit(List<? extends TypeDescription> var1) {
         this.typeDescriptions = var1;
      }

      public Explicit(TypeDescription... var1) {
         this(Arrays.asList(var1));
      }

      public static TypeList of(List<? extends JavaConstant> var0) {
         ArrayList var1 = new ArrayList(var0.size());
         Iterator var2 = var0.iterator();

         while(var2.hasNext()) {
            var1.add(((JavaConstant)var2.next()).getTypeDescription());
         }

         return new Explicit(var1);
      }

      public TypeDescription get(int var1) {
         return (TypeDescription)this.typeDescriptions.get(var1);
      }

      public int size() {
         return this.typeDescriptions.size();
      }
   }

   public static class ForLoadedTypes extends AbstractBase {
      private final List<? extends Class<?>> types;

      public ForLoadedTypes(List<? extends Class<?>> var1) {
         this.types = var1;
      }

      public ForLoadedTypes(Class<?>... var1) {
         this(Arrays.asList(var1));
      }

      public TypeDescription get(int var1) {
         return TypeDescription.ForLoadedType.of((Class)this.types.get(var1));
      }

      public int size() {
         return this.types.size();
      }

      @MaybeNull
      public String[] toInternalNames() {
         int var2 = this.types.size();
         String[] var3 = new String[var2];
         Iterator var4 = this.types.iterator();

         for(int var1 = 0; var4.hasNext(); ++var1) {
            var3[var1] = Type.getInternalName((Class)var4.next());
         }

         if (var2 == 0) {
            var3 = NO_INTERFACES;
         }

         return var3;
      }
   }

   public interface Generic extends FilterableList<TypeDescription.Generic, Generic> {
      Generic accept(TypeDescription.Visitor<? extends TypeDescription.Generic> var1);

      TypeList asErasures();

      Generic asRawTypes();

      ByteCodeElement.Token.TokenList<TypeVariableToken> asTokenList(ElementMatcher<? super TypeDescription> var1);

      int getStackSize();

      public abstract static class AbstractBase extends FilterableList.AbstractBase<TypeDescription.Generic, Generic> implements Generic {
         public Generic accept(TypeDescription.Visitor<? extends TypeDescription.Generic> var1) {
            ArrayList var2 = new ArrayList(this.size());
            Iterator var3 = this.iterator();

            while(var3.hasNext()) {
               var2.add(((TypeDescription.Generic)var3.next()).accept(var1));
            }

            return new Explicit(var2);
         }

         public TypeList asErasures() {
            ArrayList var2 = new ArrayList(this.size());
            Iterator var1 = this.iterator();

            while(var1.hasNext()) {
               var2.add(((TypeDescription.Generic)var1.next()).asErasure());
            }

            return new Explicit(var2);
         }

         public Generic asRawTypes() {
            ArrayList var1 = new ArrayList(this.size());
            Iterator var2 = this.iterator();

            while(var2.hasNext()) {
               var1.add(((TypeDescription.Generic)var2.next()).asRawType());
            }

            return new Explicit(var1);
         }

         public ByteCodeElement.Token.TokenList<TypeVariableToken> asTokenList(ElementMatcher<? super TypeDescription> var1) {
            ArrayList var3 = new ArrayList(this.size());
            Iterator var2 = this.iterator();

            while(var2.hasNext()) {
               var3.add(TypeVariableToken.of((TypeDescription.Generic)var2.next(), var1));
            }

            return new ByteCodeElement.Token.TokenList(var3);
         }

         public int getStackSize() {
            Iterator var2 = this.iterator();

            int var1;
            for(var1 = 0; var2.hasNext(); var1 += ((TypeDescription.Generic)var2.next()).getStackSize().getSize()) {
            }

            return var1;
         }

         protected Generic wrap(List<TypeDescription.Generic> var1) {
            return new Explicit(var1);
         }
      }

      public static class Empty extends FilterableList.Empty<TypeDescription.Generic, Generic> implements Generic {
         public Generic accept(TypeDescription.Visitor<? extends TypeDescription.Generic> var1) {
            return new Empty();
         }

         public TypeList asErasures() {
            return new Empty();
         }

         public Generic asRawTypes() {
            return this;
         }

         public ByteCodeElement.Token.TokenList<TypeVariableToken> asTokenList(ElementMatcher<? super TypeDescription> var1) {
            return new ByteCodeElement.Token.TokenList(new TypeVariableToken[0]);
         }

         public int getStackSize() {
            return 0;
         }
      }

      public static class Explicit extends AbstractBase {
         private final List<? extends TypeDefinition> typeDefinitions;

         public Explicit(List<? extends TypeDefinition> var1) {
            this.typeDefinitions = var1;
         }

         public Explicit(TypeDefinition... var1) {
            this(Arrays.asList(var1));
         }

         public TypeDescription.Generic get(int var1) {
            return ((TypeDefinition)this.typeDefinitions.get(var1)).asGenericType();
         }

         public int size() {
            return this.typeDefinitions.size();
         }
      }

      public static class ForDetachedTypes extends AbstractBase {
         private final List<? extends TypeDescription.Generic> detachedTypes;
         private final TypeDescription.Visitor<? extends TypeDescription.Generic> visitor;

         public ForDetachedTypes(List<? extends TypeDescription.Generic> var1, TypeDescription.Visitor<? extends TypeDescription.Generic> var2) {
            this.detachedTypes = var1;
            this.visitor = var2;
         }

         public static Generic attach(FieldDescription var0, List<? extends TypeDescription.Generic> var1) {
            return new ForDetachedTypes(var1, TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of(var0));
         }

         public static Generic attach(MethodDescription var0, List<? extends TypeDescription.Generic> var1) {
            return new ForDetachedTypes(var1, TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of(var0));
         }

         public static Generic attach(ParameterDescription var0, List<? extends TypeDescription.Generic> var1) {
            return new ForDetachedTypes(var1, TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of(var0));
         }

         public static Generic attachVariables(MethodDescription var0, List<? extends TypeVariableToken> var1) {
            return new OfTypeVariables(var0, var1, TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of(var0));
         }

         public static Generic attachVariables(TypeDescription var0, List<? extends TypeVariableToken> var1) {
            return new OfTypeVariables(var0, var1, TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of(var0));
         }

         public TypeDescription.Generic get(int var1) {
            return (TypeDescription.Generic)((TypeDescription.Generic)this.detachedTypes.get(var1)).accept(this.visitor);
         }

         public int size() {
            return this.detachedTypes.size();
         }

         public static class OfTypeVariables extends AbstractBase {
            private final List<? extends TypeVariableToken> detachedTypeVariables;
            private final TypeVariableSource typeVariableSource;
            private final TypeDescription.Visitor<? extends TypeDescription.Generic> visitor;

            public OfTypeVariables(TypeVariableSource var1, List<? extends TypeVariableToken> var2, TypeDescription.Visitor<? extends TypeDescription.Generic> var3) {
               this.typeVariableSource = var1;
               this.detachedTypeVariables = var2;
               this.visitor = var3;
            }

            public TypeDescription.Generic get(int var1) {
               return new AttachedTypeVariable(this.typeVariableSource, (TypeVariableToken)this.detachedTypeVariables.get(var1), this.visitor);
            }

            public int size() {
               return this.detachedTypeVariables.size();
            }

            protected static class AttachedTypeVariable extends TypeDescription.OfTypeVariable {
               private final TypeVariableSource typeVariableSource;
               private final TypeVariableToken typeVariableToken;
               private final TypeDescription.Visitor<? extends TypeDescription.Generic> visitor;

               protected AttachedTypeVariable(TypeVariableSource var1, TypeVariableToken var2, TypeDescription.Visitor<? extends TypeDescription.Generic> var3) {
                  this.typeVariableSource = var1;
                  this.typeVariableToken = var2;
                  this.visitor = var3;
               }

               public AnnotationList getDeclaredAnnotations() {
                  return this.typeVariableToken.getAnnotations();
               }

               public String getSymbol() {
                  return this.typeVariableToken.getSymbol();
               }

               public TypeVariableSource getTypeVariableSource() {
                  return this.typeVariableSource;
               }

               public Generic getUpperBounds() {
                  return this.typeVariableToken.getBounds().accept(this.visitor);
               }
            }
         }

         public static class WithResolvedErasure extends AbstractBase {
            private final List<? extends TypeDescription.Generic> detachedTypes;
            private final TypeDescription.Visitor<? extends TypeDescription.Generic> visitor;

            public WithResolvedErasure(List<? extends TypeDescription.Generic> var1, TypeDescription.Visitor<? extends TypeDescription.Generic> var2) {
               this.detachedTypes = var1;
               this.visitor = var2;
            }

            public TypeDescription.Generic get(int var1) {
               return new TypeDescription.LazyProjection.WithResolvedErasure((TypeDescription.Generic)this.detachedTypes.get(var1), this.visitor);
            }

            public int size() {
               return this.detachedTypes.size();
            }
         }
      }

      public static class ForLoadedTypes extends AbstractBase {
         private final List<? extends java.lang.reflect.Type> types;

         public ForLoadedTypes(List<? extends java.lang.reflect.Type> var1) {
            this.types = var1;
         }

         public ForLoadedTypes(java.lang.reflect.Type... var1) {
            this(Arrays.asList(var1));
         }

         public TypeDescription.Generic get(int var1) {
            return TypeDefinition.Sort.describe((java.lang.reflect.Type)this.types.get(var1));
         }

         public int size() {
            return this.types.size();
         }

         public static class OfTypeVariables extends AbstractBase {
            private final List<TypeVariable<?>> typeVariables;

            protected OfTypeVariables(List<TypeVariable<?>> var1) {
               this.typeVariables = var1;
            }

            protected OfTypeVariables(TypeVariable<?>... var1) {
               this(Arrays.asList(var1));
            }

            public static Generic of(GenericDeclaration var0) {
               return new OfTypeVariables(var0.getTypeParameters());
            }

            public TypeDescription.Generic get(int var1) {
               TypeVariable var2 = (TypeVariable)this.typeVariables.get(var1);
               return TypeDefinition.Sort.describe(var2, new TypeDescription.AnnotationReader.Delegator.ForLoadedTypeVariable(var2));
            }

            public int size() {
               return this.typeVariables.size();
            }
         }
      }

      public static class OfConstructorExceptionTypes extends AbstractBase {
         private final Constructor<?> constructor;

         public OfConstructorExceptionTypes(Constructor<?> var1) {
            this.constructor = var1;
         }

         public TypeList asErasures() {
            return new ForLoadedTypes(this.constructor.getExceptionTypes());
         }

         public TypeDescription.Generic get(int var1) {
            Constructor var2 = this.constructor;
            return new TypeProjection(var2, var1, var2.getExceptionTypes());
         }

         public int size() {
            return this.constructor.getExceptionTypes().length;
         }

         private static class TypeProjection extends TypeDescription.LazyProjection.WithEagerNavigation.OfAnnotatedElement {
            private final Constructor<?> constructor;
            private final Class<?>[] erasure;
            private final int index;
            private transient TypeDescription.Generic resolved;

            private TypeProjection(Constructor<?> var1, int var2, Class<?>[] var3) {
               this.constructor = var1;
               this.index = var2;
               this.erasure = var3;
            }

            // $FF: synthetic method
            TypeProjection(Constructor var1, int var2, Class[] var3, Object var4) {
               this(var1, var2, var3);
            }

            public TypeDescription asErasure() {
               return TypeDescription.ForLoadedType.of(this.erasure[this.index]);
            }

            protected TypeDescription.AnnotationReader getAnnotationReader() {
               return new TypeDescription.AnnotationReader.Delegator.ForLoadedExecutableExceptionType(this.constructor, this.index);
            }

            @CachedReturnPlugin.Enhance("resolved")
            protected TypeDescription.Generic resolve() {
               TypeDescription.Generic var1;
               if (this.resolved != null) {
                  var1 = null;
               } else {
                  java.lang.reflect.Type[] var3 = this.constructor.getGenericExceptionTypes();
                  if (this.erasure.length == var3.length) {
                     var1 = TypeDefinition.Sort.describe(var3[this.index], this.getAnnotationReader());
                  } else {
                     var1 = this.asRawType();
                  }
               }

               if (var1 == null) {
                  var1 = this.resolved;
                  TypeDescription.Generic var2 = (TypeDescription.Generic)var1;
               } else {
                  this.resolved = var1;
               }

               return var1;
            }
         }
      }

      public static class OfLoadedInterfaceTypes extends AbstractBase {
         private final Class<?> type;

         public OfLoadedInterfaceTypes(Class<?> var1) {
            this.type = var1;
         }

         public TypeList asErasures() {
            return new ForLoadedTypes(this.type.getInterfaces());
         }

         public TypeDescription.Generic get(int var1) {
            Class var2 = this.type;
            return new TypeProjection(var2, var1, var2.getInterfaces());
         }

         public int size() {
            return this.type.getInterfaces().length;
         }

         private static class TypeProjection extends TypeDescription.LazyProjection.WithLazyNavigation.OfAnnotatedElement {
            private final Class<?>[] erasure;
            private final int index;
            private transient TypeDescription.Generic resolved;
            private final Class<?> type;

            private TypeProjection(Class<?> var1, int var2, Class<?>[] var3) {
               this.type = var1;
               this.index = var2;
               this.erasure = var3;
            }

            // $FF: synthetic method
            TypeProjection(Class var1, int var2, Class[] var3, Object var4) {
               this(var1, var2, var3);
            }

            public TypeDescription asErasure() {
               return TypeDescription.ForLoadedType.of(this.erasure[this.index]);
            }

            protected TypeDescription.AnnotationReader getAnnotationReader() {
               return new TypeDescription.AnnotationReader.Delegator.ForLoadedInterface(this.type, this.index);
            }

            @CachedReturnPlugin.Enhance("resolved")
            protected TypeDescription.Generic resolve() {
               TypeDescription.Generic var1;
               if (this.resolved != null) {
                  var1 = null;
               } else {
                  java.lang.reflect.Type[] var3 = this.type.getGenericInterfaces();
                  if (this.erasure.length == var3.length) {
                     var1 = TypeDefinition.Sort.describe(var3[this.index], this.getAnnotationReader());
                  } else {
                     var1 = this.asRawType();
                  }
               }

               if (var1 == null) {
                  var1 = this.resolved;
                  TypeDescription.Generic var2 = (TypeDescription.Generic)var1;
               } else {
                  this.resolved = var1;
               }

               return var1;
            }
         }
      }

      public static class OfMethodExceptionTypes extends AbstractBase {
         private final Method method;

         public OfMethodExceptionTypes(Method var1) {
            this.method = var1;
         }

         public TypeList asErasures() {
            return new ForLoadedTypes(this.method.getExceptionTypes());
         }

         public TypeDescription.Generic get(int var1) {
            Method var2 = this.method;
            return new TypeProjection(var2, var1, var2.getExceptionTypes());
         }

         public int size() {
            return this.method.getExceptionTypes().length;
         }

         private static class TypeProjection extends TypeDescription.LazyProjection.WithEagerNavigation.OfAnnotatedElement {
            private final Class<?>[] erasure;
            private final int index;
            private final Method method;
            private transient TypeDescription.Generic resolved;

            public TypeProjection(Method var1, int var2, Class<?>[] var3) {
               this.method = var1;
               this.index = var2;
               this.erasure = var3;
            }

            public TypeDescription asErasure() {
               return TypeDescription.ForLoadedType.of(this.erasure[this.index]);
            }

            protected TypeDescription.AnnotationReader getAnnotationReader() {
               return new TypeDescription.AnnotationReader.Delegator.ForLoadedExecutableExceptionType(this.method, this.index);
            }

            @CachedReturnPlugin.Enhance("resolved")
            protected TypeDescription.Generic resolve() {
               TypeDescription.Generic var1;
               if (this.resolved != null) {
                  var1 = null;
               } else {
                  java.lang.reflect.Type[] var3 = this.method.getGenericExceptionTypes();
                  if (this.erasure.length == var3.length) {
                     var1 = TypeDefinition.Sort.describe(var3[this.index], this.getAnnotationReader());
                  } else {
                     var1 = this.asRawType();
                  }
               }

               if (var1 == null) {
                  var1 = this.resolved;
                  TypeDescription.Generic var2 = (TypeDescription.Generic)var1;
               } else {
                  this.resolved = var1;
               }

               return var1;
            }
         }
      }
   }
}
