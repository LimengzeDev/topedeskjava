package io.netty.buffer;

import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.ObjectUtil;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public class CompositeByteBuf extends AbstractReferenceCountedByteBuf implements Iterable<ByteBuf> {
   static final boolean $assertionsDisabled = false;
   private static final Iterator<ByteBuf> EMPTY_ITERATOR;
   private static final ByteBuffer EMPTY_NIO_BUFFER;
   private final ByteBufAllocator alloc;
   private final ComponentList components;
   private final boolean direct;
   private boolean freed;
   private final int maxNumComponents;

   static {
      EMPTY_NIO_BUFFER = Unpooled.EMPTY_BUFFER.nioBuffer();
      EMPTY_ITERATOR = Collections.emptyList().iterator();
   }

   CompositeByteBuf(ByteBufAllocator var1) {
      super(Integer.MAX_VALUE);
      this.alloc = var1;
      this.direct = false;
      this.maxNumComponents = 0;
      this.components = null;
   }

   public CompositeByteBuf(ByteBufAllocator var1, boolean var2, int var3) {
      super(Integer.MAX_VALUE);
      Objects.requireNonNull(var1, "alloc");
      this.alloc = var1;
      this.direct = var2;
      this.maxNumComponents = var3;
      this.components = newList(var3);
   }

   public CompositeByteBuf(ByteBufAllocator var1, boolean var2, int var3, Iterable<ByteBuf> var4) {
      super(Integer.MAX_VALUE);
      Objects.requireNonNull(var1, "alloc");
      if (var3 >= 2) {
         this.alloc = var1;
         this.direct = var2;
         this.maxNumComponents = var3;
         this.components = newList(var3);
         this.addComponents0(false, 0, var4);
         this.consolidateIfNeeded();
         this.setIndex(0, this.capacity());
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("maxNumComponents: ");
         var5.append(var3);
         var5.append(" (expected: >= 2)");
         throw new IllegalArgumentException(var5.toString());
      }
   }

   public CompositeByteBuf(ByteBufAllocator var1, boolean var2, int var3, ByteBuf... var4) {
      this(var1, var2, var3, var4, 0, var4.length);
   }

   CompositeByteBuf(ByteBufAllocator var1, boolean var2, int var3, ByteBuf[] var4, int var5, int var6) {
      super(Integer.MAX_VALUE);
      Objects.requireNonNull(var1, "alloc");
      if (var3 >= 2) {
         this.alloc = var1;
         this.direct = var2;
         this.maxNumComponents = var3;
         this.components = newList(var3);
         this.addComponents0(false, 0, var4, var5, var6);
         this.consolidateIfNeeded();
         this.setIndex(0, this.capacity());
      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append("maxNumComponents: ");
         var7.append(var3);
         var7.append(" (expected: >= 2)");
         throw new IllegalArgumentException(var7.toString());
      }
   }

   private int addComponent0(boolean var1, int var2, ByteBuf var3) {
      boolean var6 = false;
      boolean var5 = var6;

      label1432: {
         Throwable var10000;
         label1433: {
            boolean var10001;
            try {
               this.checkComponentIndex(var2);
            } catch (Throwable var163) {
               var10000 = var163;
               var10001 = false;
               break label1433;
            }

            var5 = var6;

            int var4;
            try {
               var4 = var3.readableBytes();
            } catch (Throwable var162) {
               var10000 = var162;
               var10001 = false;
               break label1433;
            }

            var5 = var6;

            Component var7;
            try {
               var7 = new Component;
            } catch (Throwable var161) {
               var10000 = var161;
               var10001 = false;
               break label1433;
            }

            var5 = var6;

            try {
               var7.<init>(var3.order(ByteOrder.BIG_ENDIAN).slice());
            } catch (Throwable var160) {
               var10000 = var160;
               var10001 = false;
               break label1433;
            }

            var5 = var6;

            label1434: {
               label1435: {
                  try {
                     if (var2 != this.components.size()) {
                        break label1435;
                     }
                  } catch (Throwable var159) {
                     var10000 = var159;
                     var10001 = false;
                     break label1433;
                  }

                  var5 = var6;

                  try {
                     var6 = this.components.add(var7);
                  } catch (Throwable var158) {
                     var10000 = var158;
                     var10001 = false;
                     break label1433;
                  }

                  if (var2 == 0) {
                     var5 = var6;

                     try {
                        var7.endOffset = var4;
                     } catch (Throwable var157) {
                        var10000 = var157;
                        var10001 = false;
                        break label1433;
                     }
                  } else {
                     var5 = var6;

                     try {
                        var7.offset = ((Component)this.components.get(var2 - 1)).endOffset;
                     } catch (Throwable var156) {
                        var10000 = var156;
                        var10001 = false;
                        break label1433;
                     }

                     var5 = var6;

                     try {
                        var7.endOffset = var7.offset + var4;
                     } catch (Throwable var155) {
                        var10000 = var155;
                        var10001 = false;
                        break label1433;
                     }
                  }
                  break label1434;
               }

               var5 = var6;

               try {
                  this.components.add(var2, var7);
               } catch (Throwable var154) {
                  var10000 = var154;
                  var10001 = false;
                  break label1433;
               }

               if (var4 != 0) {
                  try {
                     this.updateComponentOffsets(var2);
                  } finally {
                     ;
                  }
               }

               var6 = true;
            }

            if (!var1) {
               break label1432;
            }

            var5 = var6;

            label1388:
            try {
               this.writerIndex(this.writerIndex() + var3.readableBytes());
               break label1432;
            } catch (Throwable var153) {
               var10000 = var153;
               var10001 = false;
               break label1388;
            }
         }

         Throwable var164 = var10000;
         if (!var5) {
            var3.release();
         }

         throw var164;
      }

      if (!var6) {
         var3.release();
      }

      return var2;
   }

   private int addComponents0(boolean var1, int var2, Iterable<ByteBuf> var3) {
      if (var3 instanceof ByteBuf) {
         return this.addComponent0(var1, var2, (ByteBuf)var3);
      } else {
         ObjectUtil.checkNotNull(var3, "buffers");
         Object var4 = var3;
         if (!(var3 instanceof Collection)) {
            label224: {
               var4 = new ArrayList();

               Throwable var10000;
               label216: {
                  Iterator var5;
                  boolean var10001;
                  try {
                     var5 = var3.iterator();
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label216;
                  }

                  while(true) {
                     try {
                        if (!var5.hasNext()) {
                           break label224;
                        }

                        ((List)var4).add((ByteBuf)var5.next());
                     } catch (Throwable var16) {
                        var10000 = var16;
                        var10001 = false;
                        break;
                     }
                  }
               }

               Throwable var21 = var10000;
               if (var3 != var4) {
                  Iterator var18 = var3.iterator();

                  while(true) {
                     ByteBuf var20;
                     do {
                        if (!var18.hasNext()) {
                           throw var21;
                        }

                        var20 = (ByteBuf)var18.next();
                     } while(var20 == null);

                     try {
                        var20.release();
                     } finally {
                        continue;
                     }
                  }
               }

               throw var21;
            }
         }

         Collection var19 = (Collection)var4;
         return this.addComponents0(var1, var2, (ByteBuf[])var19.toArray(new ByteBuf[var19.size()]), 0, var19.size());
      }
   }

   private int addComponents0(boolean var1, int var2, ByteBuf[] var3, int var4, int var5) {
      ObjectUtil.checkNotNull(var3, "buffers");
      boolean var26 = false;

      try {
         var26 = true;
         this.checkComponentIndex(var2);
         var26 = false;
      } finally {
         if (var26) {
            while(true) {
               if (var4 >= var5) {
                  ;
               } else {
                  ByteBuf var9 = var3[var4];
                  if (var9 != null) {
                     label297:
                     try {
                        var9.release();
                     } finally {
                        break label297;
                     }
                  }

                  ++var4;
               }
            }
         }
      }

      int var6 = var2;

      ByteBuf var8;
      while(true) {
         var2 = var4;
         if (var4 >= var5) {
            break;
         }

         var2 = var4 + 1;
         var8 = var3[var4];
         if (var8 == null) {
            break;
         }

         int var7;
         try {
            var6 = this.addComponent0(var1, var6, var8) + 1;
            var7 = this.components.size();
         } finally {
            ;
         }

         var4 = var6;
         if (var6 > var7) {
            var4 = var7;
         }

         var6 = var4;
         var4 = var2;
      }

      for(; var2 < var5; ++var2) {
         var8 = var3[var2];
         if (var8 != null) {
            try {
               var8.release();
            } finally {
               continue;
            }
         }
      }

      return var6;
   }

   private ByteBuf allocBuffer(int var1) {
      ByteBuf var2;
      if (this.direct) {
         var2 = this.alloc().directBuffer(var1);
      } else {
         var2 = this.alloc().heapBuffer(var1);
      }

      return var2;
   }

   private void checkComponentIndex(int var1) {
      this.ensureAccessible();
      if (var1 < 0 || var1 > this.components.size()) {
         throw new IndexOutOfBoundsException(String.format("cIndex: %d (expected: >= 0 && <= numComponents(%d))", var1, this.components.size()));
      }
   }

   private void checkComponentIndex(int var1, int var2) {
      this.ensureAccessible();
      if (var1 < 0 || var1 + var2 > this.components.size()) {
         throw new IndexOutOfBoundsException(String.format("cIndex: %d, numComponents: %d (expected: cIndex >= 0 && cIndex + numComponents <= totalNumComponents(%d))", var1, var2, this.components.size()));
      }
   }

   private void consolidateIfNeeded() {
      int var2 = this.components.size();
      if (var2 > this.maxNumComponents) {
         ByteBuf var4 = this.allocBuffer(((Component)this.components.get(var2 - 1)).endOffset);

         Component var3;
         for(int var1 = 0; var1 < var2; ++var1) {
            var3 = (Component)this.components.get(var1);
            var4.writeBytes(var3.buf);
            var3.freeIfNecessary();
         }

         var3 = new Component(var4);
         var3.endOffset = var3.length;
         this.components.clear();
         this.components.add(var3);
      }

   }

   private void copyTo(int var1, int var2, int var3, ByteBuf var4) {
      int var6 = 0;
      int var5 = var1;

      for(var1 = var6; var2 > 0; ++var3) {
         Component var8 = (Component)this.components.get(var3);
         ByteBuf var9 = var8.buf;
         int var7 = var8.offset;
         var6 = var9.capacity();
         var7 = var5 - var7;
         var6 = Math.min(var2, var6 - var7);
         var9.getBytes(var7, var4, var1, var6);
         var5 += var6;
         var1 += var6;
         var2 -= var6;
      }

      var4.writerIndex(var4.capacity());
   }

   private Component findComponent(int var1) {
      this.checkIndex(var1);
      int var3 = this.components.size();
      int var2 = 0;

      while(var2 <= var3) {
         int var4 = var2 + var3 >>> 1;
         Component var5 = (Component)this.components.get(var4);
         if (var1 >= var5.endOffset) {
            var2 = var4 + 1;
         } else {
            if (var1 >= var5.offset) {
               return var5;
            }

            var3 = var4 - 1;
         }
      }

      throw new Error("should not reach here");
   }

   private static ComponentList newList(int var0) {
      return new ComponentList(Math.min(16, var0));
   }

   private void updateComponentOffsets(int var1) {
      int var3 = this.components.size();
      if (var3 > var1) {
         Component var4 = (Component)this.components.get(var1);
         int var2 = var1;
         if (var1 == 0) {
            var4.offset = 0;
            var4.endOffset = var4.length;
            var2 = var1 + 1;
         }

         while(var2 < var3) {
            var4 = (Component)this.components.get(var2 - 1);
            Component var5 = (Component)this.components.get(var2);
            var5.offset = var4.endOffset;
            var5.endOffset = var5.offset + var5.length;
            ++var2;
         }

      }
   }

   protected byte _getByte(int var1) {
      Component var2 = this.findComponent(var1);
      return var2.buf.getByte(var1 - var2.offset);
   }

   protected int _getInt(int var1) {
      Component var3 = this.findComponent(var1);
      if (var1 + 4 <= var3.endOffset) {
         return var3.buf.getInt(var1 - var3.offset);
      } else {
         short var2;
         if (this.order() == ByteOrder.BIG_ENDIAN) {
            var2 = this._getShort(var1);
            return this._getShort(var1 + 2) & '\uffff' | (var2 & '\uffff') << 16;
         } else {
            var2 = this._getShort(var1);
            return (this._getShort(var1 + 2) & '\uffff') << 16 | var2 & '\uffff';
         }
      }
   }

   protected int _getIntLE(int var1) {
      Component var3 = this.findComponent(var1);
      if (var1 + 4 <= var3.endOffset) {
         return var3.buf.getIntLE(var1 - var3.offset);
      } else {
         short var2;
         if (this.order() == ByteOrder.BIG_ENDIAN) {
            var2 = this._getShortLE(var1);
            return (this._getShortLE(var1 + 2) & '\uffff') << 16 | var2 & '\uffff';
         } else {
            var2 = this._getShortLE(var1);
            return this._getShortLE(var1 + 2) & '\uffff' | (var2 & '\uffff') << 16;
         }
      }
   }

   protected long _getLong(int var1) {
      Component var2 = this.findComponent(var1);
      if (var1 + 8 <= var2.endOffset) {
         return var2.buf.getLong(var1 - var2.offset);
      } else {
         return this.order() == ByteOrder.BIG_ENDIAN ? ((long)this._getInt(var1) & 4294967295L) << 32 | (long)this._getInt(var1 + 4) & 4294967295L : (long)this._getInt(var1) & 4294967295L | (4294967295L & (long)this._getInt(var1 + 4)) << 32;
      }
   }

   protected long _getLongLE(int var1) {
      Component var2 = this.findComponent(var1);
      if (var1 + 8 <= var2.endOffset) {
         return var2.buf.getLongLE(var1 - var2.offset);
      } else {
         return this.order() == ByteOrder.BIG_ENDIAN ? (long)this._getIntLE(var1) & 4294967295L | (4294967295L & (long)this._getIntLE(var1 + 4)) << 32 : ((long)this._getIntLE(var1) & 4294967295L) << 32 | (long)this._getIntLE(var1 + 4) & 4294967295L;
      }
   }

   protected short _getShort(int var1) {
      Component var3 = this.findComponent(var1);
      if (var1 + 2 <= var3.endOffset) {
         return var3.buf.getShort(var1 - var3.offset);
      } else {
         byte var2;
         if (this.order() == ByteOrder.BIG_ENDIAN) {
            var2 = this._getByte(var1);
            return (short)(this._getByte(var1 + 1) & 255 | (var2 & 255) << 8);
         } else {
            var2 = this._getByte(var1);
            return (short)((this._getByte(var1 + 1) & 255) << 8 | var2 & 255);
         }
      }
   }

   protected short _getShortLE(int var1) {
      Component var3 = this.findComponent(var1);
      if (var1 + 2 <= var3.endOffset) {
         return var3.buf.getShortLE(var1 - var3.offset);
      } else {
         byte var2;
         if (this.order() == ByteOrder.BIG_ENDIAN) {
            var2 = this._getByte(var1);
            return (short)((this._getByte(var1 + 1) & 255) << 8 | var2 & 255);
         } else {
            var2 = this._getByte(var1);
            return (short)(this._getByte(var1 + 1) & 255 | (var2 & 255) << 8);
         }
      }
   }

   protected int _getUnsignedMedium(int var1) {
      Component var3 = this.findComponent(var1);
      if (var1 + 3 <= var3.endOffset) {
         return var3.buf.getUnsignedMedium(var1 - var3.offset);
      } else {
         short var2;
         if (this.order() == ByteOrder.BIG_ENDIAN) {
            var2 = this._getShort(var1);
            return this._getByte(var1 + 2) & 255 | (var2 & '\uffff') << 8;
         } else {
            var2 = this._getShort(var1);
            return (this._getByte(var1 + 2) & 255) << 16 | var2 & '\uffff';
         }
      }
   }

   protected int _getUnsignedMediumLE(int var1) {
      Component var3 = this.findComponent(var1);
      if (var1 + 3 <= var3.endOffset) {
         return var3.buf.getUnsignedMediumLE(var1 - var3.offset);
      } else {
         short var2;
         if (this.order() == ByteOrder.BIG_ENDIAN) {
            var2 = this._getShortLE(var1);
            return (this._getByte(var1 + 2) & 255) << 16 | var2 & '\uffff';
         } else {
            var2 = this._getShortLE(var1);
            return this._getByte(var1 + 2) & 255 | (var2 & '\uffff') << 8;
         }
      }
   }

   protected void _setByte(int var1, int var2) {
      this.setByte(var1, var2);
   }

   protected void _setInt(int var1, int var2) {
      Component var3 = this.findComponent(var1);
      if (var1 + 4 <= var3.endOffset) {
         var3.buf.setInt(var1 - var3.offset, var2);
      } else if (this.order() == ByteOrder.BIG_ENDIAN) {
         this._setShort(var1, (short)(var2 >>> 16));
         this._setShort(var1 + 2, (short)var2);
      } else {
         this._setShort(var1, (short)var2);
         this._setShort(var1 + 2, (short)(var2 >>> 16));
      }

   }

   protected void _setIntLE(int var1, int var2) {
      Component var3 = this.findComponent(var1);
      if (var1 + 4 <= var3.endOffset) {
         var3.buf.setIntLE(var1 - var3.offset, var2);
      } else if (this.order() == ByteOrder.BIG_ENDIAN) {
         this._setShortLE(var1, (short)var2);
         this._setShortLE(var1 + 2, (short)(var2 >>> 16));
      } else {
         this._setShortLE(var1, (short)(var2 >>> 16));
         this._setShortLE(var1 + 2, (short)var2);
      }

   }

   protected void _setLong(int var1, long var2) {
      Component var4 = this.findComponent(var1);
      if (var1 + 8 <= var4.endOffset) {
         var4.buf.setLong(var1 - var4.offset, var2);
      } else if (this.order() == ByteOrder.BIG_ENDIAN) {
         this._setInt(var1, (int)(var2 >>> 32));
         this._setInt(var1 + 4, (int)var2);
      } else {
         this._setInt(var1, (int)var2);
         this._setInt(var1 + 4, (int)(var2 >>> 32));
      }

   }

   protected void _setLongLE(int var1, long var2) {
      Component var4 = this.findComponent(var1);
      if (var1 + 8 <= var4.endOffset) {
         var4.buf.setLongLE(var1 - var4.offset, var2);
      } else if (this.order() == ByteOrder.BIG_ENDIAN) {
         this._setIntLE(var1, (int)var2);
         this._setIntLE(var1 + 4, (int)(var2 >>> 32));
      } else {
         this._setIntLE(var1, (int)(var2 >>> 32));
         this._setIntLE(var1 + 4, (int)var2);
      }

   }

   protected void _setMedium(int var1, int var2) {
      Component var3 = this.findComponent(var1);
      if (var1 + 3 <= var3.endOffset) {
         var3.buf.setMedium(var1 - var3.offset, var2);
      } else if (this.order() == ByteOrder.BIG_ENDIAN) {
         this._setShort(var1, (short)(var2 >> 8));
         this._setByte(var1 + 2, (byte)var2);
      } else {
         this._setShort(var1, (short)var2);
         this._setByte(var1 + 2, (byte)(var2 >>> 16));
      }

   }

   protected void _setMediumLE(int var1, int var2) {
      Component var3 = this.findComponent(var1);
      if (var1 + 3 <= var3.endOffset) {
         var3.buf.setMediumLE(var1 - var3.offset, var2);
      } else if (this.order() == ByteOrder.BIG_ENDIAN) {
         this._setShortLE(var1, (short)var2);
         this._setByte(var1 + 2, (byte)(var2 >>> 16));
      } else {
         this._setShortLE(var1, (short)(var2 >> 8));
         this._setByte(var1 + 2, (byte)var2);
      }

   }

   protected void _setShort(int var1, int var2) {
      Component var3 = this.findComponent(var1);
      if (var1 + 2 <= var3.endOffset) {
         var3.buf.setShort(var1 - var3.offset, var2);
      } else if (this.order() == ByteOrder.BIG_ENDIAN) {
         this._setByte(var1, (byte)(var2 >>> 8));
         this._setByte(var1 + 1, (byte)var2);
      } else {
         this._setByte(var1, (byte)var2);
         this._setByte(var1 + 1, (byte)(var2 >>> 8));
      }

   }

   protected void _setShortLE(int var1, int var2) {
      Component var3 = this.findComponent(var1);
      if (var1 + 2 <= var3.endOffset) {
         var3.buf.setShortLE(var1 - var3.offset, var2);
      } else if (this.order() == ByteOrder.BIG_ENDIAN) {
         this._setByte(var1, (byte)var2);
         this._setByte(var1 + 1, (byte)(var2 >>> 8));
      } else {
         this._setByte(var1, (byte)(var2 >>> 8));
         this._setByte(var1 + 1, (byte)var2);
      }

   }

   public CompositeByteBuf addComponent(int var1, ByteBuf var2) {
      return this.addComponent(false, var1, var2);
   }

   public CompositeByteBuf addComponent(ByteBuf var1) {
      return this.addComponent(false, var1);
   }

   public CompositeByteBuf addComponent(boolean var1, int var2, ByteBuf var3) {
      ObjectUtil.checkNotNull(var3, "buffer");
      this.addComponent0(var1, var2, var3);
      this.consolidateIfNeeded();
      return this;
   }

   public CompositeByteBuf addComponent(boolean var1, ByteBuf var2) {
      ObjectUtil.checkNotNull(var2, "buffer");
      this.addComponent0(var1, this.components.size(), var2);
      this.consolidateIfNeeded();
      return this;
   }

   public CompositeByteBuf addComponents(int var1, Iterable<ByteBuf> var2) {
      this.addComponents0(false, var1, var2);
      this.consolidateIfNeeded();
      return this;
   }

   public CompositeByteBuf addComponents(int var1, ByteBuf... var2) {
      this.addComponents0(false, var1, var2, 0, var2.length);
      this.consolidateIfNeeded();
      return this;
   }

   public CompositeByteBuf addComponents(Iterable<ByteBuf> var1) {
      return this.addComponents(false, var1);
   }

   public CompositeByteBuf addComponents(boolean var1, Iterable<ByteBuf> var2) {
      this.addComponents0(var1, this.components.size(), var2);
      this.consolidateIfNeeded();
      return this;
   }

   public CompositeByteBuf addComponents(boolean var1, ByteBuf... var2) {
      this.addComponents0(var1, this.components.size(), var2, 0, var2.length);
      this.consolidateIfNeeded();
      return this;
   }

   public CompositeByteBuf addComponents(ByteBuf... var1) {
      return this.addComponents(false, var1);
   }

   public ByteBufAllocator alloc() {
      return this.alloc;
   }

   public byte[] array() {
      int var1 = this.components.size();
      if (var1 != 0) {
         if (var1 == 1) {
            return ((Component)this.components.get(0)).buf.array();
         } else {
            throw new UnsupportedOperationException();
         }
      } else {
         return EmptyArrays.EMPTY_BYTES;
      }
   }

   public int arrayOffset() {
      int var1 = this.components.size();
      if (var1 != 0) {
         if (var1 == 1) {
            return ((Component)this.components.get(0)).buf.arrayOffset();
         } else {
            throw new UnsupportedOperationException();
         }
      } else {
         return 0;
      }
   }

   public int capacity() {
      int var1 = this.components.size();
      return var1 == 0 ? 0 : ((Component)this.components.get(var1 - 1)).endOffset;
   }

   public CompositeByteBuf capacity(int var1) {
      this.checkNewCapacity(var1);
      int var2 = this.capacity();
      if (var1 > var2) {
         var1 -= var2;
         ByteBuf var3;
         if (this.components.size() < this.maxNumComponents) {
            var3 = this.allocBuffer(var1);
            var3.setIndex(0, var1);
            this.addComponent0(false, this.components.size(), var3);
         } else {
            var3 = this.allocBuffer(var1);
            var3.setIndex(0, var1);
            this.addComponent0(false, this.components.size(), var3);
            this.consolidateIfNeeded();
         }
      } else if (var1 < var2) {
         var2 -= var1;
         ComponentList var6 = this.components;
         ListIterator var7 = var6.listIterator(var6.size());

         while(var7.hasPrevious()) {
            Component var5 = (Component)var7.previous();
            if (var2 < var5.length) {
               Component var4 = new Component(var5.buf.slice(0, var5.length - var2));
               var4.offset = var5.offset;
               var4.endOffset = var4.offset + var4.length;
               var7.set(var4);
               break;
            }

            var2 -= var5.length;
            var7.remove();
         }

         if (this.readerIndex() > var1) {
            this.setIndex(var1, var1);
         } else if (this.writerIndex() > var1) {
            this.writerIndex(var1);
         }
      }

      return this;
   }

   public CompositeByteBuf clear() {
      return (CompositeByteBuf)super.clear();
   }

   public ByteBuf component(int var1) {
      return this.internalComponent(var1).duplicate();
   }

   public ByteBuf componentAtOffset(int var1) {
      return this.internalComponentAtOffset(var1).duplicate();
   }

   public CompositeByteBuf consolidate() {
      this.ensureAccessible();
      int var2 = this.numComponents();
      if (var2 <= 1) {
         return this;
      } else {
         ByteBuf var4 = this.allocBuffer(((Component)this.components.get(var2 - 1)).endOffset);

         for(int var1 = 0; var1 < var2; ++var1) {
            Component var3 = (Component)this.components.get(var1);
            var4.writeBytes(var3.buf);
            var3.freeIfNecessary();
         }

         this.components.clear();
         this.components.add(new Component(var4));
         this.updateComponentOffsets(0);
         return this;
      }
   }

   public CompositeByteBuf consolidate(int var1, int var2) {
      this.checkComponentIndex(var1, var2);
      if (var2 <= 1) {
         return this;
      } else {
         int var3 = var2 + var1;
         ByteBuf var5 = this.allocBuffer(((Component)this.components.get(var3 - 1)).endOffset - ((Component)this.components.get(var1)).offset);

         for(var2 = var1; var2 < var3; ++var2) {
            Component var4 = (Component)this.components.get(var2);
            var5.writeBytes(var4.buf);
            var4.freeIfNecessary();
         }

         this.components.removeRange(var1 + 1, var3);
         this.components.set(var1, new Component(var5));
         this.updateComponentOffsets(var1);
         return this;
      }
   }

   public ByteBuf copy(int var1, int var2) {
      this.checkIndex(var1, var2);
      ByteBuf var3 = this.allocBuffer(var2);
      if (var2 != 0) {
         this.copyTo(var1, var2, this.toComponentIndex(var1), var3);
      }

      return var3;
   }

   protected void deallocate() {
      if (!this.freed) {
         this.freed = true;
         int var2 = this.components.size();

         for(int var1 = 0; var1 < var2; ++var1) {
            ((Component)this.components.get(var1)).freeIfNecessary();
         }

      }
   }

   public List<ByteBuf> decompose(int var1, int var2) {
      this.checkIndex(var1, var2);
      if (var2 == 0) {
         return Collections.emptyList();
      } else {
         int var3 = this.toComponentIndex(var1);
         ArrayList var5 = new ArrayList(this.components.size());
         Component var6 = (Component)this.components.get(var3);
         ByteBuf var4 = var6.buf.duplicate();
         var4.readerIndex(var1 - var6.offset);
         var1 = var3;

         do {
            var3 = var4.readableBytes();
            if (var2 <= var3) {
               var4.writerIndex(var4.readerIndex() + var2);
               var5.add(var4);
               break;
            }

            var5.add(var4);
            var3 = var2 - var3;
            ++var1;
            var4 = ((Component)this.components.get(var1)).buf.duplicate();
            var2 = var3;
         } while(var3 > 0);

         for(var1 = 0; var1 < var5.size(); ++var1) {
            var5.set(var1, ((ByteBuf)var5.get(var1)).slice());
         }

         return var5;
      }
   }

   public CompositeByteBuf discardReadBytes() {
      this.ensureAccessible();
      int var3 = this.readerIndex();
      if (var3 == 0) {
         return this;
      } else {
         int var4 = this.writerIndex();
         int var1;
         int var2;
         if (var3 == var4 && var4 == this.capacity()) {
            var2 = this.components.size();

            for(var1 = 0; var1 < var2; ++var1) {
               ((Component)this.components.get(var1)).freeIfNecessary();
            }

            this.components.clear();
            this.setIndex(0, 0);
            this.adjustMarkers(var3);
            return this;
         } else {
            var2 = this.toComponentIndex(var3);

            for(var1 = 0; var1 < var2; ++var1) {
               ((Component)this.components.get(var1)).freeIfNecessary();
            }

            Component var5 = (Component)this.components.get(var2);
            var1 = var3 - var5.offset;
            if (var1 == var5.length) {
               var1 = var2 + 1;
            } else {
               var5 = new Component(var5.buf.slice(var1, var5.length - var1));
               this.components.set(var2, var5);
               var1 = var2;
            }

            this.components.removeRange(0, var1);
            this.updateComponentOffsets(0);
            this.setIndex(0, var4 - var3);
            this.adjustMarkers(var3);
            return this;
         }
      }
   }

   public CompositeByteBuf discardReadComponents() {
      this.ensureAccessible();
      int var2 = this.readerIndex();
      if (var2 == 0) {
         return this;
      } else {
         int var3 = this.writerIndex();
         int var1;
         if (var2 == var3 && var3 == this.capacity()) {
            var3 = this.components.size();

            for(var1 = 0; var1 < var3; ++var1) {
               ((Component)this.components.get(var1)).freeIfNecessary();
            }

            this.components.clear();
            this.setIndex(0, 0);
            this.adjustMarkers(var2);
            return this;
         } else {
            int var4 = this.toComponentIndex(var2);

            for(var1 = 0; var1 < var4; ++var1) {
               ((Component)this.components.get(var1)).freeIfNecessary();
            }

            this.components.removeRange(0, var4);
            var1 = ((Component)this.components.get(0)).offset;
            this.updateComponentOffsets(0);
            this.setIndex(var2 - var1, var3 - var1);
            this.adjustMarkers(var1);
            return this;
         }
      }
   }

   public CompositeByteBuf discardSomeReadBytes() {
      return this.discardReadComponents();
   }

   public CompositeByteBuf ensureWritable(int var1) {
      return (CompositeByteBuf)super.ensureWritable(var1);
   }

   public byte getByte(int var1) {
      return this._getByte(var1);
   }

   public int getBytes(int var1, FileChannel var2, long var3, int var5) throws IOException {
      if (this.nioBufferCount() == 1) {
         return var2.write(this.internalNioBuffer(var1, var5), var3);
      } else {
         long var6 = 0L;
         ByteBuffer[] var8 = this.nioBuffers(var1, var5);
         var5 = var8.length;

         for(var1 = 0; var1 < var5; ++var1) {
            var6 += (long)var2.write(var8[var1], var3 + var6);
         }

         return var6 > 2147483647L ? Integer.MAX_VALUE : (int)var6;
      }
   }

   public int getBytes(int var1, GatheringByteChannel var2, int var3) throws IOException {
      if (this.nioBufferCount() == 1) {
         return var2.write(this.internalNioBuffer(var1, var3));
      } else {
         long var4 = var2.write(this.nioBuffers(var1, var3));
         return var4 > 2147483647L ? Integer.MAX_VALUE : (int)var4;
      }
   }

   public CompositeByteBuf getBytes(int var1, ByteBuf var2) {
      return (CompositeByteBuf)super.getBytes(var1, var2);
   }

   public CompositeByteBuf getBytes(int var1, ByteBuf var2, int var3) {
      return (CompositeByteBuf)super.getBytes(var1, var2, var3);
   }

   public CompositeByteBuf getBytes(int var1, ByteBuf var2, int var3, int var4) {
      this.checkDstIndex(var1, var4, var3, var2.capacity());
      if (var4 == 0) {
         return this;
      } else {
         int var6 = this.toComponentIndex(var1);
         int var5 = var1;

         for(var1 = var6; var4 > 0; ++var1) {
            Component var8 = (Component)this.components.get(var1);
            ByteBuf var9 = var8.buf;
            int var7 = var8.offset;
            var6 = var9.capacity();
            var7 = var5 - var7;
            var6 = Math.min(var4, var6 - var7);
            var9.getBytes(var7, var2, var3, var6);
            var5 += var6;
            var3 += var6;
            var4 -= var6;
         }

         return this;
      }
   }

   public CompositeByteBuf getBytes(int var1, OutputStream var2, int var3) throws IOException {
      this.checkIndex(var1, var3);
      if (var3 == 0) {
         return this;
      } else {
         for(int var4 = this.toComponentIndex(var1); var3 > 0; ++var4) {
            Component var7 = (Component)this.components.get(var4);
            ByteBuf var8 = var7.buf;
            int var6 = var7.offset;
            int var5 = var8.capacity();
            var6 = var1 - var6;
            var5 = Math.min(var3, var5 - var6);
            var8.getBytes(var6, var2, var5);
            var1 += var5;
            var3 -= var5;
         }

         return this;
      }
   }

   public CompositeByteBuf getBytes(int var1, ByteBuffer var2) {
      int var6 = var2.limit();
      int var4 = var2.remaining();
      this.checkIndex(var1, var4);
      if (var4 == 0) {
         return this;
      } else {
         int var5 = this.toComponentIndex(var1);
         int var3 = var1;

         for(var1 = var5; var4 > 0; ++var1) {
            label100: {
               Throwable var10000;
               label108: {
                  int var7;
                  ByteBuf var9;
                  boolean var10001;
                  try {
                     Component var8 = (Component)this.components.get(var1);
                     var9 = var8.buf;
                     var7 = var8.offset;
                     var5 = var9.capacity();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label108;
                  }

                  var7 = var3 - var7;

                  label95:
                  try {
                     var5 = Math.min(var4, var5 - var7);
                     var2.limit(var2.position() + var5);
                     var9.getBytes(var7, var2);
                     break label100;
                  } catch (Throwable var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label95;
                  }
               }

               Throwable var16 = var10000;
               var2.limit(var6);
               throw var16;
            }

            var3 += var5;
            var4 -= var5;
         }

         var2.limit(var6);
         return this;
      }
   }

   public CompositeByteBuf getBytes(int var1, byte[] var2) {
      return (CompositeByteBuf)super.getBytes(var1, var2);
   }

   public CompositeByteBuf getBytes(int var1, byte[] var2, int var3, int var4) {
      this.checkDstIndex(var1, var4, var3, var2.length);
      if (var4 == 0) {
         return this;
      } else {
         for(int var5 = this.toComponentIndex(var1); var4 > 0; ++var5) {
            Component var8 = (Component)this.components.get(var5);
            ByteBuf var9 = var8.buf;
            int var7 = var8.offset;
            int var6 = var9.capacity();
            var7 = var1 - var7;
            var6 = Math.min(var4, var6 - var7);
            var9.getBytes(var7, var2, var3, var6);
            var1 += var6;
            var3 += var6;
            var4 -= var6;
         }

         return this;
      }
   }

   public boolean hasArray() {
      int var1 = this.components.size();
      if (var1 != 0) {
         return var1 != 1 ? false : ((Component)this.components.get(0)).buf.hasArray();
      } else {
         return true;
      }
   }

   public boolean hasMemoryAddress() {
      int var1 = this.components.size();
      if (var1 != 0) {
         return var1 != 1 ? false : ((Component)this.components.get(0)).buf.hasMemoryAddress();
      } else {
         return Unpooled.EMPTY_BUFFER.hasMemoryAddress();
      }
   }

   public ByteBuf internalComponent(int var1) {
      this.checkComponentIndex(var1);
      return ((Component)this.components.get(var1)).buf;
   }

   public ByteBuf internalComponentAtOffset(int var1) {
      return this.findComponent(var1).buf;
   }

   public ByteBuffer internalNioBuffer(int var1, int var2) {
      int var3 = this.components.size();
      if (var3 != 0) {
         if (var3 == 1) {
            return ((Component)this.components.get(0)).buf.internalNioBuffer(var1, var2);
         } else {
            throw new UnsupportedOperationException();
         }
      } else {
         return EMPTY_NIO_BUFFER;
      }
   }

   public boolean isDirect() {
      int var2 = this.components.size();
      if (var2 == 0) {
         return false;
      } else {
         for(int var1 = 0; var1 < var2; ++var1) {
            if (!((Component)this.components.get(var1)).buf.isDirect()) {
               return false;
            }
         }

         return true;
      }
   }

   public Iterator<ByteBuf> iterator() {
      this.ensureAccessible();
      return (Iterator)(this.components.isEmpty() ? EMPTY_ITERATOR : new CompositeByteBufIterator(this));
   }

   public CompositeByteBuf markReaderIndex() {
      return (CompositeByteBuf)super.markReaderIndex();
   }

   public CompositeByteBuf markWriterIndex() {
      return (CompositeByteBuf)super.markWriterIndex();
   }

   public int maxNumComponents() {
      return this.maxNumComponents;
   }

   public long memoryAddress() {
      int var1 = this.components.size();
      if (var1 != 0) {
         if (var1 == 1) {
            return ((Component)this.components.get(0)).buf.memoryAddress();
         } else {
            throw new UnsupportedOperationException();
         }
      } else {
         return Unpooled.EMPTY_BUFFER.memoryAddress();
      }
   }

   public ByteBuffer nioBuffer(int var1, int var2) {
      this.checkIndex(var1, var2);
      int var4 = this.components.size();
      if (var4 == 0) {
         return EMPTY_NIO_BUFFER;
      } else {
         byte var3 = 0;
         if (var4 == 1 && ((Component)this.components.get(0)).buf.nioBufferCount() == 1) {
            return ((Component)this.components.get(0)).buf.nioBuffer(var1, var2);
         } else {
            ByteBuffer var5 = ByteBuffer.allocate(var2).order(this.order());
            ByteBuffer[] var6 = this.nioBuffers(var1, var2);
            var2 = var6.length;

            for(var1 = var3; var1 < var2; ++var1) {
               var5.put(var6[var1]);
            }

            var5.flip();
            return var5;
         }
      }
   }

   public int nioBufferCount() {
      int var2 = this.components.size();
      if (var2 == 0) {
         return 1;
      } else {
         int var1 = 0;
         if (var2 == 1) {
            return ((Component)this.components.get(0)).buf.nioBufferCount();
         } else {
            int var3 = this.components.size();

            for(var2 = 0; var1 < var3; ++var1) {
               var2 += ((Component)this.components.get(var1)).buf.nioBufferCount();
            }

            return var2;
         }
      }
   }

   public ByteBuffer[] nioBuffers() {
      return this.nioBuffers(this.readerIndex(), this.readableBytes());
   }

   public ByteBuffer[] nioBuffers(int var1, int var2) {
      this.checkIndex(var1, var2);
      if (var2 == 0) {
         return new ByteBuffer[]{EMPTY_NIO_BUFFER};
      } else {
         ArrayList var8 = new ArrayList(this.components.size());
         int var4 = this.toComponentIndex(var1);
         int var3 = var1;

         for(var1 = var4; var2 > 0; ++var1) {
            Component var9 = (Component)this.components.get(var1);
            ByteBuf var7 = var9.buf;
            var4 = var9.offset;
            int var5 = var7.capacity();
            var4 = var3 - var4;
            var5 = Math.min(var2, var5 - var4);
            int var6 = var7.nioBufferCount();
            if (var6 == 0) {
               throw new UnsupportedOperationException();
            }

            if (var6 != 1) {
               Collections.addAll(var8, var7.nioBuffers(var4, var5));
            } else {
               var8.add(var7.nioBuffer(var4, var5));
            }

            var3 += var5;
            var2 -= var5;
         }

         return (ByteBuffer[])var8.toArray(new ByteBuffer[var8.size()]);
      }
   }

   public int numComponents() {
      return this.components.size();
   }

   public ByteOrder order() {
      return ByteOrder.BIG_ENDIAN;
   }

   public CompositeByteBuf readBytes(ByteBuf var1) {
      return (CompositeByteBuf)super.readBytes(var1);
   }

   public CompositeByteBuf readBytes(ByteBuf var1, int var2) {
      return (CompositeByteBuf)super.readBytes(var1, var2);
   }

   public CompositeByteBuf readBytes(ByteBuf var1, int var2, int var3) {
      return (CompositeByteBuf)super.readBytes(var1, var2, var3);
   }

   public CompositeByteBuf readBytes(OutputStream var1, int var2) throws IOException {
      return (CompositeByteBuf)super.readBytes(var1, var2);
   }

   public CompositeByteBuf readBytes(ByteBuffer var1) {
      return (CompositeByteBuf)super.readBytes(var1);
   }

   public CompositeByteBuf readBytes(byte[] var1) {
      return (CompositeByteBuf)super.readBytes(var1);
   }

   public CompositeByteBuf readBytes(byte[] var1, int var2, int var3) {
      return (CompositeByteBuf)super.readBytes(var1, var2, var3);
   }

   public CompositeByteBuf readerIndex(int var1) {
      return (CompositeByteBuf)super.readerIndex(var1);
   }

   public CompositeByteBuf removeComponent(int var1) {
      this.checkComponentIndex(var1);
      Component var2 = (Component)this.components.remove(var1);
      var2.freeIfNecessary();
      if (var2.length > 0) {
         this.updateComponentOffsets(var1);
      }

      return this;
   }

   public CompositeByteBuf removeComponents(int var1, int var2) {
      this.checkComponentIndex(var1, var2);
      if (var2 == 0) {
         return this;
      } else {
         int var4 = var2 + var1;
         boolean var3 = false;

         for(var2 = var1; var2 < var4; ++var2) {
            Component var5 = (Component)this.components.get(var2);
            if (var5.length > 0) {
               var3 = true;
            }

            var5.freeIfNecessary();
         }

         this.components.removeRange(var1, var4);
         if (var3) {
            this.updateComponentOffsets(var1);
         }

         return this;
      }
   }

   public CompositeByteBuf resetReaderIndex() {
      return (CompositeByteBuf)super.resetReaderIndex();
   }

   public CompositeByteBuf resetWriterIndex() {
      return (CompositeByteBuf)super.resetWriterIndex();
   }

   public CompositeByteBuf retain() {
      return (CompositeByteBuf)super.retain();
   }

   public CompositeByteBuf retain(int var1) {
      return (CompositeByteBuf)super.retain(var1);
   }

   public CompositeByteBuf setBoolean(int var1, boolean var2) {
      return (CompositeByteBuf)super.setBoolean(var1, var2);
   }

   public CompositeByteBuf setByte(int var1, int var2) {
      Component var3 = this.findComponent(var1);
      var3.buf.setByte(var1 - var3.offset, var2);
      return this;
   }

   public int setBytes(int var1, InputStream var2, int var3) throws IOException {
      this.checkIndex(var1, var3);
      if (var3 == 0) {
         return var2.read(EmptyArrays.EMPTY_BYTES);
      } else {
         int var7 = this.toComponentIndex(var1);
         int var6 = 0;
         int var4 = var3;
         int var5 = var1;
         var1 = var6;

         do {
            label28: {
               Component var9 = (Component)this.components.get(var7);
               ByteBuf var10 = var9.buf;
               var6 = var9.offset;
               var3 = var10.capacity();
               var6 = var5 - var6;
               var3 = Math.min(var4, var3 - var6);
               if (var3 != 0) {
                  int var8 = var10.setBytes(var6, var2, var3);
                  if (var8 < 0) {
                     var3 = var1;
                     if (var1 == 0) {
                        return -1;
                     }
                     break;
                  }

                  if (var8 != var3) {
                     var5 += var8;
                     var6 = var4 - var8;
                     var3 = var1 + var8;
                     break label28;
                  }

                  var5 += var3;
                  var4 -= var3;
                  var1 += var3;
               }

               ++var7;
               var3 = var1;
               var6 = var4;
            }

            var1 = var3;
            var4 = var6;
         } while(var6 > 0);

         return var3;
      }
   }

   public int setBytes(int var1, FileChannel var2, long var3, int var5) throws IOException {
      this.checkIndex(var1, var5);
      if (var5 == 0) {
         return var2.read(EMPTY_NIO_BUFFER, var3);
      } else {
         int var9 = this.toComponentIndex(var1);
         int var8 = 0;
         int var6 = var5;
         int var7 = var1;
         var1 = var8;

         do {
            label33: {
               Component var12 = (Component)this.components.get(var9);
               ByteBuf var11 = var12.buf;
               var8 = var12.offset;
               var5 = var11.capacity();
               var8 = var7 - var8;
               var5 = Math.min(var6, var5 - var8);
               if (var5 != 0) {
                  int var10 = var11.setBytes(var8, var2, var3 + (long)var1, var5);
                  if (var10 == 0) {
                     var5 = var1;
                     break;
                  }

                  if (var10 < 0) {
                     var5 = var1;
                     if (var1 == 0) {
                        return -1;
                     }
                     break;
                  }

                  if (var10 != var5) {
                     var7 += var10;
                     var8 = var6 - var10;
                     var5 = var1 + var10;
                     break label33;
                  }

                  var7 += var5;
                  var6 -= var5;
                  var1 += var5;
               }

               ++var9;
               var5 = var1;
               var8 = var6;
            }

            var1 = var5;
            var6 = var8;
         } while(var8 > 0);

         return var5;
      }
   }

   public int setBytes(int var1, ScatteringByteChannel var2, int var3) throws IOException {
      this.checkIndex(var1, var3);
      if (var3 == 0) {
         return var2.read(EMPTY_NIO_BUFFER);
      } else {
         int var7 = this.toComponentIndex(var1);
         int var6 = 0;
         int var4 = var3;
         int var5 = var1;
         var1 = var6;

         do {
            label33: {
               Component var9 = (Component)this.components.get(var7);
               ByteBuf var10 = var9.buf;
               var6 = var9.offset;
               var3 = var10.capacity();
               var6 = var5 - var6;
               var3 = Math.min(var4, var3 - var6);
               if (var3 != 0) {
                  int var8 = var10.setBytes(var6, var2, var3);
                  if (var8 == 0) {
                     var3 = var1;
                     break;
                  }

                  if (var8 < 0) {
                     var3 = var1;
                     if (var1 == 0) {
                        return -1;
                     }
                     break;
                  }

                  if (var8 != var3) {
                     var5 += var8;
                     var6 = var4 - var8;
                     var3 = var1 + var8;
                     break label33;
                  }

                  var5 += var3;
                  var4 -= var3;
                  var1 += var3;
               }

               ++var7;
               var3 = var1;
               var6 = var4;
            }

            var1 = var3;
            var4 = var6;
         } while(var6 > 0);

         return var3;
      }
   }

   public CompositeByteBuf setBytes(int var1, ByteBuf var2) {
      return (CompositeByteBuf)super.setBytes(var1, var2);
   }

   public CompositeByteBuf setBytes(int var1, ByteBuf var2, int var3) {
      return (CompositeByteBuf)super.setBytes(var1, var2, var3);
   }

   public CompositeByteBuf setBytes(int var1, ByteBuf var2, int var3, int var4) {
      this.checkSrcIndex(var1, var4, var3, var2.capacity());
      if (var4 == 0) {
         return this;
      } else {
         int var6 = this.toComponentIndex(var1);
         int var5 = var1;

         for(var1 = var6; var4 > 0; ++var1) {
            Component var9 = (Component)this.components.get(var1);
            ByteBuf var8 = var9.buf;
            int var7 = var9.offset;
            var6 = var8.capacity();
            var7 = var5 - var7;
            var6 = Math.min(var4, var6 - var7);
            var8.setBytes(var7, var2, var3, var6);
            var5 += var6;
            var3 += var6;
            var4 -= var6;
         }

         return this;
      }
   }

   public CompositeByteBuf setBytes(int var1, ByteBuffer var2) {
      int var6 = var2.limit();
      int var3 = var2.remaining();
      this.checkIndex(var1, var3);
      if (var3 == 0) {
         return this;
      } else {
         int var5 = this.toComponentIndex(var1);
         int var4 = var1;

         for(var1 = var5; var3 > 0; ++var1) {
            label100: {
               Throwable var10000;
               label108: {
                  int var7;
                  ByteBuf var8;
                  boolean var10001;
                  try {
                     Component var9 = (Component)this.components.get(var1);
                     var8 = var9.buf;
                     var7 = var9.offset;
                     var5 = var8.capacity();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label108;
                  }

                  var7 = var4 - var7;

                  label95:
                  try {
                     var5 = Math.min(var3, var5 - var7);
                     var2.limit(var2.position() + var5);
                     var8.setBytes(var7, var2);
                     break label100;
                  } catch (Throwable var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label95;
                  }
               }

               Throwable var16 = var10000;
               var2.limit(var6);
               throw var16;
            }

            var4 += var5;
            var3 -= var5;
         }

         var2.limit(var6);
         return this;
      }
   }

   public CompositeByteBuf setBytes(int var1, byte[] var2) {
      return (CompositeByteBuf)super.setBytes(var1, var2);
   }

   public CompositeByteBuf setBytes(int var1, byte[] var2, int var3, int var4) {
      this.checkSrcIndex(var1, var4, var3, var2.length);
      if (var4 == 0) {
         return this;
      } else {
         for(int var5 = this.toComponentIndex(var1); var4 > 0; ++var5) {
            Component var8 = (Component)this.components.get(var5);
            ByteBuf var9 = var8.buf;
            int var7 = var8.offset;
            int var6 = var9.capacity();
            var7 = var1 - var7;
            var6 = Math.min(var4, var6 - var7);
            var9.setBytes(var7, var2, var3, var6);
            var1 += var6;
            var3 += var6;
            var4 -= var6;
         }

         return this;
      }
   }

   public CompositeByteBuf setChar(int var1, int var2) {
      return (CompositeByteBuf)super.setChar(var1, var2);
   }

   public CompositeByteBuf setDouble(int var1, double var2) {
      return (CompositeByteBuf)super.setDouble(var1, var2);
   }

   public CompositeByteBuf setFloat(int var1, float var2) {
      return (CompositeByteBuf)super.setFloat(var1, var2);
   }

   public CompositeByteBuf setIndex(int var1, int var2) {
      return (CompositeByteBuf)super.setIndex(var1, var2);
   }

   public CompositeByteBuf setInt(int var1, int var2) {
      return (CompositeByteBuf)super.setInt(var1, var2);
   }

   public CompositeByteBuf setLong(int var1, long var2) {
      return (CompositeByteBuf)super.setLong(var1, var2);
   }

   public CompositeByteBuf setMedium(int var1, int var2) {
      return (CompositeByteBuf)super.setMedium(var1, var2);
   }

   public CompositeByteBuf setShort(int var1, int var2) {
      return (CompositeByteBuf)super.setShort(var1, var2);
   }

   public CompositeByteBuf setZero(int var1, int var2) {
      return (CompositeByteBuf)super.setZero(var1, var2);
   }

   public CompositeByteBuf skipBytes(int var1) {
      return (CompositeByteBuf)super.skipBytes(var1);
   }

   public int toByteIndex(int var1) {
      this.checkComponentIndex(var1);
      return ((Component)this.components.get(var1)).offset;
   }

   public int toComponentIndex(int var1) {
      this.checkIndex(var1);
      int var3 = this.components.size();
      int var2 = 0;

      while(var2 <= var3) {
         int var4 = var2 + var3 >>> 1;
         Component var5 = (Component)this.components.get(var4);
         if (var1 >= var5.endOffset) {
            var2 = var4 + 1;
         } else {
            if (var1 >= var5.offset) {
               return var4;
            }

            var3 = var4 - 1;
         }
      }

      throw new Error("should not reach here");
   }

   public String toString() {
      String var1 = super.toString();
      String var2 = var1.substring(0, var1.length() - 1);
      StringBuilder var3 = new StringBuilder();
      var3.append(var2);
      var3.append(", components=");
      var3.append(this.components.size());
      var3.append(')');
      return var3.toString();
   }

   public CompositeByteBuf touch() {
      return this;
   }

   public CompositeByteBuf touch(Object var1) {
      return this;
   }

   public ByteBuf unwrap() {
      return null;
   }

   public CompositeByteBuf writeBoolean(boolean var1) {
      return (CompositeByteBuf)super.writeBoolean(var1);
   }

   public CompositeByteBuf writeByte(int var1) {
      return (CompositeByteBuf)super.writeByte(var1);
   }

   public CompositeByteBuf writeBytes(ByteBuf var1) {
      return (CompositeByteBuf)super.writeBytes(var1);
   }

   public CompositeByteBuf writeBytes(ByteBuf var1, int var2) {
      return (CompositeByteBuf)super.writeBytes(var1, var2);
   }

   public CompositeByteBuf writeBytes(ByteBuf var1, int var2, int var3) {
      return (CompositeByteBuf)super.writeBytes(var1, var2, var3);
   }

   public CompositeByteBuf writeBytes(ByteBuffer var1) {
      return (CompositeByteBuf)super.writeBytes(var1);
   }

   public CompositeByteBuf writeBytes(byte[] var1) {
      return (CompositeByteBuf)super.writeBytes(var1);
   }

   public CompositeByteBuf writeBytes(byte[] var1, int var2, int var3) {
      return (CompositeByteBuf)super.writeBytes(var1, var2, var3);
   }

   public CompositeByteBuf writeChar(int var1) {
      return (CompositeByteBuf)super.writeChar(var1);
   }

   public CompositeByteBuf writeDouble(double var1) {
      return (CompositeByteBuf)super.writeDouble(var1);
   }

   public CompositeByteBuf writeFloat(float var1) {
      return (CompositeByteBuf)super.writeFloat(var1);
   }

   public CompositeByteBuf writeInt(int var1) {
      return (CompositeByteBuf)super.writeInt(var1);
   }

   public CompositeByteBuf writeLong(long var1) {
      return (CompositeByteBuf)super.writeLong(var1);
   }

   public CompositeByteBuf writeMedium(int var1) {
      return (CompositeByteBuf)super.writeMedium(var1);
   }

   public CompositeByteBuf writeShort(int var1) {
      return (CompositeByteBuf)super.writeShort(var1);
   }

   public CompositeByteBuf writeZero(int var1) {
      return (CompositeByteBuf)super.writeZero(var1);
   }

   public CompositeByteBuf writerIndex(int var1) {
      return (CompositeByteBuf)super.writerIndex(var1);
   }

   private static final class Component {
      final ByteBuf buf;
      int endOffset;
      final int length;
      int offset;

      Component(ByteBuf var1) {
         this.buf = var1;
         this.length = var1.readableBytes();
      }

      void freeIfNecessary() {
         this.buf.release();
      }
   }

   private static final class ComponentList extends ArrayList<Component> {
      ComponentList(int var1) {
         super(var1);
      }

      public void removeRange(int var1, int var2) {
         super.removeRange(var1, var2);
      }
   }

   private final class CompositeByteBufIterator implements Iterator<ByteBuf> {
      private int index;
      private final int size;
      final CompositeByteBuf this$0;

      private CompositeByteBufIterator(CompositeByteBuf var1) {
         this.this$0 = var1;
         this.size = var1.components.size();
      }

      // $FF: synthetic method
      CompositeByteBufIterator(CompositeByteBuf var1, Object var2) {
         this(var1);
      }

      public boolean hasNext() {
         boolean var1;
         if (this.size > this.index) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public ByteBuf next() {
         if (this.size == this.this$0.components.size()) {
            if (this.hasNext()) {
               try {
                  ComponentList var2 = this.this$0.components;
                  int var1 = this.index++;
                  ByteBuf var4 = ((Component)var2.get(var1)).buf;
                  return var4;
               } catch (IndexOutOfBoundsException var3) {
                  throw new ConcurrentModificationException();
               }
            } else {
               throw new NoSuchElementException();
            }
         } else {
            throw new ConcurrentModificationException();
         }
      }

      public void remove() {
         throw new UnsupportedOperationException("Read-Only");
      }
   }
}
