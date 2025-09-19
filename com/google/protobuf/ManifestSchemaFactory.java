package com.google.protobuf;

final class ManifestSchemaFactory implements SchemaFactory {
   private static final MessageInfoFactory EMPTY_FACTORY = new MessageInfoFactory() {
      public boolean isSupported(Class<?> var1) {
         return false;
      }

      public MessageInfo messageInfoFor(Class<?> var1) {
         throw new IllegalStateException("This should never be called.");
      }
   };
   private final MessageInfoFactory messageInfoFactory;

   public ManifestSchemaFactory() {
      this(getDefaultMessageInfoFactory());
   }

   private ManifestSchemaFactory(MessageInfoFactory var1) {
      this.messageInfoFactory = (MessageInfoFactory)Internal.checkNotNull(var1, "messageInfoFactory");
   }

   private static MessageInfoFactory getDefaultMessageInfoFactory() {
      return new CompositeMessageInfoFactory(new MessageInfoFactory[]{GeneratedMessageInfoFactory.getInstance(), getDescriptorMessageInfoFactory()});
   }

   private static MessageInfoFactory getDescriptorMessageInfoFactory() {
      try {
         MessageInfoFactory var0 = (MessageInfoFactory)Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance").invoke((Object)null);
         return var0;
      } catch (Exception var1) {
         return EMPTY_FACTORY;
      }
   }

   private static boolean isProto2(MessageInfo var0) {
      boolean var1;
      if (var0.getSyntax() == ProtoSyntax.PROTO2) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static <T> Schema<T> newSchema(Class<T> var0, MessageInfo var1) {
      MessageSchema var2;
      if (GeneratedMessageLite.class.isAssignableFrom(var0)) {
         if (isProto2(var1)) {
            var2 = MessageSchema.newSchema(var0, var1, NewInstanceSchemas.lite(), ListFieldSchema.lite(), SchemaUtil.unknownFieldSetLiteSchema(), ExtensionSchemas.lite(), MapFieldSchemas.lite());
         } else {
            var2 = MessageSchema.newSchema(var0, var1, NewInstanceSchemas.lite(), ListFieldSchema.lite(), SchemaUtil.unknownFieldSetLiteSchema(), (ExtensionSchema)null, MapFieldSchemas.lite());
         }

         return var2;
      } else {
         if (isProto2(var1)) {
            var2 = MessageSchema.newSchema(var0, var1, NewInstanceSchemas.full(), ListFieldSchema.full(), SchemaUtil.proto2UnknownFieldSetSchema(), ExtensionSchemas.full(), MapFieldSchemas.full());
         } else {
            var2 = MessageSchema.newSchema(var0, var1, NewInstanceSchemas.full(), ListFieldSchema.full(), SchemaUtil.proto3UnknownFieldSetSchema(), (ExtensionSchema)null, MapFieldSchemas.full());
         }

         return var2;
      }
   }

   public <T> Schema<T> createSchema(Class<T> var1) {
      SchemaUtil.requireGeneratedMessage(var1);
      MessageInfo var2 = this.messageInfoFactory.messageInfoFor(var1);
      if (var2.isMessageSetWireFormat()) {
         return GeneratedMessageLite.class.isAssignableFrom(var1) ? MessageSetSchema.newSchema(SchemaUtil.unknownFieldSetLiteSchema(), ExtensionSchemas.lite(), var2.getDefaultInstance()) : MessageSetSchema.newSchema(SchemaUtil.proto2UnknownFieldSetSchema(), ExtensionSchemas.full(), var2.getDefaultInstance());
      } else {
         return newSchema(var1, var2);
      }
   }

   private static class CompositeMessageInfoFactory implements MessageInfoFactory {
      private MessageInfoFactory[] factories;

      CompositeMessageInfoFactory(MessageInfoFactory... var1) {
         this.factories = var1;
      }

      public boolean isSupported(Class<?> var1) {
         MessageInfoFactory[] var4 = this.factories;
         int var3 = var4.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            if (var4[var2].isSupported(var1)) {
               return true;
            }
         }

         return false;
      }

      public MessageInfo messageInfoFor(Class<?> var1) {
         MessageInfoFactory[] var4 = this.factories;
         int var3 = var4.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            MessageInfoFactory var5 = var4[var2];
            if (var5.isSupported(var1)) {
               return var5.messageInfoFor(var1);
            }
         }

         StringBuilder var6 = new StringBuilder();
         var6.append("No factory is available for message type: ");
         var6.append(var1.getName());
         throw new UnsupportedOperationException(var6.toString());
      }
   }
}
