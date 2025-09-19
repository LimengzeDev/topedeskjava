package net.bytebuddy.agent;

import com.sun.jna.LastErrorException;
import com.sun.jna.Library;
import com.sun.jna.Memory;
import com.sun.jna.Native;
import com.sun.jna.Platform;
import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import com.sun.jna.platform.win32.Advapi32;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.Win32Exception;
import com.sun.jna.platform.win32.WinBase;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinNT;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.win32.StdCallLibrary;
import com.sun.jna.win32.W32APIOptions;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.security.PrivilegedAction;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import net.bytebuddy.agent.utility.nullability.MaybeNull;
import net.bytebuddy.agent.utility.nullability.UnknownNull;

public interface VirtualMachine {
   void detach() throws IOException;

   Properties getAgentProperties() throws IOException;

   Properties getSystemProperties() throws IOException;

   void loadAgent(String var1) throws IOException;

   void loadAgent(String var1, @MaybeNull String var2) throws IOException;

   void loadAgentLibrary(String var1) throws IOException;

   void loadAgentLibrary(String var1, @MaybeNull String var2) throws IOException;

   void loadAgentPath(String var1) throws IOException;

   void loadAgentPath(String var1, @MaybeNull String var2) throws IOException;

   String startLocalManagementAgent() throws IOException;

   void startManagementAgent(Properties var1) throws IOException;

   public abstract static class AbstractBase implements VirtualMachine {
      public void loadAgent(String var1) throws IOException {
         this.loadAgent(var1, (String)null);
      }

      public void loadAgentLibrary(String var1) throws IOException {
         this.loadAgentLibrary(var1, (String)null);
      }

      public void loadAgentPath(String var1) throws IOException {
         this.loadAgentPath(var1, (String)null);
      }
   }

   public static class ForHotSpot extends AbstractBase {
      private static final String ARGUMENT_DELIMITER = "=";
      private static final String INSTRUMENT_COMMAND = "instrument";
      private static final String LOAD_COMMAND = "load";
      private static final String PROTOCOL_VERSION = "1";
      private final Connection connection;

      protected ForHotSpot(Connection var1) {
         this.connection = var1;
      }

      public static VirtualMachine attach(String var0) throws IOException {
         if (Platform.isWindows()) {
            return attach(var0, new Connection.ForJnaWindowsNamedPipe.Factory());
         } else {
            return Platform.isSolaris() ? attach(var0, new Connection.ForJnaSolarisDoor.Factory(15, 100L, TimeUnit.MILLISECONDS)) : attach(var0, VirtualMachine.ForHotSpot.Connection.ForJnaPosixSocket.Factory.withDefaultTemporaryFolder(15, 100L, TimeUnit.MILLISECONDS));
         }
      }

      public static VirtualMachine attach(String var0, Connection.Factory var1) throws IOException {
         return new ForHotSpot(var1.connect(var0));
      }

      private static void checkHeader(Connection.Response var0) throws IOException {
         byte[] var2 = new byte[1];
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();

         int var1;
         while(true) {
            var1 = var0.read(var2);
            if (var1 == -1) {
               break;
            }

            if (var1 > 0) {
               if (var2[0] == 10) {
                  break;
               }

               var3.write(var2[0]);
            }
         }

         var1 = Integer.parseInt(var3.toString("UTF-8"));
         if (var1 != 0) {
            if (var1 == 101) {
               throw new IOException("Protocol mismatch with target VM");
            } else {
               byte[] var5 = new byte[1024];
               ByteArrayOutputStream var4 = new ByteArrayOutputStream();

               while(true) {
                  var1 = var0.read(var5);
                  if (var1 == -1) {
                     throw new IllegalStateException(var4.toString("UTF-8"));
                  }

                  var4.write(var5, 0, var1);
               }
            }
         }
      }

      private Properties getProperties(String var1) throws IOException {
         Connection.Response var26 = this.connection.execute("1", var1, null, null, null);

         Properties var5;
         label171: {
            Throwable var10000;
            label170: {
               ByteArrayOutputStream var3;
               byte[] var4;
               boolean var10001;
               try {
                  checkHeader(var26);
                  var4 = new byte[1024];
                  var3 = new ByteArrayOutputStream();
               } catch (Throwable var25) {
                  var10000 = var25;
                  var10001 = false;
                  break label170;
               }

               while(true) {
                  int var2;
                  try {
                     var2 = var26.read(var4);
                  } catch (Throwable var23) {
                     var10000 = var23;
                     var10001 = false;
                     break;
                  }

                  if (var2 == -1) {
                     try {
                        var5 = new Properties();
                        ByteArrayInputStream var28 = new ByteArrayInputStream(var3.toByteArray());
                        var5.load(var28);
                        break label171;
                     } catch (Throwable var22) {
                        var10000 = var22;
                        var10001 = false;
                        break;
                     }
                  }

                  try {
                     var3.write(var4, 0, var2);
                  } catch (Throwable var24) {
                     var10000 = var24;
                     var10001 = false;
                     break;
                  }
               }
            }

            Throwable var27 = var10000;
            var26.close();
            throw var27;
         }

         var26.close();
         return var5;
      }

      public void detach() throws IOException {
         this.connection.close();
      }

      public Properties getAgentProperties() throws IOException {
         return this.getProperties("agentProperties");
      }

      public Properties getSystemProperties() throws IOException {
         return this.getProperties("properties");
      }

      protected void load(String var1, boolean var2, @MaybeNull String var3) throws IOException {
         Connection var4 = this.connection;
         String var5 = Boolean.toString(var2);
         if (var3 != null) {
            StringBuilder var6 = new StringBuilder();
            var6.append(var1);
            var6.append("=");
            var6.append(var3);
            var1 = var6.toString();
         }

         Connection.Response var9 = var4.execute("1", "load", "instrument", var5, var1);

         try {
            checkHeader(var9);
         } finally {
            var9.close();
         }

      }

      public void loadAgent(String var1, @MaybeNull String var2) throws IOException {
         this.load(var1, false, var2);
      }

      public void loadAgentLibrary(String var1, @MaybeNull String var2) throws IOException {
         this.load(var1, false, var2);
      }

      public void loadAgentPath(String var1, @MaybeNull String var2) throws IOException {
         this.load(var1, true, var2);
      }

      public String startLocalManagementAgent() throws IOException {
         Connection.Response var1 = this.connection.execute("1", "jcmd", "ManagementAgent.start_local", null, null);

         String var2;
         try {
            checkHeader(var1);
            var2 = this.getAgentProperties().getProperty("com.sun.management.jmxremote.localConnectorAddress");
         } finally {
            var1.close();
         }

         return var2;
      }

      public void startManagementAgent(Properties var1) throws IOException {
         StringBuilder var3 = new StringBuilder("ManagementAgent.start ");
         Iterator var4 = var1.entrySet().iterator();
         boolean var2 = true;

         while(var4.hasNext()) {
            Map.Entry var7 = (Map.Entry)var4.next();
            if (!(var7.getKey() instanceof String) || !((String)var7.getKey()).startsWith("com.sun.management.")) {
               var3 = new StringBuilder();
               var3.append("Illegal property name: ");
               var3.append(var7.getKey());
               throw new IllegalArgumentException(var3.toString());
            }

            if (var2) {
               var2 = false;
            } else {
               var3.append(' ');
            }

            var3.append(((String)var7.getKey()).substring(19));
            var3.append('=');
            String var8 = var7.getValue().toString();
            if (var8.contains(" ")) {
               var3.append('\'');
               var3.append(var8);
               var3.append('\'');
            } else {
               var3.append(var8);
            }
         }

         Connection.Response var9 = this.connection.execute("1", "jcmd", var3.toString(), null, null);

         try {
            checkHeader(var9);
         } finally {
            var9.close();
         }

      }

      public interface Connection extends Closeable {
         Response execute(String var1, String... var2) throws IOException;

         public interface Factory {
            Connection connect(String var1) throws IOException;

            public abstract static class ForSocketFile implements Factory {
               private static final String ATTACH_FILE_PREFIX = ".attach_pid";
               private static final String SOCKET_FILE_PREFIX = ".java_pid";
               private final int attempts;
               private final long pause;
               private final String temporaryDirectory;
               private final TimeUnit timeUnit;

               protected ForSocketFile(String var1, int var2, long var3, TimeUnit var5) {
                  this.temporaryDirectory = var1;
                  this.attempts = var2;
                  this.pause = var3;
                  this.timeUnit = var5;
               }

               public Connection connect(String param1) throws IOException {
                  // $FF: Couldn't be decompiled
               }

               protected abstract Connection doConnect(File var1) throws IOException;

               protected abstract void kill(String var1, int var2);
            }
         }

         public static class ForJnaPosixSocket extends OnPersistentByteChannel<Integer> {
            private final PosixLibrary library;
            private final File socket;

            protected ForJnaPosixSocket(PosixLibrary var1, File var2) {
               this.library = var1;
               this.socket = var2;
            }

            public void close() {
            }

            protected void close(Integer var1) {
               this.library.close(var1);
            }

            protected Integer connect() {
               int var1 = this.library.socket(1, 1, 0);

               PosixLibrary.SocketAddress var2;
               try {
                  var2 = new PosixLibrary.SocketAddress();
               } catch (RuntimeException var7) {
                  boolean var10001 = false;
                  this.library.close(var1);
                  throw var7;
               }

               try {
                  var2.setPath(this.socket.getAbsolutePath());
                  this.library.connect(var1, var2, var2.size());
               } finally {
                  ;
               }

               return var1;
            }

            protected int read(Integer var1, byte[] var2) {
               int var4 = this.library.read(var1, ByteBuffer.wrap(var2), var2.length);
               int var3 = var4;
               if (var4 == 0) {
                  var3 = -1;
               }

               return var3;
            }

            protected void write(Integer var1, byte[] var2) {
               this.library.write(var1, ByteBuffer.wrap(var2), var2.length);
            }

            public static class Factory extends Factory.ForSocketFile {
               private final PosixLibrary library = (PosixLibrary)Native.loadLibrary("c", PosixLibrary.class);

               public Factory(String var1, int var2, long var3, TimeUnit var5) {
                  super(var1, var2, var3, var5);
               }

               public static Factory withDefaultTemporaryFolder(int var0, long var1, TimeUnit var3) {
                  boolean var6 = Platform.isMac();
                  String var8 = "/tmp";
                  String var7 = var8;
                  if (var6) {
                     MacLibrary var17 = (MacLibrary)Native.loadLibrary("c", MacLibrary.class);
                     Memory var9 = new Memory(4096L);

                     Throwable var10000;
                     label100: {
                        long var4;
                        boolean var10001;
                        try {
                           var4 = var17.confstr(65537, var9, var9.size());
                        } catch (Throwable var15) {
                           var10000 = var15;
                           var10001 = false;
                           break label100;
                        }

                        var7 = var8;
                        if (var4 == 0L) {
                           return new Factory(var7, var0, var1, var3);
                        }

                        if (var4 > 4096L) {
                           var7 = var8;
                           return new Factory(var7, var0, var1, var3);
                        }

                        label89:
                        try {
                           var7 = var9.getString(0L);
                           return new Factory(var7, var0, var1, var3);
                        } catch (Throwable var14) {
                           var10000 = var14;
                           var10001 = false;
                           break label89;
                        }
                     }

                     Throwable var16 = var10000;
                     throw var16;
                  } else {
                     return new Factory(var7, var0, var1, var3);
                  }
               }

               public Connection doConnect(File var1) {
                  return new ForJnaPosixSocket(this.library, var1);
               }

               protected void kill(String var1, int var2) {
                  this.library.kill(Integer.parseInt(var1), var2);
               }

               public interface MacLibrary extends Library {
                  int CS_DARWIN_USER_TEMP_DIR = 65537;

                  long confstr(int var1, Pointer var2, long var3);
               }
            }

            protected interface PosixLibrary extends Library {
               int close(int var1) throws LastErrorException;

               int connect(int var1, SocketAddress var2, int var3) throws LastErrorException;

               int kill(int var1, int var2) throws LastErrorException;

               int read(int var1, ByteBuffer var2, int var3) throws LastErrorException;

               int socket(int var1, int var2, int var3) throws LastErrorException;

               int write(int var1, ByteBuffer var2, int var3) throws LastErrorException;

               public static class SocketAddress extends Structure {
                  public short family = 1;
                  public byte[] path = new byte[100];

                  protected List<String> getFieldOrder() {
                     return Arrays.asList("family", "path");
                  }

                  protected void setPath(String var1) {
                     try {
                        System.arraycopy(var1.getBytes("UTF-8"), 0, this.path, 0, var1.length());
                        byte[] var3 = this.path;
                        int var2 = var1.length();
                        System.arraycopy(new byte[]{0}, 0, var3, var2, 1);
                     } catch (UnsupportedEncodingException var4) {
                        throw new IllegalStateException(var4);
                     }
                  }
               }
            }
         }

         public static class ForJnaSolarisDoor implements Connection {
            private final SolarisLibrary library;
            private final File socket;

            protected ForJnaSolarisDoor(SolarisLibrary var1, File var2) {
               this.library = var1;
               this.socket = var2;
            }

            public void close() {
            }

            public Response execute(String var1, String... var2) throws IOException {
               int var5 = this.library.open(this.socket.getAbsolutePath(), 2);

               Response var193;
               label1574: {
                  Throwable var192;
                  Throwable var10000;
                  label1578: {
                     SolarisLibrary.DoorArgument var6;
                     boolean var10001;
                     try {
                        var6 = new SolarisLibrary.DoorArgument();
                     } catch (Throwable var189) {
                        var10000 = var189;
                        var10001 = false;
                        break label1578;
                     }

                     label1579: {
                        int var4;
                        ByteArrayOutputStream var7;
                        try {
                           var7 = new ByteArrayOutputStream();
                           var7.write(var1.getBytes("UTF-8"));
                           var7.write(0);
                           var4 = var2.length;
                        } catch (Throwable var186) {
                           var10000 = var186;
                           var10001 = false;
                           break label1579;
                        }

                        for(int var3 = 0; var3 < var4; ++var3) {
                           var1 = var2[var3];
                           if (var1 != null) {
                              try {
                                 var7.write(var1.getBytes("UTF-8"));
                              } catch (Throwable var185) {
                                 var10000 = var185;
                                 var10001 = false;
                                 break label1579;
                              }
                           }

                           try {
                              var7.write(0);
                           } catch (Throwable var184) {
                              var10000 = var184;
                              var10001 = false;
                              break label1579;
                           }
                        }

                        Memory var190;
                        try {
                           var6.dataSize = var7.size();
                           var190 = new Memory((long)var7.size());
                        } catch (Throwable var183) {
                           var10000 = var183;
                           var10001 = false;
                           break label1579;
                        }

                        label1581: {
                           try {
                              var190.write(0L, var7.toByteArray(), 0, var7.size());
                              var6.dataPointer = var190;
                              var190 = new Memory(128L);
                           } catch (Throwable var188) {
                              var10000 = var188;
                              var10001 = false;
                              break label1581;
                           }

                           label1557: {
                              IllegalStateException var191;
                              label1556: {
                                 label1555: {
                                    try {
                                       var6.resultPointer = var190;
                                       var6.resultSize = (int)var190.size();
                                       if (this.library.door_call(var5, var6) == 0) {
                                          if (var6.resultSize >= 4 && var6.resultPointer.getInt(0L) == 0) {
                                             if (var6.descriptorCount == 1 && var6.descriptorPointer != null) {
                                                var193 = new Response(this.library, var6.descriptorPointer.getInt(4L));
                                                break label1574;
                                             }
                                             break label1556;
                                          }
                                          break label1555;
                                       }
                                    } catch (Throwable var187) {
                                       var10000 = var187;
                                       var10001 = false;
                                       break label1557;
                                    }

                                    try {
                                       var191 = new IllegalStateException("Door call to target VM failed");
                                       throw var191;
                                    } catch (Throwable var182) {
                                       var10000 = var182;
                                       var10001 = false;
                                       break label1557;
                                    }
                                 }

                                 try {
                                    var191 = new IllegalStateException("Target VM could not execute door call");
                                    throw var191;
                                 } catch (Throwable var181) {
                                    var10000 = var181;
                                    var10001 = false;
                                    break label1557;
                                 }
                              }

                              label1526:
                              try {
                                 var191 = new IllegalStateException("Did not receive communication descriptor from target VM");
                                 throw var191;
                              } catch (Throwable var180) {
                                 var10000 = var180;
                                 var10001 = false;
                                 break label1526;
                              }
                           }

                           var192 = var10000;

                           label1523:
                           try {
                              throw var192;
                           } catch (Throwable var179) {
                              var10000 = var179;
                              var10001 = false;
                              break label1523;
                           }
                        }

                        var192 = var10000;

                        label1520:
                        try {
                           throw var192;
                        } catch (Throwable var178) {
                           var10000 = var178;
                           var10001 = false;
                           break label1520;
                        }
                     }

                     var192 = var10000;

                     label1517:
                     try {
                        throw var192;
                     } catch (Throwable var177) {
                        var10000 = var177;
                        var10001 = false;
                        break label1517;
                     }
                  }

                  var192 = var10000;
                  this.library.close(var5);
                  throw var192;
               }

               this.library.close(var5);
               return var193;
            }

            public static class Factory extends Factory.ForSocketFile {
               private final SolarisLibrary library = (SolarisLibrary)Native.loadLibrary("c", SolarisLibrary.class);

               public Factory(int var1, long var2, TimeUnit var4) {
                  super("/tmp", var1, var2, var4);
               }

               protected Connection doConnect(File var1) {
                  return new ForJnaSolarisDoor(this.library, var1);
               }

               protected void kill(String var1, int var2) {
                  this.library.kill(Integer.parseInt(var1), var2);
               }
            }

            protected static class Response implements Response {
               private final int handle;
               private final SolarisLibrary library;

               protected Response(SolarisLibrary var1, int var2) {
                  this.library = var1;
                  this.handle = var2;
               }

               public void close() {
                  this.library.close(this.handle);
               }

               public int read(byte[] var1) {
                  int var3 = this.library.read(this.handle, ByteBuffer.wrap(var1), var1.length);
                  int var2 = var3;
                  if (var3 == 0) {
                     var2 = -1;
                  }

                  return var2;
               }
            }

            protected interface SolarisLibrary extends Library {
               int close(int var1) throws LastErrorException;

               int door_call(int var1, DoorArgument var2) throws LastErrorException;

               int kill(int var1, int var2) throws LastErrorException;

               int open(String var1, int var2) throws LastErrorException;

               int read(int var1, ByteBuffer var2, int var3) throws LastErrorException;

               public static class DoorArgument extends Structure {
                  @MaybeNull
                  public Pointer dataPointer;
                  public int dataSize;
                  public int descriptorCount;
                  @MaybeNull
                  public Pointer descriptorPointer;
                  @UnknownNull
                  public Pointer resultPointer;
                  public int resultSize;

                  protected List<String> getFieldOrder() {
                     return Arrays.asList("dataPointer", "dataSize", "descriptorPointer", "descriptorCount", "resultPointer", "resultSize");
                  }
               }
            }
         }

         public static class ForJnaWindowsNamedPipe implements Connection {
            private static final int MEM_RELEASE = 32768;
            private final WindowsAttachLibrary attachLibrary;
            private final WinDef.LPVOID code;
            private final WindowsLibrary library;
            private final WinNT.HANDLE process;
            private final SecureRandom random;

            protected ForJnaWindowsNamedPipe(WindowsLibrary var1, WindowsAttachLibrary var2, WinNT.HANDLE var3, WinDef.LPVOID var4) {
               this.library = var1;
               this.attachLibrary = var2;
               this.process = var3;
               this.code = var4;
               this.random = new SecureRandom();
            }

            public void close() {
               // $FF: Couldn't be decompiled
            }

            public Response execute(String var1, String... var2) {
               if (!"1".equals(var1)) {
                  StringBuilder var571 = new StringBuilder();
                  var571.append("Unknown protocol version: ");
                  var571.append(var1);
                  throw new IllegalArgumentException(var571.toString());
               } else {
                  StringBuilder var563;
                  if (var2.length <= 4) {
                     var563 = new StringBuilder();
                     var563.append("\\\\.\\pipe\\javatool");
                     var563.append(Math.abs(this.random.nextInt() + 1));
                     String var8 = var563.toString();
                     WinNT.HANDLE var7 = Kernel32.INSTANCE.CreateNamedPipe(var8, 1, 0, 1, 4096, 8192, 0, (WinBase.SECURITY_ATTRIBUTES)null);
                     if (var7 == null) {
                        throw new Win32Exception(Native.getLastError());
                     } else {
                        Throwable var10000;
                        label5084: {
                           WindowsAttachLibrary var9;
                           WinNT.HANDLE var10;
                           boolean var10001;
                           label5075: {
                              label5074: {
                                 try {
                                    var9 = this.attachLibrary;
                                    var10 = this.process;
                                    if (var2.length < 1) {
                                       break label5074;
                                    }
                                 } catch (Throwable var562) {
                                    var10000 = var562;
                                    var10001 = false;
                                    break label5084;
                                 }

                                 var1 = var2[0];
                                 break label5075;
                              }

                              var1 = null;
                           }

                           String var5;
                           label5068: {
                              label5067: {
                                 try {
                                    if (var2.length < 2) {
                                       break label5067;
                                    }
                                 } catch (Throwable var561) {
                                    var10000 = var561;
                                    var10001 = false;
                                    break label5084;
                                 }

                                 var5 = var2[1];
                                 break label5068;
                              }

                              var5 = null;
                           }

                           String var6;
                           label5061: {
                              label5060: {
                                 try {
                                    if (var2.length < 3) {
                                       break label5060;
                                    }
                                 } catch (Throwable var560) {
                                    var10000 = var560;
                                    var10001 = false;
                                    break label5084;
                                 }

                                 var6 = var2[2];
                                 break label5061;
                              }

                              var6 = null;
                           }

                           String var564;
                           label5054: {
                              label5053: {
                                 try {
                                    if (var2.length < 4) {
                                       break label5053;
                                    }
                                 } catch (Throwable var559) {
                                    var10000 = var559;
                                    var10001 = false;
                                    break label5084;
                                 }

                                 var564 = var2[3];
                                 break label5054;
                              }

                              var564 = null;
                           }

                           WinDef.LPVOID var565;
                           try {
                              var565 = var9.allocate_remote_argument(var10, var8, var1, var5, var6, var564);
                           } catch (Throwable var550) {
                              var10000 = var550;
                              var10001 = false;
                              break label5084;
                           }

                           Win32Exception var567;
                           if (var565 != null) {
                              label5085: {
                                 label5086: {
                                    WinNT.HANDLE var566;
                                    try {
                                       var566 = this.library.CreateRemoteThread(this.process, (WinBase.SECURITY_ATTRIBUTES)null, 0, this.code.getPointer(), var565.getPointer(), (WinDef.DWORD)null, (Pointer)null);
                                    } catch (Throwable var554) {
                                       var10000 = var554;
                                       var10001 = false;
                                       break label5086;
                                    }

                                    Win32Exception var568;
                                    if (var566 != null) {
                                       label5087: {
                                          label5040: {
                                             int var3;
                                             try {
                                                var3 = Kernel32.INSTANCE.WaitForSingleObject(var566, -1);
                                             } catch (Throwable var558) {
                                                var10000 = var558;
                                                var10001 = false;
                                                break label5040;
                                             }

                                             Win32Exception var572;
                                             if (var3 == 0) {
                                                label5036: {
                                                   IntByReference var575;
                                                   label5035: {
                                                      label5088: {
                                                         label5033: {
                                                            try {
                                                               var575 = new IntByReference();
                                                               if (!this.library.GetExitCodeThread(var566, var575)) {
                                                                  break label5088;
                                                               }

                                                               if (var575.getValue() != 0) {
                                                                  break label5035;
                                                               }

                                                               if (Kernel32.INSTANCE.ConnectNamedPipe(var7, (WinBase.OVERLAPPED)null)) {
                                                                  break label5033;
                                                               }

                                                               var3 = Native.getLastError();
                                                            } catch (Throwable var557) {
                                                               var10000 = var557;
                                                               var10001 = false;
                                                               break label5036;
                                                            }

                                                            if (var3 != 535) {
                                                               try {
                                                                  var572 = new Win32Exception(var3);
                                                                  throw var572;
                                                               } catch (Throwable var542) {
                                                                  var10000 = var542;
                                                                  var10001 = false;
                                                                  break label5036;
                                                               }
                                                            }
                                                         }

                                                         NamedPipeResponse var573;
                                                         try {
                                                            var573 = new NamedPipeResponse(var7);
                                                         } catch (Throwable var556) {
                                                            var10000 = var556;
                                                            var10001 = false;
                                                            break label5036;
                                                         }

                                                         boolean var4;
                                                         try {
                                                            var4 = Kernel32.INSTANCE.CloseHandle(var566);
                                                         } catch (Throwable var553) {
                                                            var10000 = var553;
                                                            var10001 = false;
                                                            break label5087;
                                                         }

                                                         if (var4) {
                                                            try {
                                                               if (this.library.VirtualFreeEx(this.process, var565.getPointer(), 0, 32768)) {
                                                                  return var573;
                                                               }
                                                            } catch (Throwable var551) {
                                                               var10000 = var551;
                                                               var10001 = false;
                                                               break label5085;
                                                            }

                                                            try {
                                                               var567 = new Win32Exception(Native.getLastError());
                                                               throw var567;
                                                            } catch (Throwable var543) {
                                                               var10000 = var543;
                                                               var10001 = false;
                                                               break label5085;
                                                            }
                                                         }

                                                         try {
                                                            var568 = new Win32Exception(Native.getLastError());
                                                            throw var568;
                                                         } catch (Throwable var544) {
                                                            var10000 = var544;
                                                            var10001 = false;
                                                            break label5087;
                                                         }
                                                      }

                                                      try {
                                                         var572 = new Win32Exception(Native.getLastError());
                                                         throw var572;
                                                      } catch (Throwable var546) {
                                                         var10000 = var546;
                                                         var10001 = false;
                                                         break label5036;
                                                      }
                                                   }

                                                   label4978:
                                                   try {
                                                      StringBuilder var574 = new StringBuilder();
                                                      var574.append("Target VM could not dispatch command successfully: ");
                                                      var574.append(var575.getValue());
                                                      IllegalStateException var577 = new IllegalStateException(var574.toString());
                                                      throw var577;
                                                   } catch (Throwable var545) {
                                                      var10000 = var545;
                                                      var10001 = false;
                                                      break label4978;
                                                   }
                                                }
                                             } else {
                                                label4982:
                                                try {
                                                   var572 = new Win32Exception(var3);
                                                   throw var572;
                                                } catch (Throwable var547) {
                                                   var10000 = var547;
                                                   var10001 = false;
                                                   break label4982;
                                                }
                                             }
                                          }

                                          Throwable var576 = var10000;

                                          try {
                                             if (!Kernel32.INSTANCE.CloseHandle(var566)) {
                                                var568 = new Win32Exception(Native.getLastError());
                                                throw var568;
                                             }
                                          } catch (Throwable var555) {
                                             var10000 = var555;
                                             var10001 = false;
                                             break label5087;
                                          }

                                          label4970:
                                          try {
                                             throw var576;
                                          } catch (Throwable var541) {
                                             var10000 = var541;
                                             var10001 = false;
                                             break label4970;
                                          }
                                       }
                                    } else {
                                       label4984:
                                       try {
                                          var568 = new Win32Exception(Native.getLastError());
                                          throw var568;
                                       } catch (Throwable var548) {
                                          var10000 = var548;
                                          var10001 = false;
                                          break label4984;
                                       }
                                    }
                                 }

                                 Throwable var570 = var10000;

                                 try {
                                    if (!this.library.VirtualFreeEx(this.process, var565.getPointer(), 0, 32768)) {
                                       var567 = new Win32Exception(Native.getLastError());
                                       throw var567;
                                    }
                                 } catch (Throwable var552) {
                                    var10000 = var552;
                                    var10001 = false;
                                    break label5085;
                                 }

                                 label4968:
                                 try {
                                    throw var570;
                                 } catch (Throwable var540) {
                                    var10000 = var540;
                                    var10001 = false;
                                    break label4968;
                                 }
                              }
                           } else {
                              label4986:
                              try {
                                 var567 = new Win32Exception(Native.getLastError());
                                 throw var567;
                              } catch (Throwable var549) {
                                 var10000 = var549;
                                 var10001 = false;
                                 break label4986;
                              }
                           }
                        }

                        Throwable var569 = var10000;
                        if (Kernel32.INSTANCE.CloseHandle(var7)) {
                           if (var569 instanceof RuntimeException) {
                              throw (RuntimeException)var569;
                           } else {
                              throw new IllegalStateException(var569);
                           }
                        } else {
                           throw new Win32Exception(Native.getLastError());
                        }
                     }
                  } else {
                     var563 = new StringBuilder();
                     var563.append("Cannot supply more then four arguments to Windows attach mechanism: ");
                     var563.append(Arrays.asList(var2));
                     throw new IllegalArgumentException(var563.toString());
                  }
               }
            }

            public static class Factory implements Factory {
               public static final String LIBRARY_NAME = "net.bytebuddy.library.name";
               private final WindowsAttachLibrary attachLibrary;
               private final WindowsLibrary library;

               public Factory() {
                  this.library = (WindowsLibrary)Native.loadLibrary("kernel32", WindowsLibrary.class, W32APIOptions.DEFAULT_OPTIONS);
                  this.attachLibrary = (WindowsAttachLibrary)Native.loadLibrary(System.getProperty("net.bytebuddy.library.name", "attach_hotspot_windows"), WindowsAttachLibrary.class);
               }

               public Connection connect(String var1) {
                  WinNT.HANDLE var15 = Kernel32.INSTANCE.OpenProcess(2039803, false, Integer.parseInt(var1));
                  if (var15 != null) {
                     Throwable var10000;
                     label136: {
                        boolean var10001;
                        WinDef.LPVOID var2;
                        try {
                           var2 = this.attachLibrary.allocate_remote_code(var15);
                        } catch (Throwable var14) {
                           var10000 = var14;
                           var10001 = false;
                           break label136;
                        }

                        if (var2 != null) {
                           label130:
                           try {
                              return new ForJnaWindowsNamedPipe(this.library, this.attachLibrary, var15, var2);
                           } catch (Throwable var12) {
                              var10000 = var12;
                              var10001 = false;
                              break label130;
                           }
                        } else {
                           label132:
                           try {
                              Win32Exception var17 = new Win32Exception(Native.getLastError());
                              throw var17;
                           } catch (Throwable var13) {
                              var10000 = var13;
                              var10001 = false;
                              break label132;
                           }
                        }
                     }

                     Throwable var16 = var10000;
                     if (Kernel32.INSTANCE.CloseHandle(var15)) {
                        if (var16 instanceof RuntimeException) {
                           throw (RuntimeException)var16;
                        } else {
                           throw new IllegalStateException(var16);
                        }
                     } else {
                        throw new Win32Exception(Native.getLastError());
                     }
                  } else {
                     throw new Win32Exception(Native.getLastError());
                  }
               }
            }

            protected static class NamedPipeResponse implements Response {
               private final WinNT.HANDLE pipe;

               protected NamedPipeResponse(WinNT.HANDLE var1) {
                  this.pipe = var1;
               }

               public void close() {
                  // $FF: Couldn't be decompiled
               }

               public int read(byte[] var1) {
                  IntByReference var3 = new IntByReference();
                  if (!Kernel32.INSTANCE.ReadFile(this.pipe, var1, var1.length, var3, (WinBase.OVERLAPPED)null)) {
                     int var2 = Native.getLastError();
                     if (var2 == 109) {
                        return -1;
                     } else {
                        throw new Win32Exception(var2);
                     }
                  } else {
                     return var3.getValue();
                  }
               }
            }

            protected interface WindowsAttachLibrary extends StdCallLibrary {
               @MaybeNull
               WinDef.LPVOID allocate_remote_argument(WinNT.HANDLE var1, String var2, @MaybeNull String var3, @MaybeNull String var4, @MaybeNull String var5, @MaybeNull String var6);

               @MaybeNull
               WinDef.LPVOID allocate_remote_code(WinNT.HANDLE var1);
            }

            protected interface WindowsLibrary extends StdCallLibrary {
               @MaybeNull
               WinNT.HANDLE CreateRemoteThread(WinNT.HANDLE var1, @MaybeNull WinBase.SECURITY_ATTRIBUTES var2, int var3, Pointer var4, Pointer var5, @MaybeNull WinDef.DWORD var6, @MaybeNull Pointer var7);

               boolean GetExitCodeThread(WinNT.HANDLE var1, IntByReference var2);

               Pointer VirtualAllocEx(WinNT.HANDLE var1, Pointer var2, int var3, int var4, int var5);

               boolean VirtualFreeEx(WinNT.HANDLE var1, Pointer var2, int var3, int var4);
            }
         }

         public abstract static class OnPersistentByteChannel<T> implements Connection {
            private static final byte[] BLANK = new byte[]{0};

            protected abstract void close(T var1) throws IOException;

            protected abstract T connect() throws IOException;

            public Response execute(String var1, String... var2) throws IOException {
               Object var5 = this.connect();

               Throwable var10000;
               label235: {
                  int var4;
                  boolean var10001;
                  try {
                     this.write(var5, var1.getBytes("UTF-8"));
                     this.write(var5, BLANK);
                     var4 = var2.length;
                  } catch (Throwable var25) {
                     var10000 = var25;
                     var10001 = false;
                     break label235;
                  }

                  int var3 = 0;

                  while(true) {
                     if (var3 >= var4) {
                        try {
                           Response var27 = new Response(this, var5);
                           return var27;
                        } catch (Throwable var22) {
                           var10000 = var22;
                           var10001 = false;
                           break;
                        }
                     }

                     var1 = var2[var3];
                     if (var1 != null) {
                        try {
                           this.write(var5, var1.getBytes("UTF-8"));
                        } catch (Throwable var23) {
                           var10000 = var23;
                           var10001 = false;
                           break;
                        }
                     }

                     try {
                        this.write(var5, BLANK);
                     } catch (Throwable var24) {
                        var10000 = var24;
                        var10001 = false;
                        break;
                     }

                     ++var3;
                  }
               }

               Throwable var26 = var10000;
               this.close(var5);
               if (!(var26 instanceof RuntimeException)) {
                  if (var26 instanceof IOException) {
                     throw (IOException)var26;
                  } else {
                     throw new IllegalStateException(var26);
                  }
               } else {
                  throw (RuntimeException)var26;
               }
            }

            protected abstract int read(T var1, byte[] var2) throws IOException;

            protected abstract void write(T var1, byte[] var2) throws IOException;

            private class Response implements Response {
               private final T connection;
               final OnPersistentByteChannel this$0;

               private Response(OnPersistentByteChannel var1, Object var2) {
                  this.this$0 = var1;
                  this.connection = var2;
               }

               // $FF: synthetic method
               Response(OnPersistentByteChannel var1, Object var2, Object var3) {
                  this(var1, var2);
               }

               public void close() throws IOException {
                  this.this$0.close(this.connection);
               }

               public int read(byte[] var1) throws IOException {
                  return this.this$0.read(this.connection, var1);
               }
            }
         }

         public interface Response extends Closeable {
            int read(byte[] var1) throws IOException;
         }
      }
   }

   public static class ForOpenJ9 extends AbstractBase {
      private static final String IBM_TEMPORARY_FOLDER = "com.ibm.tools.attach.directory";
      private static final SecureRandom SECURE_RANDOM = new SecureRandom();
      private final Socket socket;

      protected ForOpenJ9(Socket var1) {
         this.socket = var1;
      }

      public static VirtualMachine attach(String var0) throws IOException {
         Object var1;
         if (Platform.isWindows()) {
            var1 = new Dispatcher.ForJnaWindowsEnvironment();
         } else {
            var1 = new Dispatcher.ForJnaPosixEnvironment(15, 100L, TimeUnit.MILLISECONDS);
         }

         return attach(var0, 5000, (Dispatcher)var1);
      }

      public static VirtualMachine attach(String param0, int param1, Dispatcher param2) throws IOException {
         // $FF: Couldn't be decompiled
      }

      private static byte[] read(Socket var0) throws IOException {
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();
         byte[] var4 = new byte[1024];

         while(true) {
            int var1 = var0.getInputStream().read(var4);
            if (var1 == -1) {
               break;
            }

            if (var1 > 0) {
               int var2 = var1 - 1;
               if (var4[var2] == 0) {
                  var3.write(var4, 0, var2);
                  break;
               }
            }

            var3.write(var4, 0, var1);
         }

         return var3.toByteArray();
      }

      private static void write(Socket var0, byte[] var1) throws IOException {
         var0.getOutputStream().write(var1);
         var0.getOutputStream().write(0);
         var0.getOutputStream().flush();
      }

      public void detach() throws IOException {
         try {
            write(this.socket, "ATTACH_DETACH".getBytes("UTF-8"));
            read(this.socket);
         } finally {
            this.socket.close();
         }

      }

      public Properties getAgentProperties() throws IOException {
         write(this.socket, "ATTACH_GETAGENTPROPERTIES".getBytes("UTF-8"));
         Properties var1 = new Properties();
         var1.load(new ByteArrayInputStream(read(this.socket)));
         return var1;
      }

      public Properties getSystemProperties() throws IOException {
         write(this.socket, "ATTACH_GETSYSTEMPROPERTIES".getBytes("UTF-8"));
         Properties var1 = new Properties();
         var1.load(new ByteArrayInputStream(read(this.socket)));
         return var1;
      }

      public void loadAgent(String var1, @MaybeNull String var2) throws IOException {
         Socket var4 = this.socket;
         StringBuilder var3 = new StringBuilder();
         var3.append("ATTACH_LOADAGENT(instrument,");
         var3.append(var1);
         var3.append('=');
         var1 = var2;
         if (var2 == null) {
            var1 = "";
         }

         var3.append(var1);
         var3.append(')');
         write(var4, var3.toString().getBytes("UTF-8"));
         var1 = new String(read(this.socket), "UTF-8");
         StringBuilder var5;
         if (!var1.startsWith("ATTACH_ERR")) {
            if (!var1.startsWith("ATTACH_ACK") && !var1.startsWith("ATTACH_RESULT=")) {
               var5 = new StringBuilder();
               var5.append("Unexpected response: ");
               var5.append(var1);
               throw new IllegalStateException(var5.toString());
            }
         } else {
            var5 = new StringBuilder();
            var5.append("Target VM failed loading agent: ");
            var5.append(var1);
            throw new IllegalStateException(var5.toString());
         }
      }

      public void loadAgentLibrary(String var1, @MaybeNull String var2) throws IOException {
         Socket var4 = this.socket;
         StringBuilder var3 = new StringBuilder();
         var3.append("ATTACH_LOADAGENTLIBRARY(");
         var3.append(var1);
         if (var2 == null) {
            var1 = "";
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append(',');
            var5.append(var2);
            var1 = var5.toString();
         }

         var3.append(var1);
         var3.append(')');
         write(var4, var3.toString().getBytes("UTF-8"));
         var1 = new String(read(this.socket), "UTF-8");
         StringBuilder var6;
         if (!var1.startsWith("ATTACH_ERR")) {
            if (!var1.startsWith("ATTACH_ACK") && !var1.startsWith("ATTACH_RESULT=")) {
               var6 = new StringBuilder();
               var6.append("Unexpected response: ");
               var6.append(var1);
               throw new IllegalStateException(var6.toString());
            }
         } else {
            var6 = new StringBuilder();
            var6.append("Target VM failed loading native library: ");
            var6.append(var1);
            throw new IllegalStateException(var6.toString());
         }
      }

      public void loadAgentPath(String var1, @MaybeNull String var2) throws IOException {
         Socket var3 = this.socket;
         StringBuilder var4 = new StringBuilder();
         var4.append("ATTACH_LOADAGENTPATH(");
         var4.append(var1);
         if (var2 == null) {
            var1 = "";
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append(',');
            var5.append(var2);
            var1 = var5.toString();
         }

         var4.append(var1);
         var4.append(')');
         write(var3, var4.toString().getBytes("UTF-8"));
         var1 = new String(read(this.socket), "UTF-8");
         StringBuilder var6;
         if (!var1.startsWith("ATTACH_ERR")) {
            if (!var1.startsWith("ATTACH_ACK") && !var1.startsWith("ATTACH_RESULT=")) {
               var6 = new StringBuilder();
               var6.append("Unexpected response: ");
               var6.append(var1);
               throw new IllegalStateException(var6.toString());
            }
         } else {
            var6 = new StringBuilder();
            var6.append("Target VM failed loading native agent: ");
            var6.append(var1);
            throw new IllegalStateException(var6.toString());
         }
      }

      public String startLocalManagementAgent() throws IOException {
         write(this.socket, "ATTACH_START_LOCAL_MANAGEMENT_AGENT".getBytes("UTF-8"));
         String var1 = new String(read(this.socket), "UTF-8");
         StringBuilder var2;
         if (!var1.startsWith("ATTACH_ERR")) {
            if (var1.startsWith("ATTACH_ACK")) {
               return var1.substring(10);
            } else if (var1.startsWith("ATTACH_RESULT=")) {
               return var1.substring(14);
            } else {
               var2 = new StringBuilder();
               var2.append("Unexpected response: ");
               var2.append(var1);
               throw new IllegalStateException(var2.toString());
            }
         } else {
            var2 = new StringBuilder();
            var2.append("Target VM could not start management agent: ");
            var2.append(var1);
            throw new IllegalStateException(var2.toString());
         }
      }

      public void startManagementAgent(Properties var1) throws IOException {
         ByteArrayOutputStream var2 = new ByteArrayOutputStream();
         var1.store(var2, (String)null);
         write(this.socket, "ATTACH_START_MANAGEMENT_AGENT".getBytes("UTF-8"));
         write(this.socket, var2.toByteArray());
         String var3 = new String(read(this.socket), "UTF-8");
         StringBuilder var4;
         if (!var3.startsWith("ATTACH_ERR")) {
            if (!var3.startsWith("ATTACH_ACK") && !var3.startsWith("ATTACH_RESULT=")) {
               var4 = new StringBuilder();
               var4.append("Unexpected response: ");
               var4.append(var3);
               throw new IllegalStateException(var4.toString());
            }
         } else {
            var4 = new StringBuilder();
            var4.append("Target VM could not start management agent: ");
            var4.append(var3);
            throw new IllegalStateException(var4.toString());
         }
      }

      public interface Dispatcher {
         void decrementSemaphore(File var1, String var2, boolean var3, int var4);

         int getOwnerIdOf(File var1);

         String getTemporaryFolder(String var1);

         void incrementSemaphore(File var1, String var2, boolean var3, int var4);

         boolean isExistingProcess(int var1);

         int pid();

         void setPermissions(File var1, int var2);

         int userId();

         public static class ForJnaPosixEnvironment implements Dispatcher {
            private final int attempts;
            private final PosixLibrary library;
            private final long pause;
            private final TimeUnit timeUnit;

            public ForJnaPosixEnvironment(int var1, long var2, TimeUnit var4) {
               this.attempts = var1;
               this.pause = var2;
               this.timeUnit = var4;
               this.library = (PosixLibrary)Native.loadLibrary("c", PosixLibrary.class);
            }

            private void notifySemaphore(File var1, String var2, int var3, short var4, short var5, boolean var6) {
               PosixLibrary var8 = this.library;
               int var7 = var8.semget(var8.ftok((new File(var1, var2)).getAbsolutePath(), 161), 2, 438);
               PosixLibrary.SemaphoreOperation var25 = new PosixLibrary.SemaphoreOperation();
               var25.operation = var4;

               for(var25.flags = var5; var3 > 0; --var3) {
                  Throwable var10000;
                  label179: {
                     boolean var10001;
                     LastErrorException var26;
                     try {
                        try {
                           this.library.semop(var7, var25, 1);
                           continue;
                        } catch (LastErrorException var23) {
                           var26 = var23;
                        }
                     } catch (Throwable var24) {
                        var10000 = var24;
                        var10001 = false;
                        break label179;
                     }

                     if (var6) {
                        try {
                           if (Native.getLastError() == 11 || Native.getLastError() == 35) {
                              break;
                           }
                        } catch (Throwable var22) {
                           var10000 = var22;
                           var10001 = false;
                           break label179;
                        }
                     }

                     label161:
                     try {
                        throw var26;
                     } catch (Throwable var21) {
                        var10000 = var21;
                        var10001 = false;
                        break label161;
                     }
                  }

                  Throwable var27 = var10000;
                  throw var27;
               }

            }

            public void decrementSemaphore(File var1, String var2, boolean var3, int var4) {
               this.notifySemaphore(var1, var2, var4, (short)-1, (short)6144, true);
            }

            public int getOwnerIdOf(File param1) {
               // $FF: Couldn't be decompiled
            }

            public String getTemporaryFolder(String var1) {
               if (Platform.isLinux()) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("/proc/");
                  var2.append(var1);
                  var2.append("/root/tmp");
                  File var3 = new File(var2.toString());
                  if (var3.isDirectory() && var3.canRead()) {
                     return var3.getAbsolutePath();
                  }
               }

               String var4 = System.getenv("TMPDIR");
               var1 = var4;
               if (var4 == null) {
                  var1 = "/tmp";
               }

               return var1;
            }

            public void incrementSemaphore(File var1, String var2, boolean var3, int var4) {
               this.notifySemaphore(var1, var2, var4, (short)1, (short)0, false);
            }

            public boolean isExistingProcess(int var1) {
               PosixLibrary var3 = this.library;
               boolean var2 = false;
               if (var3.kill(var1, 0) != 3) {
                  var2 = true;
               }

               return var2;
            }

            public int pid() {
               return this.library.getpid();
            }

            public void setPermissions(File var1, int var2) {
               this.library.chmod(var1.getAbsolutePath(), var2);
            }

            public int userId() {
               return this.library.getuid();
            }

            protected interface PosixLibrary extends Library {
               int EAGAIN = 11;
               int EDEADLK = 35;
               int ESRCH = 3;
               short IPC_NOWAIT = 2048;
               int NULL_SIGNAL = 0;
               short SEM_UNDO = 4096;

               int chmod(String var1, int var2) throws LastErrorException;

               int ftok(String var1, int var2) throws LastErrorException;

               int getpid() throws LastErrorException;

               int getuid() throws LastErrorException;

               int kill(int var1, int var2) throws LastErrorException;

               int semget(int var1, int var2, int var3) throws LastErrorException;

               int semop(int var1, SemaphoreOperation var2, int var3) throws LastErrorException;

               public static class SemaphoreOperation extends Structure {
                  public short flags;
                  public short number;
                  public short operation;

                  protected List<String> getFieldOrder() {
                     return Arrays.asList("number", "operation", "flags");
                  }
               }
            }
         }

         public static class ForJnaWindowsEnvironment implements Dispatcher {
            private static final String CREATION_MUTEX_NAME = "j9shsemcreationMutex";
            private static final int NO_USER_ID = 0;
            private final WindowsLibrary library;

            public ForJnaWindowsEnvironment() {
               this.library = (WindowsLibrary)Native.loadLibrary("kernel32", WindowsLibrary.class, W32APIOptions.DEFAULT_OPTIONS);
            }

            private AttachmentHandle openSemaphore(File var1, String var2, boolean var3) {
               WinNT.SECURITY_DESCRIPTOR var5 = new WinNT.SECURITY_DESCRIPTOR(65536);

               Throwable var769;
               Throwable var10000;
               label5428: {
                  boolean var10001;
                  Win32Exception var764;
                  label5427: {
                     label5432: {
                        WindowsLibrary.SecurityAttributes var7;
                        try {
                           if (!Advapi32.INSTANCE.InitializeSecurityDescriptor(var5, 1)) {
                              break label5432;
                           }

                           if (!Advapi32.INSTANCE.SetSecurityDescriptorDacl(var5, true, (WinNT.ACL)null, true)) {
                              break label5427;
                           }

                           var7 = new WindowsLibrary.SecurityAttributes();
                        } catch (Throwable var763) {
                           var10000 = var763;
                           var10001 = false;
                           break label5428;
                        }

                        label5434: {
                           WinNT.HANDLE var771;
                           try {
                              WinDef.DWORD var6 = new WinDef.DWORD((long)var7.size());
                              var7.length = var6;
                              var7.securityDescriptor = var5.getPointer();
                              var771 = this.library.CreateMutex(var7, false, "j9shsemcreationMutex");
                           } catch (Throwable var752) {
                              var10000 = var752;
                              var10001 = false;
                              break label5434;
                           }

                           WinNT.HANDLE var770 = var771;
                           int var4;
                           if (var771 == null) {
                              try {
                                 var4 = Kernel32.INSTANCE.GetLastError();
                              } catch (Throwable var751) {
                                 var10000 = var751;
                                 var10001 = false;
                                 break label5434;
                              }

                              if (var4 != 183) {
                                 try {
                                    var764 = new Win32Exception(var4);
                                    throw var764;
                                 } catch (Throwable var740) {
                                    var10000 = var740;
                                    var10001 = false;
                                    break label5434;
                                 }
                              }

                              try {
                                 var770 = this.library.OpenMutex(2031617, false, "j9shsemcreationMutex");
                              } catch (Throwable var750) {
                                 var10000 = var750;
                                 var10001 = false;
                                 break label5434;
                              }

                              if (var770 == null) {
                                 try {
                                    var764 = new Win32Exception(Kernel32.INSTANCE.GetLastError());
                                    throw var764;
                                 } catch (Throwable var739) {
                                    var10000 = var739;
                                    var10001 = false;
                                    break label5434;
                                 }
                              }
                           }

                           try {
                              var4 = Kernel32.INSTANCE.WaitForSingleObject(var770, 2000);
                           } catch (Throwable var749) {
                              var10000 = var749;
                              var10001 = false;
                              break label5434;
                           }

                           if (var4 != -1 && var4 != 258) {
                              label5436: {
                                 label5437: {
                                    StringBuilder var773;
                                    try {
                                       var773 = new StringBuilder();
                                    } catch (Throwable var762) {
                                       var10000 = var762;
                                       var10001 = false;
                                       break label5437;
                                    }

                                    String var772;
                                    if (var3) {
                                       var772 = "Global\\";
                                    } else {
                                       var772 = "";
                                    }

                                    StringBuilder var774;
                                    String var765;
                                    WinNT.HANDLE var767;
                                    try {
                                       var773.append(var772);
                                       var774 = new StringBuilder();
                                       var774.append(var1.getAbsolutePath());
                                       var774.append('_');
                                       var774.append(var2);
                                       var773.append(var774.toString().replaceAll("[^a-zA-Z0-9_]", ""));
                                       var773.append("_semaphore");
                                       var765 = var773.toString();
                                       var767 = this.library.OpenSemaphoreW(2031619, false, var765);
                                    } catch (Throwable var761) {
                                       var10000 = var761;
                                       var10001 = false;
                                       break label5437;
                                    }

                                    WindowsLibrary var775;
                                    AttachmentHandle var766;
                                    if (var767 == null) {
                                       label5401: {
                                          try {
                                             var767 = this.library.CreateSemaphoreW((WinBase.SECURITY_ATTRIBUTES)null, 0L, 2147483647L, var765);
                                          } catch (Throwable var760) {
                                             var10000 = var760;
                                             var10001 = false;
                                             break label5401;
                                          }

                                          if (var767 != null) {
                                             label5397: {
                                                try {
                                                   var775 = this.library;
                                                   var774 = new StringBuilder();
                                                   var774.append(var765);
                                                   var774.append("_set0");
                                                   var771 = var775.CreateSemaphoreW((WinBase.SECURITY_ATTRIBUTES)null, 0L, 2147483647L, var774.toString());
                                                } catch (Throwable var759) {
                                                   var10000 = var759;
                                                   var10001 = false;
                                                   break label5397;
                                                }

                                                if (var771 != null) {
                                                   label5438: {
                                                      try {
                                                         var766 = new AttachmentHandle(var767, var771);
                                                      } catch (Throwable var758) {
                                                         var10000 = var758;
                                                         var10001 = false;
                                                         break label5438;
                                                      }

                                                      try {
                                                         if (this.library.ReleaseMutex(var770)) {
                                                            return var766;
                                                         }
                                                      } catch (Throwable var753) {
                                                         var10000 = var753;
                                                         var10001 = false;
                                                         break label5436;
                                                      }

                                                      try {
                                                         var764 = new Win32Exception(Native.getLastError());
                                                         throw var764;
                                                      } catch (Throwable var741) {
                                                         var10000 = var741;
                                                         var10001 = false;
                                                         break label5436;
                                                      }
                                                   }
                                                } else {
                                                   label5339:
                                                   try {
                                                      var764 = new Win32Exception(Kernel32.INSTANCE.GetLastError());
                                                      throw var764;
                                                   } catch (Throwable var742) {
                                                      var10000 = var742;
                                                      var10001 = false;
                                                      break label5339;
                                                   }
                                                }
                                             }
                                          } else {
                                             label5341:
                                             try {
                                                var764 = new Win32Exception(Kernel32.INSTANCE.GetLastError());
                                                throw var764;
                                             } catch (Throwable var743) {
                                                var10000 = var743;
                                                var10001 = false;
                                                break label5341;
                                             }
                                          }
                                       }
                                    } else {
                                       label5390: {
                                          WinNT.HANDLE var768;
                                          try {
                                             var775 = this.library;
                                             var774 = new StringBuilder();
                                             var774.append(var765);
                                             var774.append("_set0");
                                             var768 = var775.OpenSemaphoreW(2031619, false, var774.toString());
                                          } catch (Throwable var757) {
                                             var10000 = var757;
                                             var10001 = false;
                                             break label5390;
                                          }

                                          if (var768 != null) {
                                             label5439: {
                                                try {
                                                   var766 = new AttachmentHandle(var767, var768);
                                                } catch (Throwable var756) {
                                                   var10000 = var756;
                                                   var10001 = false;
                                                   break label5439;
                                                }

                                                try {
                                                   if (this.library.ReleaseMutex(var770)) {
                                                      return var766;
                                                   }
                                                } catch (Throwable var754) {
                                                   var10000 = var754;
                                                   var10001 = false;
                                                   break label5436;
                                                }

                                                try {
                                                   var764 = new Win32Exception(Native.getLastError());
                                                   throw var764;
                                                } catch (Throwable var744) {
                                                   var10000 = var744;
                                                   var10001 = false;
                                                   break label5436;
                                                }
                                             }
                                          } else {
                                             label5345:
                                             try {
                                                var764 = new Win32Exception(Kernel32.INSTANCE.GetLastError());
                                                throw var764;
                                             } catch (Throwable var745) {
                                                var10000 = var745;
                                                var10001 = false;
                                                break label5345;
                                             }
                                          }
                                       }
                                    }
                                 }

                                 var769 = var10000;

                                 try {
                                    if (!this.library.ReleaseMutex(var770)) {
                                       var764 = new Win32Exception(Native.getLastError());
                                       throw var764;
                                    }
                                 } catch (Throwable var755) {
                                    var10000 = var755;
                                    var10001 = false;
                                    break label5436;
                                 }

                                 label5331:
                                 try {
                                    throw var769;
                                 } catch (Throwable var738) {
                                    var10000 = var738;
                                    var10001 = false;
                                    break label5331;
                                 }
                              }
                           } else {
                              label5347:
                              try {
                                 var764 = new Win32Exception(var4);
                                 throw var764;
                              } catch (Throwable var746) {
                                 var10000 = var746;
                                 var10001 = false;
                                 break label5347;
                              }
                           }
                        }

                        var769 = var10000;

                        try {
                           throw var769;
                        } catch (Throwable var737) {
                           var10000 = var737;
                           var10001 = false;
                           break label5428;
                        }
                     }

                     try {
                        var764 = new Win32Exception(Kernel32.INSTANCE.GetLastError());
                        throw var764;
                     } catch (Throwable var748) {
                        var10000 = var748;
                        var10001 = false;
                        break label5428;
                     }
                  }

                  label5349:
                  try {
                     var764 = new Win32Exception(Kernel32.INSTANCE.GetLastError());
                     throw var764;
                  } catch (Throwable var747) {
                     var10000 = var747;
                     var10001 = false;
                     break label5349;
                  }
               }

               var769 = var10000;
               throw var769;
            }

            public void decrementSemaphore(File var1, String var2, boolean var3, int var4) {
               AttachmentHandle var12;
               for(var12 = this.openSemaphore(var1, var2, var3); var4 > 0; --var4) {
                  Throwable var10000;
                  label114: {
                     int var5;
                     boolean var10001;
                     try {
                        var5 = Kernel32.INSTANCE.WaitForSingleObject(var12.getHandle(), 0);
                     } catch (Throwable var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label114;
                     }

                     if (var5 == 0 || var5 == 128) {
                        continue;
                     }

                     if (var5 == 258) {
                        var12.close();
                        return;
                     }

                     label97:
                     try {
                        Win32Exception var14 = new Win32Exception(var5);
                        throw var14;
                     } catch (Throwable var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label97;
                     }
                  }

                  Throwable var13 = var10000;
                  var12.close();
                  throw var13;
               }

               var12.close();
            }

            public int getOwnerIdOf(File var1) {
               return 0;
            }

            public String getTemporaryFolder(String var1) {
               WinDef.DWORD var2 = new WinDef.DWORD(260L);
               char[] var3 = new char[var2.intValue()];
               if (Kernel32.INSTANCE.GetTempPath(var2, var3).intValue() != 0) {
                  return Native.toString(var3);
               } else {
                  throw new Win32Exception(Kernel32.INSTANCE.GetLastError());
               }
            }

            public void incrementSemaphore(File var1, String var2, boolean var3, int var4) {
               AttachmentHandle var8;
               for(var8 = this.openSemaphore(var1, var2, var3); var4 > 0; --var4) {
                  boolean var6 = false;

                  try {
                     var6 = true;
                     if (!this.library.ReleaseSemaphore(var8.getHandle(), 1L, (Long)null)) {
                        Win32Exception var9 = new Win32Exception(Kernel32.INSTANCE.GetLastError());
                        throw var9;
                     }

                     var6 = false;
                  } finally {
                     if (var6) {
                        var8.close();
                     }
                  }
               }

               var8.close();
            }

            public boolean isExistingProcess(int var1) {
               Kernel32 var3 = Kernel32.INSTANCE;
               boolean var2 = false;
               WinNT.HANDLE var4 = var3.OpenProcess(1024, false, var1);
               if (var4 != null) {
                  IntByReference var5 = new IntByReference();
                  if (Kernel32.INSTANCE.GetExitCodeProcess(var4, var5)) {
                     if (var5.getValue() == 259) {
                        var2 = true;
                     }

                     return var2;
                  } else {
                     throw new Win32Exception(Kernel32.INSTANCE.GetLastError());
                  }
               } else {
                  throw new Win32Exception(Kernel32.INSTANCE.GetLastError());
               }
            }

            public int pid() {
               return Kernel32.INSTANCE.GetCurrentProcessId();
            }

            public void setPermissions(File var1, int var2) {
            }

            public int userId() {
               return 0;
            }

            protected static class AttachmentHandle implements Closeable {
               private final WinNT.HANDLE child;
               private final WinNT.HANDLE parent;

               protected AttachmentHandle(WinNT.HANDLE var1, WinNT.HANDLE var2) {
                  this.parent = var1;
                  this.child = var2;
               }

               public void close() {
                  // $FF: Couldn't be decompiled
               }

               protected WinNT.HANDLE getHandle() {
                  return this.child;
               }
            }

            protected interface WindowsLibrary extends StdCallLibrary {
               int SEMAPHORE_ALL_ACCESS = 2031619;

               @MaybeNull
               WinNT.HANDLE CreateMutex(SecurityAttributes var1, boolean var2, String var3);

               @MaybeNull
               WinNT.HANDLE CreateSemaphoreW(@MaybeNull WinBase.SECURITY_ATTRIBUTES var1, long var2, long var4, String var6);

               WinNT.HANDLE OpenMutex(int var1, boolean var2, String var3);

               @MaybeNull
               WinNT.HANDLE OpenSemaphoreW(int var1, boolean var2, String var3);

               boolean ReleaseMutex(WinNT.HANDLE var1);

               boolean ReleaseSemaphore(WinNT.HANDLE var1, long var2, @MaybeNull Long var4);

               public static class SecurityAttributes extends Structure {
                  public boolean inherit;
                  @MaybeNull
                  public WinDef.DWORD length;
                  @MaybeNull
                  public Pointer securityDescriptor;

                  protected List<String> getFieldOrder() {
                     return Arrays.asList("length", "securityDescriptor", "inherit");
                  }
               }
            }
         }
      }
   }

   public static enum Resolver implements PrivilegedAction<Class<? extends VirtualMachine>> {
      private static final Resolver[] $VALUES;
      INSTANCE;

      static {
         Resolver var0 = new Resolver("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Resolver[]{var0};
      }

      public Class<? extends VirtualMachine> run() {
         try {
            Class.forName("com.sun.jna.Platform");
         } catch (ClassNotFoundException var2) {
            throw new IllegalStateException("Optional JNA dependency is not available", var2);
         }

         Class var1;
         if (System.getProperty("java.vm.name", "").toUpperCase(Locale.US).contains("J9")) {
            var1 = ForOpenJ9.class;
         } else {
            var1 = ForHotSpot.class;
         }

         return var1;
      }
   }
}
