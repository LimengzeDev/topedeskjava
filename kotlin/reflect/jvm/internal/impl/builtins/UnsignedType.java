package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

public enum UnsignedType {
   private static final UnsignedType[] $VALUES;
   UBYTE,
   UINT,
   ULONG,
   USHORT;

   private final ClassId arrayClassId;
   private final ClassId classId;
   private final Name typeName;

   // $FF: synthetic method
   private static final UnsignedType[] $values() {
      return new UnsignedType[]{UBYTE, USHORT, UINT, ULONG};
   }

   static {
      ClassId var0 = ClassId.fromString("kotlin/UByte");
      Intrinsics.checkNotNullExpressionValue(var0, "fromString(\"kotlin/UByte\")");
      UBYTE = new UnsignedType("UBYTE", 0, var0);
      var0 = ClassId.fromString("kotlin/UShort");
      Intrinsics.checkNotNullExpressionValue(var0, "fromString(\"kotlin/UShort\")");
      USHORT = new UnsignedType("USHORT", 1, var0);
      var0 = ClassId.fromString("kotlin/UInt");
      Intrinsics.checkNotNullExpressionValue(var0, "fromString(\"kotlin/UInt\")");
      UINT = new UnsignedType("UINT", 2, var0);
      var0 = ClassId.fromString("kotlin/ULong");
      Intrinsics.checkNotNullExpressionValue(var0, "fromString(\"kotlin/ULong\")");
      ULONG = new UnsignedType("ULONG", 3, var0);
      $VALUES = $values();
   }

   private UnsignedType(ClassId var3) {
      this.classId = var3;
      Name var5 = var3.getShortClassName();
      Intrinsics.checkNotNullExpressionValue(var5, "classId.shortClassName");
      this.typeName = var5;
      FqName var6 = var3.getPackageFqName();
      StringBuilder var4 = new StringBuilder();
      var4.append(var5.asString());
      var4.append("Array");
      this.arrayClassId = new ClassId(var6, Name.identifier(var4.toString()));
   }

   public final ClassId getArrayClassId() {
      return this.arrayClassId;
   }

   public final ClassId getClassId() {
      return this.classId;
   }

   public final Name getTypeName() {
      return this.typeName;
   }
}
