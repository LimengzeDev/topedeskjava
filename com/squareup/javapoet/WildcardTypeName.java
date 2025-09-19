package com.squareup.javapoet;

import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.lang.model.element.TypeParameterElement;
import javax.lang.model.type.TypeMirror;

public final class WildcardTypeName extends TypeName {
   public final List<TypeName> lowerBounds;
   public final List<TypeName> upperBounds;

   private WildcardTypeName(List<TypeName> var1, List<TypeName> var2) {
      this(var1, var2, new ArrayList());
   }

   private WildcardTypeName(List<TypeName> var1, List<TypeName> var2, List<AnnotationSpec> var3) {
      super(var3);
      var3 = Util.immutableList(var1);
      this.upperBounds = var3;
      this.lowerBounds = Util.immutableList(var2);
      boolean var4;
      if (var3.size() == 1) {
         var4 = true;
      } else {
         var4 = false;
      }

      Util.checkArgument(var4, "unexpected extends bounds: %s", var1);

      TypeName var5;
      Iterator var6;
      for(var6 = var3.iterator(); var6.hasNext(); Util.checkArgument(var4, "invalid upper bound: %s", var5)) {
         var5 = (TypeName)var6.next();
         if (!var5.isPrimitive() && var5 != VOID) {
            var4 = true;
         } else {
            var4 = false;
         }
      }

      for(var6 = this.lowerBounds.iterator(); var6.hasNext(); Util.checkArgument(var4, "invalid lower bound: %s", var5)) {
         var5 = (TypeName)var6.next();
         if (!var5.isPrimitive() && var5 != VOID) {
            var4 = true;
         } else {
            var4 = false;
         }
      }

   }

   public static TypeName get(WildcardType var0) {
      return get((WildcardType)var0, new LinkedHashMap());
   }

   static TypeName get(WildcardType var0, Map<Type, TypeVariableName> var1) {
      return new WildcardTypeName(list(var0.getUpperBounds(), var1), list(var0.getLowerBounds(), var1));
   }

   public static TypeName get(javax.lang.model.type.WildcardType var0) {
      return get((javax.lang.model.type.WildcardType)var0, new LinkedHashMap());
   }

   static TypeName get(javax.lang.model.type.WildcardType var0, Map<TypeParameterElement, TypeVariableName> var1) {
      TypeMirror var2 = var0.getExtendsBound();
      if (var2 == null) {
         TypeMirror var3 = var0.getSuperBound();
         return var3 == null ? subtypeOf((Type)Object.class) : supertypeOf(TypeName.get(var3, var1));
      } else {
         return subtypeOf(TypeName.get(var2, var1));
      }
   }

   public static WildcardTypeName subtypeOf(TypeName var0) {
      return new WildcardTypeName(Arrays.asList(var0), Collections.emptyList());
   }

   public static WildcardTypeName subtypeOf(Type var0) {
      return subtypeOf(TypeName.get(var0));
   }

   public static WildcardTypeName supertypeOf(TypeName var0) {
      return new WildcardTypeName(Arrays.asList(OBJECT), Arrays.asList(var0));
   }

   public static WildcardTypeName supertypeOf(Type var0) {
      return supertypeOf(TypeName.get(var0));
   }

   public WildcardTypeName annotated(List<AnnotationSpec> var1) {
      return new WildcardTypeName(this.upperBounds, this.lowerBounds, this.concatAnnotations(var1));
   }

   CodeWriter emit(CodeWriter var1) throws IOException {
      if (this.lowerBounds.size() == 1) {
         return var1.emit("? super $T", this.lowerBounds.get(0));
      } else {
         if (((TypeName)this.upperBounds.get(0)).equals(TypeName.OBJECT)) {
            var1 = var1.emit("?");
         } else {
            var1 = var1.emit("? extends $T", this.upperBounds.get(0));
         }

         return var1;
      }
   }

   public TypeName withoutAnnotations() {
      return new WildcardTypeName(this.upperBounds, this.lowerBounds);
   }
}
