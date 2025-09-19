package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PredefinedFunctionEnhancementInfo {
   private final List<TypeEnhancementInfo> parametersInfo;
   private final TypeEnhancementInfo returnTypeInfo;

   public PredefinedFunctionEnhancementInfo() {
      this((TypeEnhancementInfo)null, (List)null, 3, (DefaultConstructorMarker)null);
   }

   public PredefinedFunctionEnhancementInfo(TypeEnhancementInfo var1, List<TypeEnhancementInfo> var2) {
      Intrinsics.checkNotNullParameter(var2, "parametersInfo");
      super();
      this.returnTypeInfo = var1;
      this.parametersInfo = var2;
   }

   // $FF: synthetic method
   public PredefinedFunctionEnhancementInfo(TypeEnhancementInfo var1, List var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = null;
      }

      if ((var3 & 2) != 0) {
         var2 = CollectionsKt.emptyList();
      }

      this(var1, var2);
   }

   public final List<TypeEnhancementInfo> getParametersInfo() {
      return this.parametersInfo;
   }

   public final TypeEnhancementInfo getReturnTypeInfo() {
      return this.returnTypeInfo;
   }
}
