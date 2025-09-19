package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

public final class EnumValue extends ConstantValue<Pair<? extends ClassId, ? extends Name>> {
   private final ClassId enumClassId;
   private final Name enumEntryName;

   public EnumValue(ClassId var1, Name var2) {
      Intrinsics.checkNotNullParameter(var1, "enumClassId");
      Intrinsics.checkNotNullParameter(var2, "enumEntryName");
      super(TuplesKt.to(var1, var2));
      this.enumClassId = var1;
      this.enumEntryName = var2;
   }

   public final Name getEnumEntryName() {
      return this.enumEntryName;
   }

   public KotlinType getType(ModuleDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "module");
      ClassDescriptor var2 = FindClassInModuleKt.findClassAcrossModuleDependencies(var1, this.enumClassId);
      String var3 = null;
      SimpleType var4 = var3;
      if (var2 != null) {
         if (!DescriptorUtils.isEnumClass((DeclarationDescriptor)var2)) {
            var2 = null;
         }

         var4 = var3;
         if (var2 != null) {
            var4 = var2.getDefaultType();
         }
      }

      KotlinType var6;
      if (var4 == null) {
         ErrorTypeKind var7 = ErrorTypeKind.ERROR_ENUM_TYPE;
         var3 = this.enumClassId.toString();
         Intrinsics.checkNotNullExpressionValue(var3, "enumClassId.toString()");
         String var5 = this.enumEntryName.toString();
         Intrinsics.checkNotNullExpressionValue(var5, "enumEntryName.toString()");
         var6 = (KotlinType)ErrorUtils.createErrorType(var7, var3, var5);
      } else {
         var6 = (KotlinType)var4;
      }

      return var6;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.enumClassId.getShortClassName());
      var1.append('.');
      var1.append(this.enumEntryName);
      return var1.toString();
   }
}
