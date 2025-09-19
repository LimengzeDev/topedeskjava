package io.netty.util.internal;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.channels.DatagramChannel;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Enumeration;

public final class SocketUtils {
   private SocketUtils() {
   }

   public static SocketChannel accept(ServerSocketChannel var0) throws IOException {
      try {
         PrivilegedExceptionAction var1 = new PrivilegedExceptionAction<SocketChannel>(var0) {
            final ServerSocketChannel val$serverSocketChannel;

            {
               this.val$serverSocketChannel = var1;
            }

            public SocketChannel run() throws IOException {
               return this.val$serverSocketChannel.accept();
            }
         };
         SocketChannel var3 = (SocketChannel)AccessController.doPrivileged(var1);
         return var3;
      } catch (PrivilegedActionException var2) {
         throw (IOException)var2.getCause();
      }
   }

   public static InetAddress addressByName(String var0) throws UnknownHostException {
      try {
         PrivilegedExceptionAction var1 = new PrivilegedExceptionAction<InetAddress>(var0) {
            final String val$hostname;

            {
               this.val$hostname = var1;
            }

            public InetAddress run() throws UnknownHostException {
               return InetAddress.getByName(this.val$hostname);
            }
         };
         InetAddress var3 = (InetAddress)AccessController.doPrivileged(var1);
         return var3;
      } catch (PrivilegedActionException var2) {
         throw (UnknownHostException)var2.getCause();
      }
   }

   public static Enumeration<InetAddress> addressesFromNetworkInterface(NetworkInterface var0) {
      return (Enumeration)AccessController.doPrivileged(new PrivilegedAction<Enumeration<InetAddress>>(var0) {
         final NetworkInterface val$intf;

         {
            this.val$intf = var1;
         }

         public Enumeration<InetAddress> run() {
            return this.val$intf.getInetAddresses();
         }
      });
   }

   public static InetAddress[] allAddressesByName(String var0) throws UnknownHostException {
      try {
         PrivilegedExceptionAction var1 = new PrivilegedExceptionAction<InetAddress[]>(var0) {
            final String val$hostname;

            {
               this.val$hostname = var1;
            }

            public InetAddress[] run() throws UnknownHostException {
               return InetAddress.getAllByName(this.val$hostname);
            }
         };
         InetAddress[] var3 = (InetAddress[])AccessController.doPrivileged(var1);
         return var3;
      } catch (PrivilegedActionException var2) {
         throw (UnknownHostException)var2.getCause();
      }
   }

   public static void bind(Socket var0, SocketAddress var1) throws IOException {
      try {
         PrivilegedExceptionAction var2 = new PrivilegedExceptionAction<Void>(var0, var1) {
            final SocketAddress val$bindpoint;
            final Socket val$socket;

            {
               this.val$socket = var1;
               this.val$bindpoint = var2;
            }

            public Void run() throws IOException {
               this.val$socket.bind(this.val$bindpoint);
               return null;
            }
         };
         AccessController.doPrivileged(var2);
      } catch (PrivilegedActionException var3) {
         throw (IOException)var3.getCause();
      }
   }

   public static void bind(DatagramChannel var0, SocketAddress var1) throws IOException {
      try {
         PrivilegedExceptionAction var2 = new PrivilegedExceptionAction<Void>(var0, var1) {
            final SocketAddress val$address;
            final DatagramChannel val$networkChannel;

            {
               this.val$networkChannel = var1;
               this.val$address = var2;
            }

            public Void run() throws IOException {
               this.val$networkChannel.bind(this.val$address);
               return null;
            }
         };
         AccessController.doPrivileged(var2);
      } catch (PrivilegedActionException var3) {
         throw (IOException)var3.getCause();
      }
   }

   public static void bind(SocketChannel var0, SocketAddress var1) throws IOException {
      try {
         PrivilegedExceptionAction var2 = new PrivilegedExceptionAction<Void>(var0, var1) {
            final SocketAddress val$address;
            final SocketChannel val$socketChannel;

            {
               this.val$socketChannel = var1;
               this.val$address = var2;
            }

            public Void run() throws IOException {
               this.val$socketChannel.bind(this.val$address);
               return null;
            }
         };
         AccessController.doPrivileged(var2);
      } catch (PrivilegedActionException var3) {
         throw (IOException)var3.getCause();
      }
   }

   public static void connect(Socket var0, SocketAddress var1, int var2) throws IOException {
      try {
         PrivilegedExceptionAction var3 = new PrivilegedExceptionAction<Void>(var0, var1, var2) {
            final SocketAddress val$remoteAddress;
            final Socket val$socket;
            final int val$timeout;

            {
               this.val$socket = var1;
               this.val$remoteAddress = var2;
               this.val$timeout = var3;
            }

            public Void run() throws IOException {
               this.val$socket.connect(this.val$remoteAddress, this.val$timeout);
               return null;
            }
         };
         AccessController.doPrivileged(var3);
      } catch (PrivilegedActionException var4) {
         throw (IOException)var4.getCause();
      }
   }

   public static boolean connect(SocketChannel var0, SocketAddress var1) throws IOException {
      try {
         PrivilegedExceptionAction var3 = new PrivilegedExceptionAction<Boolean>(var0, var1) {
            final SocketAddress val$remoteAddress;
            final SocketChannel val$socketChannel;

            {
               this.val$socketChannel = var1;
               this.val$remoteAddress = var2;
            }

            public Boolean run() throws IOException {
               return this.val$socketChannel.connect(this.val$remoteAddress);
            }
         };
         boolean var2 = (Boolean)AccessController.doPrivileged(var3);
         return var2;
      } catch (PrivilegedActionException var4) {
         throw (IOException)var4.getCause();
      }
   }

   public static byte[] hardwareAddressFromNetworkInterface(NetworkInterface var0) throws SocketException {
      try {
         PrivilegedExceptionAction var1 = new PrivilegedExceptionAction<byte[]>(var0) {
            final NetworkInterface val$intf;

            {
               this.val$intf = var1;
            }

            public byte[] run() throws SocketException {
               return this.val$intf.getHardwareAddress();
            }
         };
         byte[] var3 = (byte[])AccessController.doPrivileged(var1);
         return var3;
      } catch (PrivilegedActionException var2) {
         throw (SocketException)var2.getCause();
      }
   }

   public static SocketAddress localSocketAddress(ServerSocket var0) {
      return (SocketAddress)AccessController.doPrivileged(new PrivilegedAction<SocketAddress>(var0) {
         final ServerSocket val$socket;

         {
            this.val$socket = var1;
         }

         public SocketAddress run() {
            return this.val$socket.getLocalSocketAddress();
         }
      });
   }

   public static InetAddress loopbackAddress() {
      return (InetAddress)AccessController.doPrivileged(new PrivilegedAction<InetAddress>() {
         public InetAddress run() {
            if (PlatformDependent.javaVersion() >= 7) {
               return InetAddress.getLoopbackAddress();
            } else {
               try {
                  InetAddress var1 = InetAddress.getByName((String)null);
                  return var1;
               } catch (UnknownHostException var2) {
                  throw new IllegalStateException(var2);
               }
            }
         }
      });
   }

   public static InetSocketAddress socketAddress(String var0, int var1) {
      return (InetSocketAddress)AccessController.doPrivileged(new PrivilegedAction<InetSocketAddress>(var0, var1) {
         final String val$hostname;
         final int val$port;

         {
            this.val$hostname = var1;
            this.val$port = var2;
         }

         public InetSocketAddress run() {
            return new InetSocketAddress(this.val$hostname, this.val$port);
         }
      });
   }
}
