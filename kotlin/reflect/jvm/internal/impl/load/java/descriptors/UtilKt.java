package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class UtilKt {
   public static final List<ValueParameterDescriptor> copyValueParameters(Collection<? extends KotlinType> var0, Collection<? extends ValueParameterDescriptor> var1, CallableDescriptor var2) {
      Intrinsics.checkNotNullParameter(var0, "newValueParameterTypes");
      Intrinsics.checkNotNullParameter(var1, "oldValueParameters");
      Intrinsics.checkNotNullParameter(var2, "newOwner");
      var0.size();
      var1.size();
      Iterable var12 = (Iterable)CollectionsKt.zip((Iterable)var0, (Iterable)var1);
      var1 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var12, 10)));
      Iterator var7 = var12.iterator();

      while(var7.hasNext()) {
         Pair var13 = (Pair)var7.next();
         KotlinType var8 = (KotlinType)var13.component1();
         ValueParameterDescriptor var11 = (ValueParameterDescriptor)var13.component2();
         int var3 = var11.getIndex();
         Annotations var10 = var11.getAnnotations();
         Name var9 = var11.getName();
         Intrinsics.checkNotNullExpressionValue(var9, "oldParameter.name");
         boolean var6 = var11.declaresDefaultValue();
         boolean var4 = var11.isCrossinline();
         boolean var5 = var11.isNoinline();
         KotlinType var15;
         if (var11.getVarargElementType() != null) {
            var15 = DescriptorUtilsKt.getModule((DeclarationDescriptor)var2).getBuiltIns().getArrayElementType(var8);
         } else {
            var15 = null;
         }

         SourceElement var14 = var11.getSource();
         Intrinsics.checkNotNullExpressionValue(var14, "oldParameter.source");
         var1.add(new ValueParameterDescriptorImpl(var2, (ValueParameterDescriptor)null, var3, var10, var9, var8, var6, var4, var5, var15, var14));
      }

      return (List)var1;
   }

   public static final LazyJavaStaticClassScope getParentJavaStaticClassScope(ClassDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ClassDescriptor var2 = DescriptorUtilsKt.getSuperClassNotAny(var0);
      LazyJavaStaticClassScope var3 = null;
      if (var2 == null) {
         return null;
      } else {
         MemberScope var1 = var2.getStaticScope();
         if (var1 instanceof LazyJavaStaticClassScope) {
            var3 = (LazyJavaStaticClassScope)var1;
         }

         LazyJavaStaticClassScope var4 = var3;
         if (var3 == null) {
            var4 = getParentJavaStaticClassScope(var2);
         }

         return var4;
      }
   }
}
