package com.tpln.network.detection.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.DhcpInfo;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build.VERSION;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.net.HttpURLConnection;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.URL;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class LDNetUtil {
   public static final String NETWORKTYPE_INVALID = "UNKNOWN";
   public static final String NETWORKTYPE_WAP = "WAP";
   public static final String NETWORKTYPE_WIFI = "WIFI";
   public static final String OPEN_IP = "";
   public static final String OPERATOR_URL = "";

   private static String[] getDnsFromCommand() {
      LinkedList var1 = new LinkedList();

      label89: {
         Exception var10000;
         label88: {
            LineNumberReader var2;
            boolean var10001;
            try {
               InputStream var4 = Runtime.getRuntime().exec("getprop").getInputStream();
               InputStreamReader var3 = new InputStreamReader(var4);
               var2 = new LineNumberReader(var3);
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label88;
            }

            while(true) {
               String var17;
               try {
                  var17 = var2.readLine();
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break;
               }

               if (var17 == null) {
                  break label89;
               }

               int var0;
               try {
                  var0 = var17.indexOf("]: [");
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break;
               }

               if (var0 != -1) {
                  String var15;
                  try {
                     var15 = var17.substring(1, var0);
                     var17 = var17.substring(var0 + 4, var17.length() - 1);
                     if (!var15.endsWith(".dns") && !var15.endsWith(".dns1") && !var15.endsWith(".dns2") && !var15.endsWith(".dns3") && !var15.endsWith(".dns4")) {
                        continue;
                     }
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break;
                  }

                  InetAddress var16;
                  try {
                     var16 = InetAddress.getByName(var17);
                  } catch (Exception var7) {
                     var10000 = var7;
                     var10001 = false;
                     break;
                  }

                  if (var16 != null) {
                     try {
                        var15 = var16.getHostAddress();
                     } catch (Exception var6) {
                        var10000 = var6;
                        var10001 = false;
                        break;
                     }

                     if (var15 != null) {
                        try {
                           if (var15.length() == 0) {
                              continue;
                           }
                        } catch (Exception var10) {
                           var10000 = var10;
                           var10001 = false;
                           break;
                        }

                        try {
                           var1.add(var15);
                        } catch (Exception var5) {
                           var10000 = var5;
                           var10001 = false;
                           break;
                        }
                     }
                  }
               }
            }
         }

         Exception var14 = var10000;
         var14.printStackTrace();
      }

      String[] var13;
      if (var1.isEmpty()) {
         var13 = new String[0];
      } else {
         var13 = (String[])var1.toArray(new String[var1.size()]);
      }

      return var13;
   }

   private static String[] getDnsFromConnectionManager(Context var0) {
      LinkedList var3 = new LinkedList();
      if (VERSION.SDK_INT >= 21 && var0 != null) {
         ConnectivityManager var4 = (ConnectivityManager)var0.getSystemService("connectivity");
         if (var4 != null) {
            NetworkInfo var5 = var4.getActiveNetworkInfo();
            if (var5 != null) {
               Network[] var8 = var4.getAllNetworks();
               int var2 = var8.length;

               for(int var1 = 0; var1 < var2; ++var1) {
                  Network var6 = var8[var1];
                  NetworkInfo var7 = var4.getNetworkInfo(var6);
                  if (var7 != null && var7.getType() == var5.getType()) {
                     Iterator var10 = var4.getLinkProperties(var6).getDnsServers().iterator();

                     while(var10.hasNext()) {
                        var3.add(((InetAddress)var10.next()).getHostAddress());
                     }
                  }
               }
            }
         }
      }

      String[] var9;
      if (var3.isEmpty()) {
         var9 = new String[0];
      } else {
         var9 = (String[])var3.toArray(new String[var3.size()]);
      }

      return var9;
   }

   public static Map<String, Object> getDomainIp(String param0) {
      // $FF: Couldn't be decompiled
   }

   public static String[] getLocalDns(Context var0) {
      String[] var2 = getDnsFromCommand();
      String[] var1;
      if (var2 != null) {
         var1 = var2;
         if (var2.length != 0) {
            return var1;
         }
      }

      var1 = getDnsFromConnectionManager(var0);
      return var1;
   }

   public static String getLocalIP() {
      String var2 = "";
      String var1 = var2;
      String var0 = var2;

      Object var49;
      String var50;
      label225: {
         IOException var55;
         label224: {
            JSONException var10000;
            label230: {
               URL var3;
               boolean var10001;
               try {
                  var3 = new URL;
               } catch (IOException var47) {
                  var55 = var47;
                  var10001 = false;
                  break label224;
               } catch (JSONException var48) {
                  var10000 = var48;
                  var10001 = false;
                  break label230;
               }

               var1 = var2;
               var0 = var2;

               try {
                  var3.<init>("http://ip.taobao.com/service/getIpInfo2.php?ip=myip");
               } catch (IOException var45) {
                  var55 = var45;
                  var10001 = false;
                  break label224;
               } catch (JSONException var46) {
                  var10000 = var46;
                  var10001 = false;
                  break label230;
               }

               var1 = var2;
               var0 = var2;

               HttpURLConnection var4;
               try {
                  var4 = (HttpURLConnection)var3.openConnection();
               } catch (IOException var43) {
                  var55 = var43;
                  var10001 = false;
                  break label224;
               } catch (JSONException var44) {
                  var10000 = var44;
                  var10001 = false;
                  break label230;
               }

               var1 = var2;
               var0 = var2;
               var50 = var2;

               try {
                  if (var4.getResponseCode() != 200) {
                     return var50;
                  }
               } catch (IOException var41) {
                  var55 = var41;
                  var10001 = false;
                  break label224;
               } catch (JSONException var42) {
                  var10000 = var42;
                  var10001 = false;
                  break label230;
               }

               var1 = var2;
               var0 = var2;

               InputStream var5;
               try {
                  var5 = var4.getInputStream();
               } catch (IOException var39) {
                  var55 = var39;
                  var10001 = false;
                  break label224;
               } catch (JSONException var40) {
                  var10000 = var40;
                  var10001 = false;
                  break label230;
               }

               var1 = var2;
               var0 = var2;

               BufferedReader var53;
               try {
                  var53 = new BufferedReader;
               } catch (IOException var37) {
                  var55 = var37;
                  var10001 = false;
                  break label224;
               } catch (JSONException var38) {
                  var10000 = var38;
                  var10001 = false;
                  break label230;
               }

               var1 = var2;
               var0 = var2;

               InputStreamReader var51;
               try {
                  var51 = new InputStreamReader;
               } catch (IOException var35) {
                  var55 = var35;
                  var10001 = false;
                  break label224;
               } catch (JSONException var36) {
                  var10000 = var36;
                  var10001 = false;
                  break label230;
               }

               var1 = var2;
               var0 = var2;

               try {
                  var51.<init>(var5);
               } catch (IOException var33) {
                  var55 = var33;
                  var10001 = false;
                  break label224;
               } catch (JSONException var34) {
                  var10000 = var34;
                  var10001 = false;
                  break label230;
               }

               var1 = var2;
               var0 = var2;

               try {
                  var53.<init>(var51);
               } catch (IOException var31) {
                  var55 = var31;
                  var10001 = false;
                  break label224;
               } catch (JSONException var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label230;
               }

               var1 = var2;
               var0 = var2;

               StringBuffer var52;
               try {
                  var52 = new StringBuffer;
               } catch (IOException var29) {
                  var55 = var29;
                  var10001 = false;
                  break label224;
               } catch (JSONException var30) {
                  var10000 = var30;
                  var10001 = false;
                  break label230;
               }

               var1 = var2;
               var0 = var2;

               try {
                  var52.<init>();
               } catch (IOException var27) {
                  var55 = var27;
                  var10001 = false;
                  break label224;
               } catch (JSONException var28) {
                  var10000 = var28;
                  var10001 = false;
                  break label230;
               }

               while(true) {
                  var1 = var2;
                  var0 = var2;

                  String var6;
                  try {
                     var6 = var53.readLine();
                  } catch (IOException var23) {
                     var55 = var23;
                     var10001 = false;
                     break label224;
                  } catch (JSONException var24) {
                     var10000 = var24;
                     var10001 = false;
                     break;
                  }

                  if (var6 == null) {
                     var1 = var2;
                     var0 = var2;

                     JSONObject var54;
                     try {
                        var54 = new JSONObject;
                     } catch (IOException var21) {
                        var55 = var21;
                        var10001 = false;
                        break label224;
                     } catch (JSONException var22) {
                        var10000 = var22;
                        var10001 = false;
                        break;
                     }

                     var1 = var2;
                     var0 = var2;

                     try {
                        var54.<init>(var52.toString());
                     } catch (IOException var19) {
                        var55 = var19;
                        var10001 = false;
                        break label224;
                     } catch (JSONException var20) {
                        var10000 = var20;
                        var10001 = false;
                        break;
                     }

                     var1 = var2;
                     var0 = var2;

                     try {
                        var50 = var54.getString("data");
                     } catch (IOException var17) {
                        var55 = var17;
                        var10001 = false;
                        break label224;
                     } catch (JSONException var18) {
                        var10000 = var18;
                        var10001 = false;
                        break;
                     }

                     var1 = var2;
                     var0 = var2;

                     try {
                        var54 = new JSONObject;
                     } catch (IOException var15) {
                        var55 = var15;
                        var10001 = false;
                        break label224;
                     } catch (JSONException var16) {
                        var10000 = var16;
                        var10001 = false;
                        break;
                     }

                     var1 = var2;
                     var0 = var2;

                     try {
                        var54.<init>(var50);
                     } catch (IOException var13) {
                        var55 = var13;
                        var10001 = false;
                        break label224;
                     } catch (JSONException var14) {
                        var10000 = var14;
                        var10001 = false;
                        break;
                     }

                     var1 = var2;
                     var0 = var2;

                     try {
                        var50 = var54.getString("ip");
                     } catch (IOException var11) {
                        var55 = var11;
                        var10001 = false;
                        break label224;
                     } catch (JSONException var12) {
                        var10000 = var12;
                        var10001 = false;
                        break;
                     }

                     var1 = var50;
                     var0 = var50;

                     try {
                        var53.close();
                     } catch (IOException var9) {
                        var55 = var9;
                        var10001 = false;
                        break label224;
                     } catch (JSONException var10) {
                        var10000 = var10;
                        var10001 = false;
                        break;
                     }

                     var1 = var50;
                     var0 = var50;

                     try {
                        var5.close();
                        return var50;
                     } catch (IOException var7) {
                        var55 = var7;
                        var10001 = false;
                        break label224;
                     } catch (JSONException var8) {
                        var10000 = var8;
                        var10001 = false;
                        break;
                     }
                  }

                  var1 = var2;
                  var0 = var2;

                  try {
                     var52.append(var6);
                  } catch (IOException var25) {
                     var55 = var25;
                     var10001 = false;
                     break label224;
                  } catch (JSONException var26) {
                     var10000 = var26;
                     var10001 = false;
                     break;
                  }
               }
            }

            var49 = var10000;
            var0 = var1;
            break label225;
         }

         var49 = var55;
      }

      ((Exception)var49).printStackTrace();
      var50 = var0;
      return var50;
   }

   public static String getLocalIpBy3G() {
      try {
         Enumeration var2 = NetworkInterface.getNetworkInterfaces();

         while(var2.hasMoreElements()) {
            Enumeration var0 = ((NetworkInterface)var2.nextElement()).getInetAddresses();

            while(var0.hasMoreElements()) {
               InetAddress var1 = (InetAddress)var0.nextElement();
               if (!var1.isLoopbackAddress() && var1 instanceof Inet4Address) {
                  String var4 = var1.getHostAddress().toString();
                  return var4;
               }
            }
         }
      } catch (Exception var3) {
         var3.printStackTrace();
      }

      return null;
   }

   public static String getLocalIpByWifi(Context var0) {
      WifiManager var2 = (WifiManager)var0.getSystemService("wifi");
      if (var2 == null) {
         return "wifiManager not found";
      } else {
         WifiInfo var3 = var2.getConnectionInfo();
         if (var3 == null) {
            return "wifiInfo not found";
         } else {
            int var1 = var3.getIpAddress();
            return String.format("%d.%d.%d.%d", var1 & 255, var1 >> 8 & 255, var1 >> 16 & 255, var1 >> 24 & 255);
         }
      }
   }

   public static String getMobileOperator(Context var0) {
      TelephonyManager var3 = (TelephonyManager)var0.getSystemService("phone");
      if (var3 == null) {
         return "未知运营商";
      } else {
         String var4 = var3.getSimOperator();
         if (var4 != null) {
            var4.hashCode();
            switch (var4) {
               case "46000":
               case "46002":
               case "46004":
               case "46007":
               case "46008":
                  return "中国移动";
               case "46001":
               case "46006":
               case "46009":
                  return "中国联通";
               case "46003":
               case "46005":
               case "46011":
                  return "中国电信";
               case "46020":
                  return "中国铁塔";
               default:
                  StringBuilder var2 = new StringBuilder();
                  var2.append("未知运营商: ");
                  var2.append(var4);
                  return var2.toString();
            }
         } else {
            return "未知运营商";
         }
      }
   }

   public static String getNetIp() {
      // $FF: Couldn't be decompiled
   }

   public static String getNetWorkType(Context var0) {
      ConnectivityManager var1 = (ConnectivityManager)var0.getSystemService("connectivity");
      if (var1 == null) {
         return "ConnectivityManager not found";
      } else {
         NetworkInfo var4 = var1.getActiveNetworkInfo();
         String var3;
         if (var4 != null && var4.isConnected()) {
            String var2 = var4.getTypeName();
            String var5 = "WIFI";
            if (var2.equalsIgnoreCase("WIFI")) {
               var3 = var5;
            } else if (var2.equalsIgnoreCase("MOBILE")) {
               if (TextUtils.isEmpty(Proxy.getDefaultHost())) {
                  var3 = mobileNetworkType(var0);
               } else {
                  var3 = "WAP";
               }
            } else {
               var3 = null;
            }
         } else {
            var3 = "UNKNOWN";
         }

         return var3;
      }
   }

   public static String getStringFromStream(InputStream param0) {
      // $FF: Couldn't be decompiled
   }

   public static Boolean isNetworkConnected(Context var0) {
      ConnectivityManager var1 = (ConnectivityManager)var0.getApplicationContext().getSystemService("connectivity");
      Boolean var2 = false;
      if (var1 == null) {
         return var2;
      } else {
         NetworkInfo var3 = var1.getActiveNetworkInfo();
         return var3 != null && var3.isAvailable() ? true : var2;
      }
   }

   private static String mobileNetworkType(Context var0) {
      TelephonyManager var2 = (TelephonyManager)var0.getSystemService("phone");
      if (var2 == null) {
         return "TM==null";
      } else {
         switch (var2.getNetworkType()) {
            case 0:
               return "UNKNOWN";
            case 1:
            case 2:
               return "2G";
            case 3:
               return "3G";
            case 4:
               return "2G";
            case 5:
            case 6:
               return "3G";
            case 7:
               return "2G";
            case 8:
            case 9:
            case 10:
               return "3G";
            case 11:
               return "2G";
            case 12:
               return "3G";
            case 13:
               return "4G";
            case 14:
            case 15:
               return "3G";
            default:
               StringBuilder var1 = new StringBuilder();
               var1.append("UNKNOWN:");
               var1.append(var2.getNetworkType());
               return var1.toString();
         }
      }
   }

   public static String pingGateWayInWifi(Context var0) {
      WifiManager var2 = (WifiManager)var0.getSystemService("wifi");
      if (var2 == null) {
         return "wifiManager not found";
      } else {
         DhcpInfo var3 = var2.getDhcpInfo();
         String var4;
         if (var3 != null) {
            int var1 = var3.gateway;
            var4 = String.format("%d.%d.%d.%d", var1 & 255, var1 >> 8 & 255, var1 >> 16 & 255, var1 >> 24 & 255);
         } else {
            var4 = null;
         }

         return var4;
      }
   }
}
