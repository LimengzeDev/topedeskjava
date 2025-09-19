package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.DefaultBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class ErrorTypeConstructor implements TypeConstructor {
   private final String debugText;
   private final String[] formatParams;
   private final ErrorTypeKind kind;

   public ErrorTypeConstructor(ErrorTypeKind var1, String... var2) {
      Intrinsics.checkNotNullParameter(var1, "kind");
      Intrinsics.checkNotNullParameter(var2, "formatParams");
      super();
      this.kind = var1;
      this.formatParams = var2;
      String var3 = ErrorEntity.ERROR_TYPE.getDebugText();
      String var4 = var1.getDebugMessage();
      Object[] var5 = Arrays.copyOf(var2, var2.length);
      var4 = String.format(var4, Arrays.copyOf(var5, var5.length));
      Intrinsics.checkNotNullExpressionValue(var4, "format(this, *args)");
      var4 = String.format(var3, Arrays.copyOf(new Object[]{var4}, 1));
      Intrinsics.checkNotNullExpressionValue(var4, "format(this, *args)");
      this.debugText = var4;
   }

   public KotlinBuiltIns getBuiltIns() {
      return (KotlinBuiltIns)DefaultBuiltIns.Companion.getInstance();
   }

   public ClassifierDescriptor getDeclarationDescriptor() {
      return (ClassifierDescriptor)ErrorUtils.INSTANCE.getErrorClass();
   }

   public final ErrorTypeKind getKind() {
      return this.kind;
   }

   public final String getParam(int var1) {
      return this.formatParams[var1];
   }

   public List<TypeParameterDescriptor> getParameters() {
      return CollectionsKt.emptyList();
   }

   public Collection<KotlinType> getSupertypes() {
      return (Collection)CollectionsKt.emptyList();
   }

   public boolean isDenotable() {
      return false;
   }

   public TypeConstructor refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return (TypeConstructor)this;
   }

   public String toString() {
      return this.debugText;
   }
}
