package kotlin.reflect.jvm.internal;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

@Metadata(
   d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\u0010\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\u0018\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0000\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\bH\u0002¨\u0006\t"},
   d2 = {"createMutableCollectionKType", "Lkotlin/reflect/KType;", "type", "createNothingType", "createPlatformKType", "lowerBound", "upperBound", "readOnlyToMutable", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "kotlin-reflection"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class TypeOfImplKt {
   public static final KType createMutableCollectionKType(KType var0) {
      Intrinsics.checkNotNullParameter(var0, "type");
      KotlinType var2 = ((KTypeImpl)var0).getType();
      StringBuilder var1;
      if (var2 instanceof SimpleType) {
         ClassifierDescriptor var4 = var2.getConstructor().getDeclarationDescriptor();
         ClassDescriptor var5;
         if (var4 instanceof ClassDescriptor) {
            var5 = (ClassDescriptor)var4;
         } else {
            var5 = null;
         }

         if (var5 != null) {
            SimpleType var3 = (SimpleType)var2;
            TypeConstructor var6 = readOnlyToMutable(var5).getTypeConstructor();
            Intrinsics.checkNotNullExpressionValue(var6, "classifier.readOnlyToMutable().typeConstructor");
            return (KType)(new KTypeImpl((KotlinType)KotlinTypeFactory.simpleType$default(var3, (TypeAttributes)null, var6, (List)null, false, 26, (Object)null), (Function0)null, 2, (DefaultConstructorMarker)null));
         } else {
            var1 = new StringBuilder();
            var1.append("Non-class type cannot be a mutable collection type: ");
            var1.append(var0);
            throw new IllegalArgumentException(var1.toString());
         }
      } else {
         var1 = new StringBuilder();
         var1.append("Non-simple type cannot be a mutable collection type: ");
         var1.append(var0);
         throw new IllegalArgumentException(var1.toString().toString());
      }
   }

   public static final KType createNothingType(KType var0) {
      Intrinsics.checkNotNullParameter(var0, "type");
      KotlinType var1 = ((KTypeImpl)var0).getType();
      if (var1 instanceof SimpleType) {
         SimpleType var2 = (SimpleType)var1;
         TypeConstructor var4 = TypeUtilsKt.getBuiltIns(var1).getNothing().getTypeConstructor();
         Intrinsics.checkNotNullExpressionValue(var4, "kotlinType.builtIns.nothing.typeConstructor");
         return (KType)(new KTypeImpl((KotlinType)KotlinTypeFactory.simpleType$default(var2, (TypeAttributes)null, var4, (List)null, false, 26, (Object)null), (Function0)null, 2, (DefaultConstructorMarker)null));
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Non-simple type cannot be a Nothing type: ");
         var3.append(var0);
         throw new IllegalArgumentException(var3.toString().toString());
      }
   }

   public static final KType createPlatformKType(KType var0, KType var1) {
      Intrinsics.checkNotNullParameter(var0, "lowerBound");
      Intrinsics.checkNotNullParameter(var1, "upperBound");
      KotlinType var2 = ((KTypeImpl)var0).getType();
      Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
      SimpleType var3 = (SimpleType)var2;
      KotlinType var4 = ((KTypeImpl)var1).getType();
      Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
      return (KType)(new KTypeImpl((KotlinType)KotlinTypeFactory.flexibleType(var3, (SimpleType)var4), (Function0)null, 2, (DefaultConstructorMarker)null));
   }

   private static final ClassDescriptor readOnlyToMutable(ClassDescriptor var0) {
      JavaToKotlinClassMap var2 = JavaToKotlinClassMap.INSTANCE;
      DeclarationDescriptor var1 = (DeclarationDescriptor)var0;
      FqName var4 = var2.readOnlyToMutable(DescriptorUtilsKt.getFqNameUnsafe(var1));
      if (var4 != null) {
         var0 = DescriptorUtilsKt.getBuiltIns(var1).getBuiltInClassByFqName(var4);
         Intrinsics.checkNotNullExpressionValue(var0, "builtIns.getBuiltInClassByFqName(fqName)");
         return var0;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Not a readonly collection: ");
         var3.append(var0);
         throw new IllegalArgumentException(var3.toString());
      }
   }
}
