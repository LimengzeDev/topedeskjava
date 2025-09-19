package com.tpln.network.detection.service;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.List;

public class LDNetSocket {
   private static final int CONN_TIMES = 4;
   private static final String HOSTERR = "DNS解析失败,主机地址不可达";
   private static final String IOERR = "DNS解析正常,IO异常,TCP建立失败";
   private static final int PORT = 80;
   private static final String TIMEOUT = "DNS解析正常,连接超时,TCP建立失败";
   private static LDNetSocket instance;
   private final long[] RttTimes = new long[4];
   public InetAddress[] _remoteInet;
   public List<String> _remoteIpList;
   private boolean[] isConnnected;
   private LDNetSocketListener listener;
   private int timeOut = 6000;

   private LDNetSocket() {
   }

   private boolean execIP(InetAddress var1, String var2) {
      StringBuilder var12 = new StringBuilder();
      boolean var11 = false;
      int var5 = 0;
      boolean var10 = var11;
      if (var1 != null) {
         var10 = var11;
         if (var2 != null) {
            InetSocketAddress var15 = new InetSocketAddress(var1, 80);
            LDNetSocketListener var14 = this.listener;
            StringBuilder var13 = new StringBuilder();
            var13.append("Connect to host: ");
            var13.append(var2);
            var13.append("...\n");
            var14.OnNetSocketUpdated(var13.toString());
            int var3 = 0;

            byte var21;
            while(true) {
               if (var3 >= 4) {
                  var21 = 0;
                  break;
               }

               this.execSocket(var15, this.timeOut, var3);
               long[] var18 = this.RttTimes;
               StringBuilder var19;
               LDNetSocketListener var22;
               if (var18[var3] == -1L) {
                  var22 = this.listener;
                  var19 = new StringBuilder();
                  var19.append(var3 + 1);
                  var19.append("'s time=TimeOut,  ");
                  var22.OnNetSocketUpdated(var19.toString());
                  this.timeOut += 4000;
                  if (var3 > 0 && this.RttTimes[var3 - 1] == -1L) {
                     var21 = -1;
                     break;
                  }
               } else if (var18[var3] == -2L) {
                  LDNetSocketListener var20 = this.listener;
                  var13 = new StringBuilder();
                  var13.append(var3 + 1);
                  var13.append("'s time=IOException");
                  var20.OnNetSocketUpdated(var13.toString());
                  if (var3 > 0 && this.RttTimes[var3 - 1] == -2L) {
                     var21 = -2;
                     break;
                  }
               } else {
                  var22 = this.listener;
                  var19 = new StringBuilder();
                  var19.append(var3 + 1);
                  var19.append("'s time=");
                  var19.append(this.RttTimes[var3]);
                  var19.append("ms,  ");
                  var22.OnNetSocketUpdated(var19.toString());
               }

               ++var3;
            }

            if (var21 == -1) {
               var10 = var11;
            } else if (var21 == -2) {
               var10 = var11;
            } else {
               long var8 = 0L;

               long var6;
               for(var3 = 0; var5 < 4; var8 = var6) {
                  long[] var16 = this.RttTimes;
                  int var4 = var3;
                  var6 = var8;
                  if (var16[var5] > 0L) {
                     var6 = var8 + var16[var5];
                     var4 = var3 + 1;
                  }

                  ++var5;
                  var3 = var4;
               }

               if (var3 > 0) {
                  var6 = var8 / (long)var3;
                  StringBuilder var17 = new StringBuilder();
                  var17.append("average=");
                  var17.append(var6);
                  var17.append("ms");
                  var12.append(var17.toString());
               }

               var10 = true;
            }
         }
      }

      this.listener.OnNetSocketUpdated(var12.toString());
      return var10;
   }

   private void execSocket(InetSocketAddress param1, int param2, int param3) {
      // $FF: Couldn't be decompiled
   }

   private boolean execUseJava(String var1) {
      Exception var10000;
      label82: {
         InetAddress[] var12;
         boolean var10001;
         try {
            var12 = this._remoteInet;
         } catch (Exception var9) {
            var10000 = var9;
            var10001 = false;
            break label82;
         }

         label83: {
            int var3;
            label77: {
               if (var12 != null) {
                  try {
                     if (this._remoteIpList != null) {
                        var3 = var12.length;
                        this.isConnnected = new boolean[var3];
                        break label77;
                     }
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label82;
                  }
               }

               try {
                  this.listener.OnNetSocketFinished("DNS解析失败,主机地址不可达");
                  break label83;
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label82;
               }
            }

            int var2;
            for(var2 = 0; var2 < var3; ++var2) {
               if (var2 != 0) {
                  try {
                     this.listener.OnNetSocketUpdated("\n");
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label82;
                  }
               }

               try {
                  this.isConnnected[var2] = this.execIP(this._remoteInet[var2], (String)this._remoteIpList.get(var2));
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label82;
               }
            }

            boolean[] var13;
            try {
               var13 = this.isConnnected;
               var3 = var13.length;
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label82;
            }

            for(var2 = 0; var2 < var3; ++var2) {
               try {
                  if (Boolean.valueOf(var13[var2])) {
                     this.listener.OnNetSocketFinished("\n");
                     return true;
                  }
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label82;
               }
            }
         }

         try {
            this.listener.OnNetSocketFinished("\n");
            return false;
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
         }
      }

      Exception var14 = var10000;
      var14.printStackTrace();
      return false;
   }

   public static LDNetSocket getInstance() {
      if (instance == null) {
         instance = new LDNetSocket();
      }

      return instance;
   }

   public boolean exec(String var1) {
      return this.execUseJava(var1);
   }

   public void initListener(LDNetSocketListener var1) {
      this.listener = var1;
   }

   public void resetInstance() {
      if (instance != null) {
         instance = null;
      }

   }

   public interface LDNetSocketListener {
      void OnNetSocketFinished(String var1);

      void OnNetSocketUpdated(String var1);
   }
}
