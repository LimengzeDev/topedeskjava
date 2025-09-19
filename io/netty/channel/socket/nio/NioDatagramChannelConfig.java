package io.netty.channel.socket.nio;

import io.netty.channel.ChannelException;
import io.netty.channel.socket.DatagramChannelConfig;
import io.netty.channel.socket.DefaultDatagramChannelConfig;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SocketUtils;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.nio.channels.DatagramChannel;
import java.util.Enumeration;

class NioDatagramChannelConfig extends DefaultDatagramChannelConfig {
   private static final Method GET_OPTION;
   private static final Object IP_MULTICAST_IF;
   private static final Object IP_MULTICAST_LOOP;
   private static final Object IP_MULTICAST_TTL;
   private static final Method SET_OPTION;
   private final DatagramChannel javaChannel;

   static {
      ClassLoader var4 = PlatformDependent.getClassLoader(DatagramChannel.class);
      Method var2 = null;

      Class var0;
      try {
         var0 = Class.forName("java.net.SocketOption", true, var4);
      } catch (Exception var22) {
         var0 = null;
      }

      Class var1;
      try {
         var1 = Class.forName("java.net.StandardSocketOptions", true, var4);
      } catch (Exception var21) {
         var1 = null;
      }

      Object var3;
      Object var5;
      Object var24;
      Object var26;
      Method var27;
      if (var0 != null) {
         try {
            var3 = var1.getDeclaredField("IP_MULTICAST_TTL").get((Object)null);
         } catch (Exception var20) {
            throw new Error("cannot locate the IP_MULTICAST_TTL field", var20);
         }

         try {
            var5 = var1.getDeclaredField("IP_MULTICAST_IF").get((Object)null);
         } catch (Exception var19) {
            throw new Error("cannot locate the IP_MULTICAST_IF field", var19);
         }

         Object var6;
         try {
            var6 = var1.getDeclaredField("IP_MULTICAST_LOOP").get((Object)null);
         } catch (Exception var18) {
            throw new Error("cannot locate the IP_MULTICAST_LOOP field", var18);
         }

         try {
            var1 = Class.forName("java.nio.channels.NetworkChannel", true, var4);
         } finally {
            ;
         }

         Method var23;
         Method var25;
         if (var1 == null) {
            var25 = null;
            var23 = null;
         } else {
            try {
               var2 = var1.getDeclaredMethod("getOption", var0);
            } catch (Exception var16) {
               throw new Error("cannot locate the getOption() method", var16);
            }

            try {
               var23 = var1.getDeclaredMethod("setOption", var0, Object.class);
            } catch (Exception var15) {
               throw new Error("cannot locate the setOption() method", var15);
            }

            var25 = var2;
         }

         var2 = var25;
         var27 = var23;
         var24 = var3;
         var3 = var6;
         var26 = var5;
      } else {
         var5 = null;
         var27 = null;
         var26 = var27;
         var3 = var27;
         var24 = var2;
         var2 = (Method)var5;
      }

      IP_MULTICAST_TTL = var24;
      IP_MULTICAST_IF = var26;
      IP_MULTICAST_LOOP = var3;
      GET_OPTION = var2;
      SET_OPTION = var27;
   }

   NioDatagramChannelConfig(NioDatagramChannel var1, DatagramChannel var2) {
      super(var1, var2.socket());
      this.javaChannel = var2;
   }

   private Object getOption0(Object var1) {
      Method var2 = GET_OPTION;
      if (var2 != null) {
         try {
            var1 = var2.invoke(this.javaChannel, var1);
            return var1;
         } catch (Exception var3) {
            throw new ChannelException(var3);
         }
      } else {
         throw new UnsupportedOperationException();
      }
   }

   private void setOption0(Object var1, Object var2) {
      Method var3 = SET_OPTION;
      if (var3 != null) {
         try {
            var3.invoke(this.javaChannel, var1, var2);
         } catch (Exception var4) {
            throw new ChannelException(var4);
         }
      } else {
         throw new UnsupportedOperationException();
      }
   }

   protected void autoReadCleared() {
      ((NioDatagramChannel)this.channel).clearReadPending0();
   }

   public InetAddress getInterface() {
      NetworkInterface var1 = this.getNetworkInterface();
      if (var1 == null) {
         return null;
      } else {
         Enumeration var2 = SocketUtils.addressesFromNetworkInterface(var1);
         return var2.hasMoreElements() ? (InetAddress)var2.nextElement() : null;
      }
   }

   public NetworkInterface getNetworkInterface() {
      return (NetworkInterface)this.getOption0(IP_MULTICAST_IF);
   }

   public int getTimeToLive() {
      return (Integer)this.getOption0(IP_MULTICAST_TTL);
   }

   public boolean isLoopbackModeDisabled() {
      return (Boolean)this.getOption0(IP_MULTICAST_LOOP);
   }

   public DatagramChannelConfig setAutoRead(boolean var1) {
      super.setAutoRead(var1);
      return this;
   }

   public DatagramChannelConfig setInterface(InetAddress var1) {
      try {
         this.setNetworkInterface(NetworkInterface.getByInetAddress(var1));
         return this;
      } catch (SocketException var2) {
         throw new ChannelException(var2);
      }
   }

   public DatagramChannelConfig setLoopbackModeDisabled(boolean var1) {
      this.setOption0(IP_MULTICAST_LOOP, var1);
      return this;
   }

   public DatagramChannelConfig setNetworkInterface(NetworkInterface var1) {
      this.setOption0(IP_MULTICAST_IF, var1);
      return this;
   }

   public DatagramChannelConfig setTimeToLive(int var1) {
      this.setOption0(IP_MULTICAST_TTL, var1);
      return this;
   }
}
