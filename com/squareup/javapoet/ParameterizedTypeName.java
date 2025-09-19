package com.squareup.javapoet;

import java.io.IOException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ParameterizedTypeName extends TypeName {
   private final ParameterizedTypeName enclosingType;
   public final ClassName rawType;
   public final List<TypeName> typeArguments;

   ParameterizedTypeName(ParameterizedTypeName var1, ClassName var2, List<TypeName> var3) {
      this(var1, var2, var3, new ArrayList());
   }

   private ParameterizedTypeName(ParameterizedTypeName var1, ClassName var2, List<TypeName> var3, List<AnnotationSpec> var4) {
      super(var4);
      this.rawType = (ClassName)Util.checkNotNull(var2, "rawType == null");
      this.enclosingType = var1;
      var3 = Util.immutableList(var3);
      this.typeArguments = var3;
      boolean var5;
      if (var3.isEmpty() && var1 == null) {
         var5 = false;
      } else {
         var5 = true;
      }

      Util.checkArgument(var5, "no type arguments: %s", var2);

      TypeName var6;
      for(Iterator var7 = var3.iterator(); var7.hasNext(); Util.checkArgument(var5, "invalid type parameter: %s", var6)) {
         var6 = (TypeName)var7.next();
         if (!var6.isPrimitive() && var6 != VOID) {
            var5 = true;
         } else {
            var5 = false;
         }
      }

   }

   public static ParameterizedTypeName get(ClassName var0, TypeName... var1) {
      return new ParameterizedTypeName((ParameterizedTypeName)null, var0, Arrays.asList(var1));
   }

   public static ParameterizedTypeName get(Class<?> var0, Type... var1) {
      return new ParameterizedTypeName((ParameterizedTypeName)null, ClassName.get(var0), list(var1));
   }

   public static ParameterizedTypeName get(ParameterizedType var0) {
      return get((ParameterizedType)var0, (Map)(new LinkedHashMap()));
   }

   static ParameterizedTypeName get(ParameterizedType var0, Map<Type, TypeVariableName> var1) {
      ClassName var3 = ClassName.get((Class)var0.getRawType());
      ParameterizedType var2;
      if (var0.getOwnerType() instanceof ParameterizedType && !Modifier.isStatic(((Class)var0.getRawType()).getModifiers())) {
         var2 = (ParameterizedType)var0.getOwnerType();
      } else {
         var2 = null;
      }

      List var4 = TypeName.list(var0.getActualTypeArguments(), var1);
      ParameterizedTypeName var5;
      if (var2 != null) {
         var5 = get(var2, var1).nestedClass(var3.simpleName(), var4);
      } else {
         var5 = new ParameterizedTypeName((ParameterizedTypeName)null, var3, var4);
      }

      return var5;
   }

   public ParameterizedTypeName annotated(List<AnnotationSpec> var1) {
      return new ParameterizedTypeName(this.enclosingType, this.rawType, this.typeArguments, this.concatAnnotations(var1));
   }

   CodeWriter emit(CodeWriter var1) throws IOException {
      ParameterizedTypeName var3 = this.enclosingType;
      if (var3 != null) {
         var3.emitAnnotations(var1);
         this.enclosingType.emit(var1);
         StringBuilder var5 = new StringBuilder();
         var5.append(".");
         var5.append(this.rawType.simpleName());
         var1.emit(var5.toString());
      } else {
         this.rawType.emitAnnotations(var1);
         this.rawType.emit(var1);
      }

      if (!this.typeArguments.isEmpty()) {
         var1.emitAndIndent("<");
         boolean var2 = true;

         for(Iterator var4 = this.typeArguments.iterator(); var4.hasNext(); var2 = false) {
            TypeName var6 = (TypeName)var4.next();
            if (!var2) {
               var1.emitAndIndent(", ");
            }

            var6.emitAnnotations(var1);
            var6.emit(var1);
         }

         var1.emitAndIndent(">");
      }

      return var1;
   }

   public ParameterizedTypeName nestedClass(String var1) {
      Util.checkNotNull(var1, "name == null");
      return new ParameterizedTypeName(this, this.rawType.nestedClass(var1), new ArrayList(), new ArrayList());
   }

   public ParameterizedTypeName nestedClass(String var1, List<TypeName> var2) {
      Util.checkNotNull(var1, "name == null");
      return new ParameterizedTypeName(this, this.rawType.nestedClass(var1), var2, new ArrayList());
   }

   public TypeName withoutAnnotations() {
      return new ParameterizedTypeName(this.enclosingType, this.rawType, this.typeArguments, new ArrayList());
   }
}
