package net.bytebuddy.description.type;

import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Iterator;
import java.util.NoSuchElementException;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.description.ModifierReviewable;
import net.bytebuddy.description.NamedElement;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.utility.dispatcher.JavaDispatcher;
import net.bytebuddy.utility.nullability.MaybeNull;
import net.bytebuddy.utility.nullability.UnknownNull;

public interface TypeDefinition extends NamedElement, ModifierReviewable.ForTypeDefinition, Iterable<TypeDefinition> {
   String RAW_TYPES_PROPERTY = "net.bytebuddy.raw";

   TypeDescription asErasure();

   TypeDescription.Generic asGenericType();

   @MaybeNull
   TypeDefinition getComponentType();

   FieldList<?> getDeclaredFields();

   MethodList<?> getDeclaredMethods();

   TypeList.Generic getInterfaces();

   RecordComponentList<?> getRecordComponents();

   Sort getSort();

   StackSize getStackSize();

   @MaybeNull
   TypeDescription.Generic getSuperClass();

   String getTypeName();

   boolean isArray();

   boolean isPrimitive();

   boolean isRecord();

   boolean represents(Type var1);

   public static enum Sort {
      private static final Sort[] $VALUES;
      private static final boolean ACCESS_CONTROLLER;
      private static final AnnotatedType ANNOTATED_TYPE;
      GENERIC_ARRAY,
      NON_GENERIC,
      PARAMETERIZED,
      VARIABLE,
      VARIABLE_SYMBOLIC,
      WILDCARD;

      static {
         try {
            Class.forName("java.security.AccessController", false, (ClassLoader)null);
            ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("net.bytebuddy.securitymanager", "true"));
         } catch (ClassNotFoundException var6) {
            ACCESS_CONTROLLER = false;
         } catch (SecurityException var7) {
            ACCESS_CONTROLLER = true;
         }

         Sort var2 = new Sort("NON_GENERIC", 0);
         NON_GENERIC = var2;
         Sort var5 = new Sort("GENERIC_ARRAY", 1);
         GENERIC_ARRAY = var5;
         Sort var3 = new Sort("PARAMETERIZED", 2);
         PARAMETERIZED = var3;
         Sort var1 = new Sort("WILDCARD", 3);
         WILDCARD = var1;
         Sort var0 = new Sort("VARIABLE", 4);
         VARIABLE = var0;
         Sort var4 = new Sort("VARIABLE_SYMBOLIC", 5);
         VARIABLE_SYMBOLIC = var4;
         $VALUES = new Sort[]{var2, var5, var3, var1, var0, var4};
         ANNOTATED_TYPE = (AnnotatedType)doPrivileged(JavaDispatcher.of(AnnotatedType.class));
      }

      public static TypeDescription.Generic describe(Type var0) {
         return describe(var0, TypeDescription.Generic.AnnotationReader.NoOp.INSTANCE);
      }

      protected static TypeDescription.Generic describe(Type var0, TypeDescription.Generic.AnnotationReader var1) {
         if (var0 instanceof Class) {
            return new TypeDescription.Generic.OfNonGenericType.ForLoadedType((Class)var0, var1);
         } else if (var0 instanceof GenericArrayType) {
            return new TypeDescription.Generic.OfGenericArray.ForLoadedType((GenericArrayType)var0, var1);
         } else if (var0 instanceof ParameterizedType) {
            return new TypeDescription.Generic.OfParameterizedType.ForLoadedType((ParameterizedType)var0, var1);
         } else if (var0 instanceof TypeVariable) {
            return new TypeDescription.Generic.OfTypeVariable.ForLoadedType((TypeVariable)var0, var1);
         } else if (var0 instanceof WildcardType) {
            return new TypeDescription.Generic.OfWildcardType.ForLoadedType((WildcardType)var0, var1);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Unknown type: ");
            var2.append(var0);
            throw new IllegalArgumentException(var2.toString());
         }
      }

      public static TypeDescription.Generic describeAnnotated(AnnotatedElement var0) {
         AnnotatedType var1 = ANNOTATED_TYPE;
         if (var1.isInstance(var0)) {
            return describe(var1.getType(var0), new TypeDescription.Generic.AnnotationReader.Delegator.Simple(var0));
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Not an instance of AnnotatedType: ");
            var2.append(var0);
            throw new IllegalArgumentException(var2.toString());
         }
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedAction<T> var0) {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
      }

      public boolean isGenericArray() {
         boolean var1;
         if (this == GENERIC_ARRAY) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isNonGeneric() {
         boolean var1;
         if (this == NON_GENERIC) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isParameterized() {
         boolean var1;
         if (this == PARAMETERIZED) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean isTypeVariable() {
         boolean var1;
         if (this != VARIABLE && this != VARIABLE_SYMBOLIC) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      public boolean isWildcard() {
         boolean var1;
         if (this == WILDCARD) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @JavaDispatcher.Proxied("java.lang.reflect.AnnotatedType")
      protected interface AnnotatedType {
         @JavaDispatcher.Proxied("getType")
         Type getType(AnnotatedElement var1);

         @JavaDispatcher.Instance
         @JavaDispatcher.Proxied("isInstance")
         boolean isInstance(AnnotatedElement var1);
      }
   }

   public static class SuperClassIterator implements Iterator<TypeDefinition> {
      @UnknownNull
      private TypeDefinition nextClass;

      public SuperClassIterator(TypeDefinition var1) {
         this.nextClass = var1;
      }

      public boolean hasNext() {
         boolean var1;
         if (this.nextClass != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public TypeDefinition next() {
         if (this.hasNext()) {
            boolean var3 = false;

            TypeDefinition var1;
            try {
               var3 = true;
               var1 = this.nextClass;
               var3 = false;
            } finally {
               if (var3) {
                  this.nextClass = this.nextClass.getSuperClass();
               }
            }

            this.nextClass = var1.getSuperClass();
            return var1;
         } else {
            throw new NoSuchElementException("End of type hierarchy");
         }
      }

      public void remove() {
         throw new UnsupportedOperationException("remove");
      }
   }
}
