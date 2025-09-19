package kotlin.reflect.jvm;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;

@Metadata(
   d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001c\u0010\u0000\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\"\u0010\u0000\u001a\u0006\u0012\u0002\b\u00030\u0001*\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0003\u0010\b¨\u0006\t"},
   d2 = {"jvmErasure", "Lkotlin/reflect/KClass;", "Lkotlin/reflect/KClassifier;", "getJvmErasure", "(Lkotlin/reflect/KClassifier;)Lkotlin/reflect/KClass;", "Lkotlin/reflect/KType;", "getJvmErasure$annotations", "(Lkotlin/reflect/KType;)V", "(Lkotlin/reflect/KType;)Lkotlin/reflect/KClass;", "kotlin-reflection"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class KTypesJvm {
   public static final KClass<?> getJvmErasure(KClassifier var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      KClass var8;
      if (var0 instanceof KClass) {
         var8 = (KClass)var0;
      } else {
         if (!(var0 instanceof KTypeParameter)) {
            StringBuilder var13 = new StringBuilder();
            var13.append("Cannot calculate JVM erasure for type: ");
            var13.append(var0);
            throw new KotlinReflectionInternalError(var13.toString());
         }

         List var5 = ((KTypeParameter)var0).getUpperBounds();
         Iterator var6 = ((Iterable)var5).iterator();

         KType var3;
         Object var9;
         KType var10;
         while(true) {
            boolean var2 = var6.hasNext();
            var9 = null;
            var3 = null;
            if (!var2) {
               break;
            }

            Object var4 = var6.next();
            var10 = (KType)var4;
            Intrinsics.checkNotNull(var10, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            ClassifierDescriptor var7 = ((KTypeImpl)var10).getType().getConstructor().getDeclarationDescriptor();
            ClassDescriptor var11 = var3;
            if (var7 instanceof ClassDescriptor) {
               var11 = (ClassDescriptor)var7;
            }

            boolean var1;
            if (var11 != null && var11.getKind() != ClassKind.INTERFACE && var11.getKind() != ClassKind.ANNOTATION_CLASS) {
               var1 = true;
            } else {
               var1 = false;
            }

            if (var1) {
               var9 = var4;
               break;
            }
         }

         var3 = (KType)var9;
         var10 = var3;
         if (var3 == null) {
            var10 = (KType)CollectionsKt.firstOrNull(var5);
         }

         if (var10 != null) {
            KClass var12 = getJvmErasure(var10);
            var8 = var12;
            if (var12 != null) {
               return var8;
            }
         }

         var8 = Reflection.getOrCreateKotlinClass(Object.class);
      }

      return var8;
   }

   public static final KClass<?> getJvmErasure(KType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      KClassifier var1 = var0.getClassifier();
      if (var1 != null) {
         KClass var2 = getJvmErasure(var1);
         if (var2 != null) {
            return var2;
         }
      }

      StringBuilder var3 = new StringBuilder();
      var3.append("Cannot calculate JVM erasure for type: ");
      var3.append(var0);
      throw new KotlinReflectionInternalError(var3.toString());
   }

   // $FF: synthetic method
   public static void getJvmErasure$annotations(KType var0) {
   }
}
