package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import java.io.InputStream;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInsPackageFragment;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.builtins.BuiltInsBinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.builtins.ReadPackageFragmentKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragmentImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public final class BuiltInsPackageFragmentImpl extends DeserializedPackageFragmentImpl implements BuiltInsPackageFragment {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final boolean isFallback;

   private BuiltInsPackageFragmentImpl(FqName var1, StorageManager var2, ModuleDescriptor var3, ProtoBuf.PackageFragment var4, BuiltInsBinaryVersion var5, boolean var6) {
      super(var1, var2, var3, var4, (BinaryVersion)var5, (DeserializedContainerSource)null);
      this.isFallback = var6;
   }

   // $FF: synthetic method
   public BuiltInsPackageFragmentImpl(FqName var1, StorageManager var2, ModuleDescriptor var3, ProtoBuf.PackageFragment var4, BuiltInsBinaryVersion var5, boolean var6, DefaultConstructorMarker var7) {
      this(var1, var2, var3, var4, var5, var6);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("builtins package fragment for ");
      var1.append(this.getFqName());
      var1.append(" from ");
      var1.append(DescriptorUtilsKt.getModule((DeclarationDescriptor)this));
      return var1.toString();
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final BuiltInsPackageFragmentImpl create(FqName var1, StorageManager var2, ModuleDescriptor var3, InputStream var4, boolean var5) {
         Intrinsics.checkNotNullParameter(var1, "fqName");
         Intrinsics.checkNotNullParameter(var2, "storageManager");
         Intrinsics.checkNotNullParameter(var3, "module");
         Intrinsics.checkNotNullParameter(var4, "inputStream");
         Pair var8 = ReadPackageFragmentKt.readBuiltinsPackageFragment(var4);
         ProtoBuf.PackageFragment var6 = (ProtoBuf.PackageFragment)var8.component1();
         BuiltInsBinaryVersion var9 = (BuiltInsBinaryVersion)var8.component2();
         if (var6 != null) {
            return new BuiltInsPackageFragmentImpl(var1, var2, var3, var6, var9, var5, (DefaultConstructorMarker)null);
         } else {
            StringBuilder var7 = new StringBuilder();
            var7.append("Kotlin built-in definition format version is not supported: expected ");
            var7.append(BuiltInsBinaryVersion.INSTANCE);
            var7.append(", actual ");
            var7.append(var9);
            var7.append(". Please update Kotlin");
            throw new UnsupportedOperationException(var7.toString());
         }
      }
   }
}
