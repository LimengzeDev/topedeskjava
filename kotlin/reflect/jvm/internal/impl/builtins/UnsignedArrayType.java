package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;

public enum UnsignedArrayType {
   private static final UnsignedArrayType[] $VALUES;
   UBYTEARRAY,
   UINTARRAY,
   ULONGARRAY,
   USHORTARRAY;

   private final ClassId classId;
   private final Name typeName;

   // $FF: synthetic method
   private static final UnsignedArrayType[] $values() {
      return new UnsignedArrayType[]{UBYTEARRAY, USHORTARRAY, UINTARRAY, ULONGARRAY};
   }

   static {
      ClassId var0 = ClassId.fromString("kotlin/UByteArray");
      Intrinsics.checkNotNullExpressionValue(var0, "fromString(\"kotlin/UByteArray\")");
      UBYTEARRAY = new UnsignedArrayType("UBYTEARRAY", 0, var0);
      var0 = ClassId.fromString("kotlin/UShortArray");
      Intrinsics.checkNotNullExpressionValue(var0, "fromString(\"kotlin/UShortArray\")");
      USHORTARRAY = new UnsignedArrayType("USHORTARRAY", 1, var0);
      var0 = ClassId.fromString("kotlin/UIntArray");
      Intrinsics.checkNotNullExpressionValue(var0, "fromString(\"kotlin/UIntArray\")");
      UINTARRAY = new UnsignedArrayType("UINTARRAY", 2, var0);
      var0 = ClassId.fromString("kotlin/ULongArray");
      Intrinsics.checkNotNullExpressionValue(var0, "fromString(\"kotlin/ULongArray\")");
      ULONGARRAY = new UnsignedArrayType("ULONGARRAY", 3, var0);
      $VALUES = $values();
   }

   private UnsignedArrayType(ClassId var3) {
      this.classId = var3;
      Name var4 = var3.getShortClassName();
      Intrinsics.checkNotNullExpressionValue(var4, "classId.shortClassName");
      this.typeName = var4;
   }

   public final Name getTypeName() {
      return this.typeName;
   }
}
