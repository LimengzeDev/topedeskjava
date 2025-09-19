package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class MappingUtilKt {
   public static final TypeConstructorSubstitution createMappedTypeParametersSubstitution(ClassDescriptor var0, ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var0, "from");
      Intrinsics.checkNotNullParameter(var1, "to");
      var0.getDeclaredTypeParameters().size();
      var1.getDeclaredTypeParameters().size();
      TypeConstructorSubstitution.Companion var2 = TypeConstructorSubstitution.Companion;
      List var5 = var0.getDeclaredTypeParameters();
      Intrinsics.checkNotNullExpressionValue(var5, "from.declaredTypeParameters");
      Iterable var3 = (Iterable)var5;
      Collection var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
      Iterator var10 = var3.iterator();

      while(var10.hasNext()) {
         var6.add(((TypeParameterDescriptor)var10.next()).getTypeConstructor());
      }

      Iterable var7 = (Iterable)((List)var6);
      List var8 = var1.getDeclaredTypeParameters();
      Intrinsics.checkNotNullExpressionValue(var8, "to.declaredTypeParameters");
      var3 = (Iterable)var8;
      Collection var9 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
      Iterator var4 = var3.iterator();

      while(var4.hasNext()) {
         SimpleType var11 = ((TypeParameterDescriptor)var4.next()).getDefaultType();
         Intrinsics.checkNotNullExpressionValue(var11, "it.defaultType");
         var9.add(TypeUtilsKt.asTypeProjection((KotlinType)var11));
      }

      return TypeConstructorSubstitution.Companion.createByConstructorsMap$default(var2, MapsKt.toMap((Iterable)CollectionsKt.zip(var7, (Iterable)((List)var9))), false, 2, (Object)null);
   }
}
