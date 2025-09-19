package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

public interface AnnotationDescriptor {
   Map<Name, ConstantValue<?>> getAllValueArguments();

   FqName getFqName();

   SourceElement getSource();

   KotlinType getType();

   public static final class DefaultImpls {
      public static FqName getFqName(AnnotationDescriptor var0) {
         ClassDescriptor var1 = DescriptorUtilsKt.getAnnotationClass(var0);
         Object var2 = null;
         FqName var3 = (FqName)var2;
         if (var1 != null) {
            if (ErrorUtils.isError((DeclarationDescriptor)var1)) {
               var1 = null;
            }

            var3 = (FqName)var2;
            if (var1 != null) {
               var3 = DescriptorUtilsKt.fqNameOrNull((DeclarationDescriptor)var1);
            }
         }

         return var3;
      }
   }
}
