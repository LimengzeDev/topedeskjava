package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;

public final class KotlinTypeRefinerKt {
   private static final ModuleCapability<Ref<TypeRefinementSupport>> REFINER_CAPABILITY = new ModuleCapability("KotlinTypeRefiner");

   public static final ModuleCapability<Ref<TypeRefinementSupport>> getREFINER_CAPABILITY() {
      return REFINER_CAPABILITY;
   }

   public static final List<KotlinType> refineTypes(KotlinTypeRefiner var0, Iterable<? extends KotlinType> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "types");
      Collection var2 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10)));
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         var2.add(var0.refineType((KotlinTypeMarker)((KotlinType)var3.next())));
      }

      return (List)var2;
   }
}
