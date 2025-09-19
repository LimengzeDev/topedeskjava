package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;

public final class JvmMetadataVersion extends BinaryVersion {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final JvmMetadataVersion INSTANCE = new JvmMetadataVersion(new int[]{1, 7, 1});
   public static final JvmMetadataVersion INVALID_VERSION = new JvmMetadataVersion(new int[0]);
   private final boolean isStrictSemantics;

   public JvmMetadataVersion(int... var1) {
      Intrinsics.checkNotNullParameter(var1, "numbers");
      this(var1, false);
   }

   public JvmMetadataVersion(int[] var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "versionArray");
      super(Arrays.copyOf(var1, var1.length));
      this.isStrictSemantics = var2;
   }

   public boolean isCompatible() {
      int var1 = this.getMajor();
      boolean var4 = false;
      boolean var3;
      if (var1 == 1) {
         var3 = var4;
         if (this.getMinor() == 0) {
            return var3;
         }
      }

      boolean var2;
      if (this.isStrictSemantics) {
         var2 = this.isCompatibleTo((BinaryVersion)INSTANCE);
      } else {
         var1 = this.getMajor();
         JvmMetadataVersion var5 = INSTANCE;
         if (var1 == var5.getMajor() && this.getMinor() <= var5.getMinor() + 1) {
            var2 = true;
         } else {
            var2 = false;
         }
      }

      var3 = var4;
      if (var2) {
         var3 = true;
      }

      return var3;
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
