package kotlin.reflect.full;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KAnnotatedElement;
import kotlin.reflect.KClass;

@Metadata(
   d1 = {"\u0000\"\n\u0002\b\u0002\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a \u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u0003H\u0087\b¢\u0006\u0002\u0010\u0004\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0006\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u0003H\u0087\b\u001a*\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0002*\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00010\bH\u0007\u001a\u0019\u0010\t\u001a\u00020\n\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0002*\u00020\u0003H\u0087\b¨\u0006\u000b"},
   d2 = {"findAnnotation", "T", "", "Lkotlin/reflect/KAnnotatedElement;", "(Lkotlin/reflect/KAnnotatedElement;)Ljava/lang/annotation/Annotation;", "findAnnotations", "", "klass", "Lkotlin/reflect/KClass;", "hasAnnotation", "", "kotlin-reflection"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class KAnnotatedElements {
   // $FF: synthetic method
   public static final <T extends Annotation> T findAnnotation(KAnnotatedElement var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterator var1 = ((Iterable)var0.getAnnotations()).iterator();

      Annotation var2;
      Object var3;
      do {
         if (!var1.hasNext()) {
            var3 = null;
            break;
         }

         var3 = var1.next();
         var2 = (Annotation)var3;
         Intrinsics.reifiedOperationMarker(3, "T");
      } while(!(var2 instanceof Annotation));

      Intrinsics.reifiedOperationMarker(1, "T?");
      return (Annotation)var3;
   }

   // $FF: synthetic method
   public static final <T extends Annotation> List<T> findAnnotations(KAnnotatedElement var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.reifiedOperationMarker(4, "T");
      return findAnnotations(var0, Reflection.getOrCreateKotlinClass(Annotation.class));
   }

   public static final <T extends Annotation> List<T> findAnnotations(KAnnotatedElement var0, KClass<T> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "klass");
      List var2 = CollectionsKt.filterIsInstance((Iterable)var0.getAnnotations(), JvmClassMappingKt.getJavaClass(var1));
      if (((Collection)var2).isEmpty() ^ true) {
         return var2;
      } else {
         Class var4 = Java8RepeatableContainerLoader.INSTANCE.loadRepeatableContainer(JvmClassMappingKt.getJavaClass(var1));
         if (var4 != null) {
            Iterator var6 = ((Iterable)var0.getAnnotations()).iterator();

            Object var3;
            do {
               if (!var6.hasNext()) {
                  var3 = null;
                  break;
               }

               var3 = var6.next();
            } while(!Intrinsics.areEqual((Object)JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass((Annotation)var3)), (Object)var4));

            Annotation var5 = (Annotation)var3;
            if (var5 != null) {
               var3 = var5.getClass().getMethod("value").invoke(var5);
               Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type kotlin.Array<T of kotlin.reflect.full.KAnnotatedElements.findAnnotations>");
               return ArraysKt.asList((Annotation[])var3);
            }
         }

         return CollectionsKt.emptyList();
      }
   }

   // $FF: synthetic method
   public static final <T extends Annotation> boolean hasAnnotation(KAnnotatedElement var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterator var2 = ((Iterable)var0.getAnnotations()).iterator();

      Annotation var3;
      Object var4;
      do {
         if (!var2.hasNext()) {
            var4 = null;
            break;
         }

         var4 = var2.next();
         var3 = (Annotation)var4;
         Intrinsics.reifiedOperationMarker(3, "T");
      } while(!(var3 instanceof Annotation));

      boolean var1 = true;
      Intrinsics.reifiedOperationMarker(1, "T?");
      if ((Annotation)var4 == null) {
         var1 = false;
      }

      return var1;
   }
}
