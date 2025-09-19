package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameter;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;

public final class LazyJavaTypeParameterResolver implements TypeParameterResolver {
   private final LazyJavaResolverContext c;
   private final DeclarationDescriptor containingDeclaration;
   private final MemoizedFunctionToNullable<JavaTypeParameter, LazyJavaTypeParameterDescriptor> resolve;
   private final Map<JavaTypeParameter, Integer> typeParameters;
   private final int typeParametersIndexOffset;

   public LazyJavaTypeParameterResolver(LazyJavaResolverContext var1, DeclarationDescriptor var2, JavaTypeParameterListOwner var3, int var4) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var2, "containingDeclaration");
      Intrinsics.checkNotNullParameter(var3, "typeParameterOwner");
      super();
      this.c = var1;
      this.containingDeclaration = var2;
      this.typeParametersIndexOffset = var4;
      this.typeParameters = CollectionsKt.mapToIndex((Iterable)var3.getTypeParameters());
      this.resolve = var1.getStorageManager().createMemoizedFunctionWithNullableValues((Function1)(new Function1<JavaTypeParameter, LazyJavaTypeParameterDescriptor>(this) {
         final LazyJavaTypeParameterResolver this$0;

         {
            this.this$0 = var1;
         }

         public final LazyJavaTypeParameterDescriptor invoke(JavaTypeParameter var1) {
            Intrinsics.checkNotNullParameter(var1, "typeParameter");
            Integer var4 = (Integer)this.this$0.typeParameters.get(var1);
            LazyJavaTypeParameterDescriptor var5;
            if (var4 != null) {
               LazyJavaTypeParameterResolver var3 = this.this$0;
               int var2 = ((Number)var4).intValue();
               var5 = new LazyJavaTypeParameterDescriptor(ContextKt.copyWithNewDefaultTypeQualifiers(ContextKt.child(var3.c, (TypeParameterResolver)var3), var3.containingDeclaration.getAnnotations()), var1, var3.typeParametersIndexOffset + var2, var3.containingDeclaration);
            } else {
               var5 = null;
            }

            return var5;
         }
      }));
   }

   public TypeParameterDescriptor resolveTypeParameter(JavaTypeParameter var1) {
      Intrinsics.checkNotNullParameter(var1, "javaTypeParameter");
      LazyJavaTypeParameterDescriptor var2 = (LazyJavaTypeParameterDescriptor)this.resolve.invoke(var1);
      TypeParameterDescriptor var3;
      if (var2 != null) {
         var3 = (TypeParameterDescriptor)var2;
      } else {
         var3 = this.c.getTypeParameterResolver().resolveTypeParameter(var1);
      }

      return var3;
   }
}
