package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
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

public final class JavaRetentionAnnotationDescriptor extends JavaAnnotationDescriptor {
   static final KProperty<Object>[] $$delegatedProperties = new KProperty[]{(KProperty)Reflection.property1((PropertyReference1)(new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass(JavaRetentionAnnotationDescriptor.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;")))};
   private final NotNullLazyValue allValueArguments$delegate;

   public JavaRetentionAnnotationDescriptor(JavaAnnotation var1, LazyJavaResolverContext var2) {
      Intrinsics.checkNotNullParameter(var1, "annotation");
      Intrinsics.checkNotNullParameter(var2, "c");
      super(var2, var1, StandardNames.FqNames.retention);
      this.allValueArguments$delegate = var2.getStorageManager().createLazyValue((Function0)(new Function0<Map<Name, ? extends ConstantValue<?>>>(this) {
         final JavaRetentionAnnotationDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public final Map<Name, ConstantValue<?>> invoke() {
            ConstantValue var1 = JavaAnnotationTargetMapper.INSTANCE.mapJavaRetentionArgument$descriptors_jvm(this.this$0.getFirstArgument());
            Map var3;
            if (var1 != null) {
               var3 = MapsKt.mapOf(TuplesKt.to(JavaAnnotationMapper.INSTANCE.getRETENTION_ANNOTATION_VALUE$descriptors_jvm(), var1));
            } else {
               var3 = null;
            }

            Map var2 = var3;
            if (var3 == null) {
               var2 = MapsKt.emptyMap();
            }

            return var2;
         }
      }));
   }

   public Map<Name, ConstantValue<?>> getAllValueArguments() {
      return (Map)StorageKt.getValue((NotNullLazyValue)this.allValueArguments$delegate, this, $$delegatedProperties[0]);
   }
}
