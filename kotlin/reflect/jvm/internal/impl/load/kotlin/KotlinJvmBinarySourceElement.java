package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.IncompatibleVersionErrorData;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;

public final class KotlinJvmBinarySourceElement implements DeserializedContainerSource {
   private final DeserializedContainerAbiStability abiStability;
   private final KotlinJvmBinaryClass binaryClass;
   private final IncompatibleVersionErrorData<JvmMetadataVersion> incompatibility;
   private final boolean isPreReleaseInvisible;

   public KotlinJvmBinarySourceElement(KotlinJvmBinaryClass var1, IncompatibleVersionErrorData<JvmMetadataVersion> var2, boolean var3, DeserializedContainerAbiStability var4) {
      Intrinsics.checkNotNullParameter(var1, "binaryClass");
      Intrinsics.checkNotNullParameter(var4, "abiStability");
      super();
      this.binaryClass = var1;
      this.incompatibility = var2;
      this.isPreReleaseInvisible = var3;
      this.abiStability = var4;
   }

   public final KotlinJvmBinaryClass getBinaryClass() {
      return this.binaryClass;
   }

   public SourceFile getContainingFile() {
      SourceFile var1 = SourceFile.NO_SOURCE_FILE;
      Intrinsics.checkNotNullExpressionValue(var1, "NO_SOURCE_FILE");
      return var1;
   }

   public String getPresentableString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Class '");
      var1.append(this.binaryClass.getClassId().asSingleFqName().asString());
      var1.append('\'');
      return var1.toString();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getClass().getSimpleName());
      var1.append(": ");
      var1.append(this.binaryClass);
      return var1.toString();
   }
}
