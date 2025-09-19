package com.google.protobuf;

class GeneratedMessageInfoFactory implements MessageInfoFactory {
   private static final GeneratedMessageInfoFactory instance = new GeneratedMessageInfoFactory();

   private GeneratedMessageInfoFactory() {
   }

   public static GeneratedMessageInfoFactory getInstance() {
      return instance;
   }

   public boolean isSupported(Class<?> var1) {
      return GeneratedMessageLite.class.isAssignableFrom(var1);
   }

   public MessageInfo messageInfoFor(Class<?> var1) {
      if (GeneratedMessageLite.class.isAssignableFrom(var1)) {
         try {
            MessageInfo var5 = (MessageInfo)GeneratedMessageLite.getDefaultInstance(var1.asSubclass(GeneratedMessageLite.class)).buildMessageInfo();
            return var5;
         } catch (Exception var4) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Unable to get message info for ");
            var3.append(var1.getName());
            throw new RuntimeException(var3.toString(), var4);
         }
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Unsupported message type: ");
         var2.append(var1.getName());
         throw new IllegalArgumentException(var2.toString());
      }
   }
}
