package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

public final class ProtoEnumFlagsUtilsKt {
   public static final DescriptorVisibility descriptorVisibility(ProtoEnumFlags var0, ProtoBuf.Visibility var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var2;
      if (var1 == null) {
         var2 = -1;
      } else {
         var2 = ProtoEnumFlagsUtilsKt.WhenMappings.$EnumSwitchMapping$2[var1.ordinal()];
      }

      DescriptorVisibility var3;
      switch (var2) {
         case 1:
            var3 = DescriptorVisibilities.INTERNAL;
            Intrinsics.checkNotNullExpressionValue(var3, "INTERNAL");
            break;
         case 2:
            var3 = DescriptorVisibilities.PRIVATE;
            Intrinsics.checkNotNullExpressionValue(var3, "PRIVATE");
            break;
         case 3:
            var3 = DescriptorVisibilities.PRIVATE_TO_THIS;
            Intrinsics.checkNotNullExpressionValue(var3, "PRIVATE_TO_THIS");
            break;
         case 4:
            var3 = DescriptorVisibilities.PROTECTED;
            Intrinsics.checkNotNullExpressionValue(var3, "PROTECTED");
            break;
         case 5:
            var3 = DescriptorVisibilities.PUBLIC;
            Intrinsics.checkNotNullExpressionValue(var3, "PUBLIC");
            break;
         case 6:
            var3 = DescriptorVisibilities.LOCAL;
            Intrinsics.checkNotNullExpressionValue(var3, "LOCAL");
            break;
         default:
            var3 = DescriptorVisibilities.PRIVATE;
            Intrinsics.checkNotNullExpressionValue(var3, "PRIVATE");
      }

      return var3;
   }

   public static final CallableMemberDescriptor.Kind memberKind(ProtoEnumFlags var0, ProtoBuf.MemberKind var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var2;
      if (var1 == null) {
         var2 = -1;
      } else {
         var2 = ProtoEnumFlagsUtilsKt.WhenMappings.$EnumSwitchMapping$0[var1.ordinal()];
      }

      CallableMemberDescriptor.Kind var3;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               if (var2 != 4) {
                  var3 = CallableMemberDescriptor.Kind.DECLARATION;
               } else {
                  var3 = CallableMemberDescriptor.Kind.SYNTHESIZED;
               }
            } else {
               var3 = CallableMemberDescriptor.Kind.DELEGATION;
            }
         } else {
            var3 = CallableMemberDescriptor.Kind.FAKE_OVERRIDE;
         }
      } else {
         var3 = CallableMemberDescriptor.Kind.DECLARATION;
      }

      return var3;
   }

   // $FF: synthetic class
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;
      public static final int[] $EnumSwitchMapping$1;
      public static final int[] $EnumSwitchMapping$2;

      static {
         int[] var0 = new int[ProtoBuf.MemberKind.values().length];
         var0[ProtoBuf.MemberKind.DECLARATION.ordinal()] = 1;
         var0[ProtoBuf.MemberKind.FAKE_OVERRIDE.ordinal()] = 2;
         var0[ProtoBuf.MemberKind.DELEGATION.ordinal()] = 3;
         var0[ProtoBuf.MemberKind.SYNTHESIZED.ordinal()] = 4;
         $EnumSwitchMapping$0 = var0;
         var0 = new int[CallableMemberDescriptor.Kind.values().length];
         var0[CallableMemberDescriptor.Kind.DECLARATION.ordinal()] = 1;
         var0[CallableMemberDescriptor.Kind.FAKE_OVERRIDE.ordinal()] = 2;
         var0[CallableMemberDescriptor.Kind.DELEGATION.ordinal()] = 3;
         var0[CallableMemberDescriptor.Kind.SYNTHESIZED.ordinal()] = 4;
         $EnumSwitchMapping$1 = var0;
         var0 = new int[ProtoBuf.Visibility.values().length];
         var0[ProtoBuf.Visibility.INTERNAL.ordinal()] = 1;
         var0[ProtoBuf.Visibility.PRIVATE.ordinal()] = 2;
         var0[ProtoBuf.Visibility.PRIVATE_TO_THIS.ordinal()] = 3;
         var0[ProtoBuf.Visibility.PROTECTED.ordinal()] = 4;
         var0[ProtoBuf.Visibility.PUBLIC.ordinal()] = 5;
         var0[ProtoBuf.Visibility.LOCAL.ordinal()] = 6;
         $EnumSwitchMapping$2 = var0;
      }
   }
}
