package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolver;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public final class LazyJavaResolverContext {
   private final JavaResolverComponents components;
   private final Lazy defaultTypeQualifiers$delegate;
   private final Lazy<JavaTypeQualifiersByElementType> delegateForDefaultTypeQualifiers;
   private final TypeParameterResolver typeParameterResolver;
   private final JavaTypeResolver typeResolver;

   public LazyJavaResolverContext(JavaResolverComponents var1, TypeParameterResolver var2, Lazy<JavaTypeQualifiersByElementType> var3) {
      Intrinsics.checkNotNullParameter(var1, "components");
      Intrinsics.checkNotNullParameter(var2, "typeParameterResolver");
      Intrinsics.checkNotNullParameter(var3, "delegateForDefaultTypeQualifiers");
      super();
      this.components = var1;
      this.typeParameterResolver = var2;
      this.delegateForDefaultTypeQualifiers = var3;
      this.defaultTypeQualifiers$delegate = var3;
      this.typeResolver = new JavaTypeResolver(this, var2);
   }

   public final JavaResolverComponents getComponents() {
      return this.components;
   }

   public final JavaTypeQualifiersByElementType getDefaultTypeQualifiers() {
      return (JavaTypeQualifiersByElementType)this.defaultTypeQualifiers$delegate.getValue();
   }

   public final Lazy<JavaTypeQualifiersByElementType> getDelegateForDefaultTypeQualifiers$descriptors_jvm() {
      return this.delegateForDefaultTypeQualifiers;
   }

   public final ModuleDescriptor getModule() {
      return this.components.getModule();
   }

   public final StorageManager getStorageManager() {
      return this.components.getStorageManager();
   }

   public final TypeParameterResolver getTypeParameterResolver() {
      return this.typeParameterResolver;
   }

   public final JavaTypeResolver getTypeResolver() {
      return this.typeResolver;
   }
}
