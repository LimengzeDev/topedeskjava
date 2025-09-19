package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

final class SubtypePathNode {
   private final SubtypePathNode previous;
   private final KotlinType type;

   public SubtypePathNode(KotlinType var1, SubtypePathNode var2) {
      Intrinsics.checkNotNullParameter(var1, "type");
      super();
      this.type = var1;
      this.previous = var2;
   }

   public final SubtypePathNode getPrevious() {
      return this.previous;
   }

   public final KotlinType getType() {
      return this.type;
   }
}
