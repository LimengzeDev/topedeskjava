package io.netty.resolver;

import io.netty.util.NetUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Pattern;

public final class HostsFileParser {
   private static final Pattern WHITESPACES = Pattern.compile("[ \t]+");
   private static final String WINDOWS_DEFAULT_SYSTEM_ROOT = "C:\\Windows";
   private static final String WINDOWS_HOSTS_FILE_RELATIVE_PATH = "\\system32\\drivers\\etc\\hosts";
   private static final String X_PLATFORMS_HOSTS_FILE_PATH = "/etc/hosts";
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(HostsFileParser.class);

   private HostsFileParser() {
   }

   private static File locateHostsFile() {
      File var2;
      if (PlatformDependent.isWindows()) {
         StringBuilder var0 = new StringBuilder();
         var0.append(System.getenv("SystemRoot"));
         var0.append("\\system32\\drivers\\etc\\hosts");
         File var1 = new File(var0.toString());
         var2 = var1;
         if (!var1.exists()) {
            var2 = new File("C:\\Windows\\system32\\drivers\\etc\\hosts");
         }
      } else {
         var2 = new File("/etc/hosts");
      }

      return var2;
   }

   public static HostsFileEntries parse() throws IOException {
      return parse(locateHostsFile());
   }

   public static HostsFileEntries parse(File var0) throws IOException {
      ObjectUtil.checkNotNull(var0, "file");
      return var0.exists() && var0.isFile() ? parse((Reader)(new BufferedReader(new FileReader(var0)))) : HostsFileEntries.EMPTY;
   }

   public static HostsFileEntries parse(Reader var0) throws IOException {
      ObjectUtil.checkNotNull(var0, "reader");
      BufferedReader var4 = new BufferedReader(var0);

      HostsFileEntries var281;
      label2372: {
         Throwable var10000;
         label2367: {
            HashMap var5;
            HashMap var6;
            boolean var10001;
            try {
               var5 = new HashMap();
               var6 = new HashMap();
            } catch (Throwable var276) {
               var10000 = var276;
               var10001 = false;
               break label2367;
            }

            label2366:
            while(true) {
               String var3;
               try {
                  var3 = var4.readLine();
               } catch (Throwable var268) {
                  var10000 = var268;
                  var10001 = false;
                  break;
               }

               if (var3 != null) {
                  int var1;
                  try {
                     var1 = var3.indexOf(35);
                  } catch (Throwable var275) {
                     var10000 = var275;
                     var10001 = false;
                     break;
                  }

                  String var282 = var3;
                  if (var1 != -1) {
                     try {
                        var282 = var3.substring(0, var1);
                     } catch (Throwable var274) {
                        var10000 = var274;
                        var10001 = false;
                        break;
                     }
                  }

                  label2359:
                  try {
                     var3 = var282.trim();
                     if (!var3.isEmpty()) {
                        break label2359;
                     }
                     continue;
                  } catch (Throwable var280) {
                     var10000 = var280;
                     var10001 = false;
                     break;
                  }

                  int var2;
                  ArrayList var283;
                  String[] var285;
                  try {
                     var283 = new ArrayList();
                     var285 = WHITESPACES.split(var3);
                     var2 = var285.length;
                  } catch (Throwable var273) {
                     var10000 = var273;
                     var10001 = false;
                     break;
                  }

                  for(var1 = 0; var1 < var2; ++var1) {
                     String var7 = var285[var1];

                     try {
                        if (!var7.isEmpty()) {
                           var283.add(var7);
                        }
                     } catch (Throwable var279) {
                        var10000 = var279;
                        var10001 = false;
                        break label2366;
                     }
                  }

                  label2341:
                  try {
                     if (var283.size() >= 2) {
                        break label2341;
                     }
                     continue;
                  } catch (Throwable var278) {
                     var10000 = var278;
                     var10001 = false;
                     break;
                  }

                  byte[] var286;
                  try {
                     var286 = NetUtil.createByteArrayFromIpAddressString((String)var283.get(0));
                  } catch (Throwable var272) {
                     var10000 = var272;
                     var10001 = false;
                     break;
                  }

                  if (var286 == null) {
                     continue;
                  }

                  var1 = 1;

                  while(true) {
                     label2376: {
                        InetAddress var287;
                        label2333: {
                           Inet4Address var288;
                           try {
                              if (var1 >= var283.size()) {
                                 continue label2366;
                              }

                              String var8 = (String)var283.get(var1);
                              var3 = var8.toLowerCase(Locale.ENGLISH);
                              var287 = InetAddress.getByAddress(var8, var286);
                              if (!(var287 instanceof Inet4Address)) {
                                 break label2333;
                              }

                              var288 = (Inet4Address)var5.put(var3, (Inet4Address)var287);
                           } catch (Throwable var277) {
                              var10000 = var277;
                              var10001 = false;
                              break label2366;
                           }

                           if (var288 != null) {
                              try {
                                 var5.put(var3, var288);
                              } catch (Throwable var271) {
                                 var10000 = var271;
                                 var10001 = false;
                                 break label2366;
                              }
                           }
                           break label2376;
                        }

                        Inet6Address var289;
                        try {
                           var289 = (Inet6Address)var6.put(var3, (Inet6Address)var287);
                        } catch (Throwable var270) {
                           var10000 = var270;
                           var10001 = false;
                           break label2366;
                        }

                        if (var289 != null) {
                           try {
                              var6.put(var3, var289);
                           } catch (Throwable var269) {
                              var10000 = var269;
                              var10001 = false;
                              break label2366;
                           }
                        }
                     }

                     ++var1;
                  }
               }

               try {
                  if (var5.isEmpty() && var6.isEmpty()) {
                     var281 = HostsFileEntries.EMPTY;
                     break label2372;
                  }
               } catch (Throwable var267) {
                  var10000 = var267;
                  var10001 = false;
                  break;
               }

               try {
                  var281 = new HostsFileEntries(var5, var6);
                  break label2372;
               } catch (Throwable var266) {
                  var10000 = var266;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var284 = var10000;

         try {
            var4.close();
         } catch (IOException var264) {
            logger.warn("Failed to close a reader", (Throwable)var264);
         }

         throw var284;
      }

      try {
         var4.close();
      } catch (IOException var265) {
         logger.warn("Failed to close a reader", (Throwable)var265);
      }

      return var281;
   }

   public static HostsFileEntries parseSilently() {
      File var0 = locateHostsFile();

      try {
         HostsFileEntries var1 = parse(var0);
         return var1;
      } catch (IOException var4) {
         InternalLogger var2 = logger;
         StringBuilder var3 = new StringBuilder();
         var3.append("Failed to load and parse hosts file at ");
         var3.append(var0.getPath());
         var2.warn(var3.toString(), (Throwable)var4);
         return HostsFileEntries.EMPTY;
      }
   }
}
