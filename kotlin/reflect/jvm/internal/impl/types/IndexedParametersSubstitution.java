package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;

public final class IndexedParametersSubstitution extends TypeSubstitution {
   private final boolean approximateContravariantCapturedTypes;
   private final TypeProjection[] arguments;
   private final TypeParameterDescriptor[] parameters;

   public IndexedParametersSubstitution(List<? extends TypeParameterDescriptor> var1, List<? extends TypeProjection> var2) {
      Intrinsics.checkNotNullParameter(var1, "parameters");
      Intrinsics.checkNotNullParameter(var2, "argumentsList");
      Object[] var3 = ((Collection)var1).toArray(new TypeParameterDescriptor[0]);
      Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      TypeParameterDescriptor[] var4 = (TypeParameterDescriptor[])var3;
      Object[] var5 = ((Collection)var2).toArray(new TypeProjection[0]);
      Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      this(var4, (TypeProjection[])var5, false, 4, (DefaultConstructorMarker)null);
   }

   public IndexedParametersSubstitution(TypeParameterDescriptor[] var1, TypeProjection[] var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "parameters");
      Intrinsics.checkNotNullParameter(var2, "arguments");
      super();
      this.parameters = var1;
      this.arguments = var2;
      this.approximateContravariantCapturedTypes = var3;
      int var4 = var1.length;
      var4 = var2.length;
   }

   // $FF: synthetic method
   public IndexedParametersSubstitution(TypeParameterDescriptor[] var1, TypeProjection[] var2, boolean var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 4) != 0) {
         var3 = false;
      }

      this(var1, var2, var3);
   }

   public boolean approximateContravariantCapturedTypes() {
      return this.approximateContravariantCapturedTypes;
   }

   public TypeProjection get(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      ClassifierDescriptor var4 = var1.getConstructor().getDeclarationDescriptor();
      TypeParameterDescriptor var5;
      if (var4 instanceof TypeParameterDescriptor) {
         var5 = (TypeParameterDescriptor)var4;
      } else {
         var5 = null;
      }

      if (var5 == null) {
         return null;
      } else {
         int var2 = var5.getIndex();
         TypeParameterDescriptor[] var3 = this.parameters;
         return var2 < var3.length && Intrinsics.areEqual(var3[var2].getTypeConstructor(), var5.getTypeConstructor()) ? this.arguments[var2] : null;
      }
   }

   public final TypeProjection[] getArguments() {
      return this.arguments;
   }

   public final TypeParameterDescriptor[] getParameters() {
      return this.parameters;
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.arguments.length == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
