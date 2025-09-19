package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.IncompatibleVersionErrorData;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.text.StringsKt;

public final class JvmPackagePartSource implements DeserializedContainerSource {
   private final DeserializedContainerAbiStability abiStability;
   private final JvmClassName className;
   private final JvmClassName facadeClassName;
   private final IncompatibleVersionErrorData<JvmMetadataVersion> incompatibility;
   private final boolean isPreReleaseInvisible;
   private final KotlinJvmBinaryClass knownJvmBinaryClass;
   private final String moduleName;

   public JvmPackagePartSource(KotlinJvmBinaryClass var1, ProtoBuf.Package var2, NameResolver var3, IncompatibleVersionErrorData<JvmMetadataVersion> var4, boolean var5, DeserializedContainerAbiStability var6) {
      Intrinsics.checkNotNullParameter(var1, "kotlinClass");
      Intrinsics.checkNotNullParameter(var2, "packageProto");
      Intrinsics.checkNotNullParameter(var3, "nameResolver");
      Intrinsics.checkNotNullParameter(var6, "abiStability");
      JvmClassName var10 = JvmClassName.byClassId(var1.getClassId());
      Intrinsics.checkNotNullExpressionValue(var10, "byClassId(kotlinClass.classId)");
      String var11 = var1.getClassHeader().getMultifileClassName();
      Object var9 = null;
      JvmClassName var8 = (JvmClassName)var9;
      if (var11 != null) {
         boolean var7;
         if (((CharSequence)var11).length() > 0) {
            var7 = true;
         } else {
            var7 = false;
         }

         var8 = (JvmClassName)var9;
         if (var7) {
            var8 = JvmClassName.byInternalName(var11);
         }
      }

      this(var10, var8, var2, var3, var4, var5, var6, var1);
   }

   public JvmPackagePartSource(JvmClassName var1, JvmClassName var2, ProtoBuf.Package var3, NameResolver var4, IncompatibleVersionErrorData<JvmMetadataVersion> var5, boolean var6, DeserializedContainerAbiStability var7, KotlinJvmBinaryClass var8) {
      String var11;
      label11: {
         Intrinsics.checkNotNullParameter(var1, "className");
         Intrinsics.checkNotNullParameter(var3, "packageProto");
         Intrinsics.checkNotNullParameter(var4, "nameResolver");
         Intrinsics.checkNotNullParameter(var7, "abiStability");
         super();
         this.className = var1;
         this.facadeClassName = var2;
         this.incompatibility = var5;
         this.isPreReleaseInvisible = var6;
         this.abiStability = var7;
         this.knownJvmBinaryClass = var8;
         GeneratedMessageLite.ExtendableMessage var9 = (GeneratedMessageLite.ExtendableMessage)var3;
         GeneratedMessageLite.GeneratedExtension var12 = JvmProtoBuf.packageModuleName;
         Intrinsics.checkNotNullExpressionValue(var12, "packageModuleName");
         Integer var10 = (Integer)ProtoBufUtilKt.getExtensionOrNull(var9, var12);
         if (var10 != null) {
            String var13 = var4.getString(((Number)var10).intValue());
            var11 = var13;
            if (var13 != null) {
               break label11;
            }
         }

         var11 = "main";
      }

      this.moduleName = var11;
   }

   public final ClassId getClassId() {
      return new ClassId(this.getClassName().getPackageFqName(), this.getSimpleName());
   }

   public JvmClassName getClassName() {
      return this.className;
   }

   public SourceFile getContainingFile() {
      SourceFile var1 = SourceFile.NO_SOURCE_FILE;
      Intrinsics.checkNotNullExpressionValue(var1, "NO_SOURCE_FILE");
      return var1;
   }

   public JvmClassName getFacadeClassName() {
      return this.facadeClassName;
   }

   public final KotlinJvmBinaryClass getKnownJvmBinaryClass() {
      return this.knownJvmBinaryClass;
   }

   public String getPresentableString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Class '");
      var1.append(this.getClassId().asSingleFqName().asString());
      var1.append('\'');
      return var1.toString();
   }

   public final Name getSimpleName() {
      String var1 = this.getClassName().getInternalName();
      Intrinsics.checkNotNullExpressionValue(var1, "className.internalName");
      Name var2 = Name.identifier(StringsKt.substringAfterLast$default(var1, '/', (String)null, 2, (Object)null));
      Intrinsics.checkNotNullExpressionValue(var2, "identifier(className.int….substringAfterLast('/'))");
      return var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getClass().getSimpleName());
      var1.append(": ");
      var1.append(this.getClassName());
      return var1.toString();
   }
}
