package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;

public final class ModuleCapability<T> {
   private final String name;

   public ModuleCapability(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      super();
      this.name = var1;
   }

   public String toString() {
      return this.name;
   }
}
