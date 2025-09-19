package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractLazyTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaAnnotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolverKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class LazyJavaTypeParameterDescriptor extends AbstractLazyTypeParameterDescriptor {
   private final LazyJavaResolverContext c;
   private final JavaTypeParameter javaTypeParameter;

   public LazyJavaTypeParameterDescriptor(LazyJavaResolverContext var1, JavaTypeParameter var2, int var3, DeclarationDescriptor var4) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var2, "javaTypeParameter");
      Intrinsics.checkNotNullParameter(var4, "containingDeclaration");
      super(var1.getStorageManager(), var4, (Annotations)(new LazyJavaAnnotations(var1, (JavaAnnotationOwner)var2, false, 4, (DefaultConstructorMarker)null)), var2.getName(), Variance.INVARIANT, false, var3, SourceElement.NO_SOURCE, var1.getComponents().getSupertypeLoopChecker());
      this.c = var1;
      this.javaTypeParameter = var2;
   }

   private final List<KotlinType> computeNotEnhancedBounds() {
      Collection var1 = this.javaTypeParameter.getUpperBounds();
      if (var1.isEmpty()) {
         SimpleType var6 = this.c.getModule().getBuiltIns().getAnyType();
         Intrinsics.checkNotNullExpressionValue(var6, "c.module.builtIns.anyType");
         SimpleType var4 = this.c.getModule().getBuiltIns().getNullableAnyType();
         Intrinsics.checkNotNullExpressionValue(var4, "c.module.builtIns.nullableAnyType");
         return CollectionsKt.listOf(KotlinTypeFactory.flexibleType(var6, var4));
      } else {
         Iterable var2 = (Iterable)var1;
         var1 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
         Iterator var5 = var2.iterator();

         while(var5.hasNext()) {
            JavaClassifierType var3 = (JavaClassifierType)var5.next();
            var1.add(this.c.getTypeResolver().transformJavaType((JavaType)var3, JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, (TypeParameterDescriptor)this, 1, (Object)null)));
         }

         return (List)var1;
      }
   }

   protected List<KotlinType> processBoundsWithoutCycles(List<? extends KotlinType> var1) {
      Intrinsics.checkNotNullParameter(var1, "bounds");
      return this.c.getComponents().getSignatureEnhancement().enhanceTypeParameterBounds((TypeParameterDescriptor)this, var1, this.c);
   }

   protected void reportSupertypeLoopError(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
   }

   protected List<KotlinType> resolveUpperBounds() {
      return this.computeNotEnhancedBounds();
   }
}
