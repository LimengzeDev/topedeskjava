package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

public final class TypeEnhancementInfo {
   private final Map<Integer, JavaTypeQualifiers> map;

   public TypeEnhancementInfo(Map<Integer, JavaTypeQualifiers> var1) {
      Intrinsics.checkNotNullParameter(var1, "map");
      super();
      this.map = var1;
   }

   public final Map<Integer, JavaTypeQualifiers> getMap() {
      return this.map;
   }
}
