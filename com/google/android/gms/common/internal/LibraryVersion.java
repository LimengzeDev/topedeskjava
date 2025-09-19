package com.google.android.gms.common.internal;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

public class LibraryVersion {
   private static final GmsLogger zzel = new GmsLogger("LibraryVersion", "");
   private static LibraryVersion zzem = new LibraryVersion();
   private ConcurrentHashMap<String, String> zzen = new ConcurrentHashMap();

   protected LibraryVersion() {
   }

   public static LibraryVersion getInstance() {
      return zzem;
   }

   public String getVersion(String var1) {
      Preconditions.checkNotEmpty(var1, "Please provide a valid libraryName");
      if (this.zzen.containsKey(var1)) {
         return (String)this.zzen.get(var1);
      } else {
         Properties var5 = new Properties();
         GmsLogger var6 = null;
         StringBuilder var7 = null;
         String var4 = var7;

         String var27;
         label174: {
            IOException var10000;
            label167: {
               InputStream var8;
               boolean var10001;
               try {
                  var8 = LibraryVersion.class.getResourceAsStream(String.format("/%s.properties", var1));
               } catch (IOException var26) {
                  var10000 = var26;
                  var10001 = false;
                  break label167;
               }

               if (var8 != null) {
                  label175: {
                     var4 = var7;

                     try {
                        var5.load(var8);
                     } catch (IOException var19) {
                        var10000 = var19;
                        var10001 = false;
                        break label175;
                     }

                     var4 = var7;

                     try {
                        var27 = var5.getProperty("version", (String)null);
                     } catch (IOException var18) {
                        var10000 = var18;
                        var10001 = false;
                        break label175;
                     }

                     var4 = var27;

                     try {
                        var6 = zzel;
                     } catch (IOException var17) {
                        var10000 = var17;
                        var10001 = false;
                        break label175;
                     }

                     var4 = var27;

                     int var2;
                     try {
                        var2 = String.valueOf(var1).length();
                     } catch (IOException var16) {
                        var10000 = var16;
                        var10001 = false;
                        break label175;
                     }

                     var4 = var27;

                     int var3;
                     try {
                        var3 = String.valueOf(var27).length();
                     } catch (IOException var15) {
                        var10000 = var15;
                        var10001 = false;
                        break label175;
                     }

                     var4 = var27;

                     try {
                        var7 = new StringBuilder;
                     } catch (IOException var14) {
                        var10000 = var14;
                        var10001 = false;
                        break label175;
                     }

                     var4 = var27;

                     try {
                        var7.<init>(var2 + 12 + var3);
                     } catch (IOException var13) {
                        var10000 = var13;
                        var10001 = false;
                        break label175;
                     }

                     var4 = var27;

                     try {
                        var7.append(var1);
                     } catch (IOException var12) {
                        var10000 = var12;
                        var10001 = false;
                        break label175;
                     }

                     var4 = var27;

                     try {
                        var7.append(" version is ");
                     } catch (IOException var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label175;
                     }

                     var4 = var27;

                     try {
                        var7.append(var27);
                     } catch (IOException var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label175;
                     }

                     var4 = var27;

                     try {
                        var6.v("LibraryVersion", var7.toString());
                     } catch (IOException var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label175;
                     }

                     var4 = var27;
                  }
               } else {
                  label176: {
                     var4 = var7;

                     GmsLogger var29;
                     try {
                        var29 = zzel;
                     } catch (IOException var25) {
                        var10000 = var25;
                        var10001 = false;
                        break label176;
                     }

                     var4 = var7;

                     try {
                        var27 = String.valueOf(var1);
                     } catch (IOException var24) {
                        var10000 = var24;
                        var10001 = false;
                        break label176;
                     }

                     var4 = var7;

                     label177: {
                        label178: {
                           try {
                              if (var27.length() == 0) {
                                 break label178;
                              }
                           } catch (IOException var23) {
                              var10000 = var23;
                              var10001 = false;
                              break label176;
                           }

                           var4 = var7;

                           try {
                              var27 = "Failed to get app version for libraryName: ".concat(var27);
                              break label177;
                           } catch (IOException var22) {
                              var10000 = var22;
                              var10001 = false;
                              break label176;
                           }
                        }

                        var4 = var7;

                        try {
                           var27 = new String("Failed to get app version for libraryName: ");
                        } catch (IOException var21) {
                           var10000 = var21;
                           var10001 = false;
                           break label176;
                        }
                     }

                     var4 = var7;

                     try {
                        var29.e("LibraryVersion", var27);
                     } catch (IOException var20) {
                        var10000 = var20;
                        var10001 = false;
                        break label176;
                     }

                     var4 = var6;
                  }
               }
               break label174;
            }

            IOException var28 = var10000;
            var6 = zzel;
            var27 = String.valueOf(var1);
            if (var27.length() != 0) {
               var27 = "Failed to get app version for libraryName: ".concat(var27);
            } else {
               var27 = new String("Failed to get app version for libraryName: ");
            }

            var6.e("LibraryVersion", var27, var28);
         }

         var27 = var4;
         if (var4 == null) {
            zzel.d("LibraryVersion", ".properties file is dropped during release process. Failure to read app version isexpected druing Google internal testing where locally-built libraries are used");
            var27 = "UNKNOWN";
         }

         this.zzen.put(var1, var27);
         return var27;
      }
   }
}
