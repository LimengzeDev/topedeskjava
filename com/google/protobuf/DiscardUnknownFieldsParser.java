package com.google.protobuf;

public final class DiscardUnknownFieldsParser {
   private DiscardUnknownFieldsParser() {
   }

   public static final <T extends Message> Parser<T> wrap(Parser<T> var0) {
      return new AbstractParser<T>(var0) {
         final Parser val$parser;

         {
            this.val$parser = var1;
         }

         public T parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            Message var5;
            try {
               var1.discardUnknownFields();
               var5 = (Message)this.val$parser.parsePartialFrom(var1, var2);
            } finally {
               var1.unsetDiscardUnknownFields();
            }

            return var5;
         }
      };
   }
}
