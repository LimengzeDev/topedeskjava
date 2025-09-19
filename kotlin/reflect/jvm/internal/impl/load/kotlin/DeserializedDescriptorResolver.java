package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Set;
import kotlin.Pair;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassData;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.IncompatibleVersionErrorData;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPackageMemberScope;

public final class DeserializedDescriptorResolver {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final JvmMetadataVersion KOTLIN_1_1_EAP_METADATA_VERSION;
   private static final JvmMetadataVersion KOTLIN_1_3_M1_METADATA_VERSION;
   private static final JvmMetadataVersion KOTLIN_1_3_RC_METADATA_VERSION;
   private static final Set<KotlinClassHeader.Kind> KOTLIN_CLASS;
   private static final Set<KotlinClassHeader.Kind> KOTLIN_FILE_FACADE_OR_MULTIFILE_CLASS_PART;
   public DeserializationComponents components;

   static {
      KOTLIN_CLASS = SetsKt.setOf(KotlinClassHeader.Kind.CLASS);
      KOTLIN_FILE_FACADE_OR_MULTIFILE_CLASS_PART = SetsKt.setOf(new KotlinClassHeader.Kind[]{KotlinClassHeader.Kind.FILE_FACADE, KotlinClassHeader.Kind.MULTIFILE_CLASS_PART});
      KOTLIN_1_1_EAP_METADATA_VERSION = new JvmMetadataVersion(new int[]{1, 1, 2});
      KOTLIN_1_3_M1_METADATA_VERSION = new JvmMetadataVersion(new int[]{1, 1, 11});
      KOTLIN_1_3_RC_METADATA_VERSION = new JvmMetadataVersion(new int[]{1, 1, 13});
   }

   private final DeserializedContainerAbiStability getAbiStability(KotlinJvmBinaryClass var1) {
      DeserializedContainerAbiStability var2;
      if (this.getComponents().getConfiguration().getAllowUnstableDependencies()) {
         var2 = DeserializedContainerAbiStability.STABLE;
      } else if (var1.getClassHeader().isUnstableFirBinary()) {
         var2 = DeserializedContainerAbiStability.FIR_UNSTABLE;
      } else if (var1.getClassHeader().isUnstableJvmIrBinary()) {
         var2 = DeserializedContainerAbiStability.IR_UNSTABLE;
      } else {
         var2 = DeserializedContainerAbiStability.STABLE;
      }

      return var2;
   }

   private final IncompatibleVersionErrorData<JvmMetadataVersion> getIncompatibility(KotlinJvmBinaryClass var1) {
      return !this.getSkipMetadataVersionCheck() && !var1.getClassHeader().getMetadataVersion().isCompatible() ? new IncompatibleVersionErrorData(var1.getClassHeader().getMetadataVersion(), JvmMetadataVersion.INSTANCE, var1.getLocation(), var1.getClassId()) : null;
   }

   private final boolean getSkipMetadataVersionCheck() {
      return this.getComponents().getConfiguration().getSkipMetadataVersionCheck();
   }

   private final boolean isCompiledWith13M1(KotlinJvmBinaryClass var1) {
      boolean var2;
      if (!this.getComponents().getConfiguration().getSkipPrereleaseCheck() && var1.getClassHeader().isPreRelease() && Intrinsics.areEqual(var1.getClassHeader().getMetadataVersion(), KOTLIN_1_3_M1_METADATA_VERSION)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private final boolean isPreReleaseInvisible(KotlinJvmBinaryClass var1) {
      boolean var2;
      if ((!this.getComponents().getConfiguration().getReportErrorsOnPreReleaseDependencies() || !var1.getClassHeader().isPreRelease() && !Intrinsics.areEqual(var1.getClassHeader().getMetadataVersion(), KOTLIN_1_1_EAP_METADATA_VERSION)) && !this.isCompiledWith13M1(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private final String[] readData(KotlinJvmBinaryClass var1, Set<? extends KotlinClassHeader.Kind> var2) {
      KotlinClassHeader var4 = var1.getClassHeader();
      String[] var3 = var4.getData();
      String[] var5 = var3;
      if (var3 == null) {
         var5 = var4.getIncompatibleData();
      }

      if (var5 == null || !var2.contains(var4.getKind())) {
         var5 = null;
      }

      return var5;
   }

   public final MemberScope createKotlinPackagePartScope(PackageFragmentDescriptor var1, KotlinJvmBinaryClass var2) {
      Intrinsics.checkNotNullParameter(var1, "descriptor");
      Intrinsics.checkNotNullParameter(var2, "kotlinClass");
      String[] var3 = this.readData(var2, KOTLIN_FILE_FACADE_OR_MULTIFILE_CLASS_PART);
      if (var3 == null) {
         return null;
      } else {
         String[] var4 = var2.getClassHeader().getStrings();
         if (var4 == null) {
            return null;
         } else {
            boolean var11 = false;

            Pair var16;
            try {
               var11 = true;
               var16 = JvmProtoBufUtil.readPackageDataFrom(var3, var4);
               var11 = false;
            } catch (InvalidProtocolBufferException var12) {
               StringBuilder var15 = new StringBuilder();
               var15.append("Could not read data from ");
               var15.append(var2.getLocation());
               IllegalStateException var5 = new IllegalStateException(var15.toString(), (Throwable)var12);
               throw var5;
            } finally {
               if (var11) {
                  label67:
                  if (!this.getSkipMetadataVersionCheck() && !var2.getClassHeader().getMetadataVersion().isCompatible()) {
                     var16 = null;
                     break label67;
                  }
               }
            }

            if (var16 == null) {
               return null;
            } else {
               JvmNameResolver var17 = (JvmNameResolver)var16.component1();
               ProtoBuf.Package var18 = (ProtoBuf.Package)var16.component2();
               NameResolver var19 = (NameResolver)var17;
               JvmPackagePartSource var20 = new JvmPackagePartSource(var2, var18, var19, this.getIncompatibility(var2), this.isPreReleaseInvisible(var2), this.getAbiStability(var2));
               BinaryVersion var8 = (BinaryVersion)var2.getClassHeader().getMetadataVersion();
               DeserializedContainerSource var7 = (DeserializedContainerSource)var20;
               DeserializationComponents var14 = this.getComponents();
               StringBuilder var6 = new StringBuilder();
               var6.append("scope for ");
               var6.append(var20);
               var6.append(" in ");
               var6.append(var1);
               return (MemberScope)(new DeserializedPackageMemberScope(var1, var18, var19, var8, var7, var14, var6.toString(), (Function0)null.INSTANCE));
            }
         }
      }
   }

   public final DeserializationComponents getComponents() {
      DeserializationComponents var1 = this.components;
      if (var1 != null) {
         return var1;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("components");
         return null;
      }
   }

   public final ClassData readClassData$descriptors_jvm(KotlinJvmBinaryClass var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinClass");
      String[] var2 = this.readData(var1, KOTLIN_CLASS);
      if (var2 == null) {
         return null;
      } else {
         String[] var3 = var1.getClassHeader().getStrings();
         if (var3 == null) {
            return null;
         } else {
            boolean var7 = false;

            Pair var11;
            try {
               var7 = true;
               var11 = JvmProtoBufUtil.readClassDataFrom(var2, var3);
               var7 = false;
            } catch (InvalidProtocolBufferException var8) {
               StringBuilder var12 = new StringBuilder();
               var12.append("Could not read data from ");
               var12.append(var1.getLocation());
               IllegalStateException var10 = new IllegalStateException(var12.toString(), (Throwable)var8);
               throw var10;
            } finally {
               if (var7) {
                  label67:
                  if (!this.getSkipMetadataVersionCheck() && !var1.getClassHeader().getMetadataVersion().isCompatible()) {
                     var11 = null;
                     break label67;
                  }
               }
            }

            if (var11 == null) {
               return null;
            } else {
               JvmNameResolver var13 = (JvmNameResolver)var11.component1();
               ProtoBuf.Class var14 = (ProtoBuf.Class)var11.component2();
               KotlinJvmBinarySourceElement var4 = new KotlinJvmBinarySourceElement(var1, this.getIncompatibility(var1), this.isPreReleaseInvisible(var1), this.getAbiStability(var1));
               return new ClassData((NameResolver)var13, var14, (BinaryVersion)var1.getClassHeader().getMetadataVersion(), (SourceElement)var4);
            }
         }
      }
   }

   public final ClassDescriptor resolveClass(KotlinJvmBinaryClass var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinClass");
      ClassData var2 = this.readClassData$descriptors_jvm(var1);
      return var2 == null ? null : this.getComponents().getClassDeserializer().deserializeClass(var1.getClassId(), var2);
   }

   public final void setComponents(DeserializationComponentsForJava var1) {
      Intrinsics.checkNotNullParameter(var1, "components");
      this.setComponents(var1.getComponents());
   }

   public final void setComponents(DeserializationComponents var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.components = var1;
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final JvmMetadataVersion getKOTLIN_1_3_RC_METADATA_VERSION$descriptors_jvm() {
         return DeserializedDescriptorResolver.KOTLIN_1_3_RC_METADATA_VERSION;
      }
   }
}
