package com.arthenica.ffmpegkit;

import org.json.JSONObject;

public class Chapter {
   public static final String KEY_END = "end";
   public static final String KEY_END_TIME = "end_time";
   public static final String KEY_ID = "id";
   public static final String KEY_START = "start";
   public static final String KEY_START_TIME = "start_time";
   public static final String KEY_TAGS = "tags";
   public static final String KEY_TIME_BASE = "time_base";
   private final JSONObject jsonObject;

   public Chapter(JSONObject var1) {
      this.jsonObject = var1;
   }

   public JSONObject getAllProperties() {
      return this.jsonObject;
   }

   public Long getEnd() {
      return this.getNumberProperty("end");
   }

   public String getEndTime() {
      return this.getStringProperty("end_time");
   }

   public Long getId() {
      return this.getNumberProperty("id");
   }

   public Long getNumberProperty(String var1) {
      JSONObject var2 = this.getAllProperties();
      if (var2 == null) {
         return null;
      } else {
         return var2.has(var1) ? var2.optLong(var1) : null;
      }
   }

   public JSONObject getProperty(String var1) {
      JSONObject var2 = this.getAllProperties();
      return var2 == null ? null : var2.optJSONObject(var1);
   }

   public Long getStart() {
      return this.getNumberProperty("start");
   }

   public String getStartTime() {
      return this.getStringProperty("start_time");
   }

   public String getStringProperty(String var1) {
      JSONObject var2 = this.getAllProperties();
      if (var2 == null) {
         return null;
      } else {
         return var2.has(var1) ? var2.optString(var1) : null;
      }
   }

   public JSONObject getTags() {
      return this.getProperty("tags");
   }

   public String getTimeBase() {
      return this.getStringProperty("time_base");
   }
}
