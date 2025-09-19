package com.squareup.javapoet;

import java.io.IOException;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.lang.model.element.TypeParameterElement;
import javax.lang.model.type.ArrayType;
import javax.lang.model.type.TypeMirror;

public final class ArrayTypeName extends TypeName {
   public final TypeName componentType;

   private ArrayTypeName(TypeName var1) {
      this(var1, new ArrayList());
   }

   private ArrayTypeName(TypeName var1, List<AnnotationSpec> var2) {
      super(var2);
      this.componentType = (TypeName)Util.checkNotNull(var1, "rawType == null");
   }

   public static ArrayTypeName get(GenericArrayType var0) {
      return get((GenericArrayType)var0, new LinkedHashMap());
   }

   static ArrayTypeName get(GenericArrayType var0, Map<Type, TypeVariableName> var1) {
      return of(get((Type)var0.getGenericComponentType(), var1));
   }

   public static ArrayTypeName get(ArrayType var0) {
      return get((ArrayType)var0, new LinkedHashMap());
   }

   static ArrayTypeName get(ArrayType var0, Map<TypeParameterElement, TypeVariableName> var1) {
      return new ArrayTypeName(get((TypeMirror)var0.getComponentType(), var1));
   }

   public static ArrayTypeName of(TypeName var0) {
      return new ArrayTypeName(var0);
   }

   public static ArrayTypeName of(Type var0) {
      return of(TypeName.get(var0));
   }

   public ArrayTypeName annotated(List<AnnotationSpec> var1) {
      return new ArrayTypeName(this.componentType, this.concatAnnotations(var1));
   }

   CodeWriter emit(CodeWriter var1) throws IOException {
      return var1.emit("$T[]", this.componentType);
   }

   public TypeName withoutAnnotations() {
      return new ArrayTypeName(this.componentType);
   }
}
