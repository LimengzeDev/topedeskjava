package io.netty.handler.codec.memcache.binary;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.memcache.AbstractMemcacheObject;

public abstract class AbstractBinaryMemcacheMessage extends AbstractMemcacheObject implements BinaryMemcacheMessage {
   private long cas;
   private byte dataType;
   private ByteBuf extras;
   private byte extrasLength;
   private ByteBuf key;
   private short keyLength;
   private byte magic;
   private int opaque;
   private byte opcode;
   private int totalBodyLength;

   protected AbstractBinaryMemcacheMessage(ByteBuf var1, ByteBuf var2) {
      this.key = var1;
      byte var3 = 0;
      short var4;
      if (var1 == null) {
         var4 = 0;
      } else {
         var4 = (short)var1.readableBytes();
      }

      this.keyLength = var4;
      this.extras = var2;
      if (var2 != null) {
         var3 = (byte)var2.readableBytes();
      }

      this.extrasLength = var3;
      this.totalBodyLength = this.keyLength + var3;
   }

   public long cas() {
      return this.cas;
   }

   public byte dataType() {
      return this.dataType;
   }

   protected void deallocate() {
      ByteBuf var1 = this.key;
      if (var1 != null) {
         var1.release();
      }

      var1 = this.extras;
      if (var1 != null) {
         var1.release();
      }

   }

   public ByteBuf extras() {
      return this.extras;
   }

   public byte extrasLength() {
      return this.extrasLength;
   }

   public ByteBuf key() {
      return this.key;
   }

   public short keyLength() {
      return this.keyLength;
   }

   public byte magic() {
      return this.magic;
   }

   public int opaque() {
      return this.opaque;
   }

   public byte opcode() {
      return this.opcode;
   }

   public BinaryMemcacheMessage retain() {
      super.retain();
      return this;
   }

   public BinaryMemcacheMessage retain(int var1) {
      super.retain(var1);
      return this;
   }

   public BinaryMemcacheMessage setCas(long var1) {
      this.cas = var1;
      return this;
   }

   public BinaryMemcacheMessage setDataType(byte var1) {
      this.dataType = var1;
      return this;
   }

   public BinaryMemcacheMessage setExtras(ByteBuf var1) {
      ByteBuf var4 = this.extras;
      if (var4 != null) {
         var4.release();
      }

      this.extras = var1;
      short var3 = (short)this.extrasLength;
      byte var2;
      if (var1 == null) {
         var2 = 0;
      } else {
         var2 = (byte)var1.readableBytes();
      }

      this.extrasLength = var2;
      this.totalBodyLength = this.totalBodyLength + var2 - var3;
      return this;
   }

   BinaryMemcacheMessage setExtrasLength(byte var1) {
      this.extrasLength = var1;
      return this;
   }

   public BinaryMemcacheMessage setKey(ByteBuf var1) {
      ByteBuf var4 = this.key;
      if (var4 != null) {
         var4.release();
      }

      this.key = var1;
      short var3 = this.keyLength;
      short var2;
      if (var1 == null) {
         var2 = 0;
      } else {
         var2 = (short)var1.readableBytes();
      }

      this.keyLength = var2;
      this.totalBodyLength = this.totalBodyLength + var2 - var3;
      return this;
   }

   BinaryMemcacheMessage setKeyLength(short var1) {
      this.keyLength = var1;
      return this;
   }

   public BinaryMemcacheMessage setMagic(byte var1) {
      this.magic = var1;
      return this;
   }

   public BinaryMemcacheMessage setOpaque(int var1) {
      this.opaque = var1;
      return this;
   }

   public BinaryMemcacheMessage setOpcode(byte var1) {
      this.opcode = var1;
      return this;
   }

   public BinaryMemcacheMessage setTotalBodyLength(int var1) {
      this.totalBodyLength = var1;
      return this;
   }

   public int totalBodyLength() {
      return this.totalBodyLength;
   }

   public BinaryMemcacheMessage touch() {
      super.touch();
      return this;
   }

   public BinaryMemcacheMessage touch(Object var1) {
      ByteBuf var2 = this.key;
      if (var2 != null) {
         var2.touch(var1);
      }

      var2 = this.extras;
      if (var2 != null) {
         var2.touch(var1);
      }

      return this;
   }
}
