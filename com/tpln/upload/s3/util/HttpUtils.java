package com.tpln.upload.s3.util;

import com.tpln.core.utils.L;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Map;

public class HttpUtils {
   public static byte[] File2byte(File var0) {
      byte[] var12;
      label48: {
         FileNotFoundException var15;
         label47: {
            IOException var10000;
            label46: {
               FileInputStream var2;
               ByteArrayOutputStream var3;
               boolean var10001;
               try {
                  var2 = new FileInputStream(var0);
                  var3 = new ByteArrayOutputStream();
                  var12 = new byte[1024];
               } catch (FileNotFoundException var10) {
                  var15 = var10;
                  var10001 = false;
                  break label47;
               } catch (IOException var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label46;
               }

               while(true) {
                  int var1;
                  try {
                     var1 = var2.read(var12);
                  } catch (FileNotFoundException var6) {
                     var15 = var6;
                     var10001 = false;
                     break label47;
                  } catch (IOException var7) {
                     var10000 = var7;
                     var10001 = false;
                     break;
                  }

                  if (var1 == -1) {
                     try {
                        var2.close();
                        var3.close();
                        var12 = var3.toByteArray();
                        return var12;
                     } catch (FileNotFoundException var4) {
                        var15 = var4;
                        var10001 = false;
                        break label47;
                     } catch (IOException var5) {
                        var10000 = var5;
                        var10001 = false;
                        break;
                     }
                  }

                  try {
                     var3.write(var12, 0, var1);
                  } catch (FileNotFoundException var8) {
                     var15 = var8;
                     var10001 = false;
                     break label47;
                  } catch (IOException var9) {
                     var10000 = var9;
                     var10001 = false;
                     break;
                  }
               }
            }

            IOException var13 = var10000;
            var13.printStackTrace();
            break label48;
         }

         FileNotFoundException var14 = var15;
         var14.printStackTrace();
      }

      var12 = null;
      return var12;
   }

   public static HttpURLConnection createHttpConnection(URL var0, String var1, Map<String, String> var2) {
      Exception var10000;
      label39: {
         HttpURLConnection var9;
         boolean var10001;
         try {
            var9 = (HttpURLConnection)var0.openConnection();
            var9.setRequestMethod(var1);
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
            break label39;
         }

         if (var2 != null) {
            Iterator var11;
            try {
               L.d("--------- Request headers ---------");
               var11 = var2.keySet().iterator();
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label39;
            }

            while(true) {
               try {
                  if (!var11.hasNext()) {
                     break;
                  }

                  String var4 = (String)var11.next();
                  StringBuilder var3 = new StringBuilder();
                  var3.append(var4);
                  var3.append(": ");
                  var3.append((String)var2.get(var4));
                  L.d(var3.toString());
                  var9.setRequestProperty(var4, (String)var2.get(var4));
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label39;
               }
            }
         }

         try {
            var9.setUseCaches(false);
            var9.setDoInput(true);
            var9.setDoOutput(true);
            var9.connect();
            return var9;
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
         }
      }

      Exception var12 = var10000;
      StringBuilder var10 = new StringBuilder();
      var10.append("Cannot create connection. ");
      var10.append(var12.getMessage());
      throw new RuntimeException(var10.toString(), var12);
   }

   public static String executeHttpRequest(HttpURLConnection param0) {
      // $FF: Couldn't be decompiled
   }

   public static String invokeHttpRequest(URL var0, String var1, Map<String, String> var2, String var3) {
      HttpURLConnection var6 = createHttpConnection(var0, var1, var2);
      if (var3 != null) {
         try {
            DataOutputStream var5 = new DataOutputStream(var6.getOutputStream());
            var5.writeBytes(var3);
            var5.flush();
            var5.close();
         } catch (Exception var4) {
            StringBuilder var7 = new StringBuilder();
            var7.append("Request failed. ");
            var7.append(var4.getMessage());
            throw new RuntimeException(var7.toString(), var4);
         }
      }

      return executeHttpRequest(var6);
   }

   public static String invokeHttpRequestByte(URL var0, String var1, Map<String, String> var2, byte[] var3) {
      HttpURLConnection var7 = createHttpConnection(var0, var1, var2);
      if (var3 != null) {
         try {
            DataOutputStream var6 = new DataOutputStream(var7.getOutputStream());
            var6.write(var3);
            var6.flush();
            var6.close();
         } catch (Exception var4) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Request failed. ");
            var5.append(var4.getMessage());
            throw new RuntimeException(var5.toString(), var4);
         }
      }

      return executeHttpRequest(var7);
   }

   public static String urlEncode(String var0, boolean var1) {
      String var2;
      try {
         var2 = URLEncoder.encode(var0, "UTF-8");
      } catch (UnsupportedEncodingException var3) {
         throw new RuntimeException("UTF-8 encoding is not supported.", var3);
      }

      var0 = var2;
      if (var1) {
         var0 = var2.replace("%2F", "/");
      }

      return var0;
   }
}
