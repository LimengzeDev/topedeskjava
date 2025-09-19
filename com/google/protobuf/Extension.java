package com.google.protobuf;

public abstract class Extension<ContainingType extends MessageLite, Type> extends ExtensionLite<ContainingType, Type> {
   protected abstract Object fromReflectionType(Object var1);

   public abstract Descriptors.FieldDescriptor getDescriptor();

   protected abstract ExtensionType getExtensionType();

   public abstract Message getMessageDefaultInstance();

   public MessageType getMessageType() {
      return Extension.MessageType.PROTO2;
   }

   final boolean isLite() {
      return false;
   }

   protected abstract Object singularFromReflectionType(Object var1);

   protected abstract Object singularToReflectionType(Object var1);

   protected abstract Object toReflectionType(Object var1);

   protected static enum ExtensionType {
      private static final ExtensionType[] $VALUES;
      IMMUTABLE,
      MUTABLE,
      PROTO1;

      static {
         ExtensionType var0 = new ExtensionType("IMMUTABLE", 0);
         IMMUTABLE = var0;
         ExtensionType var1 = new ExtensionType("MUTABLE", 1);
         MUTABLE = var1;
         ExtensionType var2 = new ExtensionType("PROTO1", 2);
         PROTO1 = var2;
         $VALUES = new ExtensionType[]{var0, var1, var2};
      }
   }

   public static enum MessageType {
      private static final MessageType[] $VALUES;
      PROTO1,
      PROTO2;

      static {
         MessageType var1 = new MessageType("PROTO1", 0);
         PROTO1 = var1;
         MessageType var0 = new MessageType("PROTO2", 1);
         PROTO2 = var0;
         $VALUES = new MessageType[]{var1, var0};
      }
   }
}
