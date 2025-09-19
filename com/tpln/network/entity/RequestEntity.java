package com.tpln.network.entity;

import android.os.Build;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.PadType;
import com.tpln.core.utils.net.NetworkUtilsKt;
import com.tpln.network.interfaces.RequestCallBack;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0016\u0018\u0000*\f\b\u0000\u0010\u0001*\u0006\u0012\u0002\b\u00030\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0016\u0010)\u001a\u00020*2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0019J\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0019J\u0006\u0010-\u001a\u00020\u0006J*\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00112\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0011J\b\u00100\u001a\u00020\nH\u0016J\u0006\u00101\u001a\u00020\nJ\u0010\u00102\u001a\u00020\n2\u0006\u00103\u001a\u00020\u0006H\u0002J\u0006\u00104\u001a\u00020\nJ\u000e\u00105\u001a\u00020\u001b2\u0006\u00106\u001a\u00020\u0006J\"\u00107\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020!0\u00112\u0006\u00108\u001a\u00020\n2\u0006\u00109\u001a\u00020!R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020!0\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010&\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\f\"\u0004\b(\u0010\u000e¨\u0006:"},
   d2 = {"Lcom/tpln/network/entity/RequestEntity;", "T", "Lcom/tpln/network/entity/ResponseEntity;", "Ljava/io/Serializable;", "()V", "appId", "", "getAppId", "()I", "content", "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "grayVersion", "headers", "Ljava/util/HashMap;", "hostType", "Lcom/tpln/network/entity/HostType;", "getHostType", "()Lcom/tpln/network/entity/HostType;", "setHostType", "(Lcom/tpln/network/entity/HostType;)V", "httpCallBack", "Lcom/tpln/network/interfaces/RequestCallBack;", "isSuffix", "", "()Z", "setSuffix", "(Z)V", "padType", "params", "", "getParams", "()Ljava/util/HashMap;", "setParams", "(Ljava/util/HashMap;)V", "path", "getPath", "setPath", "addCallBack", "", "callBack", "getCallBack", "getChannel", "getHeader", "other", "getHost", "getHttpType", "getSuffix", "cl", "getUrl", "isSuccess", "code", "putParams", "key", "value", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class RequestEntity<T extends ResponseEntity<?>> implements Serializable {
   private final int appId;
   private String content;
   private final String grayVersion;
   private HashMap<String, String> headers;
   private HostType hostType;
   private RequestCallBack<T> httpCallBack;
   private boolean isSuffix;
   private final String padType;
   private HashMap<String, Object> params;
   private String path;

   public RequestEntity() {
      this.hostType = HostType.BASE;
      this.isSuffix = true;
      this.headers = new HashMap();
      this.params = new HashMap();
      this.appId = AppManagerKt.getMetaDataByInt("APP_ID");
      CharSequence var1 = (CharSequence)AppManagerKt.getDeviceType().name();
      String var2;
      if (!TextUtils.equals(var1, (CharSequence)PadType.I5.name()) && !TextUtils.equals(var1, (CharSequence)PadType.I5NORMAL.name())) {
         if (!TextUtils.equals(var1, (CharSequence)PadType.I4.name()) && !TextUtils.equals(var1, (CharSequence)PadType.I4IEnglish.name()) && !TextUtils.equals(var1, (CharSequence)PadType.I4IChinese.name()) && !TextUtils.equals(var1, (CharSequence)PadType.I4International.name())) {
            if (TextUtils.equals(var1, (CharSequence)PadType.I3.name())) {
               var2 = "i3";
            } else {
               var2 = "other";
            }
         } else {
            var2 = "i4";
         }
      } else {
         var2 = "i5";
      }

      this.padType = var2;
      this.grayVersion = AppManagerKt.getMetaDataByString("grayVersion");
   }

   // $FF: synthetic method
   public static HashMap getHeader$default(RequestEntity var0, HashMap var1, int var2, Object var3) {
      if (var3 == null) {
         if ((var2 & 1) != 0) {
            var1 = null;
         }

         return var0.getHeader(var1);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getHeader");
      }
   }

   private final String getSuffix(int var1) {
      boolean var3 = this.isSuffix;
      String var4 = "/common-interface";
      if (var3) {
         HostType var5 = this.getHostType();
         int var2 = RequestEntity.WhenMappings.$EnumSwitchMapping$0[var5.ordinal()];
         if (var2 != 1) {
            if (var2 != 2 && var2 != 3 && var2 != 4) {
               throw new NoWhenBranchMatchedException();
            }
         } else {
            switch (var1) {
               case -1:
                  var4 = TPSKV.INSTANCE.getBaseUrlExtra();
                  return var4;
               case 0:
               case 1:
               case 2:
               case 4:
               case 5:
               case 6:
               case 12:
               case 16:
               case 17:
               case 19:
               case 20:
               case 21:
               case 22:
               case 23:
               case 24:
               case 25:
               default:
                  break;
               case 3:
                  var4 = "/english-student-web";
                  return var4;
               case 7:
               case 8:
               case 15:
                  return var4;
               case 9:
               case 11:
               case 14:
               case 18:
                  var4 = "/engApi";
                  return var4;
               case 10:
                  var4 = "/app";
                  return var4;
               case 13:
                  var4 = "/frenchApi";
                  return var4;
            }
         }
      }

      var4 = "";
      return var4;
   }

   public final void addCallBack(RequestCallBack<T> var1) {
      this.httpCallBack = var1;
   }

   public final int getAppId() {
      return this.appId;
   }

   public final RequestCallBack<T> getCallBack() {
      return this.httpCallBack;
   }

   public final int getChannel() {
      return AppManagerKt.getChannelNumber();
   }

   public final String getContent() {
      return this.content;
   }

   public final HashMap<String, String> getHeader(HashMap<String, String> var1) {
      HashMap var5 = this.headers;
      var5.put("HttpType", this.getHttpType());
      var5.put("deviceName", Build.FINGERPRINT);
      var5.put("versionCode", String.valueOf(AppManagerKt.getTpVersionCode()));
      var5.put("appVersion", AppManagerKt.getTpVersionName());
      var5.put("imei", AppManagerKt.getIMEI());
      var5.put("deviceId", AppManagerKt.getDeviceId());
      var5.put("traceID", UUID.randomUUID().toString());
      String var4 = TPSKV.INSTANCE.getToken();
      String var3 = var4;
      if (TextUtils.equals((CharSequence)var4, (CharSequence)"-1")) {
         var3 = "";
      }

      var5.put("authorization", var3);
      var4 = MdmUtils.Companion.getINSTANCE().getMACaddress();
      var3 = var4;
      if (var4 == null) {
         var3 = AppManagerKt.getTpMac();
      }

      var5.put("mac", var3);
      var5.put("Connection", "close");
      var5.put("osVersion", String.valueOf(VERSION.SDK_INT));
      if (NetworkUtilsKt.isConnectedBy4G()) {
         if (NetworkUtilsKt.is4GWithUs()) {
            var3 = "2";
         } else {
            var3 = "0";
         }

         var5.put("isWifi", var3);
      } else {
         var5.put("isWifi", "1");
      }

      var5.put("lang", TPSKV.INSTANCE.getLanguage());
      if (!TextUtils.isEmpty((CharSequence)TPSKV.INSTANCE.getTimeZone())) {
         var5.put("timeZoneId", TPSKV.INSTANCE.getTimeZone());
      }

      if (!TextUtils.isEmpty((CharSequence)TPSKV.INSTANCE.getCountryCode())) {
         var5.put("countryCode", TPSKV.INSTANCE.getCountryCode());
      }

      var5.put("iccid", AppManagerKt.getSim());
      var5.put("channel", AppManagerKt.getChannel());
      var5.put("from", "from");
      int var2 = this.appId;
      if (var2 == 0) {
         var5.put("appId", "2");
      } else {
         var5.put("appId", String.valueOf(var2));
      }

      var5.put("padType", this.padType);
      if (!TextUtils.isEmpty((CharSequence)this.grayVersion)) {
         var5.put("gray_version", this.grayVersion);
      }

      if (!TextUtils.isEmpty((CharSequence)TPSKV.INSTANCE.getProductType())) {
         var5.put("productPower", TPSKV.INSTANCE.getProductType());
      }

      if (AppManagerKt.isInternationChannel()) {
         var5.put("userChoiceLanguage", TPSKV.INSTANCE.getUserChoiceLanguage());
         var5.put("registerSource", String.valueOf(TPSKV.INSTANCE.getRegisterSource()));
      }

      if (var1 != null) {
         Iterator var7 = ((Map)var1).entrySet().iterator();

         while(var7.hasNext()) {
            Map.Entry var6 = (Map.Entry)var7.next();
            var5.put(var6.getKey(), var6.getValue());
         }
      }

      return var5;
   }

   public String getHost() {
      String var3 = TPSKV.INSTANCE.getBaseUrl();
      int var1 = AppManagerKt.getChannelNumber();
      if (!TextUtils.isEmpty((CharSequence)var3)) {
         var1 = -1;
      }

      StringBuilder var4 = new StringBuilder();
      HostType var5 = this.getHostType();
      int var2 = RequestEntity.WhenMappings.$EnumSwitchMapping$0[var5.ordinal()];
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               if (var2 != 4) {
                  throw new NoWhenBranchMatchedException();
               }

               if (var1 != 1) {
                  if (var1 != 3) {
                     if (var1 != 5) {
                        var3 = "";
                     } else {
                        var3 = "10.10.0.161:8086/photoApi/";
                     }
                  } else {
                     var3 = "k8s-test-photoapi.tope365.com/photoApi/";
                  }
               } else {
                  var3 = "photoapi.tope365.com/photoApi/";
               }
            } else {
               label81: {
                  if (var1 != 1) {
                     if (var1 == 3) {
                        var3 = "qa-gateway.tope365.com/english-etp-web";
                        break label81;
                     }

                     if (var1 == 5) {
                        var3 = "10.0.3.16:8085";
                        break label81;
                     }
                  }

                  var3 = "gateway.tope365.com/english-etp-web";
               }
            }
         } else {
            label75: {
               if (var1 != 1) {
                  if (var1 == 3) {
                     var3 = "qa-gateway.tope365.com/english-ee-server";
                     break label75;
                  }

                  if (var1 == 5) {
                     var3 = "http://10.0.3.203:8085";
                     break label75;
                  }
               }

               var3 = "gateway.tope365.com/english-ee-server";
            }
         }
      } else {
         switch (var1) {
            case -1:
               break;
            case 0:
               var3 = "qa-ireading-gw.tope365.com";
               break;
            case 1:
            default:
               var3 = "gateway.tope365.com";
               break;
            case 2:
               var3 = "10.0.3.2:8939";
               break;
            case 3:
               var3 = "qa-gateway.tope365.com";
               break;
            case 4:
               var3 = "10.10.0.92:8383";
               break;
            case 5:
               var3 = "10.0.3.59:8939";
               break;
            case 6:
               var3 = "10.0.3.46:8939";
               break;
            case 7:
               var3 = "10.10.0.44:8082";
               break;
            case 8:
               var3 = "10.10.0.155:8080";
               break;
            case 9:
               var3 = "mtreadapp.tope365.com";
               break;
            case 10:
               var3 = "10.10.0.92:8080";
               break;
            case 11:
               var3 = "10.10.0.248:8080";
               break;
            case 12:
               var3 = "10.0.3.7:8080";
               break;
            case 13:
               var3 = "frenchreadapp.tope365.com";
               break;
            case 14:
               var3 = "10.0.3.59:8080";
               break;
            case 15:
               var3 = "10.0.3.38:8081";
               break;
            case 16:
               var3 = "10.0.3.44:8939";
               break;
            case 17:
               var3 = "10.0.3.119:8939";
               break;
            case 18:
               var3 = "10.0.3.203:8089";
               break;
            case 19:
               var3 = "10.0.3.89:8988";
               break;
            case 20:
               var3 = "10.0.3.70:8939";
               break;
            case 21:
               var3 = "10.0.1.81:9999";
               break;
            case 22:
               var3 = "10.0.3.77:8939";
               break;
            case 23:
               var3 = "10.0.3.56:8939";
               break;
            case 24:
               var3 = "10.0.3.116:8939";
               break;
            case 25:
               var3 = "10.0.3.118:8939";
         }
      }

      var4.append(var3);
      var4.append(this.getSuffix(var1));
      return var4.toString();
   }

   public HostType getHostType() {
      return this.hostType;
   }

   public final String getHttpType() {
      int var1 = AppManagerKt.getChannelNumber();
      String var2 = "http://";
      if (var1 == 1) {
         var2 = "https://";
      }

      return var2;
   }

   public final HashMap<String, Object> getParams() {
      return this.params;
   }

   public final String getPath() {
      return this.path;
   }

   public final String getUrl() {
      StringBuilder var3 = new StringBuilder();
      var3.append(this.getHttpType());
      var3.append(this.getHost());
      String var2 = this.path;
      String var1 = null;
      if (var2 != null) {
         if (StringsKt.startsWith$default(var2, "/", false, 2, (Object)null)) {
            var1 = var2;
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append('/');
            var4.append(var2);
            var1 = var4.toString();
         }
      }

      var3.append(var1);
      return var3.toString();
   }

   public final boolean isSuccess(int var1) {
      HostType var4 = this.getHostType();
      int var2 = RequestEntity.WhenMappings.$EnumSwitchMapping$0[var4.ordinal()];
      boolean var3 = true;
      if (var2 != 1 && var2 != 2 && var2 != 3 && var2 != 4) {
         throw new NoWhenBranchMatchedException();
      } else {
         if (var1 != 0) {
            var3 = false;
         }

         return var3;
      }
   }

   public final boolean isSuffix() {
      return this.isSuffix;
   }

   public final HashMap<String, Object> putParams(String var1, Object var2) {
      Intrinsics.checkNotNullParameter(var1, "key");
      Intrinsics.checkNotNullParameter(var2, "value");
      HashMap var3 = this.params;
      var3.put(var1, var2);
      return var3;
   }

   public final void setContent(String var1) {
      this.content = var1;
   }

   public void setHostType(HostType var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.hostType = var1;
   }

   public final void setParams(HashMap<String, Object> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.params = var1;
   }

   public final void setPath(String var1) {
      this.path = var1;
   }

   public final void setSuffix(boolean var1) {
      this.isSuffix = var1;
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[HostType.values().length];
         var0[HostType.BASE.ordinal()] = 1;
         var0[HostType.QIM.ordinal()] = 2;
         var0[HostType.ETP.ordinal()] = 3;
         var0[HostType.IPaiBiJi.ordinal()] = 4;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
