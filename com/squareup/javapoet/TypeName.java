package com.squareup.javapoet;

import java.io.IOException;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.TypeParameterElement;
import javax.lang.model.type.ArrayType;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.ErrorType;
import javax.lang.model.type.NoType;
import javax.lang.model.type.PrimitiveType;
import javax.lang.model.type.TypeKind;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.SimpleTypeVisitor7;

public class TypeName {
   public static final TypeName BOOLEAN = new TypeName("boolean");
   private static final ClassName BOXED_BOOLEAN = ClassName.get("java.lang", "Boolean");
   private static final ClassName BOXED_BYTE = ClassName.get("java.lang", "Byte");
   private static final ClassName BOXED_CHAR = ClassName.get("java.lang", "Character");
   private static final ClassName BOXED_DOUBLE = ClassName.get("java.lang", "Double");
   private static final ClassName BOXED_FLOAT = ClassName.get("java.lang", "Float");
   private static final ClassName BOXED_INT = ClassName.get("java.lang", "Integer");
   private static final ClassName BOXED_LONG = ClassName.get("java.lang", "Long");
   private static final ClassName BOXED_SHORT = ClassName.get("java.lang", "Short");
   private static final ClassName BOXED_VOID = ClassName.get("java.lang", "Void");
   public static final TypeName BYTE = new TypeName("byte");
   public static final TypeName CHAR = new TypeName("char");
   public static final TypeName DOUBLE = new TypeName("double");
   public static final TypeName FLOAT = new TypeName("float");
   public static final TypeName INT = new TypeName("int");
   public static final TypeName LONG = new TypeName("long");
   public static final ClassName OBJECT = ClassName.get("java.lang", "Object");
   public static final TypeName SHORT = new TypeName("short");
   public static final TypeName VOID = new TypeName("void");
   public final List<AnnotationSpec> annotations;
   private String cachedString;
   private final String keyword;

   private TypeName(String var1) {
      this(var1, new ArrayList());
   }

   private TypeName(String var1, List<AnnotationSpec> var2) {
      this.keyword = var1;
      this.annotations = Util.immutableList(var2);
   }

   TypeName(List<AnnotationSpec> var1) {
      this((String)null, var1);
   }

   static TypeName arrayComponent(TypeName var0) {
      if (var0 instanceof ArrayTypeName) {
         var0 = ((ArrayTypeName)var0).componentType;
      } else {
         var0 = null;
      }

      return var0;
   }

   public static TypeName get(Type var0) {
      return get((Type)var0, new LinkedHashMap());
   }

   static TypeName get(Type var0, Map<Type, TypeVariableName> var1) {
      if (var0 instanceof Class) {
         Class var2 = (Class)var0;
         if (var0 == Void.TYPE) {
            return VOID;
         } else if (var0 == Boolean.TYPE) {
            return BOOLEAN;
         } else if (var0 == Byte.TYPE) {
            return BYTE;
         } else if (var0 == Short.TYPE) {
            return SHORT;
         } else if (var0 == Integer.TYPE) {
            return INT;
         } else if (var0 == Long.TYPE) {
            return LONG;
         } else if (var0 == Character.TYPE) {
            return CHAR;
         } else if (var0 == Float.TYPE) {
            return FLOAT;
         } else if (var0 == Double.TYPE) {
            return DOUBLE;
         } else {
            return (TypeName)(var2.isArray() ? ArrayTypeName.of(get((Type)var2.getComponentType(), var1)) : ClassName.get(var2));
         }
      } else if (var0 instanceof ParameterizedType) {
         return ParameterizedTypeName.get((ParameterizedType)var0, var1);
      } else if (var0 instanceof WildcardType) {
         return WildcardTypeName.get((WildcardType)var0, var1);
      } else if (var0 instanceof TypeVariable) {
         return TypeVariableName.get((TypeVariable)var0, var1);
      } else if (var0 instanceof GenericArrayType) {
         return ArrayTypeName.get((GenericArrayType)var0, var1);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("unexpected type: ");
         var3.append(var0);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public static TypeName get(TypeMirror var0) {
      return get((TypeMirror)var0, new LinkedHashMap());
   }

   static TypeName get(TypeMirror var0, Map<TypeParameterElement, TypeVariableName> var1) {
      return (TypeName)var0.accept(new SimpleTypeVisitor7<TypeName, Void>(var1) {
         final Map val$typeVariables;

         {
            this.val$typeVariables = var1;
         }

         protected TypeName defaultAction(TypeMirror var1, Void var2) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Unexpected type mirror: ");
            var3.append(var1);
            throw new IllegalArgumentException(var3.toString());
         }

         public ArrayTypeName visitArray(ArrayType var1, Void var2) {
            return ArrayTypeName.get(var1, this.val$typeVariables);
         }

         public TypeName visitDeclared(DeclaredType var1, Void var2) {
            ClassName var3 = ClassName.get((TypeElement)var1.asElement());
            TypeMirror var7 = var1.getEnclosingType();
            TypeName var8;
            if (var7.getKind() != TypeKind.NONE && !var1.asElement().getModifiers().contains(Modifier.STATIC)) {
               var8 = (TypeName)var7.accept(this, (Object)null);
            } else {
               var8 = null;
            }

            if (var1.getTypeArguments().isEmpty() && !(var8 instanceof ParameterizedTypeName)) {
               return var3;
            } else {
               ArrayList var4 = new ArrayList();
               Iterator var5 = var1.getTypeArguments().iterator();

               while(var5.hasNext()) {
                  var4.add(TypeName.get((TypeMirror)var5.next(), this.val$typeVariables));
               }

               ParameterizedTypeName var6;
               if (var8 instanceof ParameterizedTypeName) {
                  var6 = ((ParameterizedTypeName)var8).nestedClass(var3.simpleName(), var4);
               } else {
                  var6 = new ParameterizedTypeName((ParameterizedTypeName)null, var3, var4);
               }

               return var6;
            }
         }

         public TypeName visitError(ErrorType var1, Void var2) {
            return this.visitDeclared(var1, (Void)var2);
         }

         public TypeName visitNoType(NoType var1, Void var2) {
            return var1.getKind() == TypeKind.VOID ? TypeName.VOID : (TypeName)super.visitUnknown(var1, var2);
         }

         public TypeName visitPrimitive(PrimitiveType var1, Void var2) {
            switch (null.$SwitchMap$javax$lang$model$type$TypeKind[var1.getKind().ordinal()]) {
               case 1:
                  return TypeName.BOOLEAN;
               case 2:
                  return TypeName.BYTE;
               case 3:
                  return TypeName.SHORT;
               case 4:
                  return TypeName.INT;
               case 5:
                  return TypeName.LONG;
               case 6:
                  return TypeName.CHAR;
               case 7:
                  return TypeName.FLOAT;
               case 8:
                  return TypeName.DOUBLE;
               default:
                  throw new AssertionError();
            }
         }

         public TypeName visitTypeVariable(javax.lang.model.type.TypeVariable var1, Void var2) {
            return TypeVariableName.get(var1, this.val$typeVariables);
         }

         public TypeName visitWildcard(javax.lang.model.type.WildcardType var1, Void var2) {
            return WildcardTypeName.get(var1, this.val$typeVariables);
         }
      }, (Object)null);
   }

   static List<TypeName> list(Type[] var0) {
      return list(var0, new LinkedHashMap());
   }

   static List<TypeName> list(Type[] var0, Map<Type, TypeVariableName> var1) {
      ArrayList var4 = new ArrayList(var0.length);
      int var3 = var0.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(get(var0[var2], var1));
      }

      return var4;
   }

   public TypeName annotated(List<AnnotationSpec> var1) {
      Util.checkNotNull(var1, "annotations == null");
      return new TypeName(this.keyword, this.concatAnnotations(var1));
   }

   public final TypeName annotated(AnnotationSpec... var1) {
      return this.annotated(Arrays.asList(var1));
   }

   public TypeName box() {
      if (this.keyword == null) {
         return this;
      } else if (this == VOID) {
         return BOXED_VOID;
      } else if (this == BOOLEAN) {
         return BOXED_BOOLEAN;
      } else if (this == BYTE) {
         return BOXED_BYTE;
      } else if (this == SHORT) {
         return BOXED_SHORT;
      } else if (this == INT) {
         return BOXED_INT;
      } else if (this == LONG) {
         return BOXED_LONG;
      } else if (this == CHAR) {
         return BOXED_CHAR;
      } else if (this == FLOAT) {
         return BOXED_FLOAT;
      } else if (this == DOUBLE) {
         return BOXED_DOUBLE;
      } else {
         throw new AssertionError(this.keyword);
      }
   }

   protected final List<AnnotationSpec> concatAnnotations(List<AnnotationSpec> var1) {
      ArrayList var2 = new ArrayList(this.annotations);
      var2.addAll(var1);
      return var2;
   }

   CodeWriter emit(CodeWriter var1) throws IOException {
      String var2 = this.keyword;
      if (var2 != null) {
         return var1.emitAndIndent(var2);
      } else {
         throw new AssertionError();
      }
   }

   CodeWriter emitAnnotations(CodeWriter var1) throws IOException {
      Iterator var2 = this.annotations.iterator();

      while(var2.hasNext()) {
         ((AnnotationSpec)var2.next()).emit(var1, true);
         var1.emit(" ");
      }

      return var1;
   }

   public final boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else {
         return this.getClass() != var1.getClass() ? false : this.toString().equals(var1.toString());
      }
   }

   public final int hashCode() {
      return this.toString().hashCode();
   }

   public boolean isAnnotated() {
      return this.annotations.isEmpty() ^ true;
   }

   public boolean isBoxedPrimitive() {
      boolean var1;
      if (!this.equals(BOXED_BOOLEAN) && !this.equals(BOXED_BYTE) && !this.equals(BOXED_SHORT) && !this.equals(BOXED_INT) && !this.equals(BOXED_LONG) && !this.equals(BOXED_CHAR) && !this.equals(BOXED_FLOAT) && !this.equals(BOXED_DOUBLE)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean isPrimitive() {
      boolean var1;
      if (this.keyword != null && this != VOID) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final String toString() {
      String var2 = this.cachedString;
      String var1 = var2;
      if (var2 == null) {
         try {
            StringBuilder var4 = new StringBuilder();
            CodeWriter var5 = new CodeWriter(var4);
            this.emitAnnotations(var5);
            this.emit(var5);
            var1 = var4.toString();
            this.cachedString = var1;
         } catch (IOException var3) {
            throw new AssertionError();
         }
      }

      return var1;
   }

   public TypeName unbox() {
      if (this.keyword != null) {
         return this;
      } else if (this.equals(BOXED_VOID)) {
         return VOID;
      } else if (this.equals(BOXED_BOOLEAN)) {
         return BOOLEAN;
      } else if (this.equals(BOXED_BYTE)) {
         return BYTE;
      } else if (this.equals(BOXED_SHORT)) {
         return SHORT;
      } else if (this.equals(BOXED_INT)) {
         return INT;
      } else if (this.equals(BOXED_LONG)) {
         return LONG;
      } else if (this.equals(BOXED_CHAR)) {
         return CHAR;
      } else if (this.equals(BOXED_FLOAT)) {
         return FLOAT;
      } else if (this.equals(BOXED_DOUBLE)) {
         return DOUBLE;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("cannot unbox ");
         var1.append(this);
         throw new UnsupportedOperationException(var1.toString());
      }
   }

   public TypeName withoutAnnotations() {
      return new TypeName(this.keyword);
   }
}
