package com.sensorsdata.analytics.android.sdk.deeplink;

import android.content.Intent;

public abstract class AbsDeepLink implements DeepLinkProcessor {
   private String deepLinkUrl;
   protected DeepLinkManager.OnDeepLinkParseFinishCallback mCallBack;

   AbsDeepLink(Intent var1) {
      if (var1 != null && var1.getData() != null) {
         this.setDeepLinkUrl(var1.getData().toString());
      }

   }

   public String getDeepLinkUrl() {
      return this.deepLinkUrl;
   }

   public void setDeepLinkParseFinishCallback(DeepLinkManager.OnDeepLinkParseFinishCallback var1) {
      this.mCallBack = var1;
   }

   public void setDeepLinkUrl(String var1) {
      this.deepLinkUrl = var1;
   }
}
