package kotlin.reflect.jvm.internal.impl.incremental;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LocationInfo;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.incremental.components.Position;
import kotlin.reflect.jvm.internal.impl.incremental.components.ScopeKind;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;

public final class UtilsKt {
   public static final void record(LookupTracker var0, LookupLocation var1, ClassDescriptor var2, Name var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "from");
      Intrinsics.checkNotNullParameter(var2, "scopeOwner");
      Intrinsics.checkNotNullParameter(var3, "name");
      if (var0 != LookupTracker.DO_NOTHING.INSTANCE) {
         LocationInfo var4 = var1.getLocation();
         if (var4 != null) {
            Position var6;
            if (var0.getRequiresPosition()) {
               var6 = var4.getPosition();
            } else {
               var6 = Position.Companion.getNO_POSITION();
            }

            String var9 = var4.getFilePath();
            String var5 = DescriptorUtils.getFqName((DeclarationDescriptor)var2).asString();
            Intrinsics.checkNotNullExpressionValue(var5, "getFqName(scopeOwner).asString()");
            ScopeKind var7 = ScopeKind.CLASSIFIER;
            String var8 = var3.asString();
            Intrinsics.checkNotNullExpressionValue(var8, "name.asString()");
            var0.record(var9, var6, var5, var7, var8);
         }
      }
   }

   public static final void record(LookupTracker var0, LookupLocation var1, PackageFragmentDescriptor var2, Name var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "from");
      Intrinsics.checkNotNullParameter(var2, "scopeOwner");
      Intrinsics.checkNotNullParameter(var3, "name");
      String var4 = var2.getFqName().asString();
      Intrinsics.checkNotNullExpressionValue(var4, "scopeOwner.fqName.asString()");
      String var5 = var3.asString();
      Intrinsics.checkNotNullExpressionValue(var5, "name.asString()");
      recordPackageLookup(var0, var1, var4, var5);
   }

   public static final void recordPackageLookup(LookupTracker var0, LookupLocation var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "from");
      Intrinsics.checkNotNullParameter(var2, "packageFqName");
      Intrinsics.checkNotNullParameter(var3, "name");
      if (var0 != LookupTracker.DO_NOTHING.INSTANCE) {
         LocationInfo var4 = var1.getLocation();
         if (var4 != null) {
            Position var5;
            if (var0.getRequiresPosition()) {
               var5 = var4.getPosition();
            } else {
               var5 = Position.Companion.getNO_POSITION();
            }

            var0.record(var4.getFilePath(), var5, var2, ScopeKind.PACKAGE, var3);
         }
      }
   }
}
