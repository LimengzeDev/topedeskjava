package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;

public abstract class Visibility {
   private final boolean isPublicAPI;
   private final String name;

   protected Visibility(String var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      super();
      this.name = var1;
      this.isPublicAPI = var2;
   }

   public Integer compareTo(Visibility var1) {
      Intrinsics.checkNotNullParameter(var1, "visibility");
      return Visibilities.INSTANCE.compareLocal$compiler_common(this, var1);
   }

   public String getInternalDisplayName() {
      return this.name;
   }

   public final boolean isPublicAPI() {
      return this.isPublicAPI;
   }

   public Visibility normalize() {
      return this;
   }

   public final String toString() {
      return this.getInternalDisplayName();
   }
}
