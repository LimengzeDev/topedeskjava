package com.tope.db.tables;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\bU\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0005HÆ\u0003J\u001f\u0010Y\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010Z\u001a\u00020[2\b\u0010\\\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010]\u001a\u00020^HÖ\u0001J\t\u0010_\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\t\"\u0004\b\u0018\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\t\"\u0004\b\u001d\u0010\u000bR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\t\"\u0004\b \u0010\u000bR\u001c\u0010!\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010\u000bR\u001c\u0010$\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\t\"\u0004\b&\u0010\u000bR\u001c\u0010'\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\t\"\u0004\b)\u0010\u000bR\u001c\u0010*\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\t\"\u0004\b,\u0010\u000bR\u001c\u0010-\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\t\"\u0004\b/\u0010\u000bR\u001c\u00100\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\t\"\u0004\b2\u0010\u000bR\u001c\u00103\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\t\"\u0004\b5\u0010\u000bR\u001c\u00106\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\t\"\u0004\b8\u0010\u000bR\u001c\u00109\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\t\"\u0004\b;\u0010\u000bR\u001c\u0010<\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\t\"\u0004\b>\u0010\u000bR\u001c\u0010?\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\t\"\u0004\bA\u0010\u000bR\u001c\u0010B\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\t\"\u0004\bD\u0010\u000bR\u001c\u0010E\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\t\"\u0004\bG\u0010\u000bR\u001c\u0010H\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\t\"\u0004\bJ\u0010\u000bR\u001c\u0010K\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\t\"\u0004\bM\u0010\u000bR\u001c\u0010N\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\t\"\u0004\bP\u0010\u000bR\u001c\u0010Q\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010\t\"\u0004\bS\u0010\u000bR\u001c\u0010T\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010\t\"\u0004\bV\u0010\u000b¨\u0006`"},
   d2 = {"Lcom/tope/db/tables/TableSensorsEntity;", "", "code", "", "id", "", "(Ljava/lang/String;J)V", "age", "getAge", "()Ljava/lang/String;", "setAge", "(Ljava/lang/String;)V", "app_id", "getApp_id", "setApp_id", "app_name", "getApp_name", "setApp_name", "app_version", "getApp_version", "setApp_version", "getCode", "device_id", "getDevice_id", "setDevice_id", "getId", "()J", "isfirstday", "getIsfirstday", "setIsfirstday", "json", "getJson", "setJson", "latitude", "getLatitude", "setLatitude", "lib", "getLib", "setLib", "lib_method", "getLib_method", "setLib_method", "lib_version", "getLib_version", "setLib_version", "longitude", "getLongitude", "setLongitude", "manufacturer", "getManufacturer", "setManufacturer", "model", "getModel", "setModel", "networkType", "getNetworkType", "setNetworkType", "os", "getOs", "setOs", "os_version", "getOs_version", "setOs_version", "pad_type", "getPad_type", "setPad_type", "screen_height", "getScreen_height", "setScreen_height", "screen_width", "getScreen_width", "setScreen_width", "student_type", "getStudent_type", "setStudent_type", "time", "getTime", "setTime", "timezone_offset", "getTimezone_offset", "setTimezone_offset", "userId", "getUserId", "setUserId", "wifi", "getWifi", "setWifi", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "database_release"},
   k = 1,
   mv = {1, 4, 0}
)
public final class TableSensorsEntity {
   private String age;
   private String app_id;
   private String app_name;
   private String app_version;
   private final String code;
   private String device_id;
   private final long id;
   private String isfirstday;
   private String json;
   private String latitude;
   private String lib;
   private String lib_method;
   private String lib_version;
   private String longitude;
   private String manufacturer;
   private String model;
   private String networkType;
   private String os;
   private String os_version;
   private String pad_type;
   private String screen_height;
   private String screen_width;
   private String student_type;
   private String time;
   private String timezone_offset;
   private String userId;
   private String wifi;

   public TableSensorsEntity() {
      this((String)null, 0L, 3, (DefaultConstructorMarker)null);
   }

   public TableSensorsEntity(String var1, long var2) {
      this.code = var1;
      this.id = var2;
   }

   // $FF: synthetic method
   public TableSensorsEntity(String var1, long var2, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 1) != 0) {
         var1 = null;
         String var6 = (String)null;
      }

      if ((var4 & 2) != 0) {
         var2 = 0L;
      }

      this(var1, var2);
   }

   // $FF: synthetic method
   public static TableSensorsEntity copy$default(TableSensorsEntity var0, String var1, long var2, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.code;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.id;
      }

      return var0.copy(var1, var2);
   }

   public final String component1() {
      return this.code;
   }

   public final long component2() {
      return this.id;
   }

   public final TableSensorsEntity copy(String var1, long var2) {
      return new TableSensorsEntity(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this != var1) {
         if (!(var1 instanceof TableSensorsEntity)) {
            return false;
         }

         TableSensorsEntity var2 = (TableSensorsEntity)var1;
         if (!Intrinsics.areEqual(this.code, var2.code) || this.id != var2.id) {
            return false;
         }
      }

      return true;
   }

   public final String getAge() {
      return this.age;
   }

   public final String getApp_id() {
      return this.app_id;
   }

   public final String getApp_name() {
      return this.app_name;
   }

   public final String getApp_version() {
      return this.app_version;
   }

   public final String getCode() {
      return this.code;
   }

   public final String getDevice_id() {
      return this.device_id;
   }

   public final long getId() {
      return this.id;
   }

   public final String getIsfirstday() {
      return this.isfirstday;
   }

   public final String getJson() {
      return this.json;
   }

   public final String getLatitude() {
      return this.latitude;
   }

   public final String getLib() {
      return this.lib;
   }

   public final String getLib_method() {
      return this.lib_method;
   }

   public final String getLib_version() {
      return this.lib_version;
   }

   public final String getLongitude() {
      return this.longitude;
   }

   public final String getManufacturer() {
      return this.manufacturer;
   }

   public final String getModel() {
      return this.model;
   }

   public final String getNetworkType() {
      return this.networkType;
   }

   public final String getOs() {
      return this.os;
   }

   public final String getOs_version() {
      return this.os_version;
   }

   public final String getPad_type() {
      return this.pad_type;
   }

   public final String getScreen_height() {
      return this.screen_height;
   }

   public final String getScreen_width() {
      return this.screen_width;
   }

   public final String getStudent_type() {
      return this.student_type;
   }

   public final String getTime() {
      return this.time;
   }

   public final String getTimezone_offset() {
      return this.timezone_offset;
   }

   public final String getUserId() {
      return this.userId;
   }

   public final String getWifi() {
      return this.wifi;
   }

   public int hashCode() {
      String var2 = this.code;
      int var1;
      if (var2 != null) {
         var1 = var2.hashCode();
      } else {
         var1 = 0;
      }

      return var1 * 31 + ApplicationEntity$$ExternalSyntheticBackport0.m(this.id);
   }

   public final void setAge(String var1) {
      this.age = var1;
   }

   public final void setApp_id(String var1) {
      this.app_id = var1;
   }

   public final void setApp_name(String var1) {
      this.app_name = var1;
   }

   public final void setApp_version(String var1) {
      this.app_version = var1;
   }

   public final void setDevice_id(String var1) {
      this.device_id = var1;
   }

   public final void setIsfirstday(String var1) {
      this.isfirstday = var1;
   }

   public final void setJson(String var1) {
      this.json = var1;
   }

   public final void setLatitude(String var1) {
      this.latitude = var1;
   }

   public final void setLib(String var1) {
      this.lib = var1;
   }

   public final void setLib_method(String var1) {
      this.lib_method = var1;
   }

   public final void setLib_version(String var1) {
      this.lib_version = var1;
   }

   public final void setLongitude(String var1) {
      this.longitude = var1;
   }

   public final void setManufacturer(String var1) {
      this.manufacturer = var1;
   }

   public final void setModel(String var1) {
      this.model = var1;
   }

   public final void setNetworkType(String var1) {
      this.networkType = var1;
   }

   public final void setOs(String var1) {
      this.os = var1;
   }

   public final void setOs_version(String var1) {
      this.os_version = var1;
   }

   public final void setPad_type(String var1) {
      this.pad_type = var1;
   }

   public final void setScreen_height(String var1) {
      this.screen_height = var1;
   }

   public final void setScreen_width(String var1) {
      this.screen_width = var1;
   }

   public final void setStudent_type(String var1) {
      this.student_type = var1;
   }

   public final void setTime(String var1) {
      this.time = var1;
   }

   public final void setTimezone_offset(String var1) {
      this.timezone_offset = var1;
   }

   public final void setUserId(String var1) {
      this.userId = var1;
   }

   public final void setWifi(String var1) {
      this.wifi = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("TableSensorsEntity(code=");
      var1.append(this.code);
      var1.append(", id=");
      var1.append(this.id);
      var1.append(")");
      return var1.toString();
   }
}
