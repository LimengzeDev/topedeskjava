package com.google.protobuf;

public enum NullValue implements ProtocolMessageEnum {
   private static final NullValue[] $VALUES;
   NULL_VALUE;

   public static final int NULL_VALUE_VALUE = 0;
   UNRECOGNIZED;

   private static final NullValue[] VALUES;
   private static final Internal.EnumLiteMap<NullValue> internalValueMap;
   private final int value;

   static {
      NullValue var1 = new NullValue("NULL_VALUE", 0, 0);
      NULL_VALUE = var1;
      NullValue var0 = new NullValue("UNRECOGNIZED", 1, -1);
      UNRECOGNIZED = var0;
      $VALUES = new NullValue[]{var1, var0};
      internalValueMap = new Internal.EnumLiteMap<NullValue>() {
         public NullValue findValueByNumber(int var1) {
            return NullValue.forNumber(var1);
         }
      };
      VALUES = values();
   }

   private NullValue(int var3) {
      this.value = var3;
   }

   public static NullValue forNumber(int var0) {
      return var0 != 0 ? null : NULL_VALUE;
   }

   public static final Descriptors.EnumDescriptor getDescriptor() {
      return (Descriptors.EnumDescriptor)StructProto.getDescriptor().getEnumTypes().get(0);
   }

   public static Internal.EnumLiteMap<NullValue> internalGetValueMap() {
      return internalValueMap;
   }

   @Deprecated
   public static NullValue valueOf(int var0) {
      return forNumber(var0);
   }

   public static NullValue valueOf(Descriptors.EnumValueDescriptor var0) {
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
