package com.arthenica.ffmpegkit;

import org.json.JSONObject;

public class StreamInformation {
   public static final String KEY_AVERAGE_FRAME_RATE = "avg_frame_rate";
   public static final String KEY_BIT_RATE = "bit_rate";
   public static final String KEY_CHANNEL_LAYOUT = "channel_layout";
   public static final String KEY_CODEC = "codec_name";
   public static final String KEY_CODEC_LONG = "codec_long_name";
   public static final String KEY_CODEC_TIME_BASE = "codec_time_base";
   public static final String KEY_DISPLAY_ASPECT_RATIO = "display_aspect_ratio";
   public static final String KEY_FORMAT = "pix_fmt";
   public static final String KEY_HEIGHT = "height";
   public static final String KEY_INDEX = "index";
   public static final String KEY_REAL_FRAME_RATE = "r_frame_rate";
   public static final String KEY_SAMPLE_ASPECT_RATIO = "sample_aspect_ratio";
   public static final String KEY_SAMPLE_FORMAT = "sample_fmt";
   public static final String KEY_SAMPLE_RATE = "sample_rate";
   public static final String KEY_TAGS = "tags";
   public static final String KEY_TIME_BASE = "time_base";
   public static final String KEY_TYPE = "codec_type";
   public static final String KEY_WIDTH = "width";
   private final JSONObject jsonObject;

   public StreamInformation(JSONObject var1) {
      this.jsonObject = var1;
   }

   public JSONObject getAllProperties() {
      return this.jsonObject;
   }

   public String getAverageFrameRate() {
      return this.getStringProperty("avg_frame_rate");
   }

   public String getBitrate() {
      return this.getStringProperty("bit_rate");
   }

   public String getChannelLayout() {
      return this.getStringProperty("channel_layout");
   }

   public String getCodec() {
      return this.getStringProperty("codec_name");
   }

   public String getCodecLong() {
      return this.getStringProperty("codec_long_name");
   }

   public String getCodecTimeBase() {
      return this.getStringProperty("codec_time_base");
   }

   public String getDisplayAspectRatio() {
      return this.getStringProperty("display_aspect_ratio");
   }

   public String getFormat() {
      return this.getStringProperty("pix_fmt");
   }

   public Long getHeight() {
      return this.getNumberProperty("height");
   }

   public Long getIndex() {
      return this.getNumberProperty("index");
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

   public String getRealFrameRate() {
      return this.getStringProperty("r_frame_rate");
   }

   public String getSampleAspectRatio() {
      return this.getStringProperty("sample_aspect_ratio");
   }

   public String getSampleFormat() {
      return this.getStringProperty("sample_fmt");
   }

   public String getSampleRate() {
      return this.getStringProperty("sample_rate");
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

   public String getType() {
      return this.getStringProperty("codec_type");
   }

   public Long getWidth() {
      return this.getNumberProperty("width");
   }
}
