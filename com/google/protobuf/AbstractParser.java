package com.google.protobuf;

import java.io.InputStream;
import java.nio.ByteBuffer;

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

   public MessageType parseDelimitedFrom(InputStream var1) throws InvalidProtocolBufferException {
      return this.parseDelimitedFrom(var1, EMPTY_REGISTRY);
   }

   public MessageType parseDelimitedFrom(InputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      return this.checkMessageInitialized(this.parsePartialDelimitedFrom(var1, var2));
   }

   public MessageType parseFrom(ByteString var1) throws InvalidProtocolBufferException {
      return this.parseFrom(var1, EMPTY_REGISTRY);
   }

   public MessageType parseFrom(ByteString var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      return this.checkMessageInitialized(this.parsePartialFrom(var1, var2));
   }

   public MessageType parseFrom(CodedInputStream var1) throws InvalidProtocolBufferException {
      return this.parseFrom(var1, EMPTY_REGISTRY);
   }

   public MessageType parseFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      return this.checkMessageInitialized((MessageLite)this.parsePartialFrom((CodedInputStream)var1, var2));
   }

   public MessageType parseFrom(InputStream var1) throws InvalidProtocolBufferException {
      return this.parseFrom(var1, EMPTY_REGISTRY);
   }

   public MessageType parseFrom(InputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      return this.checkMessageInitialized(this.parsePartialFrom(var1, var2));
   }

   public MessageType parseFrom(ByteBuffer var1) throws InvalidProtocolBufferException {
      return this.parseFrom(var1, EMPTY_REGISTRY);
   }

   public MessageType parseFrom(ByteBuffer param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   public MessageType parseFrom(byte[] var1) throws InvalidProtocolBufferException {
      return this.parseFrom(var1, EMPTY_REGISTRY);
   }

   public MessageType parseFrom(byte[] var1, int var2, int var3) throws InvalidProtocolBufferException {
      return this.parseFrom(var1, var2, var3, EMPTY_REGISTRY);
   }

   public MessageType parseFrom(byte[] var1, int var2, int var3, ExtensionRegistryLite var4) throws InvalidProtocolBufferException {
      return this.checkMessageInitialized(this.parsePartialFrom(var1, var2, var3, var4));
   }

   public MessageType parseFrom(byte[] var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      return this.parseFrom(var1, 0, var1.length, var2);
   }

   public MessageType parsePartialDelimitedFrom(InputStream var1) throws InvalidProtocolBufferException {
      return this.parsePartialDelimitedFrom(var1, EMPTY_REGISTRY);
   }

   public MessageType parsePartialDelimitedFrom(InputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   public MessageType parsePartialFrom(ByteString var1) throws InvalidProtocolBufferException {
      return this.parsePartialFrom(var1, EMPTY_REGISTRY);
   }

   public MessageType parsePartialFrom(ByteString param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   public MessageType parsePartialFrom(CodedInputStream var1) throws InvalidProtocolBufferException {
      return (MessageLite)this.parsePartialFrom((CodedInputStream)var1, EMPTY_REGISTRY);
   }

   public MessageType parsePartialFrom(InputStream var1) throws InvalidProtocolBufferException {
      return this.parsePartialFrom(var1, EMPTY_REGISTRY);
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

   public MessageType parsePartialFrom(byte[] var1) throws InvalidProtocolBufferException {
      return this.parsePartialFrom(var1, 0, var1.length, EMPTY_REGISTRY);
   }

   public MessageType parsePartialFrom(byte[] var1, int var2, int var3) throws InvalidProtocolBufferException {
      return this.parsePartialFrom(var1, var2, var3, EMPTY_REGISTRY);
   }

   public MessageType parsePartialFrom(byte[] param1, int param2, int param3, ExtensionRegistryLite param4) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   public MessageType parsePartialFrom(byte[] var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      return this.parsePartialFrom(var1, 0, var1.length, var2);
   }
}
