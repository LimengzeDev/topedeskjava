package io.netty.channel.rxtx;

import gnu.io.CommPort;
import gnu.io.CommPortIdentifier;
import gnu.io.SerialPort;
import io.netty.channel.AbstractChannel;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelPromise;
import io.netty.channel.EventLoop;
import io.netty.channel.oio.OioByteStreamChannel;
import java.net.SocketAddress;
import java.util.concurrent.TimeUnit;

@Deprecated
public class RxtxChannel extends OioByteStreamChannel {
   private static final RxtxDeviceAddress LOCAL_ADDRESS = new RxtxDeviceAddress("localhost");
   private final RxtxChannelConfig config = new DefaultRxtxChannelConfig(this);
   private RxtxDeviceAddress deviceAddress;
   private boolean open = true;
   private SerialPort serialPort;

   public RxtxChannel() {
      super((Channel)null);
   }

   public RxtxChannelConfig config() {
      return this.config;
   }

   protected void doBind(SocketAddress var1) throws Exception {
      throw new UnsupportedOperationException();
   }

   protected void doClose() throws Exception {
      this.open = false;
      boolean var3 = false;

      try {
         var3 = true;
         super.doClose();
         var3 = false;
      } finally {
         if (var3) {
            if (this.serialPort != null) {
               this.serialPort.removeEventListener();
               this.serialPort.close();
               this.serialPort = null;
            }

         }
      }

      SerialPort var1 = this.serialPort;
      if (var1 != null) {
         var1.removeEventListener();
         this.serialPort.close();
         this.serialPort = null;
      }

   }

   protected void doConnect(SocketAddress var1, SocketAddress var2) throws Exception {
      RxtxDeviceAddress var3 = (RxtxDeviceAddress)var1;
      CommPort var4 = CommPortIdentifier.getPortIdentifier(var3.value()).open(this.getClass().getName(), 1000);
      var4.enableReceiveTimeout((Integer)this.config().getOption(RxtxChannelOption.READ_TIMEOUT));
      this.deviceAddress = var3;
      this.serialPort = (SerialPort)var4;
   }

   protected void doDisconnect() throws Exception {
      this.doClose();
   }

   protected void doInit() throws Exception {
      this.serialPort.setSerialPortParams((Integer)this.config().getOption(RxtxChannelOption.BAUD_RATE), ((RxtxChannelConfig.Databits)this.config().getOption(RxtxChannelOption.DATA_BITS)).value(), ((RxtxChannelConfig.Stopbits)this.config().getOption(RxtxChannelOption.STOP_BITS)).value(), ((RxtxChannelConfig.Paritybit)this.config().getOption(RxtxChannelOption.PARITY_BIT)).value());
      this.serialPort.setDTR((Boolean)this.config().getOption(RxtxChannelOption.DTR));
      this.serialPort.setRTS((Boolean)this.config().getOption(RxtxChannelOption.RTS));
      this.activate(this.serialPort.getInputStream(), this.serialPort.getOutputStream());
   }

   protected boolean isInputShutdown() {
      return this.open ^ true;
   }

   public boolean isOpen() {
      return this.open;
   }

   public RxtxDeviceAddress localAddress() {
      return (RxtxDeviceAddress)super.localAddress();
   }

   protected RxtxDeviceAddress localAddress0() {
      return LOCAL_ADDRESS;
   }

   protected AbstractChannel.AbstractUnsafe newUnsafe() {
      return new RxtxUnsafe(this);
   }

   public RxtxDeviceAddress remoteAddress() {
      return (RxtxDeviceAddress)super.remoteAddress();
   }

   protected RxtxDeviceAddress remoteAddress0() {
      return this.deviceAddress;
   }

   protected ChannelFuture shutdownInput() {
      return this.newFailedFuture(new UnsupportedOperationException("shutdownInput"));
   }

   private final class RxtxUnsafe extends AbstractChannel.AbstractUnsafe {
      final RxtxChannel this$0;

      private RxtxUnsafe(RxtxChannel var1) {
         super();
         this.this$0 = var1;
      }

      // $FF: synthetic method
      RxtxUnsafe(RxtxChannel var1, Object var2) {
         this(var1);
      }

      public void connect(SocketAddress var1, SocketAddress var2, ChannelPromise var3) {
         if (var3.setUncancellable() && this.ensureOpen(var3)) {
            Throwable var10000;
            label204: {
               int var4;
               boolean var5;
               boolean var10001;
               try {
                  var5 = this.this$0.isActive();
                  this.this$0.doConnect(var1, var2);
                  var4 = (Integer)this.this$0.config().getOption(RxtxChannelOption.WAIT_TIME);
               } catch (Throwable var25) {
                  var10000 = var25;
                  var10001 = false;
                  break label204;
               }

               if (var4 > 0) {
                  try {
                     EventLoop var28 = this.this$0.eventLoop();
                     Runnable var26 = new Runnable(this, var3, var5) {
                        final RxtxUnsafe this$1;
                        final ChannelPromise val$promise;
                        final boolean val$wasActive;

                        {
                           this.this$1 = var1;
                           this.val$promise = var2;
                           this.val$wasActive = var3;
                        }

                        public void run() {
                           try {
                              this.this$1.this$0.doInit();
                              this.this$1.safeSetSuccess(this.val$promise);
                              if (!this.val$wasActive && this.this$1.this$0.isActive()) {
                                 this.this$1.this$0.pipeline().fireChannelActive();
                              }
                           } catch (Throwable var3) {
                              this.this$1.safeSetFailure(this.val$promise, var3);
                              this.this$1.closeIfClosed();
                              return;
                           }

                        }
                     };
                     var28.schedule(var26, (long)var4, TimeUnit.MILLISECONDS);
                  } catch (Throwable var22) {
                     var10000 = var22;
                     var10001 = false;
                     break label204;
                  }
               } else {
                  try {
                     this.this$0.doInit();
                     this.safeSetSuccess(var3);
                  } catch (Throwable var24) {
                     var10000 = var24;
                     var10001 = false;
                     break label204;
                  }

                  if (var5) {
                     return;
                  }

                  try {
                     if (this.this$0.isActive()) {
                        this.this$0.pipeline().fireChannelActive();
                        return;
                     }
                  } catch (Throwable var23) {
                     var10000 = var23;
                     var10001 = false;
                     break label204;
                  }
               }

               return;
            }

            Throwable var27 = var10000;
            this.safeSetFailure(var3, var27);
            this.closeIfClosed();
         }

      }
   }
}
