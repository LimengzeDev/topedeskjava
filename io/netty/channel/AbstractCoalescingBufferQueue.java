package io.netty.channel;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.CompositeByteBuf;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.ArrayDeque;

public abstract class AbstractCoalescingBufferQueue {
   static final boolean $assertionsDisabled = false;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(AbstractCoalescingBufferQueue.class);
   private final ArrayDeque<Object> bufAndListenerPairs;
   private int readableBytes;
   private final PendingBytesTracker tracker;

   protected AbstractCoalescingBufferQueue(Channel var1, int var2) {
      this.bufAndListenerPairs = new ArrayDeque(var2);
      PendingBytesTracker var3;
      if (var1 == null) {
         var3 = null;
      } else {
         var3 = PendingBytesTracker.newTracker(var1);
      }

      this.tracker = var3;
   }

   private void addFirst(ByteBuf var1, ChannelFutureListener var2) {
      if (var2 != null) {
         this.bufAndListenerPairs.addFirst(var2);
      }

      this.bufAndListenerPairs.addFirst(var1);
      this.incrementReadableBytes(var1.readableBytes());
   }

   private void decrementReadableBytes(int var1) {
      this.readableBytes -= var1;
      PendingBytesTracker var2 = this.tracker;
      if (var2 != null) {
         var2.decrementPendingOutboundBytes((long)var1);
      }

   }

   private void incrementReadableBytes(int var1) {
      int var2 = this.readableBytes;
      int var3 = var2 + var1;
      if (var3 >= var2) {
         this.readableBytes = var3;
         PendingBytesTracker var5 = this.tracker;
         if (var5 != null) {
            var5.incrementPendingOutboundBytes((long)var1);
         }

      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("buffer queue length overflow: ");
         var4.append(this.readableBytes);
         var4.append(" + ");
         var4.append(var1);
         throw new IllegalStateException(var4.toString());
      }
   }

   private void releaseAndCompleteAll(ChannelFuture var1) {
      this.decrementReadableBytes(this.readableBytes);
      Throwable var2 = null;

      while(true) {
         Object var3 = this.bufAndListenerPairs.poll();
         if (var3 == null) {
            if (var2 == null) {
               return;
            }

            throw new IllegalStateException(var2);
         }

         try {
            if (var3 instanceof ByteBuf) {
               ReferenceCountUtil.safeRelease(var3);
            } else {
               ((ChannelFutureListener)var3).operationComplete(var1);
            }
         } catch (Throwable var5) {
            if (var2 == null) {
               var2 = var5;
            } else {
               logger.info("Throwable being suppressed because Throwable {} is already pending", var2, var5);
            }
            continue;
         }
      }
   }

   private static ChannelFutureListener toChannelFutureListener(ChannelPromise var0) {
      DelegatingChannelPromiseNotifier var1;
      if (var0.isVoid()) {
         var1 = null;
      } else {
         var1 = new DelegatingChannelPromiseNotifier(var0);
      }

      return var1;
   }

   public final void add(ByteBuf var1) {
      ChannelFutureListener var2 = (ChannelFutureListener)null;
      this.add(var1, (ChannelFutureListener)null);
   }

   public final void add(ByteBuf var1, ChannelFutureListener var2) {
      this.bufAndListenerPairs.add(var1);
      if (var2 != null) {
         this.bufAndListenerPairs.add(var2);
      }

      this.incrementReadableBytes(var1.readableBytes());
   }

   public final void add(ByteBuf var1, ChannelPromise var2) {
      this.add(var1, toChannelFutureListener(var2));
   }

   public final void addFirst(ByteBuf var1, ChannelPromise var2) {
      this.addFirst(var1, toChannelFutureListener(var2));
   }

   protected abstract ByteBuf compose(ByteBufAllocator var1, ByteBuf var2, ByteBuf var3);

   protected ByteBuf composeFirst(ByteBufAllocator var1, ByteBuf var2) {
      return var2;
   }

   protected final ByteBuf composeIntoComposite(ByteBufAllocator var1, ByteBuf var2, ByteBuf var3) {
      CompositeByteBuf var6 = var1.compositeBuffer(this.size() + 2);

      try {
         var6.addComponent(true, var2);
         var6.addComponent(true, var3);
      } catch (Throwable var5) {
         var6.release();
         ReferenceCountUtil.safeRelease(var3);
         PlatformDependent.throwException(var5);
         return var6;
      }

      return var6;
   }

   protected final ByteBuf copyAndCompose(ByteBufAllocator var1, ByteBuf var2, ByteBuf var3) {
      ByteBuf var4 = var1.ioBuffer(var2.readableBytes() + var3.readableBytes());

      label24:
      try {
         var4.writeBytes(var2).writeBytes(var3);
      } catch (Throwable var6) {
         var4.release();
         ReferenceCountUtil.safeRelease(var3);
         PlatformDependent.throwException(var6);
         break label24;
      }

      var2.release();
      var3.release();
      return var4;
   }

   public final void copyTo(AbstractCoalescingBufferQueue var1) {
      var1.bufAndListenerPairs.addAll(this.bufAndListenerPairs);
      var1.incrementReadableBytes(this.readableBytes);
   }

   public final boolean isEmpty() {
      return this.bufAndListenerPairs.isEmpty();
   }

   public final int readableBytes() {
      return this.readableBytes;
   }

   public final void releaseAndFailAll(ChannelOutboundInvoker var1, Throwable var2) {
      this.releaseAndCompleteAll(var1.newFailedFuture(var2));
   }

   public final ByteBuf remove(ByteBufAllocator var1, int var2, ChannelPromise var3) {
      ObjectUtil.checkPositiveOrZero(var2, "bytes");
      ObjectUtil.checkNotNull(var3, "aggregatePromise");
      if (this.bufAndListenerPairs.isEmpty()) {
         return this.removeEmptyValue();
      } else {
         int var5 = Math.min(var2, this.readableBytes);
         ByteBuf var9 = null;
         var2 = var5;
         ByteBuf var6 = null;

         int var4;
         while(true) {
            ByteBuf var7 = var6;
            var6 = var9;

            Throwable var166;
            label1668: {
               Throwable var10000;
               label1677: {
                  Object var8;
                  boolean var10001;
                  try {
                     var8 = this.bufAndListenerPairs.poll();
                  } catch (Throwable var161) {
                     var10000 = var161;
                     var10001 = false;
                     break label1677;
                  }

                  if (var8 == null) {
                     var4 = var2;
                     var6 = var7;
                     break;
                  }

                  var6 = var9;

                  label1678: {
                     try {
                        if (!(var8 instanceof ChannelFutureListener)) {
                           break label1678;
                        }
                     } catch (Throwable var165) {
                        var10000 = var165;
                        var10001 = false;
                        break label1677;
                     }

                     var6 = var9;

                     try {
                        var3.addListener((ChannelFutureListener)var8);
                     } catch (Throwable var154) {
                        var10000 = var154;
                        var10001 = false;
                        break label1677;
                     }

                     var6 = var7;
                     continue;
                  }

                  var6 = var9;

                  ByteBuf var168;
                  try {
                     var168 = (ByteBuf)var8;
                  } catch (Throwable var160) {
                     var10000 = var160;
                     var10001 = false;
                     break label1677;
                  }

                  var4 = var2;

                  label1679: {
                     label1680: {
                        try {
                           if (var168.readableBytes() > var2) {
                              break label1680;
                           }
                        } catch (Throwable var164) {
                           var10000 = var164;
                           var10001 = false;
                           break label1679;
                        }

                        var4 = var2;

                        try {
                           var2 -= var168.readableBytes();
                        } catch (Throwable var159) {
                           var10000 = var159;
                           var10001 = false;
                           break label1679;
                        }

                        if (var7 == null) {
                           var4 = var2;

                           try {
                              var6 = this.composeFirst(var1, var168);
                           } catch (Throwable var157) {
                              var10000 = var157;
                              var10001 = false;
                              break label1679;
                           }
                        } else {
                           var4 = var2;

                           try {
                              var6 = this.compose(var1, var7, var168);
                           } catch (Throwable var158) {
                              var10000 = var158;
                              var10001 = false;
                              break label1679;
                           }
                        }
                        continue;
                     }

                     var4 = var2;

                     try {
                        this.bufAndListenerPairs.addFirst(var168);
                     } catch (Throwable var163) {
                        var10000 = var163;
                        var10001 = false;
                        break label1679;
                     }

                     var4 = var2;
                     var6 = var7;
                     if (var2 <= 0) {
                        break;
                     }

                     var4 = var2;

                     try {
                        var9 = var168.readRetainedSlice(var2);
                     } catch (Throwable var162) {
                        var10000 = var162;
                        var10001 = false;
                        break label1679;
                     }

                     ByteBuf var167;
                     if (var7 == null) {
                        var6 = var9;

                        try {
                           var167 = this.composeFirst(var1, var9);
                        } catch (Throwable var156) {
                           var10000 = var156;
                           var10001 = false;
                           break label1677;
                        }
                     } else {
                        var6 = var9;

                        try {
                           var167 = this.compose(var1, var7, var9);
                        } catch (Throwable var155) {
                           var10000 = var155;
                           var10001 = false;
                           break label1677;
                        }
                     }

                     var4 = 0;
                     var6 = var167;
                     break;
                  }

                  var166 = var10000;
                  var6 = var168;
                  var2 = var4;
                  break label1668;
               }

               var166 = var10000;
            }

            ReferenceCountUtil.safeRelease(var6);
            ReferenceCountUtil.safeRelease(var7);
            var3.setFailure(var166);
            PlatformDependent.throwException(var166);
            var6 = var7;
            var4 = var2;
            break;
         }

         this.decrementReadableBytes(var5 - var4);
         return var6;
      }
   }

   protected abstract ByteBuf removeEmptyValue();

   public final ByteBuf removeFirst(ChannelPromise var1) {
      Object var2 = this.bufAndListenerPairs.poll();
      if (var2 == null) {
         return null;
      } else {
         ByteBuf var4 = (ByteBuf)var2;
         this.decrementReadableBytes(var4.readableBytes());
         Object var3 = this.bufAndListenerPairs.peek();
         if (var3 instanceof ChannelFutureListener) {
            var1.addListener((ChannelFutureListener)var3);
            this.bufAndListenerPairs.poll();
         }

         return var4;
      }
   }

   protected final int size() {
      return this.bufAndListenerPairs.size();
   }

   public final void writeAndRemoveAll(ChannelHandlerContext var1) {
      this.decrementReadableBytes(this.readableBytes);
      ByteBuf var2 = null;
      Throwable var3 = null;

      while(true) {
         Object var4 = this.bufAndListenerPairs.poll();
         Throwable var10000;
         boolean var10001;
         if (var4 == null) {
            if (var2 == null) {
               break;
            }

            label439:
            try {
               var1.write(var2, var1.voidPromise());
               break;
            } catch (Throwable var41) {
               var10000 = var41;
               var10001 = false;
               break label439;
            }
         } else {
            label469: {
               label470: {
                  try {
                     if (!(var4 instanceof ByteBuf)) {
                        break label470;
                     }
                  } catch (Throwable var46) {
                     var10000 = var46;
                     var10001 = false;
                     break label469;
                  }

                  if (var2 != null) {
                     try {
                        var1.write(var2, var1.voidPromise());
                     } catch (Throwable var43) {
                        var10000 = var43;
                        var10001 = false;
                        break label469;
                     }
                  }

                  ByteBuf var47;
                  try {
                     var47 = (ByteBuf)var4;
                  } catch (Throwable var42) {
                     var10000 = var42;
                     var10001 = false;
                     break label469;
                  }

                  var2 = var47;
                  continue;
               }

               label455: {
                  try {
                     if (var4 instanceof ChannelPromise) {
                        var1.write(var2, (ChannelPromise)var4);
                        break label455;
                     }
                  } catch (Throwable var45) {
                     var10000 = var45;
                     var10001 = false;
                     break label469;
                  }

                  try {
                     var1.write(var2).addListener((ChannelFutureListener)var4);
                  } catch (Throwable var44) {
                     var10000 = var44;
                     var10001 = false;
                     break label469;
                  }
               }

               var2 = null;
               continue;
            }
         }

         Throwable var48 = var10000;
         if (var3 == null) {
            var3 = var48;
         } else {
            logger.info("Throwable being suppressed because Throwable {} is already pending", var3, var48);
         }
      }

      if (var3 != null) {
         throw new IllegalStateException(var3);
      }
   }
}
