package com.sensorsdata.analytics.android.sdk.remote;

import com.sensorsdata.analytics.android.sdk.SALog;
import org.json.JSONArray;
import org.json.JSONObject;

public class SensorsDataSDKRemoteConfig {
   static final int REMOTE_EVENT_TYPE_NO_USE = -1;
   private int autoTrackMode = -1;
   private boolean disableDebugMode = false;
   private boolean disableSDK = false;
   private int effectMode;
   private JSONArray eventBlacklist;
   private int mAutoTrackEventType;
   private String newVersion;
   private String oldVersion;
   private int pkv;
   private String publicKey;

   int getAutoTrackEventType() {
      return this.mAutoTrackEventType;
   }

   int getAutoTrackMode() {
      return this.autoTrackMode;
   }

   public int getEffectMode() {
      return this.effectMode;
   }

   public JSONArray getEventBlacklist() {
      return this.eventBlacklist;
   }

   public String getNewVersion() {
      return this.newVersion;
   }

   String getOldVersion() {
      return this.oldVersion;
   }

   public int getPkv() {
      return this.pkv;
   }

   public String getPublicKey() {
      return this.publicKey;
   }

   boolean isAutoTrackEventTypeIgnored(int var1) {
      int var2 = this.autoTrackMode;
      boolean var3 = false;
      if (var2 == -1) {
         return false;
      } else if (var2 == 0) {
         return true;
      } else {
         var2 = this.mAutoTrackEventType;
         if ((var1 | var2) != var2) {
            var3 = true;
         }

         return var3;
      }
   }

   boolean isDisableDebugMode() {
      return this.disableDebugMode;
   }

   boolean isDisableSDK() {
      return this.disableSDK;
   }

   public void setAutoTrackMode(int var1) {
      this.autoTrackMode = var1;
      if (var1 != -1 && var1 != 0) {
         if ((var1 & 1) == 1) {
            this.mAutoTrackEventType |= 1;
         }

         if ((var1 & 2) == 2) {
            this.mAutoTrackEventType |= 2;
         }

         if ((var1 & 4) == 4) {
            this.mAutoTrackEventType |= 4;
         }

         if ((var1 & 8) == 8) {
            this.mAutoTrackEventType |= 8;
         }

      } else {
         this.mAutoTrackEventType = 0;
      }
   }

   public void setDisableDebugMode(boolean var1) {
      this.disableDebugMode = var1;
   }

   public void setDisableSDK(boolean var1) {
      this.disableSDK = var1;
   }

   public void setEffectMode(int var1) {
      this.effectMode = var1;
   }

   public void setEventBlacklist(JSONArray var1) {
      this.eventBlacklist = var1;
   }

   public void setNewVersion(String var1) {
      this.newVersion = var1;
   }

   public void setOldVersion(String var1) {
      this.oldVersion = var1;
   }

   public void setPkv(int var1) {
      this.pkv = var1;
   }

   public void setPublicKey(String var1) {
      this.publicKey = var1;
   }

   JSONObject toJson() {
      JSONObject var1 = new JSONObject();

      try {
         var1.put("v", this.oldVersion);
         JSONObject var2 = new JSONObject();
         var2.put("disableDebugMode", this.disableDebugMode);
         var2.put("autoTrackMode", this.autoTrackMode);
         var2.put("disableSDK", this.disableSDK);
         var2.put("event_blacklist", this.eventBlacklist);
         var2.put("nv", this.newVersion);
         var2.put("effect_mode", this.effectMode);
         var1.put("configs", var2);
      } catch (Exception var3) {
         SALog.printStackTrace(var3);
      }

      return var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("{ v=");
      var1.append(this.oldVersion);
      var1.append(", disableDebugMode=");
      var1.append(this.disableDebugMode);
      var1.append(", disableSDK=");
      var1.append(this.disableSDK);
      var1.append(", autoTrackMode=");
      var1.append(this.autoTrackMode);
      var1.append(", event_blacklist=");
      var1.append(this.eventBlacklist);
      var1.append(", nv=");
      var1.append(this.newVersion);
      var1.append(", effect_mode=");
      var1.append(this.effectMode);
      var1.append("}");
      return var1.toString();
   }
}
