package com.sensorsdata.analytics.android.sdk.deeplink;

import android.content.Intent;
import org.json.JSONObject;

public interface DeepLinkProcessor {
   String getDeepLinkUrl();

   void mergeDeepLinkProperty(JSONObject var1);

   void parseDeepLink(Intent var1);

   void setDeepLinkParseFinishCallback(DeepLinkManager.OnDeepLinkParseFinishCallback var1);

   void setDeepLinkUrl(String var1);
}
