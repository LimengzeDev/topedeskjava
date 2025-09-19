package com.squareup.kotlinpoet;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.NestingKind;
import javax.lang.model.element.PackageElement;
import javax.lang.model.element.TypeElement;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0002H\u0007¢\u0006\u0002\b\u0003\u001a\u0011\u0010\u0000\u001a\u00020\u0001*\u00020\u0004H\u0007¢\u0006\u0002\b\u0003\u001a\u0015\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0005H\u0007¢\u0006\u0002\b\u0003¨\u0006\u0006"},
   d2 = {"asClassName", "Lcom/squareup/kotlinpoet/ClassName;", "Ljava/lang/Class;", "get", "Ljavax/lang/model/element/TypeElement;", "Lkotlin/reflect/KClass;", "kotlinpoet"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class ClassNames {
   private static final PackageElement asClassName$getPackage(Element var0) {
      while(var0.getKind() != ElementKind.PACKAGE) {
         var0 = var0.getEnclosingElement();
         Intrinsics.checkNotNullExpressionValue(var0, "t.enclosingElement");
      }

      Intrinsics.checkNotNull(var0, "null cannot be cast to non-null type javax.lang.model.element.PackageElement");
      return (PackageElement)var0;
   }

   private static final boolean asClassName$isClassOrInterface(Element var0) {
      boolean var1;
      if (!var0.getKind().isClass() && !var0.getKind().isInterface()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static final ClassName get(Class<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (!(var0.isPrimitive() ^ true)) {
         throw new IllegalArgumentException("primitive types cannot be represented as a ClassName".toString());
      } else if (!(Intrinsics.areEqual(Void.TYPE, var0) ^ true)) {
         throw new IllegalArgumentException("'void' type cannot be represented as a ClassName".toString());
      } else if (!(var0.isArray() ^ true)) {
         throw new IllegalArgumentException("array types cannot be represented as a ClassName".toString());
      } else {
         List var3 = (List)(new ArrayList());

         while(true) {
            Collection var4 = (Collection)var3;
            var4.add(var0.getSimpleName());
            Class var2 = var0.getEnclosingClass();
            if (var2 == null) {
               String var6 = var0.getName();
               Intrinsics.checkNotNullExpressionValue(var6, "c.name");
               int var1 = StringsKt.lastIndexOf$default((CharSequence)var6, '.', 0, false, 6, (Object)null);
               if (var1 != -1) {
                  String var5 = var0.getName();
                  Intrinsics.checkNotNullExpressionValue(var5, "c.name");
                  var5 = var5.substring(0, var1);
                  Intrinsics.checkNotNullExpressionValue(var5, "this as java.lang.String…ing(startIndex, endIndex)");
                  var4.add(var5);
               }

               CollectionsKt.reverse(var3);
               return new ClassName(var3, false, (List)null, (Map)null, 14, (DefaultConstructorMarker)null);
            }

            var0 = var2;
         }
      }
   }

   public static final ClassName get(TypeElement var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      List var2 = (List)(new ArrayList());
      Element var1 = (Element)var0;
      Element var3 = var1;

      while(asClassName$isClassOrInterface(var3)) {
         var0 = (TypeElement)var3;
         if (!UtilKt.isOneOf$default(var0.getNestingKind(), NestingKind.TOP_LEVEL, NestingKind.MEMBER, (Object)null, (Object)null, (Object)null, (Object)null, 60, (Object)null)) {
            throw new IllegalArgumentException("unexpected type testing".toString());
         }

         ((Collection)var2).add(var0.getSimpleName().toString());
         var3 = var0.getEnclosingElement();
         Intrinsics.checkNotNullExpressionValue(var3, "eType.enclosingElement");
      }

      ((Collection)var2).add(asClassName$getPackage(var1).getQualifiedName().toString());
      CollectionsKt.reverse(var2);
      return new ClassName(var2, false, (List)null, (Map)null, 14, (DefaultConstructorMarker)null);
   }

   public static final ClassName get(KClass<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      String var1 = var0.getQualifiedName();
      if (var1 != null) {
         return ClassName.Companion.bestGuess(var1);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(var0);
         var2.append(" cannot be represented as a ClassName");
         throw new IllegalArgumentException(var2.toString());
      }
   }
}
