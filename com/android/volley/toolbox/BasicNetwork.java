package com.android.volley.toolbox;

import android.os.SystemClock;
import com.android.volley.Header;
import com.android.volley.Network;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.VolleyError;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class BasicNetwork implements Network {
   private static final int DEFAULT_POOL_SIZE = 4096;
   private final BaseHttpStack mBaseHttpStack;
   @Deprecated
   protected final HttpStack mHttpStack;
   protected final ByteArrayPool mPool;

   public BasicNetwork(BaseHttpStack var1) {
      this(var1, new ByteArrayPool(4096));
   }

   public BasicNetwork(BaseHttpStack var1, ByteArrayPool var2) {
      this.mBaseHttpStack = var1;
      this.mHttpStack = var1;
      this.mPool = var2;
   }

   @Deprecated
   public BasicNetwork(HttpStack var1) {
      this(var1, new ByteArrayPool(4096));
   }

   @Deprecated
   public BasicNetwork(HttpStack var1, ByteArrayPool var2) {
      this.mHttpStack = var1;
      this.mBaseHttpStack = new AdaptedHttpStack(var1);
      this.mPool = var2;
   }

   @Deprecated
   protected static Map<String, String> convertHeaders(Header[] var0) {
      TreeMap var2 = new TreeMap(String.CASE_INSENSITIVE_ORDER);

      for(int var1 = 0; var1 < var0.length; ++var1) {
         var2.put(var0[var1].getName(), var0[var1].getValue());
      }

      return var2;
   }

   public NetworkResponse performRequest(Request<?> var1) throws VolleyError {
      long var3 = SystemClock.elapsedRealtime();

      while(true) {
         Collections.emptyList();
         IOException var6 = null;

         byte[] var5;
         HttpResponse var7;
         label118: {
            try {
               Map var22 = HttpHeaderParser.getCacheHeaders(var1.getCacheEntry());
               var7 = this.mBaseHttpStack.executeRequest(var1, var22);
            } catch (IOException var21) {
               var6 = var21;
               var7 = null;
               var5 = null;
               break label118;
            }

            var5 = (byte[])var6;

            IOException var10000;
            label119: {
               int var2;
               boolean var10001;
               try {
                  var2 = var7.getStatusCode();
               } catch (IOException var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label119;
               }

               var5 = (byte[])var6;

               List var8;
               try {
                  var8 = var7.getHeaders();
               } catch (IOException var19) {
                  var10000 = var19;
                  var10001 = false;
                  break label119;
               }

               if (var2 == 304) {
                  var5 = (byte[])var6;

                  try {
                     return NetworkUtility.getNotModifiedNetworkResponse(var1, SystemClock.elapsedRealtime() - var3, var8);
                  } catch (IOException var10) {
                     var10000 = var10;
                     var10001 = false;
                  }
               } else {
                  label120: {
                     var5 = (byte[])var6;

                     InputStream var9;
                     try {
                        var9 = var7.getContent();
                     } catch (IOException var18) {
                        var10000 = var18;
                        var10001 = false;
                        break label120;
                     }

                     byte[] var23;
                     if (var9 != null) {
                        var5 = (byte[])var6;

                        try {
                           var23 = NetworkUtility.inputStreamToBytes(var9, var7.getContentLength(), this.mPool);
                        } catch (IOException var17) {
                           var10000 = var17;
                           var10001 = false;
                           break label120;
                        }
                     } else {
                        var5 = (byte[])var6;

                        try {
                           var23 = new byte[0];
                        } catch (IOException var16) {
                           var10000 = var16;
                           var10001 = false;
                           break label120;
                        }
                     }

                     var5 = var23;

                     try {
                        NetworkUtility.logSlowRequests(SystemClock.elapsedRealtime() - var3, var1, var23, var2);
                     } catch (IOException var15) {
                        var10000 = var15;
                        var10001 = false;
                        break label120;
                     }

                     if (var2 >= 200 && var2 <= 299) {
                        var5 = var23;

                        try {
                           return new NetworkResponse(var2, var23, false, SystemClock.elapsedRealtime() - var3, var8);
                        } catch (IOException var11) {
                           var10000 = var11;
                           var10001 = false;
                        }
                     } else {
                        label121: {
                           var5 = var23;

                           IOException var24;
                           try {
                              var24 = new IOException;
                           } catch (IOException var14) {
                              var10000 = var14;
                              var10001 = false;
                              break label121;
                           }

                           var5 = var23;

                           try {
                              var24.<init>();
                           } catch (IOException var13) {
                              var10000 = var13;
                              var10001 = false;
                              break label121;
                           }

                           var5 = var23;

                           try {
                              throw var24;
                           } catch (IOException var12) {
                              var10000 = var12;
                              var10001 = false;
                           }
                        }
                     }
                  }
               }
            }

            var6 = var10000;
         }

         NetworkUtility.attemptRetryOnException(var1, NetworkUtility.shouldRetryException(var1, var6, var3, var7, var5));
      }
   }
}
