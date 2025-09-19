package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.InputStream;

public abstract class AbstractParser<MessageType extends MessageLite> implements Parser<MessageType> {
   private static final ExtensionRegistryLite EMPTY_REGISTRY = ExtensionRegistryLite.getEmptyRegistry();

   private MessageType checkMessageInitialized(MessageType var1) throws InvalidProtocolBufferException {
      if (var1 != null && !var1.isInitialized()) {
         throw this.newUninitializedMessageException(var1).asInvalidProtocolBufferException().setUnfinishedMessage(var1);
      } else {
         return var1;
      }
   }

   private UninitializedMessageException newUninitializedMessageException(MessageType var1) {
      return var1 instanceof AbstractMessageLite ? ((AbstractMessageLite)var1).newUninitializedMessageException() : new UninitializedMessageException(var1);
   }

   public MessageType parseDelimitedFrom(InputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      return this.checkMessageInitialized(this.parsePartialDelimitedFrom(var1, var2));
   }

   public MessageType parseFrom(InputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      return this.checkMessageInitialized(this.parsePartialFrom(var1, var2));
   }

   public MessageType parseFrom(ByteString var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      return this.checkMessageInitialized(this.parsePartialFrom(var1, var2));
   }

   public MessageType parsePartialDelimitedFrom(InputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   public MessageType parsePartialFrom(InputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      CodedInputStream var3 = CodedInputStream.newInstance(var1);
      MessageLite var5 = (MessageLite)this.parsePartialFrom((CodedInputStream)var3, var2);

      try {
         var3.checkLastTagWas(0);
         return var5;
      } catch (InvalidProtocolBufferException var4) {
         throw var4.setUnfinishedMessage(var5);
      }
   }

   public MessageType parsePartialFrom(ByteString param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }
}
