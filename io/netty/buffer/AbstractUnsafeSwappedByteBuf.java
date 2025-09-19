package io.netty.buffer;

import io.netty.util.internal.PlatformDependent;
import java.nio.ByteOrder;

abstract class AbstractUnsafeSwappedByteBuf extends SwappedByteBuf {
   static final boolean $assertionsDisabled = false;
   private final boolean nativeByteOrder;
   private final AbstractByteBuf wrapped;

   AbstractUnsafeSwappedByteBuf(AbstractByteBuf var1) {
      super(var1);
      this.wrapped = var1;
      boolean var4 = PlatformDependent.BIG_ENDIAN_NATIVE_ORDER;
      ByteOrder var6 = this.order();
      ByteOrder var5 = ByteOrder.BIG_ENDIAN;
      boolean var3 = true;
      boolean var2;
      if (var6 == var5) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var4 == var2) {
         var2 = var3;
      } else {
         var2 = false;
      }

      this.nativeByteOrder = var2;
   }

   protected abstract int _getInt(AbstractByteBuf var1, int var2);

   protected abstract long _getLong(AbstractByteBuf var1, int var2);

   protected abstract short _getShort(AbstractByteBuf var1, int var2);

   protected abstract void _setInt(AbstractByteBuf var1, int var2, int var3);

   protected abstract void _setLong(AbstractByteBuf var1, int var2, long var3);

   protected abstract void _setShort(AbstractByteBuf var1, int var2, short var3);

   public final char getChar(int var1) {
      return (char)this.getShort(var1);
   }

   public final double getDouble(int var1) {
      return Double.longBitsToDouble(this.getLong(var1));
   }

   public final float getFloat(int var1) {
      return Float.intBitsToFloat(this.getInt(var1));
   }

   public final int getInt(int var1) {
      this.wrapped.checkIndex(var1, 4);
      var1 = this._getInt(this.wrapped, var1);
      if (!this.nativeByteOrder) {
         var1 = Integer.reverseBytes(var1);
      }

      return var1;
   }

   public final long getLong(int var1) {
      this.wrapped.checkIndex(var1, 8);
      long var2 = this._getLong(this.wrapped, var1);
      if (!this.nativeByteOrder) {
         var2 = Long.reverseBytes(var2);
      }

      return var2;
   }

   public final short getShort(int var1) {
      this.wrapped.checkIndex(var1, 2);
      short var2 = this._getShort(this.wrapped, var1);
      if (!this.nativeByteOrder) {
         var2 = Short.reverseBytes(var2);
      }

      return var2;
   }

   public final long getUnsignedInt(int var1) {
      return (long)this.getInt(var1) & 4294967295L;
   }

   public final int getUnsignedShort(int var1) {
      return this.getShort(var1) & '\uffff';
   }

   public final ByteBuf setChar(int var1, int var2) {
      this.setShort(var1, var2);
      return this;
   }

   public final ByteBuf setDouble(int var1, double var2) {
      this.setLong(var1, Double.doubleToRawLongBits(var2));
      return this;
   }

   public final ByteBuf setFloat(int var1, float var2) {
      this.setInt(var1, Float.floatToRawIntBits(var2));
      return this;
   }

   public final ByteBuf setInt(int var1, int var2) {
      this.wrapped.checkIndex(var1, 4);
      AbstractByteBuf var3 = this.wrapped;
      if (!this.nativeByteOrder) {
         var2 = Integer.reverseBytes(var2);
      }

      this._setInt(var3, var1, var2);
      return this;
   }

   public final ByteBuf setLong(int var1, long var2) {
      this.wrapped.checkIndex(var1, 8);
      AbstractByteBuf var4 = this.wrapped;
      if (!this.nativeByteOrder) {
         var2 = Long.reverseBytes(var2);
      }

      this._setLong(var4, var1, var2);
      return this;
   }

   public final ByteBuf setShort(int var1, int var2) {
      this.wrapped.checkIndex(var1, 2);
      AbstractByteBuf var5 = this.wrapped;
      boolean var4 = this.nativeByteOrder;
      short var3 = (short)var2;
      if (!var4) {
         var3 = Short.reverseBytes(var3);
      }

      this._setShort(var5, var1, var3);
      return this;
   }

   public final ByteBuf writeChar(int var1) {
      this.writeShort(var1);
      return this;
   }

   public final ByteBuf writeDouble(double var1) {
      this.writeLong(Double.doubleToRawLongBits(var1));
      return this;
   }

   public final ByteBuf writeFloat(float var1) {
      this.writeInt(Float.floatToRawIntBits(var1));
      return this;
   }

   public final ByteBuf writeInt(int var1) {
      this.wrapped.ensureWritable0(4);
      AbstractByteBuf var3 = this.wrapped;
      int var2 = var3.writerIndex;
      if (!this.nativeByteOrder) {
         var1 = Integer.reverseBytes(var1);
      }

      this._setInt(var3, var2, var1);
      var3 = this.wrapped;
      var3.writerIndex += 4;
      return this;
   }

   public final ByteBuf writeLong(long var1) {
      this.wrapped.ensureWritable0(8);
      AbstractByteBuf var4 = this.wrapped;
      int var3 = var4.writerIndex;
      if (!this.nativeByteOrder) {
         var1 = Long.reverseBytes(var1);
      }

      this._setLong(var4, var3, var1);
      var4 = this.wrapped;
      var4.writerIndex += 8;
      return this;
   }

   public final ByteBuf writeShort(int var1) {
      this.wrapped.ensureWritable0(2);
      AbstractByteBuf var5 = this.wrapped;
      int var3 = var5.writerIndex;
      boolean var4 = this.nativeByteOrder;
      short var2 = (short)var1;
      if (!var4) {
         var2 = Short.reverseBytes(var2);
      }

      this._setShort(var5, var3, var2);
      var5 = this.wrapped;
      var5.writerIndex += 2;
      return this;
   }
}
