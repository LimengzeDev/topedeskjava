package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.Variance;

final class CapturedTypeParameterDescriptor implements TypeParameterDescriptor {
   private final DeclarationDescriptor declarationDescriptor;
   private final int declaredTypeParametersCount;
   private final TypeParameterDescriptor originalDescriptor;

   public CapturedTypeParameterDescriptor(TypeParameterDescriptor var1, DeclarationDescriptor var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "originalDescriptor");
      Intrinsics.checkNotNullParameter(var2, "declarationDescriptor");
      super();
      this.originalDescriptor = var1;
      this.declarationDescriptor = var2;
      this.declaredTypeParametersCount = var3;
   }

   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return this.originalDescriptor.accept(var1, var2);
   }

   public Annotations getAnnotations() {
      return this.originalDescriptor.getAnnotations();
   }

   public DeclarationDescriptor getContainingDeclaration() {
      return this.declarationDescriptor;
   }

   public SimpleType getDefaultType() {
      return this.originalDescriptor.getDefaultType();
   }

   public int getIndex() {
      return this.declaredTypeParametersCount + this.originalDescriptor.getIndex();
   }

   public Name getName() {
      return this.originalDescriptor.getName();
   }

   public TypeParameterDescriptor getOriginal() {
      TypeParameterDescriptor var1 = this.originalDescriptor.getOriginal();
      Intrinsics.checkNotNullExpressionValue(var1, "originalDescriptor.original");
      return var1;
   }

   public SourceElement getSource() {
      return this.originalDescriptor.getSource();
   }

   public StorageManager getStorageManager() {
      return this.originalDescriptor.getStorageManager();
   }

   public TypeConstructor getTypeConstructor() {
      return this.originalDescriptor.getTypeConstructor();
   }

   public List<KotlinType> getUpperBounds() {
      return this.originalDescriptor.getUpperBounds();
   }

   public Variance getVariance() {
      return this.originalDescriptor.getVariance();
   }

   public boolean isCapturedFromOuterDeclaration() {
      return true;
   }

   public boolean isReified() {
      return this.originalDescriptor.isReified();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.originalDescriptor);
      var1.append("[inner-copy]");
      return var1.toString();
   }
}
