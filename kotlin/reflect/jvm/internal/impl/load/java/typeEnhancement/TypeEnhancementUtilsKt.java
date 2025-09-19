package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

public final class TypeEnhancementUtilsKt {
   public static final JavaTypeQualifiers computeQualifiersForOverride(JavaTypeQualifiers var0, Collection<JavaTypeQualifiers> var1, boolean var2, boolean var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "superQualifiers");
      Iterable var10 = (Iterable)var1;
      Collection var7 = (Collection)(new ArrayList());
      Iterator var8 = var10.iterator();

      NullabilityQualifier var13;
      while(var8.hasNext()) {
         var13 = getNullabilityForErrors((JavaTypeQualifiers)var8.next());
         if (var13 != null) {
            var7.add(var13);
         }
      }

      NullabilityQualifier var17 = select(CollectionsKt.toSet((Iterable)((List)var7)), getNullabilityForErrors(var0), var2);
      NullabilityQualifier var9;
      if (var17 == null) {
         var7 = (Collection)(new ArrayList());
         Iterator var14 = var10.iterator();

         while(var14.hasNext()) {
            var9 = ((JavaTypeQualifiers)var14.next()).getNullability();
            if (var9 != null) {
               var7.add(var9);
            }
         }

         var13 = select(CollectionsKt.toSet((Iterable)((List)var7)), var0.getNullability(), var2);
      } else {
         var13 = var17;
      }

      Collection var11 = (Collection)(new ArrayList());
      Iterator var18 = var10.iterator();

      while(var18.hasNext()) {
         MutabilityQualifier var15 = ((JavaTypeQualifiers)var18.next()).getMutability();
         if (var15 != null) {
            var11.add(var15);
         }
      }

      MutabilityQualifier var19 = (MutabilityQualifier)select(CollectionsKt.toSet((Iterable)((List)var11)), MutabilityQualifier.MUTABLE, MutabilityQualifier.READ_ONLY, var0.getMutability(), var2);
      var9 = null;
      boolean var6 = true;
      NullabilityQualifier var16 = var9;
      boolean var5;
      if (var13 != null) {
         if (var4 || var3 && var13 == NullabilityQualifier.NULLABLE) {
            var5 = true;
         } else {
            var5 = false;
         }

         var16 = var9;
         if (!var5) {
            var16 = var13;
         }
      }

      label73: {
         label110: {
            if (var16 == NullabilityQualifier.NOT_NULL) {
               if (var0.getDefinitelyNotNull()) {
                  break label110;
               }

               label69: {
                  if (!((Collection)var10).isEmpty()) {
                     Iterator var12 = var10.iterator();

                     while(var12.hasNext()) {
                        if (((JavaTypeQualifiers)var12.next()).getDefinitelyNotNull()) {
                           var5 = true;
                           break label69;
                        }
                     }
                  }

                  var5 = false;
               }

               if (var5) {
                  break label110;
               }
            }

            var2 = false;
            break label73;
         }

         var2 = true;
      }

      if (var16 != null && var17 != var13) {
         var3 = var6;
      } else {
         var3 = false;
      }

      return new JavaTypeQualifiers(var16, var19, var2, var3);
   }

   private static final NullabilityQualifier getNullabilityForErrors(JavaTypeQualifiers var0) {
      NullabilityQualifier var1;
      if (var0.isNullabilityQualifierForWarning()) {
         var1 = null;
      } else {
         var1 = var0.getNullability();
      }

      return var1;
   }

   public static final boolean hasEnhancedNullability(TypeSystemCommonBackendContext var0, KotlinTypeMarker var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "type");
      FqName var2 = JvmAnnotationNames.ENHANCED_NULLABILITY_ANNOTATION;
      Intrinsics.checkNotNullExpressionValue(var2, "ENHANCED_NULLABILITY_ANNOTATION");
      return var0.hasAnnotation(var1, var2);
   }

   private static final <T> T select(Set<? extends T> var0, T var1, T var2, T var3, boolean var4) {
      if (var4) {
         Object var5;
         if (var0.contains(var1)) {
            var5 = var1;
         } else if (var0.contains(var2)) {
            var5 = var2;
         } else {
            var5 = null;
         }

         if (Intrinsics.areEqual(var5, var1) && Intrinsics.areEqual(var3, var2)) {
            var1 = null;
         } else {
            var1 = var3;
            if (var3 == null) {
               var1 = var5;
            }
         }

         return var1;
      } else {
         Set var6 = var0;
         if (var3 != null) {
            var6 = CollectionsKt.toSet((Iterable)SetsKt.plus(var0, var3));
            if (var6 == null) {
               var6 = var0;
            }
         }

         return CollectionsKt.singleOrNull((Iterable)var6);
      }
   }

   private static final NullabilityQualifier select(Set<? extends NullabilityQualifier> var0, NullabilityQualifier var1, boolean var2) {
      NullabilityQualifier var3;
      if (var1 == NullabilityQualifier.FORCE_FLEXIBILITY) {
         var3 = NullabilityQualifier.FORCE_FLEXIBILITY;
      } else {
         var3 = (NullabilityQualifier)select(var0, NullabilityQualifier.NOT_NULL, NullabilityQualifier.NULLABLE, var1, var2);
      }

      return var3;
   }
}
