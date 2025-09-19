package com.squareup.javapoet;

import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.lang.model.element.TypeParameterElement;
import javax.lang.model.type.TypeMirror;

public final class TypeVariableName extends TypeName {
   public final List<TypeName> bounds;
   public final String name;

   private TypeVariableName(String var1, List<TypeName> var2) {
      this(var1, var2, new ArrayList());
   }

   private TypeVariableName(String var1, List<TypeName> var2, List<AnnotationSpec> var3) {
      super(var3);
      this.name = (String)Util.checkNotNull(var1, "name == null");
      this.bounds = var2;

      boolean var4;
      TypeName var6;
      for(Iterator var5 = var2.iterator(); var5.hasNext(); Util.checkArgument(var4, "invalid bound: %s", var6)) {
         var6 = (TypeName)var5.next();
         if (!var6.isPrimitive() && var6 != VOID) {
            var4 = true;
         } else {
            var4 = false;
         }
      }

   }

   public static TypeVariableName get(String var0) {
      return of(var0, Collections.emptyList());
   }

   public static TypeVariableName get(String var0, TypeName... var1) {
      return of(var0, Arrays.asList(var1));
   }

   public static TypeVariableName get(String var0, Type... var1) {
      return of(var0, TypeName.list(var1));
   }

   public static TypeVariableName get(TypeVariable<?> var0) {
      return get((TypeVariable)var0, (Map)(new LinkedHashMap()));
   }

   static TypeVariableName get(TypeVariable<?> var0, Map<Type, TypeVariableName> var1) {
      TypeVariableName var5 = (TypeVariableName)var1.get(var0);
      TypeVariableName var4 = var5;
      if (var5 == null) {
         ArrayList var6 = new ArrayList();
         List var8 = Collections.unmodifiableList(var6);
         var4 = new TypeVariableName(var0.getName(), var8);
         var1.put(var0, var4);
         Type[] var7 = var0.getBounds();
         int var3 = var7.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var6.add(TypeName.get(var7[var2], var1));
         }

         var6.remove(OBJECT);
      }

      return var4;
   }

   public static TypeVariableName get(TypeParameterElement var0) {
      String var1 = var0.getSimpleName().toString();
      List var2 = var0.getBounds();
      ArrayList var3 = new ArrayList();
      Iterator var4 = var2.iterator();

      while(var4.hasNext()) {
         var3.add(TypeName.get((TypeMirror)var4.next()));
      }

      return of(var1, var3);
   }

   public static TypeVariableName get(javax.lang.model.type.TypeVariable var0) {
      return get((TypeParameterElement)var0.asElement());
   }

   static TypeVariableName get(javax.lang.model.type.TypeVariable var0, Map<TypeParameterElement, TypeVariableName> var1) {
      TypeParameterElement var3 = (TypeParameterElement)var0.asElement();
      TypeVariableName var2 = (TypeVariableName)var1.get(var3);
      TypeVariableName var4 = var2;
      if (var2 == null) {
         ArrayList var6 = new ArrayList();
         List var5 = Collections.unmodifiableList(var6);
         var4 = new TypeVariableName(var3.getSimpleName().toString(), var5);
         var1.put(var3, var4);
         Iterator var7 = var3.getBounds().iterator();

         while(var7.hasNext()) {
            var6.add(TypeName.get((TypeMirror)var7.next(), var1));
         }

         var6.remove(OBJECT);
      }

      return var4;
   }

   private static TypeVariableName of(String var0, List<TypeName> var1) {
      ArrayList var2 = new ArrayList(var1);
      var2.remove(OBJECT);
      return new TypeVariableName(var0, Collections.unmodifiableList(var2));
   }

   public TypeVariableName annotated(List<AnnotationSpec> var1) {
      return new TypeVariableName(this.name, this.bounds, var1);
   }

   CodeWriter emit(CodeWriter var1) throws IOException {
      return var1.emitAndIndent(this.name);
   }

   public TypeVariableName withBounds(List<? extends TypeName> var1) {
      ArrayList var2 = new ArrayList();
      var2.addAll(this.bounds);
      var2.addAll(var1);
      return new TypeVariableName(this.name, var2, this.annotations);
   }

   public TypeVariableName withBounds(TypeName... var1) {
      return this.withBounds(Arrays.asList(var1));
   }

   public TypeVariableName withBounds(Type... var1) {
      return this.withBounds(TypeName.list(var1));
   }

   public TypeName withoutAnnotations() {
      return new TypeVariableName(this.name, this.bounds);
   }
}
