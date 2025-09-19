package com.arthenica.ffmpegkit;

import java.util.List;
import org.json.JSONObject;

public class MediaInformation {
   public static final String KEY_BIT_RATE = "bit_rate";
   public static final String KEY_DURATION = "duration";
   public static final String KEY_FILENAME = "filename";
   public static final String KEY_FORMAT = "format_name";
   public static final String KEY_FORMAT_LONG = "format_long_name";
   public static final String KEY_FORMAT_PROPERTIES = "format";
   public static final String KEY_SIZE = "size";
   public static final String KEY_START_TIME = "start_time";
   public static final String KEY_TAGS = "tags";
   private final List<Chapter> chapters;
   private final JSONObject jsonObject;
   private final List<StreamInformation> streams;

   public MediaInformation(JSONObject var1, List<StreamInformation> var2, List<Chapter> var3) {
      this.jsonObject = var1;
      this.streams = var2;
      this.chapters = var3;
   }

   public JSONObject getAllProperties() {
      return this.jsonObject;
   }

   public String getBitrate() {
      return this.getStringFormatProperty("bit_rate");
   }

   public List<Chapter> getChapters() {
      return this.chapters;
   }

   public String getDuration() {
      return this.getStringFormatProperty("duration");
   }

   public String getFilename() {
      return this.getStringFormatProperty("filename");
   }

   public String getFormat() {
      return this.getStringFormatProperty("format_name");
   }

   public JSONObject getFormatProperties() {
      return this.jsonObject.optJSONObject("format");
   }

   public JSONObject getFormatProperty(String var1) {
      JSONObject var2 = this.getFormatProperties();
      return var2 == null ? null : var2.optJSONObject(var1);
   }

   public String getLongFormat() {
      return this.getStringFormatProperty("format_long_name");
   }

   public Long getNumberFormatProperty(String var1) {
      JSONObject var2 = this.getFormatProperties();
      if (var2 == null) {
         return null;
      } else {
         return var2.has(var1) ? var2.optLong(var1) : null;
      }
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

   public String getSize() {
      return this.getStringFormatProperty("size");
   }

   public String getStartTime() {
      return this.getStringFormatProperty("start_time");
   }

   public List<StreamInformation> getStreams() {
      return this.streams;
   }

   public String getStringFormatProperty(String var1) {
      JSONObject var2 = this.getFormatProperties();
      if (var2 == null) {
         return null;
      } else {
         return var2.has(var1) ? var2.optString(var1) : null;
      }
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
      return this.getFormatProperty("tags");
   }
}
