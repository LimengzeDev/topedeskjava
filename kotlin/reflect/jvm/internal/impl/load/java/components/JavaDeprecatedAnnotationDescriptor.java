package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;

public final class JavaDeprecatedAnnotationDescriptor extends JavaAnnotationDescriptor {
   static final KProperty<Object>[] $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(JavaDeprecatedAnnotationDescriptor.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;")))};
   private final NotNullLazyValue allValueArguments$delegate;

   public JavaDeprecatedAnnotationDescriptor(JavaAnnotation var1, LazyJavaResolverContext var2) {
      Intrinsics.checkNotNullParameter(var2, "c");
      super(var2, var1, StandardNames.FqNames.deprecated);
      this.allValueArguments$delegate = var2.getStorageManager().createLazyValue((Function0)null.INSTANCE);
   }

   public Map<Name, ConstantValue<?>> getAllValueArguments() {
      return (Map)StorageKt.getValue((NotNullLazyValue)this.allValueArguments$delegate, this, $$delegatedProperties[0]);
   }
}
