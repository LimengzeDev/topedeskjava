package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public final class JavaToKotlinClassMapper {
   public static final JavaToKotlinClassMapper INSTANCE = new JavaToKotlinClassMapper();

   private JavaToKotlinClassMapper() {
   }

   // $FF: synthetic method
   public static ClassDescriptor mapJavaToKotlin$default(JavaToKotlinClassMapper var0, FqName var1, KotlinBuiltIns var2, Integer var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = null;
      }

      return var0.mapJavaToKotlin(var1, var2, var3);
   }

   public final ClassDescriptor convertMutableToReadOnly(ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "mutable");
      DeclarationDescriptor var2 = (DeclarationDescriptor)var1;
      FqNameUnsafe var3 = DescriptorUtils.getFqName(var2);
      FqName var5 = JavaToKotlinClassMap.INSTANCE.mutableToReadOnly(var3);
      if (var5 != null) {
         var1 = DescriptorUtilsKt.getBuiltIns(var2).getBuiltInClassByFqName(var5);
         Intrinsics.checkNotNullExpressionValue(var1, "descriptor.builtIns.getB…Name(oppositeClassFqName)");
         return var1;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Given class ");
         var4.append(var1);
         var4.append(" is not a ");
         var4.append("mutable");
         var4.append(" collection");
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public final ClassDescriptor convertReadOnlyToMutable(ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "readOnly");
      DeclarationDescriptor var2 = (DeclarationDescriptor)var1;
      FqNameUnsafe var3 = DescriptorUtils.getFqName(var2);
      FqName var5 = JavaToKotlinClassMap.INSTANCE.readOnlyToMutable(var3);
      if (var5 != null) {
         var1 = DescriptorUtilsKt.getBuiltIns(var2).getBuiltInClassByFqName(var5);
         Intrinsics.checkNotNullExpressionValue(var1, "descriptor.builtIns.getB…Name(oppositeClassFqName)");
         return var1;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Given class ");
         var4.append(var1);
         var4.append(" is not a ");
         var4.append("read-only");
         var4.append(" collection");
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public final boolean isMutable(ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "mutable");
      return JavaToKotlinClassMap.INSTANCE.isMutable(DescriptorUtils.getFqName((DeclarationDescriptor)var1));
   }

   public final boolean isReadOnly(ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "readOnly");
      return JavaToKotlinClassMap.INSTANCE.isReadOnly(DescriptorUtils.getFqName((DeclarationDescriptor)var1));
   }

   public final ClassDescriptor mapJavaToKotlin(FqName var1, KotlinBuiltIns var2, Integer var3) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "builtIns");
      ClassId var4;
      if (var3 != null && Intrinsics.areEqual(var1, JavaToKotlinClassMap.INSTANCE.getFUNCTION_N_FQ_NAME())) {
         var4 = StandardNames.getFunctionClassId(var3);
      } else {
         var4 = JavaToKotlinClassMap.INSTANCE.mapJavaToKotlin(var1);
      }

      ClassDescriptor var5;
      if (var4 != null) {
         var5 = var2.getBuiltInClassByFqName(var4.asSingleFqName());
      } else {
         var5 = null;
      }

      return var5;
   }

   public final Collection<ClassDescriptor> mapPlatformClass(FqName var1, KotlinBuiltIns var2) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "builtIns");
      ClassDescriptor var4 = mapJavaToKotlin$default(this, var1, var2, (Integer)null, 4, (Object)null);
      if (var4 == null) {
         return (Collection)SetsKt.emptySet();
      } else {
         FqName var3 = JavaToKotlinClassMap.INSTANCE.readOnlyToMutable(DescriptorUtilsKt.getFqNameUnsafe((DeclarationDescriptor)var4));
         if (var3 == null) {
            return (Collection)SetsKt.setOf(var4);
         } else {
            ClassDescriptor var5 = var2.getBuiltInClassByFqName(var3);
            Intrinsics.checkNotNullExpressionValue(var5, "builtIns.getBuiltInClass…otlinMutableAnalogFqName)");
            return (Collection)CollectionsKt.listOf(new ClassDescriptor[]{var4, var5});
         }
      }
   }
}
