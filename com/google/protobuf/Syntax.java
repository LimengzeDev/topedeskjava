package com.google.protobuf;

public enum Syntax implements ProtocolMessageEnum {
   private static final Syntax[] $VALUES;
   SYNTAX_PROTO2;

   public static final int SYNTAX_PROTO2_VALUE = 0;
   SYNTAX_PROTO3;

   public static final int SYNTAX_PROTO3_VALUE = 1;
   UNRECOGNIZED;

   private static final Syntax[] VALUES;
   private static final Internal.EnumLiteMap<Syntax> internalValueMap;
   private final int value;

   static {
      Syntax var0 = new Syntax("SYNTAX_PROTO2", 0, 0);
      SYNTAX_PROTO2 = var0;
      Syntax var1 = new Syntax("SYNTAX_PROTO3", 1, 1);
      SYNTAX_PROTO3 = var1;
      Syntax var2 = new Syntax("UNRECOGNIZED", 2, -1);
      UNRECOGNIZED = var2;
      $VALUES = new Syntax[]{var0, var1, var2};
      internalValueMap = new Internal.EnumLiteMap<Syntax>() {
         public Syntax findValueByNumber(int var1) {
            return Syntax.forNumber(var1);
         }
      };
      VALUES = values();
   }

   private Syntax(int var3) {
      this.value = var3;
   }

   public static Syntax forNumber(int var0) {
      if (var0 != 0) {
         return var0 != 1 ? null : SYNTAX_PROTO3;
      } else {
         return SYNTAX_PROTO2;
      }
   }

   public static final Descriptors.EnumDescriptor getDescriptor() {
      return (Descriptors.EnumDescriptor)TypeProto.getDescriptor().getEnumTypes().get(0);
   }

   public static Internal.EnumLiteMap<Syntax> internalGetValueMap() {
      return internalValueMap;
   }

   @Deprecated
   public static Syntax valueOf(int var0) {
      return forNumber(var0);
   }

   public static Syntax valueOf(Descriptors.EnumValueDescriptor var0) {
      if (var0.getType() == getDescriptor()) {
         return var0.getIndex() == -1 ? UNRECOGNIZED : VALUES[var0.getIndex()];
      } else {
         throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
      }
   }

   public final Descriptors.EnumDescriptor getDescriptorForType() {
      return getDescriptor();
   }

   public final int getNumber() {
      if (this != UNRECOGNIZED) {
         return this.value;
      } else {
         throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
      }
   }

   public final Descriptors.EnumValueDescriptor getValueDescriptor() {
      if (this != UNRECOGNIZED) {
         return (Descriptors.EnumValueDescriptor)getDescriptor().getValues().get(this.ordinal());
      } else {
         throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
      }
   }
}
