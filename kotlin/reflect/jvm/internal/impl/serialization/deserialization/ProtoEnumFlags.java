package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class ProtoEnumFlags {
   public static final ProtoEnumFlags INSTANCE = new ProtoEnumFlags();

   private ProtoEnumFlags() {
   }

   public final ClassKind classKind(ProtoBuf.Class.Kind var1) {
      int var2;
      if (var1 == null) {
         var2 = -1;
      } else {
         var2 = ProtoEnumFlags.WhenMappings.$EnumSwitchMapping$3[var1.ordinal()];
      }

      ClassKind var3;
      switch (var2) {
         case 1:
            var3 = ClassKind.CLASS;
            break;
         case 2:
            var3 = ClassKind.INTERFACE;
            break;
         case 3:
            var3 = ClassKind.ENUM_CLASS;
            break;
         case 4:
            var3 = ClassKind.ENUM_ENTRY;
            break;
         case 5:
            var3 = ClassKind.ANNOTATION_CLASS;
            break;
         case 6:
         case 7:
            var3 = ClassKind.OBJECT;
            break;
         default:
            var3 = ClassKind.CLASS;
      }

      return var3;
   }

   public final Modality modality(ProtoBuf.Modality var1) {
      int var2;
      if (var1 == null) {
         var2 = -1;
      } else {
         var2 = ProtoEnumFlags.WhenMappings.$EnumSwitchMapping$0[var1.ordinal()];
      }

      Modality var3;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               if (var2 != 4) {
                  var3 = Modality.FINAL;
               } else {
                  var3 = Modality.SEALED;
               }
            } else {
               var3 = Modality.ABSTRACT;
            }
         } else {
            var3 = Modality.OPEN;
         }
      } else {
         var3 = Modality.FINAL;
      }

      return var3;
   }

   public final Variance variance(ProtoBuf.Type.Argument.Projection var1) {
      Intrinsics.checkNotNullParameter(var1, "projection");
      int var2 = ProtoEnumFlags.WhenMappings.$EnumSwitchMapping$6[var1.ordinal()];
      Variance var4;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               if (var2 != 4) {
                  throw new NoWhenBranchMatchedException();
               }

               StringBuilder var3 = new StringBuilder();
               var3.append("Only IN, OUT and INV are supported. Actual argument: ");
               var3.append(var1);
               throw new IllegalArgumentException(var3.toString());
            }

            var4 = Variance.INVARIANT;
         } else {
            var4 = Variance.OUT_VARIANCE;
         }
      } else {
         var4 = Variance.IN_VARIANCE;
      }

      return var4;
   }

   public final Variance variance(ProtoBuf.TypeParameter.Variance var1) {
      Intrinsics.checkNotNullParameter(var1, "variance");
      int var2 = ProtoEnumFlags.WhenMappings.$EnumSwitchMapping$5[var1.ordinal()];
      Variance var3;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               throw new NoWhenBranchMatchedException();
            }

            var3 = Variance.INVARIANT;
         } else {
            var3 = Variance.OUT_VARIANCE;
         }
      } else {
         var3 = Variance.IN_VARIANCE;
      }

      return var3;
   }

   // $FF: synthetic class
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;
      public static final int[] $EnumSwitchMapping$1;
      public static final int[] $EnumSwitchMapping$2;
      public static final int[] $EnumSwitchMapping$3;
      public static final int[] $EnumSwitchMapping$4;
      public static final int[] $EnumSwitchMapping$5;
      public static final int[] $EnumSwitchMapping$6;
      public static final int[] $EnumSwitchMapping$7;

      static {
         int[] var0 = new int[ProtoBuf.Modality.values().length];
         var0[ProtoBuf.Modality.FINAL.ordinal()] = 1;
         var0[ProtoBuf.Modality.OPEN.ordinal()] = 2;
         var0[ProtoBuf.Modality.ABSTRACT.ordinal()] = 3;
         var0[ProtoBuf.Modality.SEALED.ordinal()] = 4;
         $EnumSwitchMapping$0 = var0;
         var0 = new int[Modality.values().length];
         var0[Modality.FINAL.ordinal()] = 1;
         var0[Modality.OPEN.ordinal()] = 2;
         var0[Modality.ABSTRACT.ordinal()] = 3;
         var0[Modality.SEALED.ordinal()] = 4;
         $EnumSwitchMapping$1 = var0;
         var0 = new int[ProtoBuf.Visibility.values().length];
         var0[ProtoBuf.Visibility.INTERNAL.ordinal()] = 1;
         var0[ProtoBuf.Visibility.PRIVATE.ordinal()] = 2;
         var0[ProtoBuf.Visibility.PRIVATE_TO_THIS.ordinal()] = 3;
         var0[ProtoBuf.Visibility.PROTECTED.ordinal()] = 4;
         var0[ProtoBuf.Visibility.PUBLIC.ordinal()] = 5;
         var0[ProtoBuf.Visibility.LOCAL.ordinal()] = 6;
         $EnumSwitchMapping$2 = var0;
         var0 = new int[ProtoBuf.Class.Kind.values().length];
         var0[ProtoBuf.Class.Kind.CLASS.ordinal()] = 1;
         var0[ProtoBuf.Class.Kind.INTERFACE.ordinal()] = 2;
         var0[ProtoBuf.Class.Kind.ENUM_CLASS.ordinal()] = 3;
         var0[ProtoBuf.Class.Kind.ENUM_ENTRY.ordinal()] = 4;
         var0[ProtoBuf.Class.Kind.ANNOTATION_CLASS.ordinal()] = 5;
         var0[ProtoBuf.Class.Kind.OBJECT.ordinal()] = 6;
         var0[ProtoBuf.Class.Kind.COMPANION_OBJECT.ordinal()] = 7;
         $EnumSwitchMapping$3 = var0;
         var0 = new int[ClassKind.values().length];
         var0[ClassKind.CLASS.ordinal()] = 1;
         var0[ClassKind.INTERFACE.ordinal()] = 2;
         var0[ClassKind.ENUM_CLASS.ordinal()] = 3;
         var0[ClassKind.ENUM_ENTRY.ordinal()] = 4;
         var0[ClassKind.ANNOTATION_CLASS.ordinal()] = 5;
         var0[ClassKind.OBJECT.ordinal()] = 6;
         $EnumSwitchMapping$4 = var0;
         var0 = new int[ProtoBuf.TypeParameter.Variance.values().length];
         var0[ProtoBuf.TypeParameter.Variance.IN.ordinal()] = 1;
         var0[ProtoBuf.TypeParameter.Variance.OUT.ordinal()] = 2;
         var0[ProtoBuf.TypeParameter.Variance.INV.ordinal()] = 3;
         $EnumSwitchMapping$5 = var0;
         var0 = new int[ProtoBuf.Type.Argument.Projection.values().length];
         var0[ProtoBuf.Type.Argument.Projection.IN.ordinal()] = 1;
         var0[ProtoBuf.Type.Argument.Projection.OUT.ordinal()] = 2;
         var0[ProtoBuf.Type.Argument.Projection.INV.ordinal()] = 3;
         var0[ProtoBuf.Type.Argument.Projection.STAR.ordinal()] = 4;
         $EnumSwitchMapping$6 = var0;
         var0 = new int[Variance.values().length];
         var0[Variance.IN_VARIANCE.ordinal()] = 1;
         var0[Variance.OUT_VARIANCE.ordinal()] = 2;
         var0[Variance.INVARIANT.ordinal()] = 3;
         $EnumSwitchMapping$7 = var0;
      }
   }
}
