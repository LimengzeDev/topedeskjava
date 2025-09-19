package com.tpln.netty;

import android.text.TextUtils;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.netty.util.NetUti;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0006\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u00020\u00048FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\u0014R\u001c\u0010\u0018\u001a\u00020\u00048FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\u0014R\u0011\u0010\u001b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0006¨\u0006\u001d"},
   d2 = {"Lcom/tpln/netty/TpNettyConstants;", "", "()V", "Authorization", "", "getAuthorization", "()Ljava/lang/String;", "BaseUrlDev", "getBaseUrlDev", "BaseUrlOnline", "getBaseUrlOnline", "BaseUrlQa", "getBaseUrlQa", "BaseUrlSeaOnline", "getBaseUrlSeaOnline", "BaseUrlSeaQa", "getBaseUrlSeaQa", "RegistrationCode", "getRegistrationCode", "setRegistrationCode", "(Ljava/lang/String;)V", "currentAppId", "getCurrentAppId", "setCurrentAppId", "currentChannel", "getCurrentChannel", "setCurrentChannel", "currentProductPower", "getCurrentProductPower", "netty_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TpNettyConstants {
   private static final String Authorization = "e1411b046e6d4e438e5fb83c49c5900a";
   private static final String BaseUrlDev = "https://dev-nettycloud-api.tpln.work/";
   private static final String BaseUrlOnline = "https://nettycloud-api.tope365.com/";
   private static final String BaseUrlQa = "http://qa-nettycloud-api.tope365.com/";
   private static final String BaseUrlSeaOnline = "https://nettycloud-api.ieng365.com/";
   private static final String BaseUrlSeaQa = "https://qa-nettycloud-api.ieng365.com/";
   public static final TpNettyConstants INSTANCE = new TpNettyConstants();
   private static String RegistrationCode;
   private static String currentAppId = "";
   private static String currentChannel = "";

   private TpNettyConstants() {
   }

   public final String getAuthorization() {
      return Authorization;
   }

   public final String getBaseUrlDev() {
      return BaseUrlDev;
   }

   public final String getBaseUrlOnline() {
      return BaseUrlOnline;
   }

   public final String getBaseUrlQa() {
      return BaseUrlQa;
   }

   public final String getBaseUrlSeaOnline() {
      return BaseUrlSeaOnline;
   }

   public final String getBaseUrlSeaQa() {
      return BaseUrlSeaQa;
   }

   public final String getCurrentAppId() {
      boolean var1;
      if (((CharSequence)currentAppId).length() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1 ? NetUti.INSTANCE.getAppId() : currentAppId;
   }

   public final String getCurrentChannel() {
      boolean var1;
      if (((CharSequence)currentChannel).length() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         String var3 = AppManagerKt.getMetaDataByString("CHANNEL");
         String var2 = var3;
         if (TextUtils.isEmpty((CharSequence)var3)) {
            var2 = AppManagerKt.getMetaDataByString("CHANNALID");
         }

         return var2;
      } else {
         return currentChannel;
      }
   }

   public final String getCurrentProductPower() {
      return TPSKV.INSTANCE.getProductType();
   }

   public final String getRegistrationCode() {
      return RegistrationCode;
   }

   public final void setCurrentAppId(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      currentAppId = var1;
   }

   public final void setCurrentChannel(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      currentChannel = var1;
   }

   public final void setRegistrationCode(String var1) {
      RegistrationCode = var1;
   }
}
