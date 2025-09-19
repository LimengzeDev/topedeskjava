package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;

public final class KotlinJvmBinaryPackageSourceElement implements SourceElement {
   private final LazyJavaPackageFragment packageFragment;

   public KotlinJvmBinaryPackageSourceElement(LazyJavaPackageFragment var1) {
      Intrinsics.checkNotNullParameter(var1, "packageFragment");
      super();
      this.packageFragment = var1;
   }

   public SourceFile getContainingFile() {
      SourceFile var1 = SourceFile.NO_SOURCE_FILE;
      Intrinsics.checkNotNullExpressionValue(var1, "NO_SOURCE_FILE");
      return var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.packageFragment);
      var1.append(": ");
      var1.append(this.packageFragment.getBinaryClasses$descriptors_jvm().keySet());
      return var1.toString();
   }
}
