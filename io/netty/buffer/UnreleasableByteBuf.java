package io.netty.buffer;

import java.nio.ByteOrder;
import java.util.Objects;

final class UnreleasableByteBuf extends WrappedByteBuf {
   private SwappedByteBuf swappedBuf;

   UnreleasableByteBuf(ByteBuf var1) {
      ByteBuf var2 = var1;
      if (var1 instanceof UnreleasableByteBuf) {
         var2 = var1.unwrap();
      }

      super(var2);
   }

   public ByteBuf asReadOnly() {
      UnreleasableByteBuf var1;
      if (this.buf.isReadOnly()) {
         var1 = this;
      } else {
         var1 = new UnreleasableByteBuf(this.buf.asReadOnly());
      }

      return var1;
   }

   public ByteBuf duplicate() {
      return new UnreleasableByteBuf(this.buf.duplicate());
   }

   public ByteBuf order(ByteOrder var1) {
      Objects.requireNonNull(var1, "endianness");
      if (var1 == this.order()) {
         return this;
      } else {
         SwappedByteBuf var2 = this.swappedBuf;
         SwappedByteBuf var3 = var2;
         if (var2 == null) {
            var3 = new SwappedByteBuf(this);
            this.swappedBuf = var3;
         }

         return var3;
      }
   }

   public ByteBuf readRetainedSlice(int var1) {
      return this.readSlice(var1);
   }

   public ByteBuf readSlice(int var1) {
      return new UnreleasableByteBuf(this.buf.readSlice(var1));
   }

   public boolean release() {
      return false;
   }

   public boolean release(int var1) {
      return false;
   }

   public ByteBuf retain() {
      return this;
   }

   public ByteBuf retain(int var1) {
      return this;
   }

   public ByteBuf retainedDuplicate() {
      return this.duplicate();
   }

   public ByteBuf retainedSlice() {
      return this.slice();
   }

   public ByteBuf retainedSlice(int var1, int var2) {
      return this.slice(var1, var2);
   }

   public ByteBuf slice() {
      return new UnreleasableByteBuf(this.buf.slice());
   }

   public ByteBuf slice(int var1, int var2) {
      return new UnreleasableByteBuf(this.buf.slice(var1, var2));
   }

   public ByteBuf touch() {
      return this;
   }

   public ByteBuf touch(Object var1) {
      return this;
   }
}
