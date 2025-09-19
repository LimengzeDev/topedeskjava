package com.sensorsdata.analytics.android.sdk.deeplink;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.util.ChannelUtils;
import com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

class ChannelDeepLink extends AbsDeepLink {
   ChannelDeepLink(Intent var1) {
      super(var1);
   }

   public void mergeDeepLinkProperty(JSONObject var1) {
      try {
         var1.put("$deeplink_url", this.getDeepLinkUrl());
      } catch (JSONException var3) {
         SALog.printStackTrace(var3);
      }

      SensorsDataUtils.mergeJSONObject(ChannelUtils.getUtmProperties(), var1);
   }

   public void parseDeepLink(Intent var1) {
      if (var1 != null && var1.getData() != null) {
         Uri var4 = var1.getData();
         Set var7 = var4.getQueryParameterNames();
         if (var7 != null && var7.size() > 0) {
            HashMap var3 = new HashMap();

            String var6;
            String var8;
            for(Iterator var5 = var7.iterator(); var5.hasNext(); var3.put(var6, var8)) {
               var6 = (String)var5.next();
               String var2 = var4.getQueryParameter(var6);
               var8 = var2;
               if (TextUtils.isEmpty(var2)) {
                  var8 = "";
               }
            }

            ChannelUtils.parseParams(var3);
            if (this.mCallBack != null) {
               this.mCallBack.onFinish(DeepLinkManager.DeepLinkType.CHANNEL, (String)null, true, 0L);
            }
         }
      }

   }
}
