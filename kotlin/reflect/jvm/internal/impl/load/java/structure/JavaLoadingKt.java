package kotlin.reflect.jvm.internal.impl.load.java.structure;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class JavaLoadingKt {
   private static final boolean isMethodWithOneObjectParameter(JavaMethod var0) {
      JavaValueParameter var4 = (JavaValueParameter)CollectionsKt.singleOrNull(var0.getValueParameters());
      JavaClassifierType var3 = null;
      JavaType var5;
      if (var4 != null) {
         var5 = var4.getType();
      } else {
         var5 = null;
      }

      if (var5 instanceof JavaClassifierType) {
         var3 = (JavaClassifierType)var5;
      }

      boolean var2 = false;
      if (var3 == null) {
         return false;
      } else {
         JavaClassifier var6 = var3.getClassifier();
         boolean var1 = var2;
         if (var6 instanceof JavaClass) {
            FqName var7 = ((JavaClass)var6).getFqName();
            var1 = var2;
            if (var7 != null) {
               var1 = var2;
               if (Intrinsics.areEqual(var7.asString(), "java.lang.Object")) {
                  var1 = true;
               }
            }
         }

         return var1;
      }
   }

   private static final boolean isObjectMethod(JavaMethod var0) {
      boolean var2;
      label35: {
         String var3 = var0.getName().asString();
         int var1 = var3.hashCode();
         if (var1 != -1776922004) {
            if (var1 != -1295482945) {
               if (var1 == 147696667 && var3.equals("hashCode")) {
                  break label35;
               }
            } else if (var3.equals("equals")) {
               var2 = isMethodWithOneObjectParameter(var0);
               return var2;
            }
         } else if (var3.equals("toString")) {
            break label35;
         }

         var2 = false;
         return var2;
      }

      var2 = var0.getValueParameters().isEmpty();
      return var2;
   }

   public static final boolean isObjectMethodInInterface(JavaMember var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (var0.getContainingClass().isInterface() && var0 instanceof JavaMethod && isObjectMethod((JavaMethod)var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
