package net.bytebuddy.description.method;

import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.build.CachedReturnPlugin;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.ByteCodeElement;
import net.bytebuddy.description.ModifierReviewable;
import net.bytebuddy.description.NamedElement;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.annotation.AnnotationList;
import net.bytebuddy.description.annotation.AnnotationSource;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.utility.dispatcher.JavaDispatcher;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface ParameterDescription extends AnnotationSource, NamedElement.WithRuntimeName, NamedElement.WithOptionalName, ModifierReviewable.ForParameterDescription, ByteCodeElement.TypeDependant<InDefinedShape, Token> {
   String NAME_PREFIX = "arg";

   MethodDescription getDeclaringMethod();

   int getIndex();

   int getOffset();

   TypeDescription.Generic getType();

   boolean hasModifiers();

   public abstract static class AbstractBase extends ModifierReviewable.AbstractBase implements ParameterDescription {
      private transient int hashCode;
      private transient int offset;

      public Token asToken(ElementMatcher<? super TypeDescription> var1) {
         TypeDescription.Generic var3 = (TypeDescription.Generic)this.getType().accept(new TypeDescription.Generic.Visitor.Substitutor.ForDetachment(var1));
         AnnotationList var4 = this.getDeclaredAnnotations();
         String var5;
         if (this.isNamed()) {
            var5 = this.getName();
         } else {
            var5 = ParameterDescription.Token.NO_NAME;
         }

         Integer var2;
         if (this.hasModifiers()) {
            var2 = this.getModifiers();
         } else {
            var2 = ParameterDescription.Token.NO_MODIFIERS;
         }

         return new Token(var3, var4, var5, var2);
      }

      public boolean equals(@MaybeNull Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof ParameterDescription)) {
            return false;
         } else {
            ParameterDescription var3 = (ParameterDescription)var1;
            if (!this.getDeclaringMethod().equals(var3.getDeclaringMethod()) || this.getIndex() != var3.getIndex()) {
               var2 = false;
            }

            return var2;
         }
      }

      public String getActualName() {
         String var1;
         if (this.isNamed()) {
            var1 = this.getName();
         } else {
            var1 = "";
         }

         return var1;
      }

      public String getInternalName() {
         return this.getName();
      }

      public int getModifiers() {
         return 0;
      }

      public String getName() {
         return "arg".concat(String.valueOf(this.getIndex()));
      }

      @CachedReturnPlugin.Enhance("offset")
      public int getOffset() {
         int var3 = this.offset;
         int var1 = 0;
         int var2 = 0;
         if (var3 == 0) {
            net.bytebuddy.description.type.TypeList var4 = this.getDeclaringMethod().getParameters().asTypeList().asErasures();
            if (this.getDeclaringMethod().isStatic()) {
               var1 = StackSize.ZERO.getSize();
            } else {
               var1 = StackSize.SINGLE.getSize();
            }

            while(var2 < this.getIndex()) {
               var1 += ((TypeDescription)var4.get(var2)).getStackSize().getSize();
               ++var2;
            }
         }

         if (var1 == 0) {
            var1 = this.offset;
         } else {
            this.offset = var1;
         }

         return var1;
      }

      @CachedReturnPlugin.Enhance("hashCode")
      public int hashCode() {
         int var1;
         if (this.hashCode != 0) {
            var1 = 0;
         } else {
            var1 = this.getDeclaringMethod().hashCode() ^ this.getIndex();
         }

         if (var1 == 0) {
            var1 = this.hashCode;
         } else {
            this.hashCode = var1;
         }

         return var1;
      }

      public String toString() {
         StringBuilder var2 = new StringBuilder(Modifier.toString(this.getModifiers()));
         if (this.getModifiers() != 0) {
            var2.append(' ');
         }

         String var1;
         if (this.isVarArgs()) {
            var1 = this.getType().asErasure().getName().replaceFirst("\\[]$", "...");
         } else {
            var1 = this.getType().asErasure().getName();
         }

         var2.append(var1);
         var2.append(' ');
         var2.append(this.getName());
         return var2.toString();
      }
   }

   public abstract static class ForLoadedParameter<T extends AccessibleObject> extends InDefinedShape.AbstractBase {
      private static final boolean ACCESS_CONTROLLER;
      private static final Parameter PARAMETER;
      protected final T executable;
      protected final int index;
      protected final ParameterAnnotationSource parameterAnnotationSource;

      static {
         boolean var0 = false;

         label16: {
            try {
               Class.forName("java.security.AccessController", false, (ClassLoader)null);
               ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("net.bytebuddy.securitymanager", "true"));
               break label16;
            } catch (ClassNotFoundException var2) {
            } catch (SecurityException var3) {
               var0 = true;
            }

            ACCESS_CONTROLLER = var0;
         }

         PARAMETER = (Parameter)doPrivileged(JavaDispatcher.of(Parameter.class));
      }

      protected ForLoadedParameter(T var1, int var2, ParameterAnnotationSource var3) {
         this.executable = var1;
         this.index = var2;
         this.parameterAnnotationSource = var3;
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedAction<T> var0) {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
      }

      public int getIndex() {
         return this.index;
      }

      public int getModifiers() {
         return PARAMETER.getModifiers(ParameterList.ForLoadedExecutable.EXECUTABLE.getParameters(this.executable)[this.index]);
      }

      public String getName() {
         return PARAMETER.getName(ParameterList.ForLoadedExecutable.EXECUTABLE.getParameters(this.executable)[this.index]);
      }

      public boolean hasModifiers() {
         boolean var1;
         if (!this.isNamed() && this.getModifiers() == 0) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      public boolean isNamed() {
         return PARAMETER.isNamePresent(ParameterList.ForLoadedExecutable.EXECUTABLE.getParameters(this.executable)[this.index]);
      }

      protected static class OfConstructor extends ForLoadedParameter<Constructor<?>> {
         protected OfConstructor(Constructor<?> var1, int var2, ParameterAnnotationSource var3) {
            super(var1, var2, var3);
         }

         public AnnotationList getDeclaredAnnotations() {
            Annotation[][] var2 = this.parameterAnnotationSource.getParameterAnnotations();
            MethodDescription.InDefinedShape var1 = this.getDeclaringMethod();
            if (var2.length != var1.getParameters().size() && var1.getDeclaringType().isInnerClass()) {
               Object var3;
               if (this.index == 0) {
                  var3 = new AnnotationList.Empty();
               } else {
                  var3 = new AnnotationList.ForLoadedAnnotations(var2[this.index - 1]);
               }

               return (AnnotationList)var3;
            } else {
               return new AnnotationList.ForLoadedAnnotations(var2[this.index]);
            }
         }

         public MethodDescription.InDefinedShape getDeclaringMethod() {
            return new MethodDescription.ForLoadedConstructor((Constructor)this.executable);
         }

         public TypeDescription.Generic getType() {
            return (TypeDescription.Generic)(TypeDescription.AbstractBase.RAW_TYPES ? TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(((Constructor)this.executable).getParameterTypes()[this.index]) : new TypeDescription.Generic.LazyProjection.OfConstructorParameter((Constructor)this.executable, this.index, ((Constructor)this.executable).getParameterTypes()));
         }
      }

      protected static class OfLegacyVmConstructor extends InDefinedShape.AbstractBase {
         private final Constructor<?> constructor;
         private final int index;
         private final ParameterAnnotationSource parameterAnnotationSource;
         private final Class<?>[] parameterType;

         protected OfLegacyVmConstructor(Constructor<?> var1, int var2, Class<?>[] var3, ParameterAnnotationSource var4) {
            this.constructor = var1;
            this.index = var2;
            this.parameterType = var3;
            this.parameterAnnotationSource = var4;
         }

         public AnnotationList getDeclaredAnnotations() {
            MethodDescription.InDefinedShape var1 = this.getDeclaringMethod();
            Annotation[][] var2 = this.parameterAnnotationSource.getParameterAnnotations();
            if (var2.length != var1.getParameters().size() && var1.getDeclaringType().isInnerClass()) {
               Object var3;
               if (this.index == 0) {
                  var3 = new AnnotationList.Empty();
               } else {
                  var3 = new AnnotationList.ForLoadedAnnotations(var2[this.index - 1]);
               }

               return (AnnotationList)var3;
            } else {
               return new AnnotationList.ForLoadedAnnotations(var2[this.index]);
            }
         }

         public MethodDescription.InDefinedShape getDeclaringMethod() {
            return new MethodDescription.ForLoadedConstructor(this.constructor);
         }

         public int getIndex() {
            return this.index;
         }

         public TypeDescription.Generic getType() {
            return (TypeDescription.Generic)(TypeDescription.AbstractBase.RAW_TYPES ? TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(this.parameterType[this.index]) : new TypeDescription.Generic.LazyProjection.OfConstructorParameter(this.constructor, this.index, this.parameterType));
         }

         public boolean hasModifiers() {
            return false;
         }

         public boolean isNamed() {
            return false;
         }
      }

      protected static class OfLegacyVmMethod extends InDefinedShape.AbstractBase {
         private final int index;
         private final Method method;
         private final ParameterAnnotationSource parameterAnnotationSource;
         private final Class<?>[] parameterType;

         protected OfLegacyVmMethod(Method var1, int var2, Class<?>[] var3, ParameterAnnotationSource var4) {
            this.method = var1;
            this.index = var2;
            this.parameterType = var3;
            this.parameterAnnotationSource = var4;
         }

         public AnnotationList getDeclaredAnnotations() {
            return new AnnotationList.ForLoadedAnnotations(this.parameterAnnotationSource.getParameterAnnotations()[this.index]);
         }

         public MethodDescription.InDefinedShape getDeclaringMethod() {
            return new MethodDescription.ForLoadedMethod(this.method);
         }

         public int getIndex() {
            return this.index;
         }

         public TypeDescription.Generic getType() {
            return (TypeDescription.Generic)(TypeDescription.AbstractBase.RAW_TYPES ? TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(this.parameterType[this.index]) : new TypeDescription.Generic.LazyProjection.OfMethodParameter(this.method, this.index, this.parameterType));
         }

         public boolean hasModifiers() {
            return false;
         }

         public boolean isNamed() {
            return false;
         }
      }

      protected static class OfMethod extends ForLoadedParameter<Method> {
         protected OfMethod(Method var1, int var2, ParameterAnnotationSource var3) {
            super(var1, var2, var3);
         }

         public AnnotationList getDeclaredAnnotations() {
            return new AnnotationList.ForLoadedAnnotations(this.parameterAnnotationSource.getParameterAnnotations()[this.index]);
         }

         public MethodDescription.InDefinedShape getDeclaringMethod() {
            return new MethodDescription.ForLoadedMethod((Method)this.executable);
         }

         public TypeDescription.Generic getType() {
            return (TypeDescription.Generic)(TypeDescription.AbstractBase.RAW_TYPES ? TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(((Method)this.executable).getParameterTypes()[this.index]) : new TypeDescription.Generic.LazyProjection.OfMethodParameter((Method)this.executable, this.index, ((Method)this.executable).getParameterTypes()));
         }
      }

      @JavaDispatcher.Proxied("java.lang.reflect.Parameter")
      protected interface Parameter {
         @JavaDispatcher.Proxied("getModifiers")
         int getModifiers(Object var1);

         @JavaDispatcher.Proxied("getName")
         String getName(Object var1);

         @JavaDispatcher.Proxied("isNamePresent")
         boolean isNamePresent(Object var1);
      }

      public interface ParameterAnnotationSource {
         Annotation[][] getParameterAnnotations();

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForLoadedConstructor implements ParameterAnnotationSource {
            private final Constructor<?> constructor;

            public ForLoadedConstructor(Constructor<?> var1) {
               this.constructor = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.constructor.equals(((ForLoadedConstructor)var1).constructor);
               }
            }

            public Annotation[][] getParameterAnnotations() {
               return this.constructor.getParameterAnnotations();
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.constructor.hashCode();
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForLoadedMethod implements ParameterAnnotationSource {
            private final Method method;

            public ForLoadedMethod(Method var1) {
               this.method = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.method.equals(((ForLoadedMethod)var1).method);
               }
            }

            public Annotation[][] getParameterAnnotations() {
               return this.method.getParameterAnnotations();
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.method.hashCode();
            }
         }
      }
   }

   public interface InDefinedShape extends ParameterDescription {
      MethodDescription.InDefinedShape getDeclaringMethod();

      public abstract static class AbstractBase extends AbstractBase implements InDefinedShape {
         public InDefinedShape asDefined() {
            return this;
         }
      }
   }

   public interface InGenericShape extends ParameterDescription {
      MethodDescription.InGenericShape getDeclaringMethod();
   }

   public static class Latent extends InDefinedShape.AbstractBase {
      private final List<? extends AnnotationDescription> declaredAnnotations;
      private final MethodDescription.InDefinedShape declaringMethod;
      private final int index;
      @MaybeNull
      private final Integer modifiers;
      @MaybeNull
      private final String name;
      private final int offset;
      private final TypeDescription.Generic parameterType;

      public Latent(MethodDescription.InDefinedShape var1, Token var2, int var3, int var4) {
         this(var1, var2.getType(), var2.getAnnotations(), var2.getName(), var2.getModifiers(), var3, var4);
      }

      public Latent(MethodDescription.InDefinedShape var1, TypeDescription.Generic var2, int var3, int var4) {
         this(var1, var2, Collections.emptyList(), ParameterDescription.Token.NO_NAME, ParameterDescription.Token.NO_MODIFIERS, var3, var4);
      }

      public Latent(MethodDescription.InDefinedShape var1, TypeDescription.Generic var2, List<? extends AnnotationDescription> var3, @MaybeNull String var4, @MaybeNull Integer var5, int var6, int var7) {
         this.declaringMethod = var1;
         this.parameterType = var2;
         this.declaredAnnotations = var3;
         this.name = var4;
         this.modifiers = var5;
         this.index = var6;
         this.offset = var7;
      }

      public AnnotationList getDeclaredAnnotations() {
         return new AnnotationList.Explicit(this.declaredAnnotations);
      }

      public MethodDescription.InDefinedShape getDeclaringMethod() {
         return this.declaringMethod;
      }

      public int getIndex() {
         return this.index;
      }

      public int getModifiers() {
         Integer var2 = this.modifiers;
         int var1;
         if (var2 == null) {
            var1 = super.getModifiers();
         } else {
            var1 = var2;
         }

         return var1;
      }

      public String getName() {
         String var2 = this.name;
         String var1 = var2;
         if (var2 == null) {
            var1 = super.getName();
         }

         return var1;
      }

      public int getOffset() {
         return this.offset;
      }

      public TypeDescription.Generic getType() {
         return (TypeDescription.Generic)this.parameterType.accept(TypeDescription.Generic.Visitor.Substitutor.ForAttachment.of((ParameterDescription)this));
      }

      public boolean hasModifiers() {
         boolean var1;
         if (this.modifiers != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isNamed() {
         boolean var1;
         if (this.name != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   public static class Token implements ByteCodeElement.Token<Token> {
      @AlwaysNull
      public static final Integer NO_MODIFIERS;
      @AlwaysNull
      public static final String NO_NAME;
      private final List<? extends AnnotationDescription> annotations;
      private transient int hashCode;
      @MaybeNull
      private final Integer modifiers;
      @MaybeNull
      private final String name;
      private final TypeDescription.Generic type;

      public Token(TypeDescription.Generic var1) {
         this(var1, Collections.emptyList());
      }

      public Token(TypeDescription.Generic var1, @MaybeNull String var2, @MaybeNull Integer var3) {
         this(var1, Collections.emptyList(), var2, var3);
      }

      public Token(TypeDescription.Generic var1, List<? extends AnnotationDescription> var2) {
         this(var1, var2, NO_NAME, NO_MODIFIERS);
      }

      public Token(TypeDescription.Generic var1, List<? extends AnnotationDescription> var2, @MaybeNull String var3, @MaybeNull Integer var4) {
         this.type = var1;
         this.annotations = var2;
         this.name = var3;
         this.modifiers = var4;
      }

      public Token accept(TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> var1) {
         return new Token((TypeDescription.Generic)this.type.accept(var1), this.annotations, this.name, this.modifiers);
      }

      public boolean equals(@MaybeNull Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof Token)) {
            return false;
         } else {
            Token var4 = (Token)var1;
            if (this.type.equals(var4.type) && this.annotations.equals(var4.annotations)) {
               label30: {
                  String var3 = this.name;
                  if (var3 != null) {
                     if (!var3.equals(var4.name)) {
                        break label30;
                     }
                  } else if (var4.name != null) {
                     break label30;
                  }

                  Integer var5 = this.modifiers;
                  if (var5 != null) {
                     if (var5.equals(var4.modifiers)) {
                        return var2;
                     }
                  } else if (var4.modifiers == null) {
                     return var2;
                  }
               }
            }

            var2 = false;
            return var2;
         }
      }

      public AnnotationList getAnnotations() {
         return new AnnotationList.Explicit(this.annotations);
      }

      @MaybeNull
      public Integer getModifiers() {
         return this.modifiers;
      }

      @MaybeNull
      public String getName() {
         return this.name;
      }

      public TypeDescription.Generic getType() {
         return this.type;
      }

      @CachedReturnPlugin.Enhance("hashCode")
      public int hashCode() {
         int var3 = this.hashCode;
         int var1 = 0;
         int var2 = 0;
         if (var3 == 0) {
            var3 = this.type.hashCode();
            int var4 = this.annotations.hashCode();
            String var5 = this.name;
            if (var5 != null) {
               var1 = var5.hashCode();
            } else {
               var1 = 0;
            }

            Integer var6 = this.modifiers;
            if (var6 != null) {
               var2 = var6.hashCode();
            }

            var1 = var2 + ((var3 * 31 + var4) * 31 + var1) * 31;
         }

         if (var1 == 0) {
            var1 = this.hashCode;
         } else {
            this.hashCode = var1;
         }

         return var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("ParameterDescription.Token{type=");
         var1.append(this.type);
         var1.append(", annotations=");
         var1.append(this.annotations);
         var1.append(", name='");
         var1.append(this.name);
         var1.append('\'');
         var1.append(", modifiers=");
         var1.append(this.modifiers);
         var1.append('}');
         return var1.toString();
      }

      public static class TypeList extends AbstractList<Token> {
         private final List<? extends TypeDefinition> typeDescriptions;

         public TypeList(List<? extends TypeDefinition> var1) {
            this.typeDescriptions = var1;
         }

         public Token get(int var1) {
            return new Token(((TypeDefinition)this.typeDescriptions.get(var1)).asGenericType());
         }

         public int size() {
            return this.typeDescriptions.size();
         }
      }
   }

   public static class TypeSubstituting extends AbstractBase implements InGenericShape {
      private final MethodDescription.InGenericShape declaringMethod;
      private final ParameterDescription parameterDescription;
      private final TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> visitor;

      public TypeSubstituting(MethodDescription.InGenericShape var1, ParameterDescription var2, TypeDescription.Generic.Visitor<? extends TypeDescription.Generic> var3) {
         this.declaringMethod = var1;
         this.parameterDescription = var2;
         this.visitor = var3;
      }

      public InDefinedShape asDefined() {
         return (InDefinedShape)this.parameterDescription.asDefined();
      }

      public AnnotationList getDeclaredAnnotations() {
         return this.parameterDescription.getDeclaredAnnotations();
      }

      public MethodDescription.InGenericShape getDeclaringMethod() {
         return this.declaringMethod;
      }

      public int getIndex() {
         return this.parameterDescription.getIndex();
      }

      public int getModifiers() {
         return this.parameterDescription.getModifiers();
      }

      public String getName() {
         return this.parameterDescription.getName();
      }

      public int getOffset() {
         return this.parameterDescription.getOffset();
      }

      public TypeDescription.Generic getType() {
         return (TypeDescription.Generic)this.parameterDescription.getType().accept(this.visitor);
      }

      public boolean hasModifiers() {
         return this.parameterDescription.hasModifiers();
      }

      public boolean isNamed() {
         return this.parameterDescription.isNamed();
      }
   }
}
