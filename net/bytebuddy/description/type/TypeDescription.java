package net.bytebuddy.description.type;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.GenericSignatureFormatError;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.build.CachedReturnPlugin;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.ByteCodeElement;
import net.bytebuddy.description.ModifierReviewable;
import net.bytebuddy.description.TypeVariableSource;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.annotation.AnnotationList;
import net.bytebuddy.description.annotation.AnnotationSource;
import net.bytebuddy.description.enumeration.EnumerationDescription;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.dynamic.TargetType;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.jar.asm.signature.SignatureVisitor;
import net.bytebuddy.jar.asm.signature.SignatureWriter;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.FieldComparator;
import net.bytebuddy.utility.GraalImageCode;
import net.bytebuddy.utility.JavaType;
import net.bytebuddy.utility.dispatcher.JavaDispatcher;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;
import net.bytebuddy.utility.privilege.GetSystemPropertyAction;

public interface TypeDescription extends TypeDefinition, ByteCodeElement, TypeVariableSource {
   TypeList.Generic ARRAY_INTERFACES = new TypeList.Generic.ForLoadedTypes(new Type[]{Cloneable.class, Serializable.class});
   @Deprecated
   TypeDescription CLASS = TypeDescription.LazyProxy.of(Class.class);
   @Deprecated
   TypeDescription OBJECT = TypeDescription.LazyProxy.of(Object.class);
   @Deprecated
   TypeDescription STRING = TypeDescription.LazyProxy.of(String.class);
   @Deprecated
   TypeDescription THROWABLE = TypeDescription.LazyProxy.of(Throwable.class);
   @AlwaysNull
   TypeDescription UNDEFINED = null;
   @Deprecated
   TypeDescription VOID = TypeDescription.LazyProxy.of(Void.TYPE);

   TypeDescription asBoxed();

   TypeDescription asUnboxed();

   int getActualModifiers(boolean var1);

   @MaybeNull
   String getCanonicalName();

   @MaybeNull
   ClassFileVersion getClassFileVersion();

   @MaybeNull
   TypeDescription getComponentType();

   FieldList<FieldDescription.InDefinedShape> getDeclaredFields();

   MethodList<MethodDescription.InDefinedShape> getDeclaredMethods();

   TypeList getDeclaredTypes();

   @MaybeNull
   TypeDescription getDeclaringType();

   @MaybeNull
   Object getDefaultValue();

   @MaybeNull
   MethodDescription.InDefinedShape getEnclosingMethod();

   @MaybeNull
   TypeDescription getEnclosingType();

   AnnotationList getInheritedAnnotations();

   int getInnerClassCount();

   String getLongSimpleName();

   TypeDescription getNestHost();

   TypeList getNestMembers();

   @MaybeNull
   PackageDescription getPackage();

   TypeList getPermittedSubtypes();

   RecordComponentList<RecordComponentDescription.InDefinedShape> getRecordComponents();

   String getSimpleName();

   boolean isAnnotationReturnType();

   boolean isAnnotationValue();

   boolean isAnnotationValue(Object var1);

   boolean isAnonymousType();

   boolean isAssignableFrom(Class<?> var1);

   boolean isAssignableFrom(TypeDescription var1);

   boolean isAssignableTo(Class<?> var1);

   boolean isAssignableTo(TypeDescription var1);

   boolean isCompileTimeConstant();

   boolean isInHierarchyWith(Class<?> var1);

   boolean isInHierarchyWith(TypeDescription var1);

   boolean isInnerClass();

   boolean isInstance(Object var1);

   boolean isLocalType();

   boolean isMemberType();

   boolean isNestHost();

   boolean isNestMateOf(Class<?> var1);

   boolean isNestMateOf(TypeDescription var1);

   boolean isNestedClass();

   boolean isPackageType();

   boolean isPrimitiveWrapper();

   boolean isSamePackage(TypeDescription var1);

   boolean isSealed();

   public abstract static class AbstractBase extends TypeVariableSource.AbstractBase implements TypeDescription {
      private static final boolean ACCESS_CONTROLLER;
      public static final boolean RAW_TYPES;
      private transient int hashCode;

      static {
         boolean var1 = false;

         try {
            Class.forName("java.security.AccessController", false, (ClassLoader)null);
            ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("net.bytebuddy.securitymanager", "true"));
         } catch (ClassNotFoundException var4) {
            ACCESS_CONTROLLER = false;
         } catch (SecurityException var5) {
            ACCESS_CONTROLLER = true;
         }

         boolean var0;
         try {
            GetSystemPropertyAction var2 = new GetSystemPropertyAction("net.bytebuddy.raw");
            var0 = Boolean.parseBoolean((String)doPrivileged(var2));
         } catch (Exception var3) {
            var0 = var1;
         }

         RAW_TYPES = var0;
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedAction<T> var0) {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
      }

      private static boolean isAssignable(TypeDescription var0, TypeDescription var1) {
         boolean var2 = var0.equals(var1);
         boolean var3 = true;
         if (var2) {
            return true;
         } else if (var1.isArray()) {
            if (var0.isArray()) {
               var2 = isAssignable(var0.getComponentType(), var1.getComponentType());
            } else {
               var2 = var3;
               if (!var0.represents(Object.class)) {
                  if (ARRAY_INTERFACES.contains(var0.asGenericType())) {
                     var2 = var3;
                  } else {
                     var2 = false;
                  }
               }
            }

            return var2;
         } else if (var0.represents(Object.class)) {
            return var1.isPrimitive() ^ true;
         } else {
            Generic var4 = var1.getSuperClass();
            if (var4 != null && var0.isAssignableFrom(var4.asErasure())) {
               return true;
            } else {
               if (var0.isInterface()) {
                  Iterator var5 = var1.getInterfaces().asErasures().iterator();

                  while(var5.hasNext()) {
                     if (var0.isAssignableFrom((TypeDescription)var5.next())) {
                        return true;
                     }
                  }
               }

               return false;
            }
         }
      }

      public <T> T accept(TypeVariableSource.Visitor<T> var1) {
         return var1.onType(this);
      }

      public TypeDescription asBoxed() {
         if (this.represents(Boolean.TYPE)) {
            return TypeDescription.ForLoadedType.of(Boolean.class);
         } else if (this.represents(Byte.TYPE)) {
            return TypeDescription.ForLoadedType.of(Byte.class);
         } else if (this.represents(Short.TYPE)) {
            return TypeDescription.ForLoadedType.of(Short.class);
         } else if (this.represents(Character.TYPE)) {
            return TypeDescription.ForLoadedType.of(Character.class);
         } else if (this.represents(Integer.TYPE)) {
            return TypeDescription.ForLoadedType.of(Integer.class);
         } else if (this.represents(Long.TYPE)) {
            return TypeDescription.ForLoadedType.of(Long.class);
         } else if (this.represents(Float.TYPE)) {
            return TypeDescription.ForLoadedType.of(Float.class);
         } else {
            return (TypeDescription)(this.represents(Double.TYPE) ? TypeDescription.ForLoadedType.of(Double.class) : this);
         }
      }

      public TypeDescription asErasure() {
         return this;
      }

      public Generic asGenericType() {
         return new Generic.OfNonGenericType.ForErasure(this);
      }

      public TypeDescription asUnboxed() {
         if (this.represents(Boolean.class)) {
            return TypeDescription.ForLoadedType.of(Boolean.TYPE);
         } else if (this.represents(Byte.class)) {
            return TypeDescription.ForLoadedType.of(Byte.TYPE);
         } else if (this.represents(Short.class)) {
            return TypeDescription.ForLoadedType.of(Short.TYPE);
         } else if (this.represents(Character.class)) {
            return TypeDescription.ForLoadedType.of(Character.TYPE);
         } else if (this.represents(Integer.class)) {
            return TypeDescription.ForLoadedType.of(Integer.TYPE);
         } else if (this.represents(Long.class)) {
            return TypeDescription.ForLoadedType.of(Long.TYPE);
         } else if (this.represents(Float.class)) {
            return TypeDescription.ForLoadedType.of(Float.TYPE);
         } else {
            return (TypeDescription)(this.represents(Double.class) ? TypeDescription.ForLoadedType.of(Double.TYPE) : this);
         }
      }

      public boolean equals(@MaybeNull Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof TypeDefinition)) {
            return false;
         } else {
            TypeDefinition var3 = (TypeDefinition)var1;
            if (!var3.getSort().isNonGeneric() || !this.getName().equals(var3.asErasure().getName())) {
               var2 = false;
            }

            return var2;
         }
      }

      public int getActualModifiers(boolean var1) {
         int var5 = this.getModifiers();
         boolean var6 = this.getDeclaredAnnotations().isAnnotationPresent(Deprecated.class);
         byte var4 = 0;
         int var2;
         if (var6) {
            var2 = 131072;
         } else {
            var2 = 0;
         }

         int var3;
         if (this.isRecord()) {
            var3 = 65536;
         } else {
            var3 = 0;
         }

         if (var1) {
            var4 = 32;
         }

         var2 = var5 | var2 | var3 | var4;
         if (this.isPrivate()) {
            return var2 & -11;
         } else {
            return this.isProtected() ? var2 & -13 | 1 : var2 & -9;
         }
      }

      public String getActualName() {
         if (!this.isArray()) {
            return this.getName();
         } else {
            byte var3 = 0;
            Object var4 = this;
            int var1 = 0;

            int var2;
            TypeDescription var5;
            do {
               var2 = var1 + 1;
               var5 = ((TypeDescription)var4).getComponentType();
               var1 = var2;
               var4 = var5;
            } while(var5.isArray());

            StringBuilder var6 = new StringBuilder();
            var6.append(var5.getActualName());

            for(var1 = var3; var1 < var2; ++var1) {
               var6.append("[]");
            }

            return var6.toString();
         }
      }

      @MaybeNull
      public ClassFileVersion getClassFileVersion() {
         return null;
      }

      @MaybeNull
      public Object getDefaultValue() {
         if (this.represents(Boolean.TYPE)) {
            return false;
         } else if (this.represents(Byte.TYPE)) {
            return 0;
         } else if (this.represents(Short.TYPE)) {
            return Short.valueOf((short)0);
         } else if (this.represents(Character.TYPE)) {
            return '\u0000';
         } else if (this.represents(Integer.TYPE)) {
            return 0;
         } else if (this.represents(Long.TYPE)) {
            return 0L;
         } else if (this.represents(Float.TYPE)) {
            return 0.0F;
         } else {
            return this.represents(Double.TYPE) ? 0.0 : null;
         }
      }

      @MaybeNull
      public TypeVariableSource getEnclosingSource() {
         MethodDescription.InDefinedShape var2 = this.getEnclosingMethod();
         Object var1 = var2;
         if (var2 == null) {
            if (this.isStatic()) {
               var1 = TypeVariableSource.UNDEFINED;
            } else {
               var1 = this.getEnclosingType();
            }
         }

         return (TypeVariableSource)var1;
      }

      @MaybeNull
      public String getGenericSignature() {
         Iterator var3;
         SignatureWriter var4;
         boolean var10001;
         try {
            var4 = new SignatureWriter();
            var3 = this.getTypeVariables().iterator();
         } catch (GenericSignatureFormatError var22) {
            var10001 = false;
            return NON_GENERIC_SIGNATURE;
         }

         boolean var1 = false;

         Generic var2;
         while(true) {
            Iterator var6;
            try {
               if (!var3.hasNext()) {
                  break;
               }

               var2 = (Generic)var3.next();
               var4.visitFormalTypeParameter(var2.getSymbol());
               var6 = var2.getUpperBounds().iterator();
            } catch (GenericSignatureFormatError var20) {
               var10001 = false;
               return NON_GENERIC_SIGNATURE;
            }

            while(true) {
               Generic var5;
               Generic.Visitor.ForSignatureVisitor var7;
               SignatureVisitor var23;
               label146: {
                  try {
                     if (!var6.hasNext()) {
                        break;
                     }

                     var5 = (Generic)var6.next();
                     var7 = new Generic.Visitor.ForSignatureVisitor;
                     if (var5.asErasure().isInterface()) {
                        var23 = var4.visitInterfaceBound();
                        break label146;
                     }
                  } catch (GenericSignatureFormatError var21) {
                     var10001 = false;
                     return NON_GENERIC_SIGNATURE;
                  }

                  try {
                     var23 = var4.visitClassBound();
                  } catch (GenericSignatureFormatError var19) {
                     var10001 = false;
                     return NON_GENERIC_SIGNATURE;
                  }
               }

               try {
                  var7.<init>(var23);
                  var5.accept(var7);
               } catch (GenericSignatureFormatError var18) {
                  var10001 = false;
                  return NON_GENERIC_SIGNATURE;
               }
            }

            var1 = true;
         }

         Generic var24;
         try {
            var24 = this.getSuperClass();
         } catch (GenericSignatureFormatError var17) {
            var10001 = false;
            return NON_GENERIC_SIGNATURE;
         }

         var2 = var24;
         if (var24 == null) {
            try {
               var2 = TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class);
            } catch (GenericSignatureFormatError var16) {
               var10001 = false;
               return NON_GENERIC_SIGNATURE;
            }
         }

         Generic.Visitor.ForSignatureVisitor var25;
         try {
            var25 = new Generic.Visitor.ForSignatureVisitor(var4.visitSuperclass());
            var2.accept(var25);
         } catch (GenericSignatureFormatError var15) {
            var10001 = false;
            return NON_GENERIC_SIGNATURE;
         }

         label100: {
            label99: {
               if (!var1) {
                  try {
                     if (var2.getSort().isNonGeneric()) {
                        break label99;
                     }
                  } catch (GenericSignatureFormatError var14) {
                     var10001 = false;
                     return NON_GENERIC_SIGNATURE;
                  }
               }

               var1 = true;
               break label100;
            }

            var1 = false;
         }

         Iterator var27;
         try {
            var27 = this.getInterfaces().iterator();
         } catch (GenericSignatureFormatError var11) {
            var10001 = false;
            return NON_GENERIC_SIGNATURE;
         }

         while(true) {
            try {
               if (!var27.hasNext()) {
                  break;
               }

               var2 = (Generic)var27.next();
               var25 = new Generic.Visitor.ForSignatureVisitor(var4.visitInterface());
               var2.accept(var25);
            } catch (GenericSignatureFormatError var12) {
               var10001 = false;
               return NON_GENERIC_SIGNATURE;
            }

            label87: {
               if (!var1) {
                  try {
                     if (var2.getSort().isNonGeneric()) {
                        break label87;
                     }
                  } catch (GenericSignatureFormatError var13) {
                     var10001 = false;
                     return NON_GENERIC_SIGNATURE;
                  }
               }

               var1 = true;
               continue;
            }

            var1 = false;
         }

         String var26;
         if (var1) {
            try {
               var26 = var4.toString();
            } catch (GenericSignatureFormatError var10) {
               var10001 = false;
               return NON_GENERIC_SIGNATURE;
            }
         } else {
            try {
               var26 = NON_GENERIC_SIGNATURE;
            } catch (GenericSignatureFormatError var9) {
               var10001 = false;
               return NON_GENERIC_SIGNATURE;
            }
         }

         try {
            return var26;
         } catch (GenericSignatureFormatError var8) {
            var10001 = false;
            return NON_GENERIC_SIGNATURE;
         }
      }

      public AnnotationList getInheritedAnnotations() {
         Generic var4 = this.getSuperClass();
         AnnotationList var2 = this.getDeclaredAnnotations();
         if (var4 == null) {
            return var2;
         } else {
            HashSet var1 = new HashSet();
            Iterator var3 = var2.iterator();

            while(var3.hasNext()) {
               var1.add(((AnnotationDescription)var3.next()).getAnnotationType());
            }

            return new AnnotationList.Explicit(CompoundList.of((List)var2, (List)var4.asErasure().getInheritedAnnotations().inherited(var1)));
         }
      }

      public int getInnerClassCount() {
         boolean var2 = this.isStatic();
         int var1 = 0;
         if (var2) {
            return 0;
         } else {
            TypeDescription var3 = this.getDeclaringType();
            if (var3 != null) {
               var1 = var3.getInnerClassCount() + 1;
            }

            return var1;
         }
      }

      public String getInternalName() {
         return this.getName().replace('.', '/');
      }

      public String getLongSimpleName() {
         TypeDescription var2 = this.getDeclaringType();
         String var1;
         if (var2 == null) {
            var1 = this.getSimpleName();
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append(var2.getLongSimpleName());
            var3.append(".");
            var3.append(this.getSimpleName());
            var1 = var3.toString();
         }

         return var1;
      }

      public TypeDefinition.Sort getSort() {
         return TypeDefinition.Sort.NON_GENERIC;
      }

      public String getTypeName() {
         return this.getName();
      }

      @CachedReturnPlugin.Enhance("hashCode")
      public int hashCode() {
         int var1;
         if (this.hashCode != 0) {
            var1 = 0;
         } else {
            var1 = this.getName().hashCode();
         }

         if (var1 == 0) {
            var1 = this.hashCode;
         } else {
            this.hashCode = var1;
         }

         return var1;
      }

      public boolean isAccessibleTo(TypeDescription var1) {
         boolean var2;
         label28: {
            if (!this.isPrimitive()) {
               if (this.isArray()) {
                  if (!this.getComponentType().isVisibleTo(var1)) {
                     break label28;
                  }
               } else if (!this.isPublic() && !this.isSamePackage(var1)) {
                  break label28;
               }
            }

            var2 = true;
            return var2;
         }

         var2 = false;
         return var2;
      }

      public boolean isAnnotationReturnType() {
         boolean var1;
         if (this.isPrimitive() || this.represents(String.class) || this.isAssignableTo(Enum.class) && !this.represents(Enum.class) || this.isAssignableTo(Annotation.class) && !this.represents(Annotation.class) || this.represents(Class.class) || this.isArray() && !this.getComponentType().isArray() && this.getComponentType().isAnnotationReturnType()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isAnnotationValue() {
         boolean var1;
         if (this.isPrimitive() || this.represents(String.class) || this.isAssignableTo(TypeDescription.class) || this.isAssignableTo(AnnotationDescription.class) || this.isAssignableTo(EnumerationDescription.class) || this.isArray() && !this.getComponentType().isArray() && this.getComponentType().isAnnotationValue()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isAnnotationValue(Object var1) {
         if (this.represents(Class.class) && var1 instanceof TypeDescription || var1 instanceof AnnotationDescription && ((AnnotationDescription)var1).getAnnotationType().equals(this) || var1 instanceof EnumerationDescription && ((EnumerationDescription)var1).getEnumerationType().equals(this) || this.represents(String.class) && var1 instanceof String || this.represents(Boolean.TYPE) && var1 instanceof Boolean || this.represents(Byte.TYPE) && var1 instanceof Byte || this.represents(Short.TYPE) && var1 instanceof Short || this.represents(Character.TYPE) && var1 instanceof Character || this.represents(Integer.TYPE) && var1 instanceof Integer || this.represents(Long.TYPE) && var1 instanceof Long || this.represents(Float.TYPE) && var1 instanceof Float || this.represents(Double.TYPE) && var1 instanceof Double || this.represents(String[].class) && var1 instanceof String[] || this.represents(boolean[].class) && var1 instanceof boolean[] || this.represents(byte[].class) && var1 instanceof byte[] || this.represents(short[].class) && var1 instanceof short[] || this.represents(char[].class) && var1 instanceof char[] || this.represents(int[].class) && var1 instanceof int[] || this.represents(long[].class) && var1 instanceof long[] || this.represents(float[].class) && var1 instanceof float[] || this.represents(double[].class) && var1 instanceof double[] || this.represents(Class[].class) && var1 instanceof TypeDescription[]) {
            return true;
         } else {
            int var2;
            int var3;
            if (this.isAssignableTo(Annotation[].class) && var1 instanceof AnnotationDescription[]) {
               AnnotationDescription[] var5 = (AnnotationDescription[])var1;
               var3 = var5.length;

               for(var2 = 0; var2 < var3; ++var2) {
                  if (!var5[var2].getAnnotationType().equals(this.getComponentType())) {
                     return false;
                  }
               }

               return true;
            } else if (this.isAssignableTo(Enum[].class) && var1 instanceof EnumerationDescription[]) {
               EnumerationDescription[] var4 = (EnumerationDescription[])var1;
               var3 = var4.length;

               for(var2 = 0; var2 < var3; ++var2) {
                  if (!var4[var2].getEnumerationType().equals(this.getComponentType())) {
                     return false;
                  }
               }

               return true;
            } else {
               return false;
            }
         }
      }

      public boolean isAssignableFrom(Class<?> var1) {
         return this.isAssignableFrom(TypeDescription.ForLoadedType.of(var1));
      }

      public boolean isAssignableFrom(TypeDescription var1) {
         return isAssignable(this, var1);
      }

      public boolean isAssignableTo(Class<?> var1) {
         return this.isAssignableTo(TypeDescription.ForLoadedType.of(var1));
      }

      public boolean isAssignableTo(TypeDescription var1) {
         return isAssignable(var1, this);
      }

      public boolean isCompileTimeConstant() {
         boolean var1;
         if (!this.represents(Integer.TYPE) && !this.represents(Long.TYPE) && !this.represents(Float.TYPE) && !this.represents(Double.TYPE) && !this.represents(String.class) && !this.represents(Class.class) && !this.equals(JavaType.METHOD_TYPE.getTypeStub()) && !this.equals(JavaType.METHOD_HANDLE.getTypeStub())) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      public boolean isGenerified() {
         boolean var2 = this.getTypeVariables().isEmpty();
         boolean var1 = true;
         if (!var2) {
            return true;
         } else {
            if (!this.isStatic()) {
               TypeDescription var3 = this.getDeclaringType();
               if (var3 != null && var3.isGenerified()) {
                  return true;
               }
            }

            boolean var10001;
            MethodDescription.InDefinedShape var10;
            try {
               var10 = this.getEnclosingMethod();
            } catch (Throwable var9) {
               var10001 = false;
               return false;
            }

            if (var10 != null) {
               try {
                  var2 = var10.isGenerified();
               } catch (Throwable var8) {
                  var10001 = false;
                  return false;
               }

               if (var2) {
                  return var1;
               }
            }

            var1 = false;
            return var1;
         }
      }

      public boolean isInHierarchyWith(Class<?> var1) {
         boolean var2;
         if (!this.isAssignableTo(var1) && !this.isAssignableFrom(var1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      public boolean isInHierarchyWith(TypeDescription var1) {
         boolean var2;
         if (!this.isAssignableTo(var1) && !this.isAssignableFrom(var1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      public boolean isInferrable() {
         return false;
      }

      public boolean isInnerClass() {
         boolean var1;
         if (!this.isStatic() && this.isNestedClass()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isInstance(Object var1) {
         return this.isAssignableFrom(var1.getClass());
      }

      public boolean isMemberType() {
         boolean var1;
         if (!this.isLocalType() && !this.isAnonymousType() && this.getDeclaringType() != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isNestHost() {
         return this.equals(this.getNestHost());
      }

      public boolean isNestMateOf(Class<?> var1) {
         return this.isNestMateOf(TypeDescription.ForLoadedType.of(var1));
      }

      public boolean isNestMateOf(TypeDescription var1) {
         return this.getNestHost().equals(var1.getNestHost());
      }

      public boolean isNestedClass() {
         boolean var1;
         if (this.getDeclaringType() != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isPackageType() {
         return this.getSimpleName().equals("package-info");
      }

      public boolean isPrimitiveWrapper() {
         boolean var1;
         if (!this.represents(Boolean.class) && !this.represents(Byte.class) && !this.represents(Short.class) && !this.represents(Character.class) && !this.represents(Integer.class) && !this.represents(Long.class) && !this.represents(Float.class) && !this.represents(Double.class)) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      public boolean isSamePackage(TypeDescription var1) {
         PackageDescription var3 = this.getPackage();
         PackageDescription var4 = var1.getPackage();
         boolean var2;
         if (var3 != null && var4 != null) {
            var2 = var3.equals(var4);
         } else if (var3 == var4) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public boolean isSealed() {
         boolean var1;
         if (!this.isPrimitive() && !this.isArray() && !this.getPermittedSubtypes().isEmpty()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isVisibleTo(TypeDescription var1) {
         boolean var2;
         label30: {
            if (!this.isPrimitive()) {
               if (this.isArray()) {
                  if (!this.getComponentType().isVisibleTo(var1)) {
                     break label30;
                  }
               } else if (!this.isPublic() && !this.isProtected() && !this.isSamePackage(var1)) {
                  break label30;
               }
            }

            var2 = true;
            return var2;
         }

         var2 = false;
         return var2;
      }

      public Iterator<TypeDefinition> iterator() {
         return new TypeDefinition.SuperClassIterator(this);
      }

      public boolean represents(Type var1) {
         return this.equals(TypeDefinition.Sort.describe(var1));
      }

      protected String toSafeString() {
         return this.toString();
      }

      public String toString() {
         StringBuilder var2 = new StringBuilder();
         String var1;
         if (this.isPrimitive()) {
            var1 = "";
         } else {
            StringBuilder var3 = new StringBuilder();
            if (this.isInterface()) {
               var1 = "interface";
            } else {
               var1 = "class";
            }

            var3.append(var1);
            var3.append(" ");
            var1 = var3.toString();
         }

         var2.append(var1);
         var2.append(this.getName());
         return var2.toString();
      }

      public abstract static class OfSimpleType extends AbstractBase {
         @MaybeNull
         public String getCanonicalName() {
            if (!this.isAnonymousType() && !this.isLocalType()) {
               String var2 = this.getInternalName();
               TypeDescription var1 = this.getEnclosingType();
               if (var1 != null) {
                  StringBuilder var3 = new StringBuilder();
                  var3.append(var1.getInternalName());
                  var3.append("$");
                  if (var2.startsWith(var3.toString())) {
                     var3 = new StringBuilder();
                     var3.append(var1.getCanonicalName());
                     var3.append(".");
                     var3.append(var2.substring(var1.getInternalName().length() + 1));
                     return var3.toString();
                  }
               }

               return this.getName();
            } else {
               return NO_NAME;
            }
         }

         @MaybeNull
         public TypeDescription getComponentType() {
            return TypeDescription.UNDEFINED;
         }

         public String getDescriptor() {
            StringBuilder var1 = new StringBuilder();
            var1.append("L");
            var1.append(this.getInternalName());
            var1.append(";");
            return var1.toString();
         }

         public String getSimpleName() {
            int var1;
            String var3;
            label27: {
               var3 = this.getInternalName();
               TypeDescription var5 = this.getEnclosingType();
               if (var5 != null) {
                  StringBuilder var4 = new StringBuilder();
                  var4.append(var5.getInternalName());
                  var4.append("$");
                  if (var3.startsWith(var4.toString())) {
                     var1 = var5.getInternalName().length();
                     ++var1;
                     break label27;
                  }
               }

               int var2 = var3.lastIndexOf(47);
               var1 = var2;
               if (var2 == -1) {
                  return var3;
               }
            }

            while(var1 < var3.length() && !Character.isLetter(var3.charAt(var1))) {
               ++var1;
            }

            return var3.substring(var1);
         }

         public StackSize getStackSize() {
            return StackSize.SINGLE;
         }

         public boolean isArray() {
            return false;
         }

         public boolean isPrimitive() {
            return false;
         }

         public abstract static class WithDelegation extends OfSimpleType {
            protected abstract TypeDescription delegate();

            public int getActualModifiers(boolean var1) {
               return this.delegate().getActualModifiers(var1);
            }

            @MaybeNull
            public ClassFileVersion getClassFileVersion() {
               return this.delegate().getClassFileVersion();
            }

            public AnnotationList getDeclaredAnnotations() {
               return this.delegate().getDeclaredAnnotations();
            }

            public FieldList<FieldDescription.InDefinedShape> getDeclaredFields() {
               return this.delegate().getDeclaredFields();
            }

            public MethodList<MethodDescription.InDefinedShape> getDeclaredMethods() {
               return this.delegate().getDeclaredMethods();
            }

            public TypeList getDeclaredTypes() {
               return this.delegate().getDeclaredTypes();
            }

            @MaybeNull
            public TypeDescription getDeclaringType() {
               return this.delegate().getDeclaringType();
            }

            @MaybeNull
            public MethodDescription.InDefinedShape getEnclosingMethod() {
               return this.delegate().getEnclosingMethod();
            }

            @MaybeNull
            public TypeDescription getEnclosingType() {
               return this.delegate().getEnclosingType();
            }

            @MaybeNull
            public String getGenericSignature() {
               return this.delegate().getGenericSignature();
            }

            public TypeList.Generic getInterfaces() {
               return this.delegate().getInterfaces();
            }

            public int getModifiers() {
               return this.delegate().getModifiers();
            }

            public TypeDescription getNestHost() {
               return this.delegate().getNestHost();
            }

            public TypeList getNestMembers() {
               return this.delegate().getNestMembers();
            }

            @MaybeNull
            public PackageDescription getPackage() {
               return this.delegate().getPackage();
            }

            public TypeList getPermittedSubtypes() {
               return this.delegate().getPermittedSubtypes();
            }

            public RecordComponentList<RecordComponentDescription.InDefinedShape> getRecordComponents() {
               return this.delegate().getRecordComponents();
            }

            public Generic getSuperClass() {
               return this.delegate().getSuperClass();
            }

            public TypeList.Generic getTypeVariables() {
               return this.delegate().getTypeVariables();
            }

            public boolean isAnonymousType() {
               return this.delegate().isAnonymousType();
            }

            public boolean isLocalType() {
               return this.delegate().isLocalType();
            }

            public boolean isRecord() {
               return this.delegate().isRecord();
            }

            public boolean isSealed() {
               return this.delegate().isSealed();
            }
         }
      }
   }

   public static class ArrayProjection extends AbstractBase {
      private static final int ARRAY_EXCLUDED = 8712;
      private static final int ARRAY_IMPLIED = 1040;
      private final int arity;
      private final TypeDescription componentType;

      protected ArrayProjection(TypeDescription var1, int var2) {
         this.componentType = var1;
         this.arity = var2;
      }

      public static TypeDescription of(TypeDescription var0) {
         return of(var0, 1);
      }

      public static TypeDescription of(TypeDescription var0, int var1) {
         if (var1 < 0) {
            throw new IllegalArgumentException("Arrays cannot have a negative arity");
         } else {
            while(((TypeDescription)var0).isArray()) {
               var0 = ((TypeDescription)var0).getComponentType();
               ++var1;
            }

            if (var1 != 0) {
               var0 = new ArrayProjection((TypeDescription)var0, var1);
            }

            return (TypeDescription)var0;
         }
      }

      @MaybeNull
      public String getCanonicalName() {
         String var2 = this.componentType.getCanonicalName();
         if (var2 == null) {
            return NO_NAME;
         } else {
            StringBuilder var3 = new StringBuilder(var2);

            for(int var1 = 0; var1 < this.arity; ++var1) {
               var3.append("[]");
            }

            return var3.toString();
         }
      }

      @MaybeNull
      public TypeDescription getComponentType() {
         Object var1;
         if (this.arity == 1) {
            var1 = this.componentType;
         } else {
            var1 = new ArrayProjection(this.componentType, this.arity - 1);
         }

         return (TypeDescription)var1;
      }

      public AnnotationList getDeclaredAnnotations() {
         return new AnnotationList.Empty();
      }

      public FieldList<FieldDescription.InDefinedShape> getDeclaredFields() {
         return new FieldList.Empty();
      }

      public MethodList<MethodDescription.InDefinedShape> getDeclaredMethods() {
         return new MethodList.Empty();
      }

      public TypeList getDeclaredTypes() {
         return new TypeList.Empty();
      }

      @AlwaysNull
      public TypeDescription getDeclaringType() {
         return TypeDescription.UNDEFINED;
      }

      public String getDescriptor() {
         StringBuilder var2 = new StringBuilder();

         for(int var1 = 0; var1 < this.arity; ++var1) {
            var2.append('[');
         }

         var2.append(this.componentType.getDescriptor());
         return var2.toString();
      }

      @MaybeNull
      public MethodDescription.InDefinedShape getEnclosingMethod() {
         return MethodDescription.UNDEFINED;
      }

      @MaybeNull
      public TypeDescription getEnclosingType() {
         return TypeDescription.UNDEFINED;
      }

      public AnnotationList getInheritedAnnotations() {
         return new AnnotationList.Empty();
      }

      public TypeList.Generic getInterfaces() {
         return ARRAY_INTERFACES;
      }

      public int getModifiers() {
         return this.getComponentType().getModifiers() & -8713 | 1040;
      }

      public String getName() {
         String var7 = this.componentType.getDescriptor();
         StringBuilder var6 = new StringBuilder(var7.length() + this.arity);
         byte var5 = 0;
         int var3 = 0;

         while(true) {
            int var4 = var5;
            if (var3 >= this.arity) {
               while(var4 < var7.length()) {
                  char var2 = var7.charAt(var4);
                  char var1 = var2;
                  if (var2 == '/') {
                     var1 = '.';
                  }

                  var6.append(var1);
                  ++var4;
               }

               return var6.toString();
            }

            var6.append('[');
            ++var3;
         }
      }

      public TypeDescription getNestHost() {
         return this;
      }

      public TypeList getNestMembers() {
         return new TypeList.Explicit(new TypeDescription[]{this});
      }

      @MaybeNull
      public PackageDescription getPackage() {
         return PackageDescription.UNDEFINED;
      }

      public TypeList getPermittedSubtypes() {
         return new TypeList.Empty();
      }

      public RecordComponentList<RecordComponentDescription.InDefinedShape> getRecordComponents() {
         return new RecordComponentList.Empty();
      }

      public String getSimpleName() {
         StringBuilder var2 = new StringBuilder(this.componentType.getSimpleName());

         for(int var1 = 0; var1 < this.arity; ++var1) {
            var2.append("[]");
         }

         return var2.toString();
      }

      public StackSize getStackSize() {
         return StackSize.SINGLE;
      }

      @MaybeNull
      public Generic getSuperClass() {
         return TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class);
      }

      public TypeList.Generic getTypeVariables() {
         return new TypeList.Generic.Empty();
      }

      public boolean isAnonymousType() {
         return false;
      }

      public boolean isArray() {
         return true;
      }

      public boolean isLocalType() {
         return false;
      }

      public boolean isMemberType() {
         return false;
      }

      public boolean isPrimitive() {
         return false;
      }

      public boolean isRecord() {
         return false;
      }
   }

   public static class ForLoadedType extends AbstractBase implements Serializable {
      private static final boolean ACCESS_CONTROLLER;
      private static final Dispatcher DISPATCHER;
      private static final Map<Class<?>, TypeDescription> TYPE_CACHE;
      private static final long serialVersionUID = 1L;
      private transient ClassFileVersion classFileVersion;
      private transient AnnotationList declaredAnnotations;
      private transient FieldList declaredFields;
      private transient MethodList declaredMethods;
      private final Class<?> type;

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

         DISPATCHER = (Dispatcher)doPrivileged(JavaDispatcher.of(Dispatcher.class));
         HashMap var1 = new HashMap();
         TYPE_CACHE = var1;
         var1.put(TargetType.class, new ForLoadedType(TargetType.class));
         var1.put(Class.class, new ForLoadedType(Class.class));
         var1.put(Throwable.class, new ForLoadedType(Throwable.class));
         var1.put(Annotation.class, new ForLoadedType(Annotation.class));
         var1.put(Object.class, new ForLoadedType(Object.class));
         var1.put(String.class, new ForLoadedType(String.class));
         var1.put(Boolean.class, new ForLoadedType(Boolean.class));
         var1.put(Byte.class, new ForLoadedType(Byte.class));
         var1.put(Short.class, new ForLoadedType(Short.class));
         var1.put(Character.class, new ForLoadedType(Character.class));
         var1.put(Integer.class, new ForLoadedType(Integer.class));
         var1.put(Long.class, new ForLoadedType(Long.class));
         var1.put(Float.class, new ForLoadedType(Float.class));
         var1.put(Double.class, new ForLoadedType(Double.class));
         var1.put(Void.TYPE, new ForLoadedType(Void.TYPE));
         var1.put(Boolean.TYPE, new ForLoadedType(Boolean.TYPE));
         var1.put(Byte.TYPE, new ForLoadedType(Byte.TYPE));
         var1.put(Short.TYPE, new ForLoadedType(Short.TYPE));
         var1.put(Character.TYPE, new ForLoadedType(Character.TYPE));
         var1.put(Integer.TYPE, new ForLoadedType(Integer.TYPE));
         var1.put(Long.TYPE, new ForLoadedType(Long.TYPE));
         var1.put(Float.TYPE, new ForLoadedType(Float.TYPE));
         var1.put(Double.TYPE, new ForLoadedType(Double.TYPE));
      }

      public ForLoadedType(Class<?> var1) {
         this.type = var1;
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedAction<T> var0) {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
      }

      public static String getName(Class<?> var0) {
         String var2 = var0.getName();
         int var1 = var2.indexOf(47);
         if (var1 != -1) {
            var2 = var2.substring(0, var1);
         }

         return var2;
      }

      public static TypeDescription of(Class<?> var0) {
         TypeDescription var2 = (TypeDescription)TYPE_CACHE.get(var0);
         Object var1 = var2;
         if (var2 == null) {
            var1 = new ForLoadedType(var0);
         }

         return (TypeDescription)var1;
      }

      public Generic asGenericType() {
         return TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(this.type);
      }

      @MaybeNull
      public String getCanonicalName() {
         String var2 = this.type.getCanonicalName();
         if (var2 == null) {
            return NO_NAME;
         } else {
            int var1 = var2.indexOf(47);
            if (var1 == -1) {
               return var2;
            } else {
               StringBuilder var3 = new StringBuilder(var2.substring(0, var1));

               for(Class var4 = this.type; var4.isArray(); var4 = var4.getComponentType()) {
                  var3.append("[]");
               }

               return var3.toString();
            }
         }
      }

      @CachedReturnPlugin.Enhance("classFileVersion")
      @MaybeNull
      public ClassFileVersion getClassFileVersion() {
         ClassFileVersion var2 = this.classFileVersion;
         ClassFileVersion var1 = null;
         if (var2 == null) {
            label38: {
               try {
                  var2 = ClassFileVersion.of(this.type);
               } finally {
                  break label38;
               }

            }
         }

         if (var1 == null) {
            var1 = this.classFileVersion;
            var2 = (ClassFileVersion)var1;
         } else {
            this.classFileVersion = var1;
         }

         return var1;
      }

      @MaybeNull
      public TypeDescription getComponentType() {
         Class var1 = this.type.getComponentType();
         TypeDescription var2;
         if (var1 == null) {
            var2 = TypeDescription.UNDEFINED;
         } else {
            var2 = of(var1);
         }

         return var2;
      }

      @CachedReturnPlugin.Enhance("declaredAnnotations")
      public AnnotationList getDeclaredAnnotations() {
         Object var1;
         if (this.declaredAnnotations != null) {
            var1 = null;
         } else {
            var1 = new AnnotationList.ForLoadedAnnotations(this.type.getDeclaredAnnotations());
         }

         if (var1 == null) {
            var1 = this.declaredAnnotations;
            AnnotationList var2 = (AnnotationList)var1;
         } else {
            this.declaredAnnotations = (AnnotationList)var1;
         }

         return (AnnotationList)var1;
      }

      @CachedReturnPlugin.Enhance("declaredFields")
      public FieldList<FieldDescription.InDefinedShape> getDeclaredFields() {
         Object var1;
         if (this.declaredFields != null) {
            var1 = null;
         } else {
            var1 = new FieldList.ForLoadedFields((Field[])GraalImageCode.getCurrent().sorted(this.type.getDeclaredFields(), FieldComparator.INSTANCE));
         }

         if (var1 == null) {
            var1 = this.declaredFields;
            FieldList var2 = (FieldList)var1;
         } else {
            this.declaredFields = (FieldList)var1;
         }

         return (FieldList)var1;
      }

      @CachedReturnPlugin.Enhance("declaredMethods")
      public MethodList<MethodDescription.InDefinedShape> getDeclaredMethods() {
         Object var1;
         if (this.declaredMethods != null) {
            var1 = null;
         } else {
            var1 = new MethodList.ForLoadedMethods(this.type);
         }

         if (var1 == null) {
            var1 = this.declaredMethods;
            MethodList var2 = (MethodList)var1;
         } else {
            this.declaredMethods = (MethodList)var1;
         }

         return (MethodList)var1;
      }

      public TypeList getDeclaredTypes() {
         return new TypeList.ForLoadedTypes(this.type.getDeclaredClasses());
      }

      @MaybeNull
      public TypeDescription getDeclaringType() {
         Class var1 = this.type.getDeclaringClass();
         TypeDescription var2;
         if (var1 == null) {
            var2 = TypeDescription.UNDEFINED;
         } else {
            var2 = of(var1);
         }

         return var2;
      }

      public String getDescriptor() {
         String var3 = this.type.getName();
         int var1 = var3.indexOf(47);
         String var2;
         if (var1 == -1) {
            var2 = net.bytebuddy.jar.asm.Type.getDescriptor(this.type);
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("L");
            var4.append(var3.substring(0, var1).replace('.', '/'));
            var4.append(";");
            var2 = var4.toString();
         }

         return var2;
      }

      @MaybeNull
      public MethodDescription.InDefinedShape getEnclosingMethod() {
         Method var1 = this.type.getEnclosingMethod();
         Constructor var2 = this.type.getEnclosingConstructor();
         if (var1 != null) {
            return new MethodDescription.ForLoadedMethod(var1);
         } else {
            return (MethodDescription.InDefinedShape)(var2 != null ? new MethodDescription.ForLoadedConstructor(var2) : MethodDescription.UNDEFINED);
         }
      }

      public TypeDescription getEnclosingType() {
         Class var1 = this.type.getEnclosingClass();
         TypeDescription var2;
         if (var1 == null) {
            var2 = TypeDescription.UNDEFINED;
         } else {
            var2 = of(var1);
         }

         return var2;
      }

      public TypeList.Generic getInterfaces() {
         Object var1;
         if (RAW_TYPES) {
            if (this.isArray()) {
               var1 = ARRAY_INTERFACES;
            } else {
               var1 = new TypeList.Generic.ForLoadedTypes(this.type.getInterfaces());
            }

            return (TypeList.Generic)var1;
         } else {
            if (this.isArray()) {
               var1 = ARRAY_INTERFACES;
            } else {
               var1 = new TypeList.Generic.OfLoadedInterfaceTypes(this.type);
            }

            return (TypeList.Generic)var1;
         }
      }

      public int getModifiers() {
         return this.type.getModifiers();
      }

      public String getName() {
         return getName(this.type);
      }

      public TypeDescription getNestHost() {
         Class var1 = DISPATCHER.getNestHost(this.type);
         Object var2;
         if (var1 == null) {
            var2 = this;
         } else {
            var2 = of(var1);
         }

         return (TypeDescription)var2;
      }

      public TypeList getNestMembers() {
         Class[] var2 = DISPATCHER.getNestMembers(this.type);
         Class[] var1 = var2;
         if (var2.length == 0) {
            var1 = new Class[]{this.type};
         }

         return new TypeList.ForLoadedTypes(var1);
      }

      @MaybeNull
      public PackageDescription getPackage() {
         if (!this.type.isArray() && !this.type.isPrimitive()) {
            Package var2 = this.type.getPackage();
            if (var2 == null) {
               String var3 = this.type.getName();
               int var1 = var3.lastIndexOf(46);
               Object var4;
               if (var1 == -1) {
                  var4 = PackageDescription.DEFAULT;
               } else {
                  var4 = new PackageDescription.Simple(var3.substring(0, var1));
               }

               return (PackageDescription)var4;
            } else {
               return new PackageDescription.ForLoadedPackage(var2);
            }
         } else {
            return PackageDescription.UNDEFINED;
         }
      }

      public TypeList getPermittedSubtypes() {
         Class[] var1 = DISPATCHER.getPermittedSubclasses(this.type);
         Object var2;
         if (var1 == null) {
            var2 = new TypeList.Empty();
         } else {
            var2 = new TypeList.ForLoadedTypes(var1);
         }

         return (TypeList)var2;
      }

      public RecordComponentList<RecordComponentDescription.InDefinedShape> getRecordComponents() {
         Object[] var1 = DISPATCHER.getRecordComponents(this.type);
         Object var2;
         if (var1 == null) {
            var2 = new RecordComponentList.Empty();
         } else {
            var2 = new RecordComponentList.ForLoadedRecordComponents(var1);
         }

         return (RecordComponentList)var2;
      }

      public String getSimpleName() {
         String var2 = this.type.getSimpleName();
         int var1 = var2.indexOf(47);
         if (var1 == -1) {
            return var2;
         } else {
            StringBuilder var3 = new StringBuilder(var2.substring(0, var1));

            for(Class var4 = this.type; var4.isArray(); var4 = var4.getComponentType()) {
               var3.append("[]");
            }

            return var3.toString();
         }
      }

      public StackSize getStackSize() {
         return StackSize.of(this.type);
      }

      @MaybeNull
      public Generic getSuperClass() {
         if (RAW_TYPES) {
            Generic var1;
            if (this.type.getSuperclass() == null) {
               var1 = TypeDescription.Generic.UNDEFINED;
            } else {
               var1 = TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(this.type.getSuperclass());
            }

            return var1;
         } else {
            return TypeDescription.Generic.LazyProjection.ForLoadedSuperClass.of(this.type);
         }
      }

      public TypeList.Generic getTypeVariables() {
         return (TypeList.Generic)(RAW_TYPES ? new TypeList.Generic.Empty() : TypeList.Generic.ForLoadedTypes.OfTypeVariables.of(this.type));
      }

      public boolean isAnnotation() {
         return this.type.isAnnotation();
      }

      public boolean isAnonymousType() {
         return this.type.isAnonymousClass();
      }

      public boolean isArray() {
         return this.type.isArray();
      }

      public boolean isAssignableFrom(Class<?> var1) {
         boolean var2;
         if (!this.type.isAssignableFrom(var1) && !super.isAssignableFrom(var1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      public boolean isAssignableFrom(TypeDescription var1) {
         boolean var2;
         if ((!(var1 instanceof ForLoadedType) || !this.type.isAssignableFrom(((ForLoadedType)var1).type)) && !super.isAssignableFrom(var1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      public boolean isAssignableTo(Class<?> var1) {
         boolean var2;
         if (!var1.isAssignableFrom(this.type) && !super.isAssignableTo(var1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      public boolean isAssignableTo(TypeDescription var1) {
         boolean var2;
         if ((!(var1 instanceof ForLoadedType) || !((ForLoadedType)var1).type.isAssignableFrom(this.type)) && !super.isAssignableTo(var1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      public boolean isInHierarchyWith(Class<?> var1) {
         boolean var2;
         if (!var1.isAssignableFrom(this.type) && !this.type.isAssignableFrom(var1) && !super.isInHierarchyWith(var1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      public boolean isInHierarchyWith(TypeDescription var1) {
         boolean var2;
         label18: {
            if (var1 instanceof ForLoadedType) {
               ForLoadedType var3 = (ForLoadedType)var1;
               if (var3.type.isAssignableFrom(this.type) || this.type.isAssignableFrom(var3.type)) {
                  break label18;
               }
            }

            if (!super.isInHierarchyWith(var1)) {
               var2 = false;
               return var2;
            }
         }

         var2 = true;
         return var2;
      }

      public boolean isLocalType() {
         return this.type.isLocalClass();
      }

      public boolean isMemberType() {
         return this.type.isMemberClass();
      }

      public boolean isNestHost() {
         Class var2 = DISPATCHER.getNestHost(this.type);
         boolean var1;
         if (var2 != null && var2 != this.type) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      public boolean isNestMateOf(Class<?> var1) {
         boolean var2;
         if (!DISPATCHER.isNestmateOf(this.type, var1) && !super.isNestMateOf(of(var1))) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      public boolean isNestMateOf(TypeDescription var1) {
         boolean var2;
         if ((!(var1 instanceof ForLoadedType) || !DISPATCHER.isNestmateOf(this.type, ((ForLoadedType)var1).type)) && !super.isNestMateOf(var1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      public boolean isPrimitive() {
         return this.type.isPrimitive();
      }

      public boolean isRecord() {
         return DISPATCHER.isRecord(this.type);
      }

      public boolean isSealed() {
         return DISPATCHER.isSealed(this.type);
      }

      public boolean represents(Type var1) {
         boolean var2;
         if (var1 != this.type && !super.represents(var1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      @JavaDispatcher.Defaults
      @JavaDispatcher.Proxied("java.lang.Class")
      protected interface Dispatcher {
         @JavaDispatcher.Proxied("getAnnotatedInterfaces")
         AnnotatedElement[] getAnnotatedInterfaces(Class<?> var1);

         @JavaDispatcher.Proxied("getAnnotatedSuperclass")
         @MaybeNull
         AnnotatedElement getAnnotatedSuperclass(Class<?> var1);

         @JavaDispatcher.Proxied("getNestHost")
         @MaybeNull
         Class<?> getNestHost(Class<?> var1);

         @JavaDispatcher.Proxied("getNestMembers")
         Class<?>[] getNestMembers(Class<?> var1);

         @JavaDispatcher.Proxied("getPermittedSubclasses")
         @MaybeNull
         Class<?>[] getPermittedSubclasses(Class<?> var1);

         @JavaDispatcher.Proxied("getRecordComponents")
         @MaybeNull
         Object[] getRecordComponents(Class<?> var1);

         @JavaDispatcher.Proxied("isNestmateOf")
         boolean isNestmateOf(Class<?> var1, Class<?> var2);

         @JavaDispatcher.Proxied("isRecord")
         boolean isRecord(Class<?> var1);

         @JavaDispatcher.Proxied("isSealed")
         boolean isSealed(Class<?> var1);
      }
   }

   public static class ForPackageDescription extends AbstractBase.OfSimpleType {
      private final PackageDescription packageDescription;

      public ForPackageDescription(PackageDescription var1) {
         this.packageDescription = var1;
      }

      public AnnotationList getDeclaredAnnotations() {
         return this.packageDescription.getDeclaredAnnotations();
      }

      public FieldList<FieldDescription.InDefinedShape> getDeclaredFields() {
         return new FieldList.Empty();
      }

      public MethodList<MethodDescription.InDefinedShape> getDeclaredMethods() {
         return new MethodList.Empty();
      }

      public TypeList getDeclaredTypes() {
         return new TypeList.Empty();
      }

      @MaybeNull
      public TypeDescription getDeclaringType() {
         return TypeDescription.UNDEFINED;
      }

      @MaybeNull
      public MethodDescription.InDefinedShape getEnclosingMethod() {
         return MethodDescription.UNDEFINED;
      }

      @MaybeNull
      public TypeDescription getEnclosingType() {
         return TypeDescription.UNDEFINED;
      }

      public TypeList.Generic getInterfaces() {
         return new TypeList.Generic.Empty();
      }

      public int getModifiers() {
         return 5632;
      }

      public String getName() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.packageDescription.getName());
         var1.append(".");
         var1.append("package-info");
         return var1.toString();
      }

      public TypeDescription getNestHost() {
         return this;
      }

      public TypeList getNestMembers() {
         return new TypeList.Explicit(new TypeDescription[]{this});
      }

      public PackageDescription getPackage() {
         return this.packageDescription;
      }

      public TypeList getPermittedSubtypes() {
         return new TypeList.Empty();
      }

      public RecordComponentList<RecordComponentDescription.InDefinedShape> getRecordComponents() {
         return new RecordComponentList.Empty();
      }

      @MaybeNull
      public Generic getSuperClass() {
         return TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class);
      }

      public TypeList.Generic getTypeVariables() {
         return new TypeList.Generic.Empty();
      }

      public boolean isAnonymousType() {
         return false;
      }

      public boolean isLocalType() {
         return false;
      }

      public boolean isRecord() {
         return false;
      }
   }

   public interface Generic extends TypeDefinition, AnnotationSource {
      @Deprecated
      Generic ANNOTATION = TypeDescription.Generic.LazyProxy.of(Annotation.class);
      @Deprecated
      Generic CLASS = TypeDescription.Generic.LazyProxy.of(Class.class);
      @Deprecated
      Generic OBJECT = TypeDescription.Generic.LazyProxy.of(Object.class);
      @AlwaysNull
      Generic UNDEFINED = null;
      @Deprecated
      Generic VOID = TypeDescription.Generic.LazyProxy.of(Void.TYPE);

      <T> T accept(Visitor<T> var1);

      Generic asRawType();

      @MaybeNull
      Generic findBindingOf(Generic var1);

      @MaybeNull
      Generic getComponentType();

      FieldList<FieldDescription.InGenericShape> getDeclaredFields();

      MethodList<MethodDescription.InGenericShape> getDeclaredMethods();

      TypeList.Generic getLowerBounds();

      @MaybeNull
      Generic getOwnerType();

      RecordComponentList<RecordComponentDescription.InGenericShape> getRecordComponents();

      String getSymbol();

      TypeList.Generic getTypeArguments();

      TypeVariableSource getTypeVariableSource();

      TypeList.Generic getUpperBounds();

      public abstract static class AbstractBase extends ModifierReviewable.AbstractBase implements Generic {
         public Generic asGenericType() {
            return this;
         }

         public Generic asRawType() {
            return this.asErasure().asGenericType();
         }

         public int getModifiers() {
            return this.asErasure().getModifiers();
         }

         public boolean represents(Type var1) {
            return this.equals(TypeDefinition.Sort.describe(var1));
         }
      }

      public interface AnnotationReader {
         AnnotationList asList();

         AnnotationReader ofComponentType();

         AnnotationReader ofOuterClass();

         AnnotationReader ofOwnerType();

         AnnotationReader ofTypeArgument(int var1);

         AnnotationReader ofTypeVariableBoundType(int var1);

         AnnotationReader ofWildcardLowerBoundType(int var1);

         AnnotationReader ofWildcardUpperBoundType(int var1);

         AnnotatedElement resolve();

         public abstract static class Delegator implements AnnotationReader {
            private static final boolean ACCESS_CONTROLLER;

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

            }

            @AccessControllerPlugin.Enhance
            static <T> T doPrivileged(PrivilegedAction<T> var0) {
               return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
            }

            public AnnotationList asList() {
               return new AnnotationList.ForLoadedAnnotations(this.resolve().getDeclaredAnnotations());
            }

            public AnnotationReader ofComponentType() {
               return new ForComponentType(this);
            }

            public AnnotationReader ofOuterClass() {
               return new ForOwnerType(this);
            }

            public AnnotationReader ofOwnerType() {
               return new ForOwnerType(this);
            }

            public AnnotationReader ofTypeArgument(int var1) {
               return new ForTypeArgument(this, var1);
            }

            public AnnotationReader ofTypeVariableBoundType(int var1) {
               return new ForTypeVariableBoundType(this, var1);
            }

            public AnnotationReader ofWildcardLowerBoundType(int var1) {
               return new ForWildcardLowerBoundType(this, var1);
            }

            public AnnotationReader ofWildcardUpperBoundType(int var1) {
               return new ForWildcardUpperBoundType(this, var1);
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected abstract static class Chained extends Delegator {
               protected final AnnotationReader annotationReader;

               protected Chained(AnnotationReader var1) {
                  this.annotationReader = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.annotationReader.equals(((Chained)var1).annotationReader);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.annotationReader.hashCode();
               }

               public AnnotatedElement resolve() {
                  return this.resolve(this.annotationReader.resolve());
               }

               protected abstract AnnotatedElement resolve(AnnotatedElement var1);
            }

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            public static class ForLoadedExecutableExceptionType extends Delegator {
               protected static final Dispatcher DISPATCHER = (Dispatcher)doPrivileged(JavaDispatcher.of(Dispatcher.class));
               private final AccessibleObject executable;
               private final int index;

               public ForLoadedExecutableExceptionType(AccessibleObject var1, int var2) {
                  this.executable = var1;
                  this.index = var2;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     int var2 = this.index;
                     ForLoadedExecutableExceptionType var3 = (ForLoadedExecutableExceptionType)var1;
                     if (var2 != var3.index) {
                        return false;
                     } else {
                        return this.executable.equals(var3.executable);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.executable.hashCode()) * 31 + this.index;
               }

               public AnnotatedElement resolve() {
                  AnnotatedElement[] var1 = DISPATCHER.getAnnotatedExceptionTypes(this.executable);
                  Object var2;
                  if (var1.length == 0) {
                     var2 = TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE;
                  } else {
                     var2 = var1[this.index];
                  }

                  return (AnnotatedElement)var2;
               }

               @JavaDispatcher.Proxied("java.lang.reflect.Executable")
               protected interface Dispatcher {
                  @JavaDispatcher.Defaults
                  @JavaDispatcher.Proxied("getAnnotatedExceptionTypes")
                  AnnotatedElement[] getAnnotatedExceptionTypes(Object var1);
               }
            }

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            public static class ForLoadedExecutableParameterType extends Delegator {
               protected static final Dispatcher DISPATCHER = (Dispatcher)doPrivileged(JavaDispatcher.of(Dispatcher.class));
               private final AccessibleObject executable;
               private final int index;

               public ForLoadedExecutableParameterType(AccessibleObject var1, int var2) {
                  this.executable = var1;
                  this.index = var2;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     int var2 = this.index;
                     ForLoadedExecutableParameterType var3 = (ForLoadedExecutableParameterType)var1;
                     if (var2 != var3.index) {
                        return false;
                     } else {
                        return this.executable.equals(var3.executable);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.executable.hashCode()) * 31 + this.index;
               }

               public AnnotatedElement resolve() {
                  AnnotatedElement[] var1 = DISPATCHER.getAnnotatedParameterTypes(this.executable);
                  Object var2;
                  if (var1.length == 0) {
                     var2 = TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE;
                  } else {
                     var2 = var1[this.index];
                  }

                  return (AnnotatedElement)var2;
               }

               @JavaDispatcher.Proxied("java.lang.reflect.Executable")
               protected interface Dispatcher {
                  @JavaDispatcher.Defaults
                  @JavaDispatcher.Proxied("getAnnotatedParameterTypes")
                  AnnotatedElement[] getAnnotatedParameterTypes(Object var1);
               }
            }

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            public static class ForLoadedField extends Delegator {
               protected static final Dispatcher DISPATCHER = (Dispatcher)doPrivileged(JavaDispatcher.of(Dispatcher.class));
               private final Field field;

               public ForLoadedField(Field var1) {
                  this.field = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.field.equals(((ForLoadedField)var1).field);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.field.hashCode();
               }

               public AnnotatedElement resolve() {
                  AnnotatedElement var2 = DISPATCHER.getAnnotatedType(this.field);
                  Object var1 = var2;
                  if (var2 == null) {
                     var1 = TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE;
                  }

                  return (AnnotatedElement)var1;
               }

               @JavaDispatcher.Proxied("java.lang.reflect.Field")
               protected interface Dispatcher {
                  @JavaDispatcher.Defaults
                  @JavaDispatcher.Proxied("getAnnotatedType")
                  @MaybeNull
                  AnnotatedElement getAnnotatedType(Field var1);
               }
            }

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            public static class ForLoadedInterface extends Delegator {
               private final int index;
               private final Class<?> type;

               public ForLoadedInterface(Class<?> var1, int var2) {
                  this.type = var1;
                  this.index = var2;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     int var2 = this.index;
                     ForLoadedInterface var3 = (ForLoadedInterface)var1;
                     if (var2 != var3.index) {
                        return false;
                     } else {
                        return this.type.equals(var3.type);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.type.hashCode()) * 31 + this.index;
               }

               public AnnotatedElement resolve() {
                  AnnotatedElement[] var1 = TypeDescription.ForLoadedType.DISPATCHER.getAnnotatedInterfaces(this.type);
                  Object var2;
                  if (var1.length == 0) {
                     var2 = TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE;
                  } else {
                     var2 = var1[this.index];
                  }

                  return (AnnotatedElement)var2;
               }
            }

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            public static class ForLoadedMethodReturnType extends Delegator {
               protected static final Dispatcher DISPATCHER = (Dispatcher)doPrivileged(JavaDispatcher.of(Dispatcher.class));
               private final Method method;

               public ForLoadedMethodReturnType(Method var1) {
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
                     return this.method.equals(((ForLoadedMethodReturnType)var1).method);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.method.hashCode();
               }

               public AnnotatedElement resolve() {
                  AnnotatedElement var2 = DISPATCHER.getAnnotatedReturnType(this.method);
                  Object var1 = var2;
                  if (var2 == null) {
                     var1 = TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE;
                  }

                  return (AnnotatedElement)var1;
               }

               @JavaDispatcher.Proxied("java.lang.reflect.Method")
               protected interface Dispatcher {
                  @JavaDispatcher.Defaults
                  @JavaDispatcher.Proxied("getAnnotatedReturnType")
                  @MaybeNull
                  AnnotatedElement getAnnotatedReturnType(Method var1);
               }
            }

            public static class ForLoadedRecordComponent extends Delegator {
               private final Object recordComponent;

               public ForLoadedRecordComponent(Object var1) {
                  this.recordComponent = var1;
               }

               public AnnotatedElement resolve() {
                  return RecordComponentDescription.ForLoadedRecordComponent.RECORD_COMPONENT.getAnnotatedType(this.recordComponent);
               }
            }

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            public static class ForLoadedSuperClass extends Delegator {
               private final Class<?> type;

               public ForLoadedSuperClass(Class<?> var1) {
                  this.type = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.type.equals(((ForLoadedSuperClass)var1).type);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.type.hashCode();
               }

               public AnnotatedElement resolve() {
                  AnnotatedElement var2 = TypeDescription.ForLoadedType.DISPATCHER.getAnnotatedSuperclass(this.type);
                  Object var1 = var2;
                  if (var2 == null) {
                     var1 = TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE;
                  }

                  return (AnnotatedElement)var1;
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForLoadedTypeVariable extends Delegator {
               private final TypeVariable<?> typeVariable;

               public ForLoadedTypeVariable(TypeVariable<?> var1) {
                  this.typeVariable = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.typeVariable.equals(((ForLoadedTypeVariable)var1).typeVariable);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.typeVariable.hashCode();
               }

               public AnnotationReader ofTypeVariableBoundType(int var1) {
                  return new ForTypeVariableBoundType.OfFormalTypeVariable(this.typeVariable, var1);
               }

               public AnnotatedElement resolve() {
                  Object var1 = this.typeVariable;
                  if (!(var1 instanceof AnnotatedElement)) {
                     var1 = TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE;
                  }

                  return (AnnotatedElement)var1;
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class Simple extends Delegator {
               private final AnnotatedElement annotatedElement;

               public Simple(AnnotatedElement var1) {
                  this.annotatedElement = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.annotatedElement.equals(((Simple)var1).annotatedElement);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.annotatedElement.hashCode();
               }

               public AnnotatedElement resolve() {
                  return this.annotatedElement;
               }
            }
         }

         public static class ForComponentType extends Delegator.Chained {
            private static final AnnotatedParameterizedType ANNOTATED_PARAMETERIZED_TYPE = (AnnotatedParameterizedType)doPrivileged(JavaDispatcher.of(AnnotatedParameterizedType.class));

            protected ForComponentType(AnnotationReader var1) {
               super(var1);
            }

            protected AnnotatedElement resolve(AnnotatedElement var1) {
               AnnotatedParameterizedType var2 = ANNOTATED_PARAMETERIZED_TYPE;
               if (!var2.isInstance(var1)) {
                  return TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE;
               } else {
                  try {
                     var1 = var2.getAnnotatedGenericComponentType(var1);
                     return var1;
                  } catch (ClassCastException var3) {
                     return TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE;
                  }
               }
            }

            @JavaDispatcher.Proxied("java.lang.reflect.AnnotatedArrayType")
            protected interface AnnotatedParameterizedType {
               @JavaDispatcher.Proxied("getAnnotatedGenericComponentType")
               AnnotatedElement getAnnotatedGenericComponentType(AnnotatedElement var1);

               @JavaDispatcher.Instance
               @JavaDispatcher.Proxied("isInstance")
               boolean isInstance(AnnotatedElement var1);
            }
         }

         public static class ForOwnerType extends Delegator.Chained {
            private static final AnnotatedType ANNOTATED_TYPE = (AnnotatedType)doPrivileged(JavaDispatcher.of(AnnotatedType.class));

            protected ForOwnerType(AnnotationReader var1) {
               super(var1);
            }

            protected AnnotatedElement resolve(AnnotatedElement param1) {
               // $FF: Couldn't be decompiled
            }

            @JavaDispatcher.Proxied("java.lang.reflect.AnnotatedType")
            protected interface AnnotatedType {
               @JavaDispatcher.Defaults
               @JavaDispatcher.Proxied("getAnnotatedOwnerType")
               @MaybeNull
               AnnotatedElement getAnnotatedOwnerType(AnnotatedElement var1);
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForTypeArgument extends Delegator.Chained {
            private static final AnnotatedParameterizedType ANNOTATED_PARAMETERIZED_TYPE = (AnnotatedParameterizedType)doPrivileged(JavaDispatcher.of(AnnotatedParameterizedType.class));
            private final int index;

            protected ForTypeArgument(AnnotationReader var1, int var2) {
               super(var1);
               this.index = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (!super.equals(var1)) {
                  return false;
               } else if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.index == ((ForTypeArgument)var1).index;
               }
            }

            public int hashCode() {
               return super.hashCode() * 31 + this.index;
            }

            protected AnnotatedElement resolve(AnnotatedElement var1) {
               AnnotatedParameterizedType var2 = ANNOTATED_PARAMETERIZED_TYPE;
               if (!var2.isInstance(var1)) {
                  return TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE;
               } else {
                  try {
                     var1 = var2.getAnnotatedActualTypeArguments(var1)[this.index];
                     return var1;
                  } catch (ClassCastException var3) {
                     return TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE;
                  }
               }
            }

            @JavaDispatcher.Proxied("java.lang.reflect.AnnotatedParameterizedType")
            protected interface AnnotatedParameterizedType {
               @JavaDispatcher.Proxied("getAnnotatedActualTypeArguments")
               AnnotatedElement[] getAnnotatedActualTypeArguments(AnnotatedElement var1);

               @JavaDispatcher.Instance
               @JavaDispatcher.Proxied("isInstance")
               boolean isInstance(AnnotatedElement var1);
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForTypeVariableBoundType extends Delegator.Chained {
            private static final AnnotatedTypeVariable ANNOTATED_TYPE_VARIABLE = (AnnotatedTypeVariable)doPrivileged(JavaDispatcher.of(AnnotatedTypeVariable.class));
            private final int index;

            protected ForTypeVariableBoundType(AnnotationReader var1, int var2) {
               super(var1);
               this.index = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (!super.equals(var1)) {
                  return false;
               } else if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.index == ((ForTypeVariableBoundType)var1).index;
               }
            }

            public int hashCode() {
               return super.hashCode() * 31 + this.index;
            }

            protected AnnotatedElement resolve(AnnotatedElement var1) {
               AnnotatedTypeVariable var2 = ANNOTATED_TYPE_VARIABLE;
               if (!var2.isInstance(var1)) {
                  return TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE;
               } else {
                  try {
                     var1 = var2.getAnnotatedBounds(var1)[this.index];
                     return var1;
                  } catch (ClassCastException var3) {
                     return TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE;
                  }
               }
            }

            @JavaDispatcher.Proxied("java.lang.reflect.AnnotatedTypeVariable")
            protected interface AnnotatedTypeVariable {
               @JavaDispatcher.Proxied("getAnnotatedBounds")
               AnnotatedElement[] getAnnotatedBounds(AnnotatedElement var1);

               @JavaDispatcher.Instance
               @JavaDispatcher.Proxied("isInstance")
               boolean isInstance(AnnotatedElement var1);
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class OfFormalTypeVariable extends Delegator {
               private static final FormalTypeVariable TYPE_VARIABLE = (FormalTypeVariable)doPrivileged(JavaDispatcher.of(FormalTypeVariable.class));
               private final int index;
               private final TypeVariable<?> typeVariable;

               protected OfFormalTypeVariable(TypeVariable<?> var1, int var2) {
                  this.typeVariable = var1;
                  this.index = var2;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     int var2 = this.index;
                     OfFormalTypeVariable var3 = (OfFormalTypeVariable)var1;
                     if (var2 != var3.index) {
                        return false;
                     } else {
                        return this.typeVariable.equals(var3.typeVariable);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.typeVariable.hashCode()) * 31 + this.index;
               }

               public AnnotatedElement resolve() {
                  try {
                     AnnotatedElement[] var1 = TYPE_VARIABLE.getAnnotatedBounds(this.typeVariable);
                     Object var3;
                     if (var1.length == 0) {
                        var3 = TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE;
                     } else {
                        var3 = var1[this.index];
                     }

                     return (AnnotatedElement)var3;
                  } catch (ClassCastException var2) {
                     return TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE;
                  }
               }

               @JavaDispatcher.Proxied("java.lang.reflect.TypeVariable")
               protected interface FormalTypeVariable {
                  @JavaDispatcher.Defaults
                  @JavaDispatcher.Proxied("getAnnotatedBounds")
                  AnnotatedElement[] getAnnotatedBounds(Object var1);
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForWildcardLowerBoundType extends Delegator.Chained {
            private static final AnnotatedWildcardType ANNOTATED_WILDCARD_TYPE = (AnnotatedWildcardType)doPrivileged(JavaDispatcher.of(AnnotatedWildcardType.class));
            private final int index;

            protected ForWildcardLowerBoundType(AnnotationReader var1, int var2) {
               super(var1);
               this.index = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (!super.equals(var1)) {
                  return false;
               } else if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.index == ((ForWildcardLowerBoundType)var1).index;
               }
            }

            public int hashCode() {
               return super.hashCode() * 31 + this.index;
            }

            protected AnnotatedElement resolve(AnnotatedElement var1) {
               AnnotatedWildcardType var2 = ANNOTATED_WILDCARD_TYPE;
               if (!var2.isInstance(var1)) {
                  return TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE;
               } else {
                  try {
                     var1 = var2.getAnnotatedLowerBounds(var1)[this.index];
                     return var1;
                  } catch (ClassCastException var3) {
                     return TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE;
                  }
               }
            }

            @JavaDispatcher.Proxied("java.lang.reflect.AnnotatedWildcardType")
            protected interface AnnotatedWildcardType {
               @JavaDispatcher.Proxied("getAnnotatedLowerBounds")
               AnnotatedElement[] getAnnotatedLowerBounds(AnnotatedElement var1);

               @JavaDispatcher.Instance
               @JavaDispatcher.Proxied("isInstance")
               boolean isInstance(AnnotatedElement var1);
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForWildcardUpperBoundType extends Delegator.Chained {
            private static final AnnotatedWildcardType ANNOTATED_WILDCARD_TYPE = (AnnotatedWildcardType)doPrivileged(JavaDispatcher.of(AnnotatedWildcardType.class));
            private final int index;

            protected ForWildcardUpperBoundType(AnnotationReader var1, int var2) {
               super(var1);
               this.index = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (!super.equals(var1)) {
                  return false;
               } else if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.index == ((ForWildcardUpperBoundType)var1).index;
               }
            }

            public int hashCode() {
               return super.hashCode() * 31 + this.index;
            }

            protected AnnotatedElement resolve(AnnotatedElement var1) {
               AnnotatedWildcardType var2 = ANNOTATED_WILDCARD_TYPE;
               if (!var2.isInstance(var1)) {
                  return TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE;
               } else {
                  try {
                     AnnotatedElement[] var4 = var2.getAnnotatedUpperBounds(var1);
                     Object var5;
                     if (var4.length == 0) {
                        var5 = TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE;
                     } else {
                        var5 = var4[this.index];
                     }

                     return (AnnotatedElement)var5;
                  } catch (ClassCastException var3) {
                     return TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE;
                  }
               }
            }

            @JavaDispatcher.Proxied("java.lang.reflect.AnnotatedWildcardType")
            protected interface AnnotatedWildcardType {
               @JavaDispatcher.Proxied("getAnnotatedUpperBounds")
               AnnotatedElement[] getAnnotatedUpperBounds(AnnotatedElement var1);

               @JavaDispatcher.Instance
               @JavaDispatcher.Proxied("isInstance")
               boolean isInstance(AnnotatedElement var1);
            }
         }

         public static enum NoOp implements AnnotationReader, AnnotatedElement {
            private static final NoOp[] $VALUES;
            INSTANCE;

            static {
               NoOp var0 = new NoOp("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new NoOp[]{var0};
            }

            public AnnotationList asList() {
               return new AnnotationList.Empty();
            }

            public <T extends Annotation> T getAnnotation(Class<T> var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Cannot resolve annotations for no-op reader: ");
               var2.append(this);
               throw new IllegalStateException(var2.toString());
            }

            public Annotation[] getAnnotations() {
               StringBuilder var1 = new StringBuilder();
               var1.append("Cannot resolve annotations for no-op reader: ");
               var1.append(this);
               throw new IllegalStateException(var1.toString());
            }

            public Annotation[] getDeclaredAnnotations() {
               return new Annotation[0];
            }

            public boolean isAnnotationPresent(Class<? extends Annotation> var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Cannot resolve annotations for no-op reader: ");
               var2.append(this);
               throw new IllegalStateException(var2.toString());
            }

            public AnnotationReader ofComponentType() {
               return this;
            }

            public AnnotationReader ofOuterClass() {
               return this;
            }

            public AnnotationReader ofOwnerType() {
               return this;
            }

            public AnnotationReader ofTypeArgument(int var1) {
               return this;
            }

            public AnnotationReader ofTypeVariableBoundType(int var1) {
               return this;
            }

            public AnnotationReader ofWildcardLowerBoundType(int var1) {
               return this;
            }

            public AnnotationReader ofWildcardUpperBoundType(int var1) {
               return this;
            }

            public AnnotatedElement resolve() {
               return this;
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public abstract static class Builder {
         @AlwaysNull
         private static final Type UNDEFINED;
         protected final List<? extends AnnotationDescription> annotations;

         protected Builder(List<? extends AnnotationDescription> var1) {
            this.annotations = var1;
         }

         public static Builder of(Type var0) {
            return of(TypeDefinition.Sort.describe(var0));
         }

         public static Builder of(Generic var0) {
            return (Builder)var0.accept(TypeDescription.Generic.Builder.Visitor.INSTANCE);
         }

         public static Builder parameterizedType(Class<?> var0, @MaybeNull Type var1, List<? extends Type> var2) {
            TypeDescription var3 = TypeDescription.ForLoadedType.of(var0);
            Generic var4;
            if (var1 == null) {
               var4 = null;
            } else {
               var4 = TypeDefinition.Sort.describe(var1);
            }

            return parameterizedType((TypeDescription)var3, (Generic)var4, (Collection)(new TypeList.ForLoadedTypes(var2)));
         }

         public static Builder parameterizedType(Class<?> var0, List<? extends Type> var1) {
            return parameterizedType(var0, UNDEFINED, var1);
         }

         public static Builder parameterizedType(Class<?> var0, Type... var1) {
            return parameterizedType(var0, Arrays.asList(var1));
         }

         public static Builder parameterizedType(TypeDescription var0, Collection<? extends TypeDefinition> var1) {
            return parameterizedType(var0, TypeDescription.Generic.UNDEFINED, var1);
         }

         public static Builder parameterizedType(TypeDescription var0, @MaybeNull Generic var1, Collection<? extends TypeDefinition> var2) {
            TypeDescription var4 = var0.getDeclaringType();
            Generic var3 = var1;
            if (var1 == null) {
               var3 = var1;
               if (var4 != null) {
                  var3 = var1;
                  if (var0.isStatic()) {
                     var3 = var4.asGenericType();
                  }
               }
            }

            if (!var0.represents(TargetType.class)) {
               StringBuilder var5;
               if (!var0.isGenerified()) {
                  var5 = new StringBuilder();
                  var5.append(var0);
                  var5.append(" is not a parameterized type");
                  throw new IllegalArgumentException(var5.toString());
               }

               if (var3 == null && var4 != null && !var0.isStatic()) {
                  var5 = new StringBuilder();
                  var5.append(var0);
                  var5.append(" requires an owner type");
                  throw new IllegalArgumentException(var5.toString());
               }

               if (var3 != null && !var3.asErasure().equals(var4)) {
                  var5 = new StringBuilder();
                  var5.append(var3);
                  var5.append(" does not represent required owner for ");
                  var5.append(var0);
                  throw new IllegalArgumentException(var5.toString());
               }

               if (var3 != null && var0.isStatic() ^ var3.getSort().isNonGeneric()) {
                  var5 = new StringBuilder();
                  var5.append(var3);
                  var5.append(" does not define the correct parameters for owning ");
                  var5.append(var0);
                  throw new IllegalArgumentException(var5.toString());
               }

               if (var0.getTypeVariables().size() != var2.size()) {
                  var5 = new StringBuilder();
                  var5.append(var2);
                  var5.append(" does not contain number of required parameters for ");
                  var5.append(var0);
                  throw new IllegalArgumentException(var5.toString());
               }
            }

            return new OfParameterizedType(var0, var3, new TypeList.Explicit(new ArrayList(var2)));
         }

         public static Builder parameterizedType(TypeDescription var0, TypeDefinition... var1) {
            return parameterizedType((TypeDescription)var0, (Collection)Arrays.asList(var1));
         }

         public static Builder rawType(Class<?> var0) {
            return rawType(TypeDescription.ForLoadedType.of(var0));
         }

         public static Builder rawType(Class<?> var0, @MaybeNull Generic var1) {
            return rawType(TypeDescription.ForLoadedType.of(var0), var1);
         }

         public static Builder rawType(TypeDescription var0) {
            return new OfNonGenericType(var0);
         }

         public static Builder rawType(TypeDescription var0, @MaybeNull Generic var1) {
            TypeDescription var2 = var0.getDeclaringType();
            StringBuilder var3;
            if (var2 == null && var1 != null) {
               var3 = new StringBuilder();
               var3.append(var0);
               var3.append(" does not have a declaring type: ");
               var3.append(var1);
               throw new IllegalArgumentException(var3.toString());
            } else if (var2 == null || var1 != null && var2.equals(var1.asErasure())) {
               return new OfNonGenericType(var0, var1);
            } else {
               var3 = new StringBuilder();
               var3.append(var1);
               var3.append(" is not the declaring type of ");
               var3.append(var0);
               throw new IllegalArgumentException(var3.toString());
            }
         }

         public static Builder typeVariable(String var0) {
            return new OfTypeVariable(var0);
         }

         public static Generic unboundWildcard() {
            return unboundWildcard((Collection)Collections.emptySet());
         }

         public static Generic unboundWildcard(Collection<? extends AnnotationDescription> var0) {
            return TypeDescription.Generic.OfWildcardType.Latent.unbounded(new AnnotationSource.Explicit(new ArrayList(var0)));
         }

         public static Generic unboundWildcard(List<? extends Annotation> var0) {
            return unboundWildcard((Collection)(new AnnotationList.ForLoadedAnnotations(var0)));
         }

         public static Generic unboundWildcard(Annotation... var0) {
            return unboundWildcard(Arrays.asList(var0));
         }

         public static Generic unboundWildcard(AnnotationDescription... var0) {
            return unboundWildcard((Collection)Arrays.asList(var0));
         }

         public Builder annotate(Collection<? extends AnnotationDescription> var1) {
            return this.doAnnotate(new ArrayList(var1));
         }

         public Builder annotate(List<? extends Annotation> var1) {
            return this.annotate((Collection)(new AnnotationList.ForLoadedAnnotations(var1)));
         }

         public Builder annotate(Annotation... var1) {
            return this.annotate(Arrays.asList(var1));
         }

         public Builder annotate(AnnotationDescription... var1) {
            return this.annotate((Collection)Arrays.asList(var1));
         }

         public Builder asArray() {
            return this.asArray(1);
         }

         public Builder asArray(int var1) {
            if (var1 < 1) {
               StringBuilder var3 = new StringBuilder();
               var3.append("Cannot define an array of a non-positive arity: ");
               var3.append(var1);
               throw new IllegalArgumentException(var3.toString());
            } else {
               Object var2 = this.build();

               while(true) {
                  --var1;
                  if (var1 <= 0) {
                     return new OfGenericArrayType((Generic)var2);
                  }

                  var2 = new OfGenericArray.Latent((Generic)var2, AnnotationSource.Empty.INSTANCE);
               }
            }
         }

         public Generic asWildcardLowerBound() {
            return this.asWildcardLowerBound((Collection)Collections.emptySet());
         }

         public Generic asWildcardLowerBound(Collection<? extends AnnotationDescription> var1) {
            return TypeDescription.Generic.OfWildcardType.Latent.boundedBelow(this.build(), new AnnotationSource.Explicit(new ArrayList(var1)));
         }

         public Generic asWildcardLowerBound(List<? extends Annotation> var1) {
            return this.asWildcardLowerBound((Collection)(new AnnotationList.ForLoadedAnnotations(var1)));
         }

         public Generic asWildcardLowerBound(Annotation... var1) {
            return this.asWildcardLowerBound(Arrays.asList(var1));
         }

         public Generic asWildcardLowerBound(AnnotationDescription... var1) {
            return this.asWildcardLowerBound((Collection)Arrays.asList(var1));
         }

         public Generic asWildcardUpperBound() {
            return this.asWildcardUpperBound((Collection)Collections.emptySet());
         }

         public Generic asWildcardUpperBound(Collection<? extends AnnotationDescription> var1) {
            return TypeDescription.Generic.OfWildcardType.Latent.boundedAbove(this.build(), new AnnotationSource.Explicit(new ArrayList(var1)));
         }

         public Generic asWildcardUpperBound(List<? extends Annotation> var1) {
            return this.asWildcardUpperBound((Collection)(new AnnotationList.ForLoadedAnnotations(var1)));
         }

         public Generic asWildcardUpperBound(Annotation... var1) {
            return this.asWildcardUpperBound(Arrays.asList(var1));
         }

         public Generic asWildcardUpperBound(AnnotationDescription... var1) {
            return this.asWildcardUpperBound((Collection)Arrays.asList(var1));
         }

         public Generic build() {
            return this.doBuild();
         }

         public Generic build(Collection<? extends AnnotationDescription> var1) {
            return this.doAnnotate(new ArrayList(var1)).doBuild();
         }

         public Generic build(List<? extends Annotation> var1) {
            return this.build((Collection)(new AnnotationList.ForLoadedAnnotations(var1)));
         }

         public Generic build(Annotation... var1) {
            return this.build(Arrays.asList(var1));
         }

         public Generic build(AnnotationDescription... var1) {
            return this.build((Collection)Arrays.asList(var1));
         }

         protected abstract Builder doAnnotate(List<? extends AnnotationDescription> var1);

         protected abstract Generic doBuild();

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.annotations.equals(((Builder)var1).annotations);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.annotations.hashCode();
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class OfGenericArrayType extends Builder {
            private final Generic componentType;

            protected OfGenericArrayType(Generic var1) {
               this(var1, Collections.emptyList());
            }

            protected OfGenericArrayType(Generic var1, List<? extends AnnotationDescription> var2) {
               super(var2);
               this.componentType = var1;
            }

            protected Builder doAnnotate(List<? extends AnnotationDescription> var1) {
               return new OfGenericArrayType(this.componentType, CompoundList.of(this.annotations, var1));
            }

            protected Generic doBuild() {
               return new OfGenericArray.Latent(this.componentType, new AnnotationSource.Explicit(this.annotations));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (!super.equals(var1)) {
                  return false;
               } else if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.componentType.equals(((OfGenericArrayType)var1).componentType);
               }
            }

            public int hashCode() {
               return super.hashCode() * 31 + this.componentType.hashCode();
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class OfNonGenericType extends Builder {
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
            @MaybeNull
            private final Generic ownerType;
            private final TypeDescription typeDescription;

            protected OfNonGenericType(TypeDescription var1) {
               this(var1, var1.getDeclaringType());
            }

            protected OfNonGenericType(TypeDescription var1, @MaybeNull Generic var2) {
               this(var1, var2, Collections.emptyList());
            }

            protected OfNonGenericType(TypeDescription var1, @MaybeNull Generic var2, List<? extends AnnotationDescription> var3) {
               super(var3);
               this.ownerType = var2;
               this.typeDescription = var1;
            }

            protected OfNonGenericType(TypeDescription var1, @MaybeNull TypeDescription var2) {
               Generic var3;
               if (var2 == null) {
                  var3 = TypeDescription.Generic.UNDEFINED;
               } else {
                  var3 = var2.asGenericType();
               }

               this(var1, var3);
            }

            protected Builder doAnnotate(List<? extends AnnotationDescription> var1) {
               return new OfNonGenericType(this.typeDescription, this.ownerType, CompoundList.of(this.annotations, var1));
            }

            protected Generic doBuild() {
               if (this.typeDescription.represents(Void.TYPE) && !this.annotations.isEmpty()) {
                  throw new IllegalArgumentException("The void non-type cannot be annotated");
               } else {
                  return new OfNonGenericType.Latent(this.typeDescription, this.ownerType, new AnnotationSource.Explicit(this.annotations));
               }
            }

            public boolean equals(@MaybeNull Object var1) {
               if (!super.equals(var1)) {
                  return false;
               } else if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  TypeDescription var2 = this.typeDescription;
                  OfNonGenericType var3 = (OfNonGenericType)var1;
                  if (!var2.equals(var3.typeDescription)) {
                     return false;
                  } else {
                     Generic var4 = this.ownerType;
                     Generic var5 = var3.ownerType;
                     if (var5 != null) {
                        if (var4 == null) {
                           return false;
                        }

                        if (!var4.equals(var5)) {
                           return false;
                        }
                     } else if (var4 != null) {
                        return false;
                     }

                     return true;
                  }
               }
            }

            public int hashCode() {
               int var2 = (super.hashCode() * 31 + this.typeDescription.hashCode()) * 31;
               Generic var3 = this.ownerType;
               int var1 = var2;
               if (var3 != null) {
                  var1 = var2 + var3.hashCode();
               }

               return var1;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class OfParameterizedType extends Builder {
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
            @MaybeNull
            private final Generic ownerType;
            private final List<? extends Generic> parameterTypes;
            private final TypeDescription rawType;

            protected OfParameterizedType(TypeDescription var1, @MaybeNull Generic var2, List<? extends Generic> var3) {
               this(var1, var2, var3, Collections.emptyList());
            }

            protected OfParameterizedType(TypeDescription var1, @MaybeNull Generic var2, List<? extends Generic> var3, List<? extends AnnotationDescription> var4) {
               super(var4);
               this.rawType = var1;
               this.ownerType = var2;
               this.parameterTypes = var3;
            }

            protected Builder doAnnotate(List<? extends AnnotationDescription> var1) {
               return new OfParameterizedType(this.rawType, this.ownerType, this.parameterTypes, CompoundList.of(this.annotations, var1));
            }

            protected Generic doBuild() {
               return new OfParameterizedType.Latent(this.rawType, this.ownerType, this.parameterTypes, new AnnotationSource.Explicit(this.annotations));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (!super.equals(var1)) {
                  return false;
               } else if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  TypeDescription var2 = this.rawType;
                  OfParameterizedType var4 = (OfParameterizedType)var1;
                  if (!var2.equals(var4.rawType)) {
                     return false;
                  } else {
                     Generic var3 = this.ownerType;
                     Generic var5 = var4.ownerType;
                     if (var5 != null) {
                        if (var3 == null) {
                           return false;
                        }

                        if (!var3.equals(var5)) {
                           return false;
                        }
                     } else if (var3 != null) {
                        return false;
                     }

                     if (!this.parameterTypes.equals(var4.parameterTypes)) {
                        return false;
                     } else {
                        return true;
                     }
                  }
               }
            }

            public int hashCode() {
               int var2 = (super.hashCode() * 31 + this.rawType.hashCode()) * 31;
               Generic var3 = this.ownerType;
               int var1 = var2;
               if (var3 != null) {
                  var1 = var2 + var3.hashCode();
               }

               return var1 * 31 + this.parameterTypes.hashCode();
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class OfTypeVariable extends Builder {
            private final String symbol;

            protected OfTypeVariable(String var1) {
               this(var1, Collections.emptyList());
            }

            protected OfTypeVariable(String var1, List<? extends AnnotationDescription> var2) {
               super(var2);
               this.symbol = var1;
            }

            protected Builder doAnnotate(List<? extends AnnotationDescription> var1) {
               return new OfTypeVariable(this.symbol, CompoundList.of(this.annotations, var1));
            }

            protected Generic doBuild() {
               return new OfTypeVariable.Symbolic(this.symbol, new AnnotationSource.Explicit(this.annotations));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (!super.equals(var1)) {
                  return false;
               } else if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.symbol.equals(((OfTypeVariable)var1).symbol);
               }
            }

            public int hashCode() {
               return super.hashCode() * 31 + this.symbol.hashCode();
            }
         }

         protected static enum Visitor implements Visitor<Builder> {
            private static final Visitor[] $VALUES;
            INSTANCE;

            static {
               Visitor var0 = new Visitor("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Visitor[]{var0};
            }

            public Builder onGenericArray(Generic var1) {
               return new OfGenericArrayType(var1.getComponentType(), var1.getDeclaredAnnotations());
            }

            public Builder onNonGenericType(Generic var1) {
               Object var2;
               if (var1.isArray()) {
                  var2 = ((Builder)var1.getComponentType().accept(this)).asArray().annotate((Collection)var1.getDeclaredAnnotations());
               } else {
                  var2 = new OfNonGenericType(var1.asErasure(), var1.getOwnerType(), var1.getDeclaredAnnotations());
               }

               return (Builder)var2;
            }

            public Builder onParameterizedType(Generic var1) {
               return new OfParameterizedType(var1.asErasure(), var1.getOwnerType(), var1.getTypeArguments(), var1.getDeclaredAnnotations());
            }

            public Builder onTypeVariable(Generic var1) {
               return new OfTypeVariable(var1.getSymbol(), var1.getDeclaredAnnotations());
            }

            public Builder onWildcard(Generic var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Cannot resolve wildcard type ");
               var2.append(var1);
               var2.append(" to builder");
               throw new IllegalArgumentException(var2.toString());
            }
         }
      }

      public abstract static class LazyProjection extends AbstractBase {
         private transient int hashCode;

         public <T> T accept(Visitor<T> var1) {
            return this.resolve().accept(var1);
         }

         public boolean equals(@MaybeNull Object var1) {
            boolean var2;
            if (this == var1 || var1 instanceof TypeDefinition && this.resolve().equals(var1)) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         @MaybeNull
         public Generic findBindingOf(Generic var1) {
            return this.resolve().findBindingOf(var1);
         }

         public String getActualName() {
            return this.resolve().getActualName();
         }

         @MaybeNull
         public Generic getComponentType() {
            return this.resolve().getComponentType();
         }

         public FieldList<FieldDescription.InGenericShape> getDeclaredFields() {
            return this.resolve().getDeclaredFields();
         }

         public MethodList<MethodDescription.InGenericShape> getDeclaredMethods() {
            return this.resolve().getDeclaredMethods();
         }

         public TypeList.Generic getLowerBounds() {
            return this.resolve().getLowerBounds();
         }

         @MaybeNull
         public Generic getOwnerType() {
            return this.resolve().getOwnerType();
         }

         public RecordComponentList<RecordComponentDescription.InGenericShape> getRecordComponents() {
            return this.resolve().getRecordComponents();
         }

         public TypeDefinition.Sort getSort() {
            return this.resolve().getSort();
         }

         public StackSize getStackSize() {
            return this.asErasure().getStackSize();
         }

         public String getSymbol() {
            return this.resolve().getSymbol();
         }

         public TypeList.Generic getTypeArguments() {
            return this.resolve().getTypeArguments();
         }

         public String getTypeName() {
            return this.resolve().getTypeName();
         }

         public TypeVariableSource getTypeVariableSource() {
            return this.resolve().getTypeVariableSource();
         }

         public TypeList.Generic getUpperBounds() {
            return this.resolve().getUpperBounds();
         }

         @CachedReturnPlugin.Enhance("hashCode")
         public int hashCode() {
            int var1;
            if (this.hashCode != 0) {
               var1 = 0;
            } else {
               var1 = this.resolve().hashCode();
            }

            if (var1 == 0) {
               var1 = this.hashCode;
            } else {
               this.hashCode = var1;
            }

            return var1;
         }

         public boolean isArray() {
            return this.asErasure().isArray();
         }

         public boolean isPrimitive() {
            return this.asErasure().isPrimitive();
         }

         public boolean isRecord() {
            return this.asErasure().isRecord();
         }

         public boolean represents(Type var1) {
            return this.resolve().represents(var1);
         }

         protected abstract Generic resolve();

         public String toString() {
            return this.resolve().toString();
         }

         public static class ForLoadedFieldType extends WithEagerNavigation.OfAnnotatedElement {
            private final Field field;
            private transient Generic resolved;

            public ForLoadedFieldType(Field var1) {
               this.field = var1;
            }

            public TypeDescription asErasure() {
               return TypeDescription.ForLoadedType.of(this.field.getType());
            }

            protected AnnotationReader getAnnotationReader() {
               return new AnnotationReader.Delegator.ForLoadedField(this.field);
            }

            @CachedReturnPlugin.Enhance("resolved")
            protected Generic resolve() {
               Generic var1;
               if (this.resolved != null) {
                  var1 = null;
               } else {
                  var1 = TypeDefinition.Sort.describe(this.field.getGenericType(), this.getAnnotationReader());
               }

               if (var1 == null) {
                  var1 = this.resolved;
                  Generic var2 = (Generic)var1;
               } else {
                  this.resolved = var1;
               }

               return var1;
            }
         }

         public static class ForLoadedReturnType extends WithEagerNavigation.OfAnnotatedElement {
            private final Method method;
            private transient Generic resolved;

            public ForLoadedReturnType(Method var1) {
               this.method = var1;
            }

            public TypeDescription asErasure() {
               return TypeDescription.ForLoadedType.of(this.method.getReturnType());
            }

            protected AnnotationReader getAnnotationReader() {
               return new AnnotationReader.Delegator.ForLoadedMethodReturnType(this.method);
            }

            @CachedReturnPlugin.Enhance("resolved")
            protected Generic resolve() {
               Generic var1;
               if (this.resolved != null) {
                  var1 = null;
               } else {
                  var1 = TypeDefinition.Sort.describe(this.method.getGenericReturnType(), this.getAnnotationReader());
               }

               if (var1 == null) {
                  var1 = this.resolved;
                  Generic var2 = (Generic)var1;
               } else {
                  this.resolved = var1;
               }

               return var1;
            }
         }

         public static class ForLoadedSuperClass extends WithLazyNavigation.OfAnnotatedElement {
            private transient Generic resolved;
            private final Class<?> type;

            protected ForLoadedSuperClass(Class<?> var1) {
               this.type = var1;
            }

            @MaybeNull
            public static Generic of(Class<?> var0) {
               Object var1;
               if (var0.getSuperclass() == null) {
                  var1 = TypeDescription.Generic.UNDEFINED;
               } else {
                  var1 = new ForLoadedSuperClass(var0);
               }

               return (Generic)var1;
            }

            public TypeDescription asErasure() {
               return TypeDescription.ForLoadedType.of(this.type.getSuperclass());
            }

            protected AnnotationReader getAnnotationReader() {
               return new AnnotationReader.Delegator.ForLoadedSuperClass(this.type);
            }

            @CachedReturnPlugin.Enhance("resolved")
            protected Generic resolve() {
               Generic var1;
               if (this.resolved != null) {
                  var1 = null;
               } else {
                  var1 = TypeDefinition.Sort.describe(this.type.getGenericSuperclass(), this.getAnnotationReader());
               }

               if (var1 == null) {
                  var1 = this.resolved;
                  Generic var2 = (Generic)var1;
               } else {
                  this.resolved = var1;
               }

               return var1;
            }
         }

         public static class OfConstructorParameter extends WithEagerNavigation.OfAnnotatedElement {
            private final Constructor<?> constructor;
            private transient Generic delegate;
            private final Class<?>[] erasure;
            private final int index;

            public OfConstructorParameter(Constructor<?> var1, int var2, Class<?>[] var3) {
               this.constructor = var1;
               this.index = var2;
               this.erasure = var3;
            }

            public TypeDescription asErasure() {
               return TypeDescription.ForLoadedType.of(this.erasure[this.index]);
            }

            protected AnnotationReader getAnnotationReader() {
               return new AnnotationReader.Delegator.ForLoadedExecutableParameterType(this.constructor, this.index);
            }

            @CachedReturnPlugin.Enhance("delegate")
            protected Generic resolve() {
               Generic var1;
               if (this.delegate != null) {
                  var1 = null;
               } else {
                  Type[] var2 = this.constructor.getGenericParameterTypes();
                  Class[] var3 = this.erasure;
                  if (var3.length == var2.length) {
                     var1 = TypeDefinition.Sort.describe(var2[this.index], this.getAnnotationReader());
                  } else {
                     var1 = TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(var3[this.index]);
                  }
               }

               if (var1 == null) {
                  var1 = this.delegate;
                  Generic var4 = (Generic)var1;
               } else {
                  this.delegate = var1;
               }

               return var1;
            }
         }

         public static class OfMethodParameter extends WithEagerNavigation.OfAnnotatedElement {
            private final Class<?>[] erasure;
            private final int index;
            private final Method method;
            private transient Generic resolved;

            public OfMethodParameter(Method var1, int var2, Class<?>[] var3) {
               this.method = var1;
               this.index = var2;
               this.erasure = var3;
            }

            public TypeDescription asErasure() {
               return TypeDescription.ForLoadedType.of(this.erasure[this.index]);
            }

            protected AnnotationReader getAnnotationReader() {
               return new AnnotationReader.Delegator.ForLoadedExecutableParameterType(this.method, this.index);
            }

            @CachedReturnPlugin.Enhance("resolved")
            protected Generic resolve() {
               Generic var1;
               if (this.resolved != null) {
                  var1 = null;
               } else {
                  Type[] var3 = this.method.getGenericParameterTypes();
                  Class[] var2 = this.erasure;
                  if (var2.length == var3.length) {
                     var1 = TypeDefinition.Sort.describe(var3[this.index], this.getAnnotationReader());
                  } else {
                     var1 = TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(var2[this.index]);
                  }
               }

               if (var1 == null) {
                  var1 = this.resolved;
                  Generic var4 = (Generic)var1;
               } else {
                  this.resolved = var1;
               }

               return var1;
            }
         }

         public static class OfRecordComponent extends WithEagerNavigation.OfAnnotatedElement {
            private final Object recordComponent;
            private transient Generic resolved;

            protected OfRecordComponent(Object var1) {
               this.recordComponent = var1;
            }

            public TypeDescription asErasure() {
               return TypeDescription.ForLoadedType.of(RecordComponentDescription.ForLoadedRecordComponent.RECORD_COMPONENT.getType(this.recordComponent));
            }

            protected AnnotationReader getAnnotationReader() {
               return new AnnotationReader.Delegator.ForLoadedRecordComponent(this.recordComponent);
            }

            @CachedReturnPlugin.Enhance("resolved")
            protected Generic resolve() {
               Generic var1;
               if (this.resolved != null) {
                  var1 = null;
               } else {
                  var1 = TypeDefinition.Sort.describe(RecordComponentDescription.ForLoadedRecordComponent.RECORD_COMPONENT.getGenericType(this.recordComponent), this.getAnnotationReader());
               }

               if (var1 == null) {
                  var1 = this.resolved;
                  Generic var2 = (Generic)var1;
               } else {
                  this.resolved = var1;
               }

               return var1;
            }
         }

         public abstract static class WithEagerNavigation extends LazyProjection {
            public TypeList.Generic getInterfaces() {
               return this.resolve().getInterfaces();
            }

            @MaybeNull
            public Generic getSuperClass() {
               return this.resolve().getSuperClass();
            }

            public Iterator<TypeDefinition> iterator() {
               return this.resolve().iterator();
            }

            protected abstract static class OfAnnotatedElement extends WithEagerNavigation {
               protected abstract AnnotationReader getAnnotationReader();

               public AnnotationList getDeclaredAnnotations() {
                  return this.getAnnotationReader().asList();
               }
            }
         }

         public abstract static class WithLazyNavigation extends LazyProjection {
            public TypeList.Generic getInterfaces() {
               return TypeDescription.Generic.LazyProjection.WithLazyNavigation.LazyInterfaceList.of(this);
            }

            @MaybeNull
            public Generic getSuperClass() {
               return TypeDescription.Generic.LazyProjection.WithLazyNavigation.LazySuperClass.of(this);
            }

            public Iterator<TypeDefinition> iterator() {
               return new TypeDefinition.SuperClassIterator(this);
            }

            protected static class LazyInterfaceList extends TypeList.AbstractBase {
               private final LazyProjection delegate;
               private final TypeList.Generic rawInterfaces;

               protected LazyInterfaceList(LazyProjection var1, TypeList.Generic var2) {
                  this.delegate = var1;
                  this.rawInterfaces = var2;
               }

               protected static TypeList.Generic of(LazyProjection var0) {
                  return new LazyInterfaceList(var0, var0.asErasure().getInterfaces());
               }

               public Generic get(int var1) {
                  return new LazyInterfaceType(this.delegate, var1, (Generic)this.rawInterfaces.get(var1));
               }

               public int size() {
                  return this.rawInterfaces.size();
               }
            }

            protected static class LazyInterfaceType extends WithLazyNavigation {
               private final LazyProjection delegate;
               private final int index;
               private final Generic rawInterface;
               private transient Generic resolved;

               protected LazyInterfaceType(LazyProjection var1, int var2, Generic var3) {
                  this.delegate = var1;
                  this.index = var2;
                  this.rawInterface = var3;
               }

               public TypeDescription asErasure() {
                  return this.rawInterface.asErasure();
               }

               public AnnotationList getDeclaredAnnotations() {
                  return this.resolve().getDeclaredAnnotations();
               }

               @CachedReturnPlugin.Enhance("resolved")
               protected Generic resolve() {
                  Generic var1;
                  if (this.resolved != null) {
                     var1 = null;
                  } else {
                     var1 = (Generic)this.delegate.resolve().getInterfaces().get(this.index);
                  }

                  if (var1 == null) {
                     var1 = this.resolved;
                     Generic var2 = (Generic)var1;
                  } else {
                     this.resolved = var1;
                  }

                  return var1;
               }
            }

            protected static class LazySuperClass extends WithLazyNavigation {
               private final LazyProjection delegate;
               private transient Generic resolved;

               protected LazySuperClass(LazyProjection var1) {
                  this.delegate = var1;
               }

               @MaybeNull
               protected static Generic of(LazyProjection var0) {
                  Object var1;
                  if (var0.asErasure().getSuperClass() == null) {
                     var1 = TypeDescription.Generic.UNDEFINED;
                  } else {
                     var1 = new LazySuperClass(var0);
                  }

                  return (Generic)var1;
               }

               public TypeDescription asErasure() {
                  return this.delegate.asErasure().getSuperClass().asErasure();
               }

               public AnnotationList getDeclaredAnnotations() {
                  return this.resolve().getDeclaredAnnotations();
               }

               @CachedReturnPlugin.Enhance("resolved")
               protected Generic resolve() {
                  Generic var1;
                  if (this.resolved != null) {
                     var1 = null;
                  } else {
                     var1 = this.delegate.resolve().getSuperClass();
                  }

                  if (var1 == null) {
                     var1 = this.resolved;
                     Generic var2 = (Generic)var1;
                  } else {
                     this.resolved = var1;
                  }

                  return var1;
               }
            }

            protected abstract static class OfAnnotatedElement extends WithLazyNavigation {
               protected abstract AnnotationReader getAnnotationReader();

               public AnnotationList getDeclaredAnnotations() {
                  return this.getAnnotationReader().asList();
               }
            }
         }

         public static class WithResolvedErasure extends WithEagerNavigation {
            private final AnnotationSource annotationSource;
            private final Generic delegate;
            private transient Generic resolved;
            private final Visitor<? extends Generic> visitor;

            public WithResolvedErasure(Generic var1, Visitor<? extends Generic> var2) {
               this(var1, var2, var1);
            }

            public WithResolvedErasure(Generic var1, Visitor<? extends Generic> var2, AnnotationSource var3) {
               this.delegate = var1;
               this.visitor = var2;
               this.annotationSource = var3;
            }

            public TypeDescription asErasure() {
               return this.delegate.asErasure();
            }

            public AnnotationList getDeclaredAnnotations() {
               return this.annotationSource.getDeclaredAnnotations();
            }

            @CachedReturnPlugin.Enhance("resolved")
            protected Generic resolve() {
               Generic var1;
               if (this.resolved != null) {
                  var1 = null;
               } else {
                  var1 = (Generic)this.delegate.accept(this.visitor);
               }

               if (var1 == null) {
                  var1 = this.resolved;
                  Generic var2 = (Generic)var1;
               } else {
                  this.resolved = var1;
               }

               return var1;
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class LazyProxy implements InvocationHandler {
         private final Class<?> type;

         protected LazyProxy(Class<?> var1) {
            this.type = var1;
         }

         protected static Generic of(Class<?> var0) {
            ClassLoader var1 = Generic.class.getClassLoader();
            LazyProxy var2 = new LazyProxy(var0);
            return (Generic)Proxy.newProxyInstance(var1, new Class[]{Generic.class}, var2);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.type.equals(((LazyProxy)var1).type);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.type.hashCode();
         }

         public Object invoke(Object var1, Method var2, @MaybeNull Object[] var3) throws Throwable {
            try {
               var1 = var2.invoke(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(this.type), var3);
               return var1;
            } catch (InvocationTargetException var4) {
               throw var4.getTargetException();
            }
         }
      }

      public abstract static class OfGenericArray extends AbstractBase {
         private transient int hashCode;

         public <T> T accept(Visitor<T> var1) {
            Object var2;
            if (this.getSort().isNonGeneric()) {
               var2 = var1.onNonGenericType(this);
            } else {
               var2 = var1.onGenericArray(this);
            }

            return var2;
         }

         public TypeDescription asErasure() {
            return TypeDescription.ArrayProjection.of(this.getComponentType().asErasure(), 1);
         }

         public boolean equals(@MaybeNull Object var1) {
            boolean var2 = true;
            if (this == var1) {
               return true;
            } else if (this.getSort().isNonGeneric()) {
               return this.asErasure().equals(var1);
            } else if (!(var1 instanceof Generic)) {
               return false;
            } else {
               Generic var3 = (Generic)var1;
               if (!var3.getSort().isGenericArray() || !this.getComponentType().equals(var3.getComponentType())) {
                  var2 = false;
               }

               return var2;
            }
         }

         public Generic findBindingOf(Generic var1) {
            StringBuilder var2 = new StringBuilder();
            var2.append("A generic array type does not imply type arguments: ");
            var2.append(this);
            throw new IllegalStateException(var2.toString());
         }

         public String getActualName() {
            String var1;
            if (this.getSort().isNonGeneric()) {
               var1 = this.asErasure().getActualName();
            } else {
               var1 = this.toString();
            }

            return var1;
         }

         public FieldList<FieldDescription.InGenericShape> getDeclaredFields() {
            return new FieldList.Empty();
         }

         public MethodList<MethodDescription.InGenericShape> getDeclaredMethods() {
            return new MethodList.Empty();
         }

         public TypeList.Generic getInterfaces() {
            return TypeDescription.ARRAY_INTERFACES;
         }

         public TypeList.Generic getLowerBounds() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A generic array type does not imply lower type bounds: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         @MaybeNull
         public Generic getOwnerType() {
            return TypeDescription.Generic.UNDEFINED;
         }

         public RecordComponentList<RecordComponentDescription.InGenericShape> getRecordComponents() {
            return new RecordComponentList.Empty();
         }

         public TypeDefinition.Sort getSort() {
            TypeDefinition.Sort var1;
            if (this.getComponentType().getSort().isNonGeneric()) {
               var1 = TypeDefinition.Sort.NON_GENERIC;
            } else {
               var1 = TypeDefinition.Sort.GENERIC_ARRAY;
            }

            return var1;
         }

         public StackSize getStackSize() {
            return StackSize.SINGLE;
         }

         @MaybeNull
         public Generic getSuperClass() {
            return TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class);
         }

         public String getSymbol() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A generic array type does not imply a symbol: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public TypeList.Generic getTypeArguments() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A generic array type does not imply type arguments: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public String getTypeName() {
            String var1;
            if (this.getSort().isNonGeneric()) {
               var1 = this.asErasure().getTypeName();
            } else {
               var1 = this.toString();
            }

            return var1;
         }

         public TypeVariableSource getTypeVariableSource() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A generic array type does not imply a type variable source: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public TypeList.Generic getUpperBounds() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A generic array type does not imply upper type bounds: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         @CachedReturnPlugin.Enhance("hashCode")
         public int hashCode() {
            int var1;
            if (this.hashCode != 0) {
               var1 = 0;
            } else if (this.getSort().isNonGeneric()) {
               var1 = this.asErasure().hashCode();
            } else {
               var1 = this.getComponentType().hashCode();
            }

            if (var1 == 0) {
               var1 = this.hashCode;
            } else {
               this.hashCode = var1;
            }

            return var1;
         }

         public boolean isArray() {
            return true;
         }

         public boolean isPrimitive() {
            return false;
         }

         public boolean isRecord() {
            return false;
         }

         public Iterator<TypeDefinition> iterator() {
            return new TypeDefinition.SuperClassIterator(this);
         }

         public String toString() {
            String var1;
            if (this.getSort().isNonGeneric()) {
               var1 = this.asErasure().toString();
            } else {
               StringBuilder var2 = new StringBuilder();
               var2.append(this.getComponentType().getTypeName());
               var2.append("[]");
               var1 = var2.toString();
            }

            return var1;
         }

         public static class ForLoadedType extends OfGenericArray {
            private final AnnotationReader annotationReader;
            private final GenericArrayType genericArrayType;

            public ForLoadedType(GenericArrayType var1) {
               this(var1, TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE);
            }

            protected ForLoadedType(GenericArrayType var1, AnnotationReader var2) {
               this.genericArrayType = var1;
               this.annotationReader = var2;
            }

            @MaybeNull
            public Generic getComponentType() {
               return TypeDefinition.Sort.describe(this.genericArrayType.getGenericComponentType(), this.annotationReader.ofComponentType());
            }

            public AnnotationList getDeclaredAnnotations() {
               return this.annotationReader.asList();
            }

            public boolean represents(Type var1) {
               boolean var2;
               if (this.genericArrayType != var1 && !super.represents(var1)) {
                  var2 = false;
               } else {
                  var2 = true;
               }

               return var2;
            }
         }

         public static class Latent extends OfGenericArray {
            private final AnnotationSource annotationSource;
            private final Generic componentType;

            public Latent(Generic var1, AnnotationSource var2) {
               this.componentType = var1;
               this.annotationSource = var2;
            }

            public Generic getComponentType() {
               return this.componentType;
            }

            public AnnotationList getDeclaredAnnotations() {
               return this.annotationSource.getDeclaredAnnotations();
            }
         }
      }

      public abstract static class OfNonGenericType extends AbstractBase {
         private transient int hashCode;

         public <T> T accept(Visitor<T> var1) {
            return var1.onNonGenericType(this);
         }

         public boolean equals(@MaybeNull Object var1) {
            boolean var2;
            if (this != var1 && !this.asErasure().equals(var1)) {
               var2 = false;
            } else {
               var2 = true;
            }

            return var2;
         }

         public Generic findBindingOf(Generic var1) {
            StringBuilder var2 = new StringBuilder();
            var2.append("A non-generic type does not imply type arguments: ");
            var2.append(this);
            throw new IllegalStateException(var2.toString());
         }

         public String getActualName() {
            return this.asErasure().getActualName();
         }

         public FieldList<FieldDescription.InGenericShape> getDeclaredFields() {
            TypeDescription var1 = this.asErasure();
            FieldList var2 = var1.getDeclaredFields();
            Object var3;
            if (TypeDescription.AbstractBase.RAW_TYPES) {
               var3 = TypeDescription.Generic.Visitor.NoOp.INSTANCE;
            } else {
               var3 = new Visitor.ForRawType(var1);
            }

            return new FieldList.TypeSubstituting(this, var2, (Visitor)var3);
         }

         public MethodList<MethodDescription.InGenericShape> getDeclaredMethods() {
            TypeDescription var1 = this.asErasure();
            MethodList var2 = var1.getDeclaredMethods();
            Object var3;
            if (TypeDescription.AbstractBase.RAW_TYPES) {
               var3 = TypeDescription.Generic.Visitor.NoOp.INSTANCE;
            } else {
               var3 = new Visitor.ForRawType(var1);
            }

            return new MethodList.TypeSubstituting(this, var2, (Visitor)var3);
         }

         public TypeList.Generic getInterfaces() {
            TypeDescription var1 = this.asErasure();
            return (TypeList.Generic)(TypeDescription.AbstractBase.RAW_TYPES ? var1.getInterfaces() : new TypeList.ForDetachedTypes.WithResolvedErasure(var1.getInterfaces(), new Visitor.ForRawType(var1)));
         }

         public TypeList.Generic getLowerBounds() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A non-generic type does not imply lower type bounds: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public RecordComponentList<RecordComponentDescription.InGenericShape> getRecordComponents() {
            TypeDescription var1 = this.asErasure();
            RecordComponentList var2 = var1.getRecordComponents();
            Object var3;
            if (TypeDescription.AbstractBase.RAW_TYPES) {
               var3 = TypeDescription.Generic.Visitor.NoOp.INSTANCE;
            } else {
               var3 = new Visitor.ForRawType(var1);
            }

            return new RecordComponentList.TypeSubstituting(this, var2, (Visitor)var3);
         }

         public TypeDefinition.Sort getSort() {
            return TypeDefinition.Sort.NON_GENERIC;
         }

         public StackSize getStackSize() {
            return this.asErasure().getStackSize();
         }

         @MaybeNull
         public Generic getSuperClass() {
            TypeDescription var1 = this.asErasure();
            Generic var2 = var1.getSuperClass();
            if (TypeDescription.AbstractBase.RAW_TYPES) {
               return var2;
            } else {
               Object var3;
               if (var2 == null) {
                  var3 = TypeDescription.Generic.UNDEFINED;
               } else {
                  var3 = new LazyProjection.WithResolvedErasure(var2, new Visitor.ForRawType(var1), AnnotationSource.Empty.INSTANCE);
               }

               return (Generic)var3;
            }
         }

         public String getSymbol() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A non-generic type does not imply a symbol: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public TypeList.Generic getTypeArguments() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A non-generic type does not imply type arguments: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public String getTypeName() {
            return this.asErasure().getTypeName();
         }

         public TypeVariableSource getTypeVariableSource() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A non-generic type does not imply a type variable source: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public TypeList.Generic getUpperBounds() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A non-generic type does not imply upper type bounds: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         @CachedReturnPlugin.Enhance("hashCode")
         public int hashCode() {
            int var1;
            if (this.hashCode != 0) {
               var1 = 0;
            } else {
               var1 = this.asErasure().hashCode();
            }

            if (var1 == 0) {
               var1 = this.hashCode;
            } else {
               this.hashCode = var1;
            }

            return var1;
         }

         public boolean isArray() {
            return this.asErasure().isArray();
         }

         public boolean isPrimitive() {
            return this.asErasure().isPrimitive();
         }

         public boolean isRecord() {
            return this.asErasure().isRecord();
         }

         public Iterator<TypeDefinition> iterator() {
            return new TypeDefinition.SuperClassIterator(this);
         }

         public boolean represents(Type var1) {
            return this.asErasure().represents(var1);
         }

         public String toString() {
            return this.asErasure().toString();
         }

         public static class ForErasure extends OfNonGenericType {
            private final TypeDescription typeDescription;

            public ForErasure(TypeDescription var1) {
               this.typeDescription = var1;
            }

            public TypeDescription asErasure() {
               return this.typeDescription;
            }

            @MaybeNull
            public Generic getComponentType() {
               TypeDescription var1 = this.typeDescription.getComponentType();
               Generic var2;
               if (var1 == null) {
                  var2 = TypeDescription.Generic.UNDEFINED;
               } else {
                  var2 = var1.asGenericType();
               }

               return var2;
            }

            public AnnotationList getDeclaredAnnotations() {
               return new AnnotationList.Empty();
            }

            @MaybeNull
            public Generic getOwnerType() {
               TypeDescription var1 = this.typeDescription.getDeclaringType();
               Generic var2;
               if (var1 == null) {
                  var2 = TypeDescription.Generic.UNDEFINED;
               } else {
                  var2 = var1.asGenericType();
               }

               return var2;
            }
         }

         public static class ForLoadedType extends OfNonGenericType {
            private static final Map<Class<?>, Generic> TYPE_CACHE;
            private final AnnotationReader annotationReader;
            private final Class<?> type;

            static {
               HashMap var0 = new HashMap();
               TYPE_CACHE = var0;
               var0.put(TargetType.class, new ForLoadedType(TargetType.class));
               var0.put(Class.class, new ForLoadedType(Class.class));
               var0.put(Throwable.class, new ForLoadedType(Throwable.class));
               var0.put(Annotation.class, new ForLoadedType(Annotation.class));
               var0.put(Object.class, new ForLoadedType(Object.class));
               var0.put(String.class, new ForLoadedType(String.class));
               var0.put(Boolean.class, new ForLoadedType(Boolean.class));
               var0.put(Byte.class, new ForLoadedType(Byte.class));
               var0.put(Short.class, new ForLoadedType(Short.class));
               var0.put(Character.class, new ForLoadedType(Character.class));
               var0.put(Integer.class, new ForLoadedType(Integer.class));
               var0.put(Long.class, new ForLoadedType(Long.class));
               var0.put(Float.class, new ForLoadedType(Float.class));
               var0.put(Double.class, new ForLoadedType(Double.class));
               var0.put(Void.TYPE, new ForLoadedType(Void.TYPE));
               var0.put(Boolean.TYPE, new ForLoadedType(Boolean.TYPE));
               var0.put(Byte.TYPE, new ForLoadedType(Byte.TYPE));
               var0.put(Short.TYPE, new ForLoadedType(Short.TYPE));
               var0.put(Character.TYPE, new ForLoadedType(Character.TYPE));
               var0.put(Integer.TYPE, new ForLoadedType(Integer.TYPE));
               var0.put(Long.TYPE, new ForLoadedType(Long.TYPE));
               var0.put(Float.TYPE, new ForLoadedType(Float.TYPE));
               var0.put(Double.TYPE, new ForLoadedType(Double.TYPE));
            }

            public ForLoadedType(Class<?> var1) {
               this(var1, TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE);
            }

            protected ForLoadedType(Class<?> var1, AnnotationReader var2) {
               this.type = var1;
               this.annotationReader = var2;
            }

            public static Generic of(Class<?> var0) {
               Generic var2 = (Generic)TYPE_CACHE.get(var0);
               Object var1 = var2;
               if (var2 == null) {
                  var1 = new ForLoadedType(var0);
               }

               return (Generic)var1;
            }

            public TypeDescription asErasure() {
               return TypeDescription.ForLoadedType.of(this.type);
            }

            @MaybeNull
            public Generic getComponentType() {
               Class var1 = this.type.getComponentType();
               Object var2;
               if (var1 == null) {
                  var2 = TypeDescription.Generic.UNDEFINED;
               } else {
                  var2 = new ForLoadedType(var1, this.annotationReader.ofComponentType());
               }

               return (Generic)var2;
            }

            public AnnotationList getDeclaredAnnotations() {
               return this.annotationReader.asList();
            }

            @MaybeNull
            public Generic getOwnerType() {
               Class var1 = this.type.getDeclaringClass();
               Object var2;
               if (var1 == null) {
                  var2 = TypeDescription.Generic.UNDEFINED;
               } else {
                  var2 = new ForLoadedType(var1, this.annotationReader.ofOuterClass());
               }

               return (Generic)var2;
            }

            public boolean represents(Type var1) {
               boolean var2;
               if (this.type != var1 && !super.represents(var1)) {
                  var2 = false;
               } else {
                  var2 = true;
               }

               return var2;
            }
         }

         public static class ForReifiedErasure extends OfNonGenericType {
            private final TypeDescription typeDescription;

            protected ForReifiedErasure(TypeDescription var1) {
               this.typeDescription = var1;
            }

            protected static Generic of(TypeDescription var0) {
               Object var1;
               if (var0.isGenerified()) {
                  var1 = new ForReifiedErasure(var0);
               } else {
                  var1 = new ForErasure(var0);
               }

               return (Generic)var1;
            }

            public TypeDescription asErasure() {
               return this.typeDescription;
            }

            @MaybeNull
            public Generic getComponentType() {
               TypeDescription var1 = this.typeDescription.getComponentType();
               Generic var2;
               if (var1 == null) {
                  var2 = TypeDescription.Generic.UNDEFINED;
               } else {
                  var2 = of(var1);
               }

               return var2;
            }

            public AnnotationList getDeclaredAnnotations() {
               return new AnnotationList.Empty();
            }

            public FieldList<FieldDescription.InGenericShape> getDeclaredFields() {
               return new FieldList.TypeSubstituting(this, this.typeDescription.getDeclaredFields(), TypeDescription.Generic.Visitor.TypeErasing.INSTANCE);
            }

            public MethodList<MethodDescription.InGenericShape> getDeclaredMethods() {
               return new MethodList.TypeSubstituting(this, this.typeDescription.getDeclaredMethods(), TypeDescription.Generic.Visitor.TypeErasing.INSTANCE);
            }

            public TypeList.Generic getInterfaces() {
               return new TypeList.ForDetachedTypes.WithResolvedErasure(this.typeDescription.getInterfaces(), TypeDescription.Generic.Visitor.Reifying.INHERITING);
            }

            @MaybeNull
            public Generic getOwnerType() {
               TypeDescription var1 = this.typeDescription.getDeclaringType();
               Generic var2;
               if (var1 == null) {
                  var2 = TypeDescription.Generic.UNDEFINED;
               } else {
                  var2 = of(var1);
               }

               return var2;
            }

            @MaybeNull
            public Generic getSuperClass() {
               Generic var1 = this.typeDescription.getSuperClass();
               Object var2;
               if (var1 == null) {
                  var2 = TypeDescription.Generic.UNDEFINED;
               } else {
                  var2 = new LazyProjection.WithResolvedErasure(var1, TypeDescription.Generic.Visitor.Reifying.INHERITING);
               }

               return (Generic)var2;
            }
         }

         public static class Latent extends OfNonGenericType {
            private final AnnotationSource annotationSource;
            @MaybeNull
            private final Generic declaringType;
            private final TypeDescription typeDescription;

            public Latent(TypeDescription var1, AnnotationSource var2) {
               this(var1, var1.getDeclaringType(), var2);
            }

            protected Latent(TypeDescription var1, @MaybeNull Generic var2, AnnotationSource var3) {
               this.typeDescription = var1;
               this.declaringType = var2;
               this.annotationSource = var3;
            }

            private Latent(TypeDescription var1, @MaybeNull TypeDescription var2, AnnotationSource var3) {
               Generic var4;
               if (var2 == null) {
                  var4 = TypeDescription.Generic.UNDEFINED;
               } else {
                  var4 = var2.asGenericType();
               }

               this(var1, var4, var3);
            }

            public TypeDescription asErasure() {
               return this.typeDescription;
            }

            @MaybeNull
            public Generic getComponentType() {
               TypeDescription var1 = this.typeDescription.getComponentType();
               Generic var2;
               if (var1 == null) {
                  var2 = TypeDescription.Generic.UNDEFINED;
               } else {
                  var2 = var1.asGenericType();
               }

               return var2;
            }

            public AnnotationList getDeclaredAnnotations() {
               return this.annotationSource.getDeclaredAnnotations();
            }

            @MaybeNull
            public Generic getOwnerType() {
               return this.declaringType;
            }
         }
      }

      public abstract static class OfParameterizedType extends AbstractBase {
         private transient int hashCode;

         public <T> T accept(Visitor<T> var1) {
            return var1.onParameterizedType(this);
         }

         public boolean equals(@MaybeNull Object var1) {
            boolean var2 = true;
            if (this == var1) {
               return true;
            } else if (!(var1 instanceof Generic)) {
               return false;
            } else {
               Generic var5 = (Generic)var1;
               if (!var5.getSort().isParameterized()) {
                  return false;
               } else {
                  Generic var3 = this.getOwnerType();
                  Generic var4 = var5.getOwnerType();
                  if (!this.asErasure().equals(var5.asErasure()) || var3 == null && var4 != null || var3 != null && !var3.equals(var4) || !this.getTypeArguments().equals(var5.getTypeArguments())) {
                     var2 = false;
                  }

                  return var2;
               }
            }
         }

         @MaybeNull
         public Generic findBindingOf(Generic var1) {
            Object var3 = this;

            Generic var6;
            do {
               TypeList.Generic var4 = ((Generic)var3).getTypeArguments();
               TypeList.Generic var5 = ((Generic)var3).asErasure().getTypeVariables();

               for(int var2 = 0; var2 < Math.min(var4.size(), var5.size()); ++var2) {
                  if (var1.equals(var5.get(var2))) {
                     return (Generic)var4.get(var2);
                  }
               }

               var6 = ((Generic)var3).getOwnerType();
               if (var6 == null) {
                  break;
               }

               var3 = var6;
            } while(var6.getSort().isParameterized());

            return TypeDescription.Generic.UNDEFINED;
         }

         public String getActualName() {
            return this.toString();
         }

         public Generic getComponentType() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A parameterized type does not imply a component type: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public FieldList<FieldDescription.InGenericShape> getDeclaredFields() {
            return new FieldList.TypeSubstituting(this, this.asErasure().getDeclaredFields(), new Visitor.Substitutor.ForTypeVariableBinding(this));
         }

         public MethodList<MethodDescription.InGenericShape> getDeclaredMethods() {
            return new MethodList.TypeSubstituting(this, this.asErasure().getDeclaredMethods(), new Visitor.Substitutor.ForTypeVariableBinding(this));
         }

         public TypeList.Generic getInterfaces() {
            return new TypeList.ForDetachedTypes.WithResolvedErasure(this.asErasure().getInterfaces(), new Visitor.Substitutor.ForTypeVariableBinding(this));
         }

         public TypeList.Generic getLowerBounds() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A parameterized type does not imply lower bounds: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public RecordComponentList<RecordComponentDescription.InGenericShape> getRecordComponents() {
            return new RecordComponentList.TypeSubstituting(this, this.asErasure().getRecordComponents(), new Visitor.Substitutor.ForTypeVariableBinding(this));
         }

         public TypeDefinition.Sort getSort() {
            return TypeDefinition.Sort.PARAMETERIZED;
         }

         public StackSize getStackSize() {
            return StackSize.SINGLE;
         }

         @MaybeNull
         public Generic getSuperClass() {
            Generic var1 = this.asErasure().getSuperClass();
            Object var2;
            if (var1 == null) {
               var2 = TypeDescription.Generic.UNDEFINED;
            } else {
               var2 = new LazyProjection.WithResolvedErasure(var1, new Visitor.Substitutor.ForTypeVariableBinding(this));
            }

            return (Generic)var2;
         }

         public String getSymbol() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A parameterized type does not imply a symbol: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public String getTypeName() {
            return this.toString();
         }

         public TypeVariableSource getTypeVariableSource() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A parameterized type does not imply a type variable source: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public TypeList.Generic getUpperBounds() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A parameterized type does not imply upper bounds: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         @CachedReturnPlugin.Enhance("hashCode")
         public int hashCode() {
            int var1;
            if (this.hashCode != 0) {
               var1 = 0;
            } else {
               var1 = 1;

               for(Iterator var3 = this.getTypeArguments().iterator(); var3.hasNext(); var1 = var1 * 31 + ((Generic)var3.next()).hashCode()) {
               }

               Generic var4 = this.getOwnerType();
               int var2;
               if (var4 == null) {
                  var2 = this.asErasure().hashCode();
               } else {
                  var2 = var4.hashCode();
               }

               var1 ^= var2;
            }

            if (var1 == 0) {
               var1 = this.hashCode;
            } else {
               this.hashCode = var1;
            }

            return var1;
         }

         public boolean isArray() {
            return false;
         }

         public boolean isPrimitive() {
            return false;
         }

         public boolean isRecord() {
            return this.asErasure().isRecord();
         }

         public Iterator<TypeDefinition> iterator() {
            return new TypeDefinition.SuperClassIterator(this);
         }

         public boolean represents(Type var1) {
            return this.equals(TypeDefinition.Sort.describe(var1));
         }

         public String toString() {
            StringBuilder var2 = new StringBuilder();
            TypeDescription.Generic.OfParameterizedType.RenderingDelegate.CURRENT.apply(var2, this.asErasure(), this.getOwnerType());
            TypeList.Generic var3 = this.getTypeArguments();
            if (!var3.isEmpty()) {
               var2.append('<');
               boolean var1 = false;

               for(Iterator var5 = var3.iterator(); var5.hasNext(); var1 = true) {
                  Generic var4 = (Generic)var5.next();
                  if (var1) {
                     var2.append(", ");
                  }

                  var2.append(var4.getTypeName());
               }

               var2.append('>');
            }

            return var2.toString();
         }

         public static class ForGenerifiedErasure extends OfParameterizedType {
            private final TypeDescription typeDescription;

            protected ForGenerifiedErasure(TypeDescription var1) {
               this.typeDescription = var1;
            }

            public static Generic of(TypeDescription var0) {
               Object var1;
               if (var0.isGenerified()) {
                  var1 = new ForGenerifiedErasure(var0);
               } else {
                  var1 = new OfNonGenericType.ForErasure(var0);
               }

               return (Generic)var1;
            }

            public TypeDescription asErasure() {
               return this.typeDescription;
            }

            public AnnotationList getDeclaredAnnotations() {
               return new AnnotationList.Empty();
            }

            @MaybeNull
            public Generic getOwnerType() {
               TypeDescription var1 = this.typeDescription.getDeclaringType();
               Generic var2;
               if (var1 == null) {
                  var2 = TypeDescription.Generic.UNDEFINED;
               } else {
                  var2 = of(var1);
               }

               return var2;
            }

            public TypeList.Generic getTypeArguments() {
               return new TypeList.ForDetachedTypes(this.typeDescription.getTypeVariables(), TypeDescription.Generic.Visitor.AnnotationStripper.INSTANCE);
            }
         }

         public static class ForLoadedType extends OfParameterizedType {
            private final AnnotationReader annotationReader;
            private final ParameterizedType parameterizedType;

            public ForLoadedType(ParameterizedType var1) {
               this(var1, TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE);
            }

            protected ForLoadedType(ParameterizedType var1, AnnotationReader var2) {
               this.parameterizedType = var1;
               this.annotationReader = var2;
            }

            public TypeDescription asErasure() {
               return TypeDescription.ForLoadedType.of((Class)this.parameterizedType.getRawType());
            }

            public AnnotationList getDeclaredAnnotations() {
               return this.annotationReader.asList();
            }

            @MaybeNull
            public Generic getOwnerType() {
               Type var1 = this.parameterizedType.getOwnerType();
               Generic var2;
               if (var1 == null) {
                  var2 = TypeDescription.Generic.UNDEFINED;
               } else {
                  var2 = TypeDefinition.Sort.describe(var1, this.annotationReader.ofOwnerType());
               }

               return var2;
            }

            public TypeList.Generic getTypeArguments() {
               return new ParameterArgumentTypeList(this.parameterizedType.getActualTypeArguments(), this.annotationReader);
            }

            public boolean represents(Type var1) {
               boolean var2;
               if (this.parameterizedType != var1 && !super.represents(var1)) {
                  var2 = false;
               } else {
                  var2 = true;
               }

               return var2;
            }

            protected static class ParameterArgumentTypeList extends TypeList.AbstractBase {
               private final AnnotationReader annotationReader;
               private final Type[] argumentType;

               protected ParameterArgumentTypeList(Type[] var1, AnnotationReader var2) {
                  this.argumentType = var1;
                  this.annotationReader = var2;
               }

               public Generic get(int var1) {
                  return TypeDefinition.Sort.describe(this.argumentType[var1], this.annotationReader.ofTypeArgument(var1));
               }

               public int size() {
                  return this.argumentType.length;
               }
            }
         }

         public static class ForReifiedType extends OfParameterizedType {
            private final Generic parameterizedType;

            protected ForReifiedType(Generic var1) {
               this.parameterizedType = var1;
            }

            public TypeDescription asErasure() {
               return this.parameterizedType.asErasure();
            }

            public AnnotationList getDeclaredAnnotations() {
               return new AnnotationList.Empty();
            }

            public FieldList<FieldDescription.InGenericShape> getDeclaredFields() {
               return new FieldList.TypeSubstituting(this, super.getDeclaredFields(), TypeDescription.Generic.Visitor.TypeErasing.INSTANCE);
            }

            public MethodList<MethodDescription.InGenericShape> getDeclaredMethods() {
               return new MethodList.TypeSubstituting(this, super.getDeclaredMethods(), TypeDescription.Generic.Visitor.TypeErasing.INSTANCE);
            }

            public TypeList.Generic getInterfaces() {
               return new TypeList.ForDetachedTypes.WithResolvedErasure(super.getInterfaces(), TypeDescription.Generic.Visitor.Reifying.INHERITING);
            }

            @MaybeNull
            public Generic getOwnerType() {
               Generic var1 = this.parameterizedType.getOwnerType();
               if (var1 == null) {
                  var1 = TypeDescription.Generic.UNDEFINED;
               } else {
                  var1 = (Generic)var1.accept(TypeDescription.Generic.Visitor.Reifying.INHERITING);
               }

               return var1;
            }

            @MaybeNull
            public Generic getSuperClass() {
               Generic var1 = super.getSuperClass();
               Object var2;
               if (var1 == null) {
                  var2 = TypeDescription.Generic.UNDEFINED;
               } else {
                  var2 = new LazyProjection.WithResolvedErasure(var1, TypeDescription.Generic.Visitor.Reifying.INHERITING);
               }

               return (Generic)var2;
            }

            public TypeList.Generic getTypeArguments() {
               return new TypeList.ForDetachedTypes(this.parameterizedType.getTypeArguments(), TypeDescription.Generic.Visitor.TypeErasing.INSTANCE);
            }
         }

         public static class Latent extends OfParameterizedType {
            private final AnnotationSource annotationSource;
            @MaybeNull
            private final Generic ownerType;
            private final List<? extends Generic> parameters;
            private final TypeDescription rawType;

            public Latent(TypeDescription var1, @MaybeNull Generic var2, List<? extends Generic> var3, AnnotationSource var4) {
               this.rawType = var1;
               this.ownerType = var2;
               this.parameters = var3;
               this.annotationSource = var4;
            }

            public TypeDescription asErasure() {
               return this.rawType;
            }

            public AnnotationList getDeclaredAnnotations() {
               return this.annotationSource.getDeclaredAnnotations();
            }

            @MaybeNull
            public Generic getOwnerType() {
               return this.ownerType;
            }

            public TypeList.Generic getTypeArguments() {
               return new TypeList.Explicit(this.parameters);
            }
         }

         protected static enum RenderingDelegate {
            private static final RenderingDelegate[] $VALUES;
            protected static final RenderingDelegate CURRENT;
            FOR_JAVA_8_CAPABLE_VM,
            FOR_LEGACY_VM;

            static {
               RenderingDelegate var0 = new RenderingDelegate("FOR_LEGACY_VM", 0) {
                  protected void apply(StringBuilder var1, TypeDescription var2, @MaybeNull Generic var3) {
                     if (var3 != null) {
                        var1.append(var3.getTypeName());
                        var1.append('.');
                        String var4;
                        if (var3.getSort().isParameterized()) {
                           var4 = var2.getSimpleName();
                        } else {
                           var4 = var2.getName();
                        }

                        var1.append(var4);
                     } else {
                        var1.append(var2.getName());
                     }

                  }
               };
               FOR_LEGACY_VM = var0;
               RenderingDelegate var1 = new RenderingDelegate("FOR_JAVA_8_CAPABLE_VM", 1) {
                  protected void apply(StringBuilder var1, TypeDescription var2, @MaybeNull Generic var3) {
                     if (var3 != null) {
                        var1.append(var3.getTypeName());
                        var1.append('$');
                        if (var3.getSort().isParameterized()) {
                           String var4 = var2.getName();
                           StringBuilder var5 = new StringBuilder();
                           var5.append(var3.asErasure().getName());
                           var5.append("$");
                           var1.append(var4.replace(var5.toString(), ""));
                        } else {
                           var1.append(var2.getSimpleName());
                        }
                     } else {
                        var1.append(var2.getName());
                     }

                  }
               };
               FOR_JAVA_8_CAPABLE_VM = var1;
               $VALUES = new RenderingDelegate[]{var0, var1};
               if (ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5).isAtLeast(ClassFileVersion.JAVA_V8)) {
                  var0 = var1;
               }

               CURRENT = var0;
            }

            private RenderingDelegate() {
            }

            // $FF: synthetic method
            RenderingDelegate(Object var3) {
               this();
            }

            protected abstract void apply(StringBuilder var1, TypeDescription var2, @MaybeNull Generic var3);
         }
      }

      public abstract static class OfTypeVariable extends AbstractBase {
         private transient int hashCode;

         public <T> T accept(Visitor<T> var1) {
            return var1.onTypeVariable(this);
         }

         public TypeDescription asErasure() {
            TypeList.Generic var1 = this.getUpperBounds();
            TypeDescription var2;
            if (var1.isEmpty()) {
               var2 = TypeDescription.ForLoadedType.of(Object.class);
            } else {
               var2 = ((Generic)var1.get(0)).asErasure();
            }

            return var2;
         }

         public boolean equals(@MaybeNull Object var1) {
            boolean var2 = true;
            if (this == var1) {
               return true;
            } else if (!(var1 instanceof Generic)) {
               return false;
            } else {
               Generic var3 = (Generic)var1;
               if (!var3.getSort().isTypeVariable() || !this.getSymbol().equals(var3.getSymbol()) || !this.getTypeVariableSource().equals(var3.getTypeVariableSource())) {
                  var2 = false;
               }

               return var2;
            }
         }

         public Generic findBindingOf(Generic var1) {
            StringBuilder var2 = new StringBuilder();
            var2.append("A type variable does not imply type arguments: ");
            var2.append(this);
            throw new IllegalStateException(var2.toString());
         }

         public String getActualName() {
            return this.getSymbol();
         }

         public Generic getComponentType() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A type variable does not imply a component type: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public FieldList<FieldDescription.InGenericShape> getDeclaredFields() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A type variable does not imply field definitions: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public MethodList<MethodDescription.InGenericShape> getDeclaredMethods() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A type variable does not imply method definitions: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public TypeList.Generic getInterfaces() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A type variable does not imply an interface type definition: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public TypeList.Generic getLowerBounds() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A type variable does not imply lower bounds: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public Generic getOwnerType() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A type variable does not imply an owner type: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public RecordComponentList<RecordComponentDescription.InGenericShape> getRecordComponents() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A type variable does not imply record component definitions: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public TypeDefinition.Sort getSort() {
            return TypeDefinition.Sort.VARIABLE;
         }

         public StackSize getStackSize() {
            return StackSize.SINGLE;
         }

         @MaybeNull
         public Generic getSuperClass() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A type variable does not imply a super type definition: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public TypeList.Generic getTypeArguments() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A type variable does not imply type arguments: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public String getTypeName() {
            return this.toString();
         }

         @CachedReturnPlugin.Enhance("hashCode")
         public int hashCode() {
            int var1;
            if (this.hashCode != 0) {
               var1 = 0;
            } else {
               var1 = this.getTypeVariableSource().hashCode() ^ this.getSymbol().hashCode();
            }

            if (var1 == 0) {
               var1 = this.hashCode;
            } else {
               this.hashCode = var1;
            }

            return var1;
         }

         public boolean isArray() {
            return false;
         }

         public boolean isPrimitive() {
            return false;
         }

         public boolean isRecord() {
            return false;
         }

         public Iterator<TypeDefinition> iterator() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A type variable does not imply a super type definition: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public boolean represents(Type var1) {
            return this.equals(TypeDefinition.Sort.describe(var1));
         }

         public String toString() {
            return this.getSymbol();
         }

         public static class ForLoadedType extends OfTypeVariable {
            private final AnnotationReader annotationReader;
            private final TypeVariable<?> typeVariable;

            public ForLoadedType(TypeVariable<?> var1) {
               this(var1, TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE);
            }

            protected ForLoadedType(TypeVariable<?> var1, AnnotationReader var2) {
               this.typeVariable = var1;
               this.annotationReader = var2;
            }

            public AnnotationList getDeclaredAnnotations() {
               return this.annotationReader.asList();
            }

            public String getSymbol() {
               return this.typeVariable.getName();
            }

            public TypeVariableSource getTypeVariableSource() {
               GenericDeclaration var2 = this.typeVariable.getGenericDeclaration();
               if (var2 instanceof Class) {
                  return TypeDescription.ForLoadedType.of((Class)var2);
               } else if (var2 instanceof Method) {
                  return new MethodDescription.ForLoadedMethod((Method)var2);
               } else if (var2 instanceof Constructor) {
                  return new MethodDescription.ForLoadedConstructor((Constructor)var2);
               } else {
                  StringBuilder var1 = new StringBuilder();
                  var1.append("Unknown declaration: ");
                  var1.append(var2);
                  throw new IllegalStateException(var1.toString());
               }
            }

            public TypeList.Generic getUpperBounds() {
               return new TypeVariableBoundList(this.typeVariable.getBounds(), this.annotationReader);
            }

            public boolean represents(Type var1) {
               boolean var2;
               if (this.typeVariable != var1 && !super.represents(var1)) {
                  var2 = false;
               } else {
                  var2 = true;
               }

               return var2;
            }

            protected static class TypeVariableBoundList extends TypeList.AbstractBase {
               private final AnnotationReader annotationReader;
               private final Type[] bound;

               protected TypeVariableBoundList(Type[] var1, AnnotationReader var2) {
                  this.bound = var1;
                  this.annotationReader = var2;
               }

               public Generic get(int var1) {
                  return TypeDefinition.Sort.describe(this.bound[var1], this.annotationReader.ofTypeVariableBoundType(var1));
               }

               public int size() {
                  return this.bound.length;
               }
            }
         }

         public static class Symbolic extends AbstractBase {
            private final AnnotationSource annotationSource;
            private final String symbol;

            public Symbolic(String var1, AnnotationSource var2) {
               this.symbol = var1;
               this.annotationSource = var2;
            }

            public <T> T accept(Visitor<T> var1) {
               return var1.onTypeVariable(this);
            }

            public TypeDescription asErasure() {
               StringBuilder var1 = new StringBuilder();
               var1.append("A symbolic type variable does not imply an erasure: ");
               var1.append(this);
               throw new IllegalStateException(var1.toString());
            }

            public boolean equals(@MaybeNull Object var1) {
               boolean var2 = true;
               if (this == var1) {
                  return true;
               } else if (!(var1 instanceof Generic)) {
                  return false;
               } else {
                  Generic var3 = (Generic)var1;
                  if (!var3.getSort().isTypeVariable() || !this.getSymbol().equals(var3.getSymbol())) {
                     var2 = false;
                  }

                  return var2;
               }
            }

            public Generic findBindingOf(Generic var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("A symbolic type variable does not imply type arguments: ");
               var2.append(this);
               throw new IllegalStateException(var2.toString());
            }

            public String getActualName() {
               return this.getSymbol();
            }

            public Generic getComponentType() {
               StringBuilder var1 = new StringBuilder();
               var1.append("A symbolic type variable does not imply a component type: ");
               var1.append(this);
               throw new IllegalStateException(var1.toString());
            }

            public AnnotationList getDeclaredAnnotations() {
               return this.annotationSource.getDeclaredAnnotations();
            }

            public FieldList<FieldDescription.InGenericShape> getDeclaredFields() {
               StringBuilder var1 = new StringBuilder();
               var1.append("A symbolic type variable does not imply field definitions: ");
               var1.append(this);
               throw new IllegalStateException(var1.toString());
            }

            public MethodList<MethodDescription.InGenericShape> getDeclaredMethods() {
               StringBuilder var1 = new StringBuilder();
               var1.append("A symbolic type variable does not imply method definitions: ");
               var1.append(this);
               throw new IllegalStateException(var1.toString());
            }

            public TypeList.Generic getInterfaces() {
               StringBuilder var1 = new StringBuilder();
               var1.append("A symbolic type variable does not imply an interface type definition: ");
               var1.append(this);
               throw new IllegalStateException(var1.toString());
            }

            public TypeList.Generic getLowerBounds() {
               StringBuilder var1 = new StringBuilder();
               var1.append("A symbolic type variable does not imply lower bounds: ");
               var1.append(this);
               throw new IllegalStateException(var1.toString());
            }

            public Generic getOwnerType() {
               StringBuilder var1 = new StringBuilder();
               var1.append("A symbolic type variable does not imply an owner type: ");
               var1.append(this);
               throw new IllegalStateException(var1.toString());
            }

            public RecordComponentList<RecordComponentDescription.InGenericShape> getRecordComponents() {
               StringBuilder var1 = new StringBuilder();
               var1.append("A symbolic type variable does not imply record component definitions: ");
               var1.append(this);
               throw new IllegalStateException(var1.toString());
            }

            public TypeDefinition.Sort getSort() {
               return TypeDefinition.Sort.VARIABLE_SYMBOLIC;
            }

            public StackSize getStackSize() {
               return StackSize.SINGLE;
            }

            @MaybeNull
            public Generic getSuperClass() {
               StringBuilder var1 = new StringBuilder();
               var1.append("A symbolic type variable does not imply a super type definition: ");
               var1.append(this);
               throw new IllegalStateException(var1.toString());
            }

            public String getSymbol() {
               return this.symbol;
            }

            public TypeList.Generic getTypeArguments() {
               StringBuilder var1 = new StringBuilder();
               var1.append("A symbolic type variable does not imply type arguments: ");
               var1.append(this);
               throw new IllegalStateException(var1.toString());
            }

            public String getTypeName() {
               return this.toString();
            }

            public TypeVariableSource getTypeVariableSource() {
               StringBuilder var1 = new StringBuilder();
               var1.append("A symbolic type variable does not imply a variable source: ");
               var1.append(this);
               throw new IllegalStateException(var1.toString());
            }

            public TypeList.Generic getUpperBounds() {
               StringBuilder var1 = new StringBuilder();
               var1.append("A symbolic type variable does not imply an upper type bound: ");
               var1.append(this);
               throw new IllegalStateException(var1.toString());
            }

            public int hashCode() {
               return this.symbol.hashCode();
            }

            public boolean isArray() {
               return false;
            }

            public boolean isPrimitive() {
               return false;
            }

            public boolean isRecord() {
               return false;
            }

            public Iterator<TypeDefinition> iterator() {
               StringBuilder var1 = new StringBuilder();
               var1.append("A symbolic type variable does not imply a super type definition: ");
               var1.append(this);
               throw new IllegalStateException(var1.toString());
            }

            public boolean represents(Type var1) {
               Objects.requireNonNull(var1);
               return false;
            }

            public String toString() {
               return this.getSymbol();
            }
         }

         public static class WithAnnotationOverlay extends OfTypeVariable {
            private final AnnotationSource annotationSource;
            private final Generic typeVariable;

            public WithAnnotationOverlay(Generic var1, AnnotationSource var2) {
               this.typeVariable = var1;
               this.annotationSource = var2;
            }

            public AnnotationList getDeclaredAnnotations() {
               return this.annotationSource.getDeclaredAnnotations();
            }

            public String getSymbol() {
               return this.typeVariable.getSymbol();
            }

            public TypeVariableSource getTypeVariableSource() {
               return this.typeVariable.getTypeVariableSource();
            }

            public TypeList.Generic getUpperBounds() {
               return this.typeVariable.getUpperBounds();
            }
         }
      }

      public abstract static class OfWildcardType extends AbstractBase {
         public static final String SYMBOL = "?";
         private transient int hashCode;

         public <T> T accept(Visitor<T> var1) {
            return var1.onWildcard(this);
         }

         public TypeDescription asErasure() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A wildcard does not represent an erasable type: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public boolean equals(@MaybeNull Object var1) {
            boolean var2 = true;
            if (this == var1) {
               return true;
            } else if (!(var1 instanceof Generic)) {
               return false;
            } else {
               Generic var3 = (Generic)var1;
               if (!var3.getSort().isWildcard() || !this.getUpperBounds().equals(var3.getUpperBounds()) || !this.getLowerBounds().equals(var3.getLowerBounds())) {
                  var2 = false;
               }

               return var2;
            }
         }

         public Generic findBindingOf(Generic var1) {
            StringBuilder var2 = new StringBuilder();
            var2.append("A wildcard does not imply type arguments: ");
            var2.append(this);
            throw new IllegalStateException(var2.toString());
         }

         public String getActualName() {
            return this.toString();
         }

         public Generic getComponentType() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A wildcard does not imply a component type: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public FieldList<FieldDescription.InGenericShape> getDeclaredFields() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A wildcard does not imply field definitions: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public MethodList<MethodDescription.InGenericShape> getDeclaredMethods() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A wildcard does not imply method definitions: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public TypeList.Generic getInterfaces() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A wildcard does not imply an interface type definition: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public Generic getOwnerType() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A wildcard does not imply an owner type: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public RecordComponentList<RecordComponentDescription.InGenericShape> getRecordComponents() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A wildcard does not imply record component definitions: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public TypeDefinition.Sort getSort() {
            return TypeDefinition.Sort.WILDCARD;
         }

         public StackSize getStackSize() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A wildcard does not imply an operand stack size: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         @MaybeNull
         public Generic getSuperClass() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A wildcard does not imply a super type definition: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public String getSymbol() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A wildcard does not imply a symbol: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public TypeList.Generic getTypeArguments() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A wildcard does not imply type arguments: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public String getTypeName() {
            return this.toString();
         }

         public TypeVariableSource getTypeVariableSource() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A wildcard does not imply a type variable source: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         @CachedReturnPlugin.Enhance("hashCode")
         public int hashCode() {
            int var1;
            if (this.hashCode != 0) {
               var1 = 0;
            } else {
               Iterator var3 = this.getLowerBounds().iterator();
               int var2 = 1;

               for(var1 = 1; var3.hasNext(); var1 = var1 * 31 + ((Generic)var3.next()).hashCode()) {
               }

               for(var3 = this.getUpperBounds().iterator(); var3.hasNext(); var2 = var2 * 31 + ((Generic)var3.next()).hashCode()) {
               }

               var1 ^= var2;
            }

            if (var1 == 0) {
               var1 = this.hashCode;
            } else {
               this.hashCode = var1;
            }

            return var1;
         }

         public boolean isArray() {
            return false;
         }

         public boolean isPrimitive() {
            return false;
         }

         public boolean isRecord() {
            return false;
         }

         public Iterator<TypeDefinition> iterator() {
            StringBuilder var1 = new StringBuilder();
            var1.append("A wildcard does not imply a super type definition: ");
            var1.append(this);
            throw new IllegalStateException(var1.toString());
         }

         public boolean represents(Type var1) {
            return this.equals(TypeDefinition.Sort.describe(var1));
         }

         public String toString() {
            StringBuilder var2 = new StringBuilder("?");
            TypeList.Generic var1 = this.getLowerBounds();
            if (!var1.isEmpty()) {
               var2.append(" super ");
            } else {
               var1 = this.getUpperBounds();
               if (((Generic)var1.getOnly()).equals(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class))) {
                  return "?";
               }

               var2.append(" extends ");
            }

            var2.append(((Generic)var1.getOnly()).getTypeName());
            return var2.toString();
         }

         public static class ForLoadedType extends OfWildcardType {
            private final AnnotationReader annotationReader;
            private final WildcardType wildcardType;

            public ForLoadedType(WildcardType var1) {
               this(var1, TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE);
            }

            protected ForLoadedType(WildcardType var1, AnnotationReader var2) {
               this.wildcardType = var1;
               this.annotationReader = var2;
            }

            public AnnotationList getDeclaredAnnotations() {
               return this.annotationReader.asList();
            }

            public TypeList.Generic getLowerBounds() {
               return new WildcardLowerBoundTypeList(this.wildcardType.getLowerBounds(), this.annotationReader);
            }

            public TypeList.Generic getUpperBounds() {
               return new WildcardUpperBoundTypeList(this.wildcardType.getUpperBounds(), this.annotationReader);
            }

            public boolean represents(Type var1) {
               boolean var2;
               if (this.wildcardType != var1 && !super.represents(var1)) {
                  var2 = false;
               } else {
                  var2 = true;
               }

               return var2;
            }

            protected static class WildcardLowerBoundTypeList extends TypeList.AbstractBase {
               private final AnnotationReader annotationReader;
               private final Type[] lowerBound;

               protected WildcardLowerBoundTypeList(Type[] var1, AnnotationReader var2) {
                  this.lowerBound = var1;
                  this.annotationReader = var2;
               }

               public Generic get(int var1) {
                  return TypeDefinition.Sort.describe(this.lowerBound[var1], this.annotationReader.ofWildcardLowerBoundType(var1));
               }

               public int size() {
                  return this.lowerBound.length;
               }
            }

            protected static class WildcardUpperBoundTypeList extends TypeList.AbstractBase {
               private final AnnotationReader annotationReader;
               private final Type[] upperBound;

               protected WildcardUpperBoundTypeList(Type[] var1, AnnotationReader var2) {
                  this.upperBound = var1;
                  this.annotationReader = var2;
               }

               public Generic get(int var1) {
                  return TypeDefinition.Sort.describe(this.upperBound[var1], this.annotationReader.ofWildcardUpperBoundType(var1));
               }

               public int size() {
                  return this.upperBound.length;
               }
            }
         }

         public static class Latent extends OfWildcardType {
            private final AnnotationSource annotationSource;
            private final List<? extends Generic> lowerBounds;
            private final List<? extends Generic> upperBounds;

            protected Latent(List<? extends Generic> var1, List<? extends Generic> var2, AnnotationSource var3) {
               this.upperBounds = var1;
               this.lowerBounds = var2;
               this.annotationSource = var3;
            }

            public static Generic boundedAbove(Generic var0, AnnotationSource var1) {
               return new Latent(Collections.singletonList(var0), Collections.emptyList(), var1);
            }

            public static Generic boundedBelow(Generic var0, AnnotationSource var1) {
               return new Latent(Collections.singletonList(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class)), Collections.singletonList(var0), var1);
            }

            public static Generic unbounded(AnnotationSource var0) {
               return new Latent(Collections.singletonList(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class)), Collections.emptyList(), var0);
            }

            public AnnotationList getDeclaredAnnotations() {
               return this.annotationSource.getDeclaredAnnotations();
            }

            public TypeList.Generic getLowerBounds() {
               return new TypeList.Explicit(this.lowerBounds);
            }

            public TypeList.Generic getUpperBounds() {
               return new TypeList.Explicit(this.upperBounds);
            }
         }
      }

      public interface Visitor<T> {
         T onGenericArray(Generic var1);

         T onNonGenericType(Generic var1);

         T onParameterizedType(Generic var1);

         T onTypeVariable(Generic var1);

         T onWildcard(Generic var1);

         public static enum AnnotationStripper implements Visitor<Generic> {
            private static final AnnotationStripper[] $VALUES;
            INSTANCE;

            static {
               AnnotationStripper var0 = new AnnotationStripper("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new AnnotationStripper[]{var0};
            }

            public Generic onGenericArray(Generic var1) {
               return new OfGenericArray.Latent((Generic)var1.getComponentType().accept(this), AnnotationSource.Empty.INSTANCE);
            }

            public Generic onNonGenericType(Generic var1) {
               Object var2;
               if (var1.isArray()) {
                  var2 = new OfGenericArray.Latent(this.onNonGenericType(var1.getComponentType()), AnnotationSource.Empty.INSTANCE);
               } else {
                  var2 = new OfNonGenericType.Latent(var1.asErasure(), AnnotationSource.Empty.INSTANCE);
               }

               return (Generic)var2;
            }

            public Generic onParameterizedType(Generic var1) {
               Generic var2 = var1.getOwnerType();
               TypeDescription var3 = var1.asErasure();
               if (var2 == null) {
                  var2 = TypeDescription.Generic.UNDEFINED;
               } else {
                  var2 = (Generic)var2.accept(this);
               }

               return new OfParameterizedType.Latent(var3, var2, var1.getTypeArguments().accept(this), AnnotationSource.Empty.INSTANCE);
            }

            public Generic onTypeVariable(Generic var1) {
               return new NonAnnotatedTypeVariable(var1);
            }

            public Generic onWildcard(Generic var1) {
               return new OfWildcardType.Latent(var1.getUpperBounds().accept(this), var1.getLowerBounds().accept(this), AnnotationSource.Empty.INSTANCE);
            }

            protected static class NonAnnotatedTypeVariable extends OfTypeVariable {
               private final Generic typeVariable;

               protected NonAnnotatedTypeVariable(Generic var1) {
                  this.typeVariable = var1;
               }

               public AnnotationList getDeclaredAnnotations() {
                  return new AnnotationList.Empty();
               }

               public String getSymbol() {
                  return this.typeVariable.getSymbol();
               }

               public TypeVariableSource getTypeVariableSource() {
                  return this.typeVariable.getTypeVariableSource();
               }

               public TypeList.Generic getUpperBounds() {
                  return this.typeVariable.getUpperBounds();
               }
            }
         }

         public static enum Assigner implements Visitor<Dispatcher> {
            private static final Assigner[] $VALUES;
            INSTANCE;

            static {
               Assigner var0 = new Assigner("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Assigner[]{var0};
            }

            public Dispatcher onGenericArray(Generic var1) {
               return new Dispatcher.ForGenericArray(var1);
            }

            public Dispatcher onNonGenericType(Generic var1) {
               return new Dispatcher.ForNonGenericType(var1.asErasure());
            }

            public Dispatcher onParameterizedType(Generic var1) {
               return new Dispatcher.ForParameterizedType(var1);
            }

            public Dispatcher onTypeVariable(Generic var1) {
               return new Dispatcher.ForTypeVariable(var1);
            }

            public Dispatcher onWildcard(Generic var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("A wildcard is not a first level type: ");
               var2.append(this);
               throw new IllegalArgumentException(var2.toString());
            }

            public interface Dispatcher {
               boolean isAssignableFrom(Generic var1);

               public abstract static class AbstractBase implements Dispatcher, Visitor<Boolean> {
                  public boolean isAssignableFrom(Generic var1) {
                     return (Boolean)var1.accept(this);
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance
               public static class ForGenericArray extends AbstractBase {
                  private final Generic genericArray;

                  protected ForGenericArray(Generic var1) {
                     this.genericArray = var1;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        return this.genericArray.equals(((ForGenericArray)var1).genericArray);
                     }
                  }

                  public int hashCode() {
                     return this.getClass().hashCode() * 31 + this.genericArray.hashCode();
                  }

                  public Boolean onGenericArray(Generic var1) {
                     return ((Dispatcher)this.genericArray.getComponentType().accept(TypeDescription.Generic.Visitor.Assigner.INSTANCE)).isAssignableFrom(var1.getComponentType());
                  }

                  public Boolean onNonGenericType(Generic var1) {
                     boolean var2;
                     if (var1.isArray() && ((Dispatcher)this.genericArray.getComponentType().accept(TypeDescription.Generic.Visitor.Assigner.INSTANCE)).isAssignableFrom(var1.getComponentType())) {
                        var2 = true;
                     } else {
                        var2 = false;
                     }

                     return var2;
                  }

                  public Boolean onParameterizedType(Generic var1) {
                     return false;
                  }

                  public Boolean onTypeVariable(Generic var1) {
                     return false;
                  }

                  public Boolean onWildcard(Generic var1) {
                     StringBuilder var2 = new StringBuilder();
                     var2.append("A wildcard is not a first-level type: ");
                     var2.append(var1);
                     throw new IllegalArgumentException(var2.toString());
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance
               public static class ForNonGenericType extends AbstractBase {
                  private final TypeDescription typeDescription;

                  protected ForNonGenericType(TypeDescription var1) {
                     this.typeDescription = var1;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        return this.typeDescription.equals(((ForNonGenericType)var1).typeDescription);
                     }
                  }

                  public int hashCode() {
                     return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
                  }

                  public Boolean onGenericArray(Generic var1) {
                     boolean var2;
                     if (this.typeDescription.isArray()) {
                        var2 = (Boolean)var1.getComponentType().accept(new ForNonGenericType(this.typeDescription.getComponentType()));
                     } else if (!this.typeDescription.represents(Object.class) && !TypeDescription.ARRAY_INTERFACES.contains(this.typeDescription.asGenericType())) {
                        var2 = false;
                     } else {
                        var2 = true;
                     }

                     return var2;
                  }

                  public Boolean onNonGenericType(Generic var1) {
                     return this.typeDescription.isAssignableFrom(var1.asErasure());
                  }

                  public Boolean onParameterizedType(Generic var1) {
                     boolean var2 = this.typeDescription.equals(var1.asErasure());
                     Boolean var3 = true;
                     if (var2) {
                        return var3;
                     } else {
                        Generic var4 = var1.getSuperClass();
                        if (var4 != null && this.isAssignableFrom(var4)) {
                           return var3;
                        } else {
                           Iterator var5 = var1.getInterfaces().iterator();

                           do {
                              if (!var5.hasNext()) {
                                 return this.typeDescription.represents(Object.class);
                              }
                           } while(!this.isAssignableFrom((Generic)var5.next()));

                           return var3;
                        }
                     }
                  }

                  public Boolean onTypeVariable(Generic var1) {
                     Iterator var2 = var1.getUpperBounds().iterator();

                     do {
                        if (!var2.hasNext()) {
                           return false;
                        }
                     } while(!this.isAssignableFrom((Generic)var2.next()));

                     return true;
                  }

                  public Boolean onWildcard(Generic var1) {
                     StringBuilder var2 = new StringBuilder();
                     var2.append("A wildcard is not a first-level type: ");
                     var2.append(var1);
                     throw new IllegalArgumentException(var2.toString());
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance
               public static class ForParameterizedType extends AbstractBase {
                  private final Generic parameterizedType;

                  protected ForParameterizedType(Generic var1) {
                     this.parameterizedType = var1;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        return this.parameterizedType.equals(((ForParameterizedType)var1).parameterizedType);
                     }
                  }

                  public int hashCode() {
                     return this.getClass().hashCode() * 31 + this.parameterizedType.hashCode();
                  }

                  public Boolean onGenericArray(Generic var1) {
                     return false;
                  }

                  public Boolean onNonGenericType(Generic var1) {
                     boolean var2 = this.parameterizedType.asErasure().equals(var1.asErasure());
                     Boolean var3 = true;
                     if (var2) {
                        return var3;
                     } else {
                        Generic var4 = var1.getSuperClass();
                        if (var4 != null && this.isAssignableFrom(var4)) {
                           return var3;
                        } else {
                           Iterator var5 = var1.getInterfaces().iterator();

                           do {
                              if (!var5.hasNext()) {
                                 return false;
                              }
                           } while(!this.isAssignableFrom((Generic)var5.next()));

                           return var3;
                        }
                     }
                  }

                  public Boolean onParameterizedType(Generic var1) {
                     boolean var3 = this.parameterizedType.asErasure().equals(var1.asErasure());
                     int var2 = 0;
                     Boolean var5 = false;
                     Boolean var4 = true;
                     Generic var6;
                     if (var3) {
                        Generic var7 = this.parameterizedType.getOwnerType();
                        var6 = var1.getOwnerType();
                        if (var7 != null && var6 != null && !((Dispatcher)var7.accept(TypeDescription.Generic.Visitor.Assigner.INSTANCE)).isAssignableFrom(var6)) {
                           return var5;
                        } else {
                           TypeList.Generic var10 = this.parameterizedType.getTypeArguments();
                           TypeList.Generic var11 = var1.getTypeArguments();
                           if (var10.size() == var11.size()) {
                              while(var2 < var10.size()) {
                                 if (!((Dispatcher)((Generic)var10.get(var2)).accept(TypeDescription.Generic.Visitor.Assigner.Dispatcher.ForParameterizedType.ParameterAssigner.INSTANCE)).isAssignableFrom((Generic)var11.get(var2))) {
                                    return var5;
                                 }

                                 ++var2;
                              }

                              return var4;
                           } else {
                              StringBuilder var9 = new StringBuilder();
                              var9.append("Incompatible generic types: ");
                              var9.append(var1);
                              var9.append(" and ");
                              var9.append(this.parameterizedType);
                              throw new IllegalArgumentException(var9.toString());
                           }
                        }
                     } else {
                        var6 = var1.getSuperClass();
                        if (var6 != null && this.isAssignableFrom(var6)) {
                           return var4;
                        } else {
                           Iterator var8 = var1.getInterfaces().iterator();

                           do {
                              if (!var8.hasNext()) {
                                 return var5;
                              }
                           } while(!this.isAssignableFrom((Generic)var8.next()));

                           return var4;
                        }
                     }
                  }

                  public Boolean onTypeVariable(Generic var1) {
                     Iterator var2 = var1.getUpperBounds().iterator();

                     do {
                        if (!var2.hasNext()) {
                           return false;
                        }
                     } while(!this.isAssignableFrom((Generic)var2.next()));

                     return true;
                  }

                  public Boolean onWildcard(Generic var1) {
                     StringBuilder var2 = new StringBuilder();
                     var2.append("A wildcard is not a first-level type: ");
                     var2.append(var1);
                     throw new IllegalArgumentException(var2.toString());
                  }

                  protected static enum ParameterAssigner implements Visitor<Dispatcher> {
                     private static final ParameterAssigner[] $VALUES;
                     INSTANCE;

                     static {
                        ParameterAssigner var0 = new ParameterAssigner("INSTANCE", 0);
                        INSTANCE = var0;
                        $VALUES = new ParameterAssigner[]{var0};
                     }

                     public Dispatcher onGenericArray(Generic var1) {
                        return new InvariantBinding(var1);
                     }

                     public Dispatcher onNonGenericType(Generic var1) {
                        return new InvariantBinding(var1);
                     }

                     public Dispatcher onParameterizedType(Generic var1) {
                        return new InvariantBinding(var1);
                     }

                     public Dispatcher onTypeVariable(Generic var1) {
                        return new InvariantBinding(var1);
                     }

                     public Dispatcher onWildcard(Generic var1) {
                        TypeList.Generic var2 = var1.getLowerBounds();
                        Object var3;
                        if (var2.isEmpty()) {
                           var3 = new CovariantBinding((Generic)var1.getUpperBounds().getOnly());
                        } else {
                           var3 = new ContravariantBinding((Generic)var2.getOnly());
                        }

                        return (Dispatcher)var3;
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     protected static class ContravariantBinding implements Dispatcher {
                        private final Generic lowerBound;

                        protected ContravariantBinding(Generic var1) {
                           this.lowerBound = var1;
                        }

                        public boolean equals(@MaybeNull Object var1) {
                           if (this == var1) {
                              return true;
                           } else if (var1 == null) {
                              return false;
                           } else if (this.getClass() != var1.getClass()) {
                              return false;
                           } else {
                              return this.lowerBound.equals(((ContravariantBinding)var1).lowerBound);
                           }
                        }

                        public int hashCode() {
                           return this.getClass().hashCode() * 31 + this.lowerBound.hashCode();
                        }

                        public boolean isAssignableFrom(Generic var1) {
                           boolean var4 = var1.getSort().isWildcard();
                           boolean var2 = false;
                           boolean var3 = false;
                           if (var4) {
                              TypeList.Generic var5 = var1.getLowerBounds();
                              var2 = var3;
                              if (!var5.isEmpty()) {
                                 var2 = var3;
                                 if (((Dispatcher)((Generic)var5.getOnly()).accept(TypeDescription.Generic.Visitor.Assigner.INSTANCE)).isAssignableFrom(this.lowerBound)) {
                                    var2 = true;
                                 }
                              }

                              return var2;
                           } else {
                              if (var1.getSort().isWildcard() || ((Dispatcher)var1.accept(TypeDescription.Generic.Visitor.Assigner.INSTANCE)).isAssignableFrom(this.lowerBound)) {
                                 var2 = true;
                              }

                              return var2;
                           }
                        }
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     protected static class CovariantBinding implements Dispatcher {
                        private final Generic upperBound;

                        protected CovariantBinding(Generic var1) {
                           this.upperBound = var1;
                        }

                        public boolean equals(@MaybeNull Object var1) {
                           if (this == var1) {
                              return true;
                           } else if (var1 == null) {
                              return false;
                           } else if (this.getClass() != var1.getClass()) {
                              return false;
                           } else {
                              return this.upperBound.equals(((CovariantBinding)var1).upperBound);
                           }
                        }

                        public int hashCode() {
                           return this.getClass().hashCode() * 31 + this.upperBound.hashCode();
                        }

                        public boolean isAssignableFrom(Generic var1) {
                           if (!var1.getSort().isWildcard()) {
                              return ((Dispatcher)this.upperBound.accept(TypeDescription.Generic.Visitor.Assigner.INSTANCE)).isAssignableFrom(var1);
                           } else {
                              boolean var2;
                              if (var1.getLowerBounds().isEmpty() && ((Dispatcher)this.upperBound.accept(TypeDescription.Generic.Visitor.Assigner.INSTANCE)).isAssignableFrom((Generic)var1.getUpperBounds().getOnly())) {
                                 var2 = true;
                              } else {
                                 var2 = false;
                              }

                              return var2;
                           }
                        }
                     }

                     @HashCodeAndEqualsPlugin.Enhance
                     protected static class InvariantBinding implements Dispatcher {
                        private final Generic typeDescription;

                        protected InvariantBinding(Generic var1) {
                           this.typeDescription = var1;
                        }

                        public boolean equals(@MaybeNull Object var1) {
                           if (this == var1) {
                              return true;
                           } else if (var1 == null) {
                              return false;
                           } else if (this.getClass() != var1.getClass()) {
                              return false;
                           } else {
                              return this.typeDescription.equals(((InvariantBinding)var1).typeDescription);
                           }
                        }

                        public int hashCode() {
                           return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
                        }

                        public boolean isAssignableFrom(Generic var1) {
                           return var1.equals(this.typeDescription);
                        }
                     }
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance
               public static class ForTypeVariable extends AbstractBase {
                  private final Generic typeVariable;

                  protected ForTypeVariable(Generic var1) {
                     this.typeVariable = var1;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        return this.typeVariable.equals(((ForTypeVariable)var1).typeVariable);
                     }
                  }

                  public int hashCode() {
                     return this.getClass().hashCode() * 31 + this.typeVariable.hashCode();
                  }

                  public Boolean onGenericArray(Generic var1) {
                     return false;
                  }

                  public Boolean onNonGenericType(Generic var1) {
                     return false;
                  }

                  public Boolean onParameterizedType(Generic var1) {
                     return false;
                  }

                  public Boolean onTypeVariable(Generic var1) {
                     boolean var2 = var1.equals(this.typeVariable);
                     Boolean var3 = true;
                     if (var2) {
                        return var3;
                     } else {
                        Iterator var4 = var1.getUpperBounds().iterator();

                        do {
                           if (!var4.hasNext()) {
                              return false;
                           }
                        } while(!this.isAssignableFrom((Generic)var4.next()));

                        return var3;
                     }
                  }

                  public Boolean onWildcard(Generic var1) {
                     StringBuilder var2 = new StringBuilder();
                     var2.append("A wildcard is not a first-level type: ");
                     var2.append(var1);
                     throw new IllegalArgumentException(var2.toString());
                  }
               }
            }
         }

         public static class ForRawType implements Visitor<Generic> {
            private final TypeDescription declaringType;

            public ForRawType(TypeDescription var1) {
               this.declaringType = var1;
            }

            public Generic onGenericArray(Generic var1) {
               Object var2 = var1;
               if (this.declaringType.isGenerified()) {
                  var2 = new OfNonGenericType.Latent(var1.asErasure(), var1);
               }

               return (Generic)var2;
            }

            public Generic onNonGenericType(Generic var1) {
               return var1;
            }

            public Generic onParameterizedType(Generic var1) {
               Object var2 = var1;
               if (this.declaringType.isGenerified()) {
                  var2 = new OfNonGenericType.Latent(var1.asErasure(), var1);
               }

               return (Generic)var2;
            }

            public Generic onTypeVariable(Generic var1) {
               Object var2 = var1;
               if (this.declaringType.isGenerified()) {
                  var2 = new OfNonGenericType.Latent(var1.asErasure(), var1);
               }

               return (Generic)var2;
            }

            public Generic onWildcard(Generic var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Did not expect wildcard on top-level: ");
               var2.append(var1);
               throw new IllegalStateException(var2.toString());
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForSignatureVisitor implements Visitor<SignatureVisitor> {
            private static final int ONLY_CHARACTER = 0;
            protected final SignatureVisitor signatureVisitor;

            public ForSignatureVisitor(SignatureVisitor var1) {
               this.signatureVisitor = var1;
            }

            private void onOwnableType(Generic var1) {
               Generic var2 = var1.getOwnerType();
               if (var2 != null && var2.getSort().isParameterized()) {
                  this.onOwnableType(var2);
                  this.signatureVisitor.visitInnerClassType(var1.asErasure().getSimpleName());
               } else {
                  this.signatureVisitor.visitClassType(var1.asErasure().getInternalName());
               }

               Iterator var3 = var1.getTypeArguments().iterator();

               while(var3.hasNext()) {
                  ((Generic)var3.next()).accept(new OfTypeArgument(this.signatureVisitor));
               }

            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.signatureVisitor.equals(((ForSignatureVisitor)var1).signatureVisitor);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.signatureVisitor.hashCode();
            }

            public SignatureVisitor onGenericArray(Generic var1) {
               var1.getComponentType().accept(new ForSignatureVisitor(this.signatureVisitor.visitArrayType()));
               return this.signatureVisitor;
            }

            public SignatureVisitor onNonGenericType(Generic var1) {
               if (var1.isArray()) {
                  var1.getComponentType().accept(new ForSignatureVisitor(this.signatureVisitor.visitArrayType()));
               } else if (var1.isPrimitive()) {
                  this.signatureVisitor.visitBaseType(var1.asErasure().getDescriptor().charAt(0));
               } else {
                  this.signatureVisitor.visitClassType(var1.asErasure().getInternalName());
                  this.signatureVisitor.visitEnd();
               }

               return this.signatureVisitor;
            }

            public SignatureVisitor onParameterizedType(Generic var1) {
               this.onOwnableType(var1);
               this.signatureVisitor.visitEnd();
               return this.signatureVisitor;
            }

            public SignatureVisitor onTypeVariable(Generic var1) {
               this.signatureVisitor.visitTypeVariable(var1.getSymbol());
               return this.signatureVisitor;
            }

            public SignatureVisitor onWildcard(Generic var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Unexpected wildcard: ");
               var2.append(var1);
               throw new IllegalStateException(var2.toString());
            }

            protected static class OfTypeArgument extends ForSignatureVisitor {
               protected OfTypeArgument(SignatureVisitor var1) {
                  super(var1);
               }

               public SignatureVisitor onGenericArray(Generic var1) {
                  var1.accept(new ForSignatureVisitor(this.signatureVisitor.visitTypeArgument('=')));
                  return this.signatureVisitor;
               }

               public SignatureVisitor onNonGenericType(Generic var1) {
                  var1.accept(new ForSignatureVisitor(this.signatureVisitor.visitTypeArgument('=')));
                  return this.signatureVisitor;
               }

               public SignatureVisitor onParameterizedType(Generic var1) {
                  var1.accept(new ForSignatureVisitor(this.signatureVisitor.visitTypeArgument('=')));
                  return this.signatureVisitor;
               }

               public SignatureVisitor onTypeVariable(Generic var1) {
                  var1.accept(new ForSignatureVisitor(this.signatureVisitor.visitTypeArgument('=')));
                  return this.signatureVisitor;
               }

               public SignatureVisitor onWildcard(Generic var1) {
                  TypeList.Generic var2 = var1.getUpperBounds();
                  TypeList.Generic var3 = var1.getLowerBounds();
                  if (var3.isEmpty() && ((Generic)var2.getOnly()).represents(Object.class)) {
                     this.signatureVisitor.visitTypeArgument();
                  } else if (!var3.isEmpty()) {
                     ((Generic)var3.getOnly()).accept(new ForSignatureVisitor(this.signatureVisitor.visitTypeArgument('-')));
                  } else {
                     ((Generic)var2.getOnly()).accept(new ForSignatureVisitor(this.signatureVisitor.visitTypeArgument('+')));
                  }

                  return this.signatureVisitor;
               }
            }
         }

         public static enum NoOp implements Visitor<Generic> {
            private static final NoOp[] $VALUES;
            INSTANCE;

            static {
               NoOp var0 = new NoOp("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new NoOp[]{var0};
            }

            public Generic onGenericArray(Generic var1) {
               return var1;
            }

            public Generic onNonGenericType(Generic var1) {
               return var1;
            }

            public Generic onParameterizedType(Generic var1) {
               return var1;
            }

            public Generic onTypeVariable(Generic var1) {
               return var1;
            }

            public Generic onWildcard(Generic var1) {
               return var1;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Reducing implements Visitor<TypeDescription> {
            private final TypeDescription declaringType;
            private final List<? extends TypeVariableToken> typeVariableTokens;

            public Reducing(TypeDescription var1, List<? extends TypeVariableToken> var2) {
               this.declaringType = var1;
               this.typeVariableTokens = var2;
            }

            public Reducing(TypeDescription var1, TypeVariableToken... var2) {
               this(var1, Arrays.asList(var2));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  TypeDescription var2 = this.declaringType;
                  Reducing var3 = (Reducing)var1;
                  if (!var2.equals(var3.declaringType)) {
                     return false;
                  } else {
                     return this.typeVariableTokens.equals(var3.typeVariableTokens);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.declaringType.hashCode()) * 31 + this.typeVariableTokens.hashCode();
            }

            public TypeDescription onGenericArray(Generic var1) {
               Generic var4 = var1;
               int var2 = 0;

               int var3;
               Generic var5;
               do {
                  var5 = var4.getComponentType();
                  var3 = var2 + 1;
                  var4 = var5;
                  var2 = var3;
               } while(var5.isArray());

               if (var5.getSort().isTypeVariable()) {
                  Iterator var6 = this.typeVariableTokens.iterator();

                  TypeVariableToken var7;
                  do {
                     if (!var6.hasNext()) {
                        return TargetType.resolve(TypeDescription.ArrayProjection.of(this.declaringType.findExpectedVariable(var5.getSymbol()).asErasure(), var3), this.declaringType);
                     }

                     var7 = (TypeVariableToken)var6.next();
                  } while(!var5.getSymbol().equals(var7.getSymbol()));

                  return TypeDescription.ArrayProjection.of((TypeDescription)((Generic)var7.getBounds().get(0)).accept(this), var3);
               } else {
                  return TargetType.resolve(var1.asErasure(), this.declaringType);
               }
            }

            public TypeDescription onNonGenericType(Generic var1) {
               return TargetType.resolve(var1.asErasure(), this.declaringType);
            }

            public TypeDescription onParameterizedType(Generic var1) {
               return TargetType.resolve(var1.asErasure(), this.declaringType);
            }

            public TypeDescription onTypeVariable(Generic var1) {
               Iterator var3 = this.typeVariableTokens.iterator();

               TypeVariableToken var2;
               do {
                  if (!var3.hasNext()) {
                     return TargetType.resolve(this.declaringType.findExpectedVariable(var1.getSymbol()).asErasure(), this.declaringType);
                  }

                  var2 = (TypeVariableToken)var3.next();
               } while(!var1.getSymbol().equals(var2.getSymbol()));

               return (TypeDescription)((Generic)var2.getBounds().get(0)).accept(this);
            }

            public TypeDescription onWildcard(Generic var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("A wildcard cannot be a top-level type: ");
               var2.append(var1);
               throw new IllegalStateException(var2.toString());
            }
         }

         public static enum Reifying implements Visitor<Generic> {
            private static final Reifying[] $VALUES;
            INHERITING,
            INITIATING;

            static {
               Reifying var1 = new Reifying("INITIATING", 0) {
                  public Generic onParameterizedType(Generic var1) {
                     return var1;
                  }
               };
               INITIATING = var1;
               Reifying var0 = new Reifying("INHERITING", 1) {
                  public Generic onParameterizedType(Generic var1) {
                     return new OfParameterizedType.ForReifiedType(var1);
                  }
               };
               INHERITING = var0;
               $VALUES = new Reifying[]{var1, var0};
            }

            private Reifying() {
            }

            // $FF: synthetic method
            Reifying(Object var3) {
               this();
            }

            public Generic onGenericArray(Generic var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Cannot reify a generic array: ");
               var2.append(var1);
               throw new IllegalArgumentException(var2.toString());
            }

            public Generic onNonGenericType(Generic var1) {
               TypeDescription var2 = ((Generic)var1).asErasure();
               if (var2.isGenerified()) {
                  var1 = new OfNonGenericType.ForReifiedErasure(var2);
               }

               return (Generic)var1;
            }

            public Generic onTypeVariable(Generic var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Cannot reify a type variable: ");
               var2.append(var1);
               throw new IllegalArgumentException(var2.toString());
            }

            public Generic onWildcard(Generic var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Cannot reify a wildcard: ");
               var2.append(var1);
               throw new IllegalArgumentException(var2.toString());
            }
         }

         public abstract static class Substitutor implements Visitor<Generic> {
            public Generic onGenericArray(Generic var1) {
               return new OfGenericArray.Latent((Generic)var1.getComponentType().accept(this), var1);
            }

            public Generic onNonGenericType(Generic var1) {
               Object var2;
               if (var1.isArray()) {
                  var2 = new OfGenericArray.Latent((Generic)var1.getComponentType().accept(this), var1);
               } else {
                  var2 = this.onSimpleType(var1);
               }

               return (Generic)var2;
            }

            public Generic onParameterizedType(Generic var1) {
               Generic var2 = var1.getOwnerType();
               ArrayList var3 = new ArrayList(var1.getTypeArguments().size());
               Iterator var4 = var1.getTypeArguments().iterator();

               while(var4.hasNext()) {
                  var3.add(((Generic)var4.next()).accept(this));
               }

               TypeDescription var5 = ((Generic)var1.asRawType().accept(this)).asErasure();
               if (var2 == null) {
                  var2 = TypeDescription.Generic.UNDEFINED;
               } else {
                  var2 = (Generic)var2.accept(this);
               }

               return new OfParameterizedType.Latent(var5, var2, var3, var1);
            }

            protected abstract Generic onSimpleType(Generic var1);

            public Generic onWildcard(Generic var1) {
               return new OfWildcardType.Latent(var1.getUpperBounds().accept(this), var1.getLowerBounds().accept(this), var1);
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForAttachment extends Substitutor {
               private final TypeDescription declaringType;
               private final TypeVariableSource typeVariableSource;

               protected ForAttachment(TypeDefinition var1, TypeVariableSource var2) {
                  this(var1.asErasure(), var2);
               }

               protected ForAttachment(TypeDescription var1, TypeVariableSource var2) {
                  this.declaringType = var1;
                  this.typeVariableSource = var2;
               }

               public static ForAttachment of(FieldDescription var0) {
                  return new ForAttachment(var0.getDeclaringType(), var0.getDeclaringType().asErasure());
               }

               public static ForAttachment of(MethodDescription var0) {
                  return new ForAttachment(var0.getDeclaringType(), var0);
               }

               public static ForAttachment of(ParameterDescription var0) {
                  return new ForAttachment(var0.getDeclaringMethod().getDeclaringType(), var0.getDeclaringMethod());
               }

               public static ForAttachment of(RecordComponentDescription var0) {
                  return new ForAttachment(var0.getDeclaringType(), var0.getDeclaringType().asErasure());
               }

               public static ForAttachment of(TypeDescription var0) {
                  return new ForAttachment(var0, var0);
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     TypeDescription var2 = this.declaringType;
                     ForAttachment var3 = (ForAttachment)var1;
                     if (!var2.equals(var3.declaringType)) {
                        return false;
                     } else {
                        return this.typeVariableSource.equals(var3.typeVariableSource);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.declaringType.hashCode()) * 31 + this.typeVariableSource.hashCode();
               }

               protected Generic onSimpleType(Generic var1) {
                  Object var2 = var1;
                  if (var1.represents(TargetType.class)) {
                     var2 = new OfNonGenericType.Latent(this.declaringType, var1);
                  }

                  return (Generic)var2;
               }

               public Generic onTypeVariable(Generic var1) {
                  return new OfTypeVariable.WithAnnotationOverlay(this.typeVariableSource.findExpectedVariable(var1.getSymbol()), var1);
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForDetachment extends Substitutor {
               private final ElementMatcher<? super TypeDescription> typeMatcher;

               public ForDetachment(ElementMatcher<? super TypeDescription> var1) {
                  this.typeMatcher = var1;
               }

               public static Visitor<Generic> of(TypeDefinition var0) {
                  return new ForDetachment(ElementMatchers.is((Object)var0));
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.typeMatcher.equals(((ForDetachment)var1).typeMatcher);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.typeMatcher.hashCode();
               }

               protected Generic onSimpleType(Generic var1) {
                  Object var2 = var1;
                  if (this.typeMatcher.matches(var1.asErasure())) {
                     var2 = new OfNonGenericType.Latent(TargetType.DESCRIPTION, var1.getOwnerType(), var1);
                  }

                  return (Generic)var2;
               }

               public Generic onTypeVariable(Generic var1) {
                  return new OfTypeVariable.Symbolic(var1.getSymbol(), var1);
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForReplacement extends Substitutor {
               private final TypeDescription typeDescription;

               public ForReplacement(TypeDescription var1) {
                  this.typeDescription = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.typeDescription.equals(((ForReplacement)var1).typeDescription);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
               }

               protected Generic onSimpleType(Generic var1) {
                  Object var2 = var1;
                  if (var1.asErasure().equals(this.typeDescription)) {
                     var2 = new OfNonGenericType.Latent(this.typeDescription, var1);
                  }

                  return (Generic)var2;
               }

               public Generic onTypeVariable(Generic var1) {
                  return var1;
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForTokenNormalization extends Substitutor {
               private final TypeDescription typeDescription;

               public ForTokenNormalization(TypeDescription var1) {
                  this.typeDescription = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.typeDescription.equals(((ForTokenNormalization)var1).typeDescription);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
               }

               protected Generic onSimpleType(Generic var1) {
                  Object var2 = var1;
                  if (var1.represents(TargetType.class)) {
                     var2 = new OfNonGenericType.Latent(this.typeDescription, var1);
                  }

                  return (Generic)var2;
               }

               public Generic onTypeVariable(Generic var1) {
                  return new OfTypeVariable.Symbolic(var1.getSymbol(), var1);
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForTypeVariableBinding extends WithoutTypeSubstitution {
               private final Generic parameterizedType;

               protected ForTypeVariableBinding(Generic var1) {
                  this.parameterizedType = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.parameterizedType.equals(((ForTypeVariableBinding)var1).parameterizedType);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.parameterizedType.hashCode();
               }

               public Generic onTypeVariable(Generic var1) {
                  return (Generic)var1.getTypeVariableSource().accept(new TypeVariableSubstitutor(this, var1));
               }

               protected class RetainedMethodTypeVariable extends OfTypeVariable {
                  final ForTypeVariableBinding this$0;
                  private final Generic typeVariable;

                  protected RetainedMethodTypeVariable(ForTypeVariableBinding var1, Generic var2) {
                     this.this$0 = var1;
                     this.typeVariable = var2;
                  }

                  public AnnotationList getDeclaredAnnotations() {
                     return this.typeVariable.getDeclaredAnnotations();
                  }

                  public String getSymbol() {
                     return this.typeVariable.getSymbol();
                  }

                  public TypeVariableSource getTypeVariableSource() {
                     return this.typeVariable.getTypeVariableSource();
                  }

                  public TypeList.Generic getUpperBounds() {
                     return this.typeVariable.getUpperBounds().accept(this.this$0);
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance(
                  includeSyntheticFields = true
               )
               protected class TypeVariableSubstitutor implements TypeVariableSource.Visitor<Generic> {
                  final ForTypeVariableBinding this$0;
                  private final Generic typeVariable;

                  protected TypeVariableSubstitutor(ForTypeVariableBinding var1, Generic var2) {
                     this.this$0 = var1;
                     this.typeVariable = var2;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        Generic var2 = this.typeVariable;
                        TypeVariableSubstitutor var3 = (TypeVariableSubstitutor)var1;
                        if (!var2.equals(var3.typeVariable)) {
                           return false;
                        } else {
                           return this.this$0.equals(var3.this$0);
                        }
                     }
                  }

                  public int hashCode() {
                     return (this.getClass().hashCode() * 31 + this.typeVariable.hashCode()) * 31 + this.this$0.hashCode();
                  }

                  public Generic onMethod(MethodDescription.InDefinedShape var1) {
                     return this.this$0.new RetainedMethodTypeVariable(this.this$0, this.typeVariable);
                  }

                  public Generic onType(TypeDescription var1) {
                     Generic var2 = this.this$0.parameterizedType.findBindingOf(this.typeVariable);
                     Generic var3 = var2;
                     if (var2 == null) {
                        var3 = this.typeVariable.asRawType();
                     }

                     return var3;
                  }
               }
            }

            public abstract static class WithoutTypeSubstitution extends Substitutor {
               public Generic onNonGenericType(Generic var1) {
                  return var1;
               }

               protected Generic onSimpleType(Generic var1) {
                  return var1;
               }
            }
         }

         public static enum TypeErasing implements Visitor<Generic> {
            private static final TypeErasing[] $VALUES;
            INSTANCE;

            static {
               TypeErasing var0 = new TypeErasing("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new TypeErasing[]{var0};
            }

            public Generic onGenericArray(Generic var1) {
               return var1.asRawType();
            }

            public Generic onNonGenericType(Generic var1) {
               return var1.asRawType();
            }

            public Generic onParameterizedType(Generic var1) {
               return var1.asRawType();
            }

            public Generic onTypeVariable(Generic var1) {
               return var1.asRawType();
            }

            public Generic onWildcard(Generic var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Cannot erase a wildcard type: ");
               var2.append(var1);
               throw new IllegalArgumentException(var2.toString());
            }
         }

         public static enum Validator implements Visitor<Boolean> {
            private static final Validator[] $VALUES;
            EXCEPTION,
            FIELD,
            INTERFACE,
            METHOD_PARAMETER,
            METHOD_RETURN,
            RECEIVER,
            SUPER_CLASS,
            TYPE_VARIABLE;

            private final boolean acceptsArray;
            private final boolean acceptsPrimitive;
            private final boolean acceptsVariable;
            private final boolean acceptsVoid;

            static {
               Validator var6 = new Validator("SUPER_CLASS", 0, false, false, false, false) {
                  public Boolean onNonGenericType(Generic var1) {
                     boolean var2;
                     if (super.onNonGenericType(var1) && !var1.isInterface()) {
                        var2 = true;
                     } else {
                        var2 = false;
                     }

                     return var2;
                  }

                  public Boolean onParameterizedType(Generic var1) {
                     return var1.isInterface() ^ true;
                  }
               };
               SUPER_CLASS = var6;
               Validator var1 = new Validator("INTERFACE", 1, false, false, false, false) {
                  public Boolean onNonGenericType(Generic var1) {
                     boolean var2;
                     if (super.onNonGenericType(var1) && var1.isInterface()) {
                        var2 = true;
                     } else {
                        var2 = false;
                     }

                     return var2;
                  }

                  public Boolean onParameterizedType(Generic var1) {
                     return var1.isInterface();
                  }
               };
               INTERFACE = var1;
               Validator var0 = new Validator("TYPE_VARIABLE", 2, false, false, true, false);
               TYPE_VARIABLE = var0;
               Validator var3 = new Validator("FIELD", 3, true, true, true, false);
               FIELD = var3;
               Validator var4 = new Validator("METHOD_RETURN", 4, true, true, true, true);
               METHOD_RETURN = var4;
               Validator var2 = new Validator("METHOD_PARAMETER", 5, true, true, true, false);
               METHOD_PARAMETER = var2;
               Validator var7 = new Validator("EXCEPTION", 6, false, false, true, false) {
                  public Boolean onNonGenericType(Generic var1) {
                     return var1.asErasure().isAssignableTo(Throwable.class);
                  }

                  public Boolean onParameterizedType(Generic var1) {
                     return false;
                  }

                  public Boolean onTypeVariable(Generic var1) {
                     Iterator var2 = var1.getUpperBounds().iterator();

                     do {
                        if (!var2.hasNext()) {
                           return false;
                        }
                     } while(!(Boolean)((Generic)var2.next()).accept(this));

                     return true;
                  }
               };
               EXCEPTION = var7;
               Validator var5 = new Validator("RECEIVER", 7, false, false, false, false);
               RECEIVER = var5;
               $VALUES = new Validator[]{var6, var1, var0, var3, var4, var2, var7, var5};
            }

            private Validator(boolean var3, boolean var4, boolean var5, boolean var6) {
               this.acceptsArray = var3;
               this.acceptsPrimitive = var4;
               this.acceptsVariable = var5;
               this.acceptsVoid = var6;
            }

            // $FF: synthetic method
            Validator(boolean var3, boolean var4, boolean var5, boolean var6, Object var7) {
               this(var3, var4, var5, var6);
            }

            public Boolean onGenericArray(Generic var1) {
               return this.acceptsArray;
            }

            public Boolean onNonGenericType(Generic var1) {
               boolean var2;
               if ((this.acceptsArray || !var1.isArray()) && (this.acceptsPrimitive || !var1.isPrimitive()) && (this.acceptsVoid || !var1.represents(Void.TYPE))) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               return var2;
            }

            public Boolean onParameterizedType(Generic var1) {
               return true;
            }

            public Boolean onTypeVariable(Generic var1) {
               return this.acceptsVariable;
            }

            public Boolean onWildcard(Generic var1) {
               return false;
            }

            public static enum ForTypeAnnotations implements Visitor<Boolean> {
               private static final ForTypeAnnotations[] $VALUES;
               INSTANCE;

               private static final String TYPE_PARAMETER = "TYPE_PARAMETER";
               private static final String TYPE_USE = "TYPE_USE";

               static {
                  ForTypeAnnotations var0 = new ForTypeAnnotations("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new ForTypeAnnotations[]{var0};
               }

               private boolean isValid(Generic var1) {
                  HashSet var2 = new HashSet();
                  Iterator var4 = var1.getDeclaredAnnotations().iterator();

                  AnnotationDescription var3;
                  do {
                     if (!var4.hasNext()) {
                        return true;
                     }

                     var3 = (AnnotationDescription)var4.next();
                  } while(var3.isSupportedOn("TYPE_USE") && var2.add(var3.getAnnotationType()));

                  return false;
               }

               public static boolean ofFormalTypeVariable(Generic var0) {
                  HashSet var1 = new HashSet();
                  Iterator var3 = var0.getDeclaredAnnotations().iterator();

                  AnnotationDescription var2;
                  do {
                     if (!var3.hasNext()) {
                        return true;
                     }

                     var2 = (AnnotationDescription)var3.next();
                  } while(var2.isSupportedOn("TYPE_PARAMETER") && var1.add(var2.getAnnotationType()));

                  return false;
               }

               public Boolean onGenericArray(Generic var1) {
                  boolean var2;
                  if (this.isValid(var1) && (Boolean)var1.getComponentType().accept(this)) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  return var2;
               }

               public Boolean onNonGenericType(Generic var1) {
                  boolean var2;
                  if (!this.isValid(var1) || var1.isArray() && !(Boolean)var1.getComponentType().accept(this)) {
                     var2 = false;
                  } else {
                     var2 = true;
                  }

                  return var2;
               }

               public Boolean onParameterizedType(Generic var1) {
                  boolean var2 = this.isValid(var1);
                  Boolean var3 = false;
                  if (!var2) {
                     return var3;
                  } else {
                     Generic var4 = var1.getOwnerType();
                     if (var4 != null && !(Boolean)var4.accept(this)) {
                        return var3;
                     } else {
                        Iterator var5 = var1.getTypeArguments().iterator();

                        do {
                           if (!var5.hasNext()) {
                              return true;
                           }
                        } while((Boolean)((Generic)var5.next()).accept(this));

                        return var3;
                     }
                  }
               }

               public Boolean onTypeVariable(Generic var1) {
                  return this.isValid(var1);
               }

               public Boolean onWildcard(Generic var1) {
                  if (!this.isValid(var1)) {
                     return false;
                  } else {
                     TypeList.Generic var3 = var1.getLowerBounds();
                     TypeList.Generic var2 = var3;
                     if (var3.isEmpty()) {
                        var2 = var1.getUpperBounds();
                     }

                     return (Boolean)((Generic)var2.getOnly()).accept(this);
                  }
               }
            }
         }
      }
   }

   public static class Latent extends AbstractBase.OfSimpleType {
      private final List<? extends Generic> interfaces;
      private final int modifiers;
      private final String name;
      @MaybeNull
      private final Generic superClass;

      public Latent(String var1, int var2, @MaybeNull Generic var3, List<? extends Generic> var4) {
         this.name = var1;
         this.modifiers = var2;
         this.superClass = var3;
         this.interfaces = var4;
      }

      public Latent(String var1, int var2, @MaybeNull Generic var3, Generic... var4) {
         this(var1, var2, var3, Arrays.asList(var4));
      }

      public AnnotationList getDeclaredAnnotations() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot resolve declared annotations of a latent type description: ");
         var1.append(this);
         throw new IllegalStateException(var1.toString());
      }

      public FieldList<FieldDescription.InDefinedShape> getDeclaredFields() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot resolve declared fields of a latent type description: ");
         var1.append(this);
         throw new IllegalStateException(var1.toString());
      }

      public MethodList<MethodDescription.InDefinedShape> getDeclaredMethods() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot resolve declared methods of a latent type description: ");
         var1.append(this);
         throw new IllegalStateException(var1.toString());
      }

      public TypeList getDeclaredTypes() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot resolve inner types of a latent type description: ");
         var1.append(this);
         throw new IllegalStateException(var1.toString());
      }

      public TypeDescription getDeclaringType() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot resolve declared type of a latent type description: ");
         var1.append(this);
         throw new IllegalStateException(var1.toString());
      }

      public MethodDescription.InDefinedShape getEnclosingMethod() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot resolve enclosing method of a latent type description: ");
         var1.append(this);
         throw new IllegalStateException(var1.toString());
      }

      public TypeDescription getEnclosingType() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot resolve enclosing type of a latent type description: ");
         var1.append(this);
         throw new IllegalStateException(var1.toString());
      }

      public TypeList.Generic getInterfaces() {
         return new TypeList.Generic.Explicit(this.interfaces);
      }

      public int getModifiers() {
         return this.modifiers;
      }

      public String getName() {
         return this.name;
      }

      public TypeDescription getNestHost() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot resolve nest host of a latent type description: ");
         var1.append(this);
         throw new IllegalStateException(var1.toString());
      }

      public TypeList getNestMembers() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot resolve nest mates of a latent type description: ");
         var1.append(this);
         throw new IllegalStateException(var1.toString());
      }

      @MaybeNull
      public PackageDescription getPackage() {
         String var2 = this.getName();
         int var1 = var2.lastIndexOf(46);
         Object var3;
         if (var1 == -1) {
            var3 = PackageDescription.DEFAULT;
         } else {
            var3 = new PackageDescription.Simple(var2.substring(0, var1));
         }

         return (PackageDescription)var3;
      }

      public TypeList getPermittedSubtypes() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot resolve permitted subclasses of a latent type description: ");
         var1.append(this);
         throw new IllegalStateException(var1.toString());
      }

      public RecordComponentList<RecordComponentDescription.InDefinedShape> getRecordComponents() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot resolve record components of a latent type description: ");
         var1.append(this);
         throw new IllegalStateException(var1.toString());
      }

      @MaybeNull
      public Generic getSuperClass() {
         return this.superClass;
      }

      public TypeList.Generic getTypeVariables() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot resolve type variables of a latent type description: ");
         var1.append(this);
         throw new IllegalStateException(var1.toString());
      }

      public boolean isAnonymousType() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot resolve anonymous type property of a latent type description: ");
         var1.append(this);
         throw new IllegalStateException(var1.toString());
      }

      public boolean isLocalType() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot resolve local class property of a latent type description: ");
         var1.append(this);
         throw new IllegalStateException(var1.toString());
      }

      public boolean isRecord() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot resolve record attribute of a latent type description: ");
         var1.append(this);
         throw new IllegalStateException(var1.toString());
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class LazyProxy implements InvocationHandler {
      private final Class<?> type;

      protected LazyProxy(Class<?> var1) {
         this.type = var1;
      }

      protected static TypeDescription of(Class<?> var0) {
         ClassLoader var1 = TypeDescription.class.getClassLoader();
         LazyProxy var2 = new LazyProxy(var0);
         return (TypeDescription)Proxy.newProxyInstance(var1, new Class[]{TypeDescription.class}, var2);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.type.equals(((LazyProxy)var1).type);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.type.hashCode();
      }

      public Object invoke(Object var1, Method var2, @MaybeNull Object[] var3) throws Throwable {
         try {
            var1 = var2.invoke(TypeDescription.ForLoadedType.of(this.type), var3);
            return var1;
         } catch (InvocationTargetException var4) {
            throw var4.getTargetException();
         }
      }
   }

   public static class SuperTypeLoading extends AbstractBase {
      @MaybeNull
      private final ClassLoader classLoader;
      private final ClassLoadingDelegate classLoadingDelegate;
      private final TypeDescription delegate;

      public SuperTypeLoading(TypeDescription var1, @MaybeNull ClassLoader var2) {
         this(var1, var2, TypeDescription.SuperTypeLoading.ClassLoadingDelegate.Simple.INSTANCE);
      }

      public SuperTypeLoading(TypeDescription var1, @MaybeNull ClassLoader var2, ClassLoadingDelegate var3) {
         this.delegate = var1;
         this.classLoader = var2;
         this.classLoadingDelegate = var3;
      }

      @MaybeNull
      public String getCanonicalName() {
         return this.delegate.getCanonicalName();
      }

      @MaybeNull
      public ClassFileVersion getClassFileVersion() {
         return this.delegate.getClassFileVersion();
      }

      @MaybeNull
      public TypeDescription getComponentType() {
         return this.delegate.getComponentType();
      }

      public AnnotationList getDeclaredAnnotations() {
         return this.delegate.getDeclaredAnnotations();
      }

      public FieldList<FieldDescription.InDefinedShape> getDeclaredFields() {
         return this.delegate.getDeclaredFields();
      }

      public MethodList<MethodDescription.InDefinedShape> getDeclaredMethods() {
         return this.delegate.getDeclaredMethods();
      }

      public TypeList getDeclaredTypes() {
         return this.delegate.getDeclaredTypes();
      }

      @MaybeNull
      public TypeDescription getDeclaringType() {
         return this.delegate.getDeclaringType();
      }

      public String getDescriptor() {
         return this.delegate.getDescriptor();
      }

      @MaybeNull
      public MethodDescription.InDefinedShape getEnclosingMethod() {
         return this.delegate.getEnclosingMethod();
      }

      @MaybeNull
      public TypeDescription getEnclosingType() {
         return this.delegate.getEnclosingType();
      }

      public TypeList.Generic getInterfaces() {
         return new ClassLoadingTypeList(this.delegate.getInterfaces(), this.classLoader, this.classLoadingDelegate);
      }

      public int getModifiers() {
         return this.delegate.getModifiers();
      }

      public String getName() {
         return this.delegate.getName();
      }

      public TypeDescription getNestHost() {
         return this.delegate.getNestHost();
      }

      public TypeList getNestMembers() {
         return this.delegate.getNestMembers();
      }

      @MaybeNull
      public PackageDescription getPackage() {
         return this.delegate.getPackage();
      }

      public TypeList getPermittedSubtypes() {
         return this.delegate.getPermittedSubtypes();
      }

      public RecordComponentList<RecordComponentDescription.InDefinedShape> getRecordComponents() {
         return this.delegate.getRecordComponents();
      }

      public String getSimpleName() {
         return this.delegate.getSimpleName();
      }

      public StackSize getStackSize() {
         return this.delegate.getStackSize();
      }

      @MaybeNull
      public Generic getSuperClass() {
         Generic var1 = this.delegate.getSuperClass();
         Object var2;
         if (var1 == null) {
            var2 = TypeDescription.Generic.UNDEFINED;
         } else {
            var2 = new ClassLoadingTypeProjection(var1, this.classLoader, this.classLoadingDelegate);
         }

         return (Generic)var2;
      }

      public TypeList.Generic getTypeVariables() {
         return this.delegate.getTypeVariables();
      }

      public boolean isAnonymousType() {
         return this.delegate.isAnonymousType();
      }

      public boolean isArray() {
         return this.delegate.isArray();
      }

      public boolean isLocalType() {
         return this.delegate.isLocalType();
      }

      public boolean isPrimitive() {
         return this.delegate.isPrimitive();
      }

      public boolean isRecord() {
         return this.delegate.isRecord();
      }

      public boolean isSealed() {
         return this.delegate.isSealed();
      }

      public interface ClassLoadingDelegate {
         Class<?> load(String var1, @MaybeNull ClassLoader var2) throws ClassNotFoundException;

         public static enum Simple implements ClassLoadingDelegate {
            private static final Simple[] $VALUES;
            INSTANCE;

            static {
               Simple var0 = new Simple("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Simple[]{var0};
            }

            public Class<?> load(String var1, @MaybeNull ClassLoader var2) throws ClassNotFoundException {
               return Class.forName(var1, false, var2);
            }
         }
      }

      protected static class ClassLoadingTypeList extends TypeList.Generic.AbstractBase {
         @MaybeNull
         private final ClassLoader classLoader;
         private final ClassLoadingDelegate classLoadingDelegate;
         private final TypeList.Generic delegate;

         protected ClassLoadingTypeList(TypeList.Generic var1, @MaybeNull ClassLoader var2, ClassLoadingDelegate var3) {
            this.delegate = var1;
            this.classLoader = var2;
            this.classLoadingDelegate = var3;
         }

         public Generic get(int var1) {
            return new ClassLoadingTypeProjection((Generic)this.delegate.get(var1), this.classLoader, this.classLoadingDelegate);
         }

         public int size() {
            return this.delegate.size();
         }
      }

      protected static class ClassLoadingTypeProjection extends Generic.LazyProjection {
         @MaybeNull
         private final ClassLoader classLoader;
         private final ClassLoadingDelegate classLoadingDelegate;
         private final Generic delegate;
         private transient TypeDescription erasure;
         private transient TypeList.Generic interfaces;
         private transient Generic superClass;

         protected ClassLoadingTypeProjection(Generic var1, @MaybeNull ClassLoader var2, ClassLoadingDelegate var3) {
            this.delegate = var1;
            this.classLoader = var2;
            this.classLoadingDelegate = var3;
         }

         @CachedReturnPlugin.Enhance("erasure")
         public TypeDescription asErasure() {
            TypeDescription var1;
            if (this.erasure != null) {
               var1 = null;
            } else {
               try {
                  var1 = TypeDescription.ForLoadedType.of(this.classLoadingDelegate.load(this.delegate.asErasure().getName(), this.classLoader));
               } catch (ClassNotFoundException var3) {
                  var1 = this.delegate.asErasure();
               }
            }

            if (var1 == null) {
               var1 = this.erasure;
               TypeDescription var2 = (TypeDescription)var1;
            } else {
               this.erasure = var1;
            }

            return var1;
         }

         public AnnotationList getDeclaredAnnotations() {
            return this.delegate.getDeclaredAnnotations();
         }

         @CachedReturnPlugin.Enhance("interfaces")
         public TypeList.Generic getInterfaces() {
            Object var1;
            if (this.interfaces != null) {
               var1 = null;
            } else {
               label25: {
                  var1 = this.delegate.getInterfaces();

                  ClassLoadingTypeList var2;
                  try {
                     var2 = new ClassLoadingTypeList((TypeList.Generic)var1, this.classLoadingDelegate.load(this.delegate.asErasure().getName(), this.classLoader).getClassLoader(), this.classLoadingDelegate);
                  } catch (ClassNotFoundException var3) {
                     break label25;
                  }

                  var1 = var2;
               }
            }

            if (var1 == null) {
               var1 = this.interfaces;
               TypeList.Generic var4 = (TypeList.Generic)var1;
            } else {
               this.interfaces = (TypeList.Generic)var1;
            }

            return (TypeList.Generic)var1;
         }

         @CachedReturnPlugin.Enhance("superClass")
         @MaybeNull
         public Generic getSuperClass() {
            Object var1;
            if (this.superClass != null) {
               var1 = null;
            } else {
               var1 = this.delegate.getSuperClass();
               if (var1 == null) {
                  var1 = TypeDescription.Generic.UNDEFINED;
               } else {
                  label21: {
                     ClassLoadingTypeProjection var2;
                     try {
                        var2 = new ClassLoadingTypeProjection((Generic)var1, this.classLoadingDelegate.load(this.delegate.asErasure().getName(), this.classLoader).getClassLoader(), this.classLoadingDelegate);
                     } catch (ClassNotFoundException var3) {
                        break label21;
                     }

                     var1 = var2;
                  }
               }
            }

            if (var1 == null) {
               var1 = this.superClass;
               Generic var4 = (Generic)var1;
            } else {
               this.superClass = (Generic)var1;
            }

            return (Generic)var1;
         }

         public Iterator<TypeDefinition> iterator() {
            return new TypeDefinition.SuperClassIterator(this);
         }

         protected Generic resolve() {
            return this.delegate;
         }
      }
   }
}
