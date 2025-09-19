package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public abstract class LazyJavaStaticScope extends LazyJavaScope {
   public LazyJavaStaticScope(LazyJavaResolverContext var1) {
      Intrinsics.checkNotNullParameter(var1, "c");
      super(var1, (LazyJavaScope)null, 2, (DefaultConstructorMarker)null);
   }

   protected void computeNonDeclaredProperties(Name var1, Collection<PropertyDescriptor> var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "result");
   }

   protected ReceiverParameterDescriptor getDispatchReceiverParameter() {
      return null;
   }

   protected LazyJavaScope.MethodSignatureData resolveMethodSignature(JavaMethod var1, List<? extends TypeParameterDescriptor> var2, KotlinType var3, List<? extends ValueParameterDescriptor> var4) {
      Intrinsics.checkNotNullParameter(var1, "method");
      Intrinsics.checkNotNullParameter(var2, "methodTypeParameters");
      Intrinsics.checkNotNullParameter(var3, "returnType");
      Intrinsics.checkNotNullParameter(var4, "valueParameters");
      return new LazyJavaScope.MethodSignatureData(var3, (KotlinType)null, var4, var2, false, CollectionsKt.emptyList());
   }
}
