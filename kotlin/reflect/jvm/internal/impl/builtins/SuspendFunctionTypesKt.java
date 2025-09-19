package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.MutableClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class SuspendFunctionTypesKt {
   private static final MutableClassDescriptor FAKE_CONTINUATION_CLASS_DESCRIPTOR;

   static {
      MutableClassDescriptor var0 = new MutableClassDescriptor((DeclarationDescriptor)(new EmptyPackageFragmentDescriptor(ErrorUtils.INSTANCE.getErrorModule(), StandardNames.COROUTINES_PACKAGE_FQ_NAME)), ClassKind.INTERFACE, false, false, StandardNames.CONTINUATION_INTERFACE_FQ_NAME.shortName(), SourceElement.NO_SOURCE, LockBasedStorageManager.NO_LOCKS);
      var0.setModality(Modality.ABSTRACT);
      var0.setVisibility(DescriptorVisibilities.PUBLIC);
      var0.setTypeParameterDescriptors(CollectionsKt.listOf(TypeParameterDescriptorImpl.createWithDefaultBound((DeclarationDescriptor)var0, Annotations.Companion.getEMPTY(), false, Variance.IN_VARIANCE, Name.identifier("T"), 0, LockBasedStorageManager.NO_LOCKS)));
      var0.createTypeConstructor();
      FAKE_CONTINUATION_CLASS_DESCRIPTOR = var0;
   }

   public static final SimpleType transformSuspendFunctionToRuntimeFunctionType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "suspendFunType");
      FunctionTypesKt.isSuspendFunctionType(var0);
      KotlinBuiltIns var2 = TypeUtilsKt.getBuiltIns(var0);
      Annotations var4 = var0.getAnnotations();
      KotlinType var3 = FunctionTypesKt.getReceiverTypeFromFunctionType(var0);
      List var1 = FunctionTypesKt.getContextReceiverTypesFromFunctionType(var0);
      Iterable var6 = (Iterable)FunctionTypesKt.getValueParameterTypesFromFunctionType(var0);
      Collection var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var6, 10)));
      Iterator var9 = var6.iterator();

      while(var9.hasNext()) {
         var5.add(((TypeProjection)var9.next()).getType());
      }

      var5 = (Collection)((List)var5);
      TypeAttributes var7 = TypeAttributes.Companion.getEmpty();
      TypeConstructor var10 = FAKE_CONTINUATION_CLASS_DESCRIPTOR.getTypeConstructor();
      Intrinsics.checkNotNullExpressionValue(var10, "FAKE_CONTINUATION_CLASS_DESCRIPTOR.typeConstructor");
      List var11 = CollectionsKt.plus(var5, KotlinTypeFactory.simpleType$default(var7, var10, CollectionsKt.listOf(TypeUtilsKt.asTypeProjection(FunctionTypesKt.getReturnTypeFromFunctionType(var0))), false, (KotlinTypeRefiner)null, 16, (Object)null));
      SimpleType var8 = TypeUtilsKt.getBuiltIns(var0).getNullableAnyType();
      Intrinsics.checkNotNullExpressionValue(var8, "suspendFunType.builtIns.nullableAnyType");
      return FunctionTypesKt.createFunctionType$default(var2, var4, var3, var1, var11, (List)null, (KotlinType)var8, false, 128, (Object)null).makeNullableAsSpecified(var0.isMarkedNullable());
   }
}
