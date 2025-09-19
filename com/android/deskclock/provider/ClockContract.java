package com.android.deskclock.provider;

import android.net.Uri;
import android.provider.BaseColumns;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0005\u0006\u0007B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"},
   d2 = {"Lcom/android/deskclock/provider/ClockContract;", "", "()V", "AUTHORITY", "", "AlarmSettingColumns", "AlarmsColumns", "InstancesColumns", "crossprocess_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ClockContract {
   public static final String AUTHORITY = "com.android.com.android.deskclock";
   public static final ClockContract INSTANCE = new ClockContract();

   private ClockContract() {
   }

   @Metadata(
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"},
      d2 = {"Lcom/android/deskclock/provider/ClockContract$AlarmSettingColumns;", "Landroid/provider/BaseColumns;", "Companion", "crossprocess_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface AlarmSettingColumns extends BaseColumns {
      Companion Companion = ClockContract.AlarmSettingColumns.Companion.$$INSTANCE;
      String LABEL;
      String NO_RINGTONE;
      Uri NO_RINGTONE_URI;
      String RINGTONE;
      String VIBRATE;

      static {
         Uri var0 = Uri.EMPTY;
         Intrinsics.checkNotNullExpressionValue(var0, "EMPTY");
         NO_RINGTONE_URI = var0;
         String var1 = var0.toString();
         Intrinsics.checkNotNullExpressionValue(var1, "NO_RINGTONE_URI.toString()");
         NO_RINGTONE = var1;
         VIBRATE = "vibrate";
         LABEL = "label";
         RINGTONE = "ringtone";
      }

      @Metadata(
         d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0002\n\u0000¨\u0006\u0001R\u0013\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001R\u0013\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001R\u0013\u0010\b\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0002\n\u0000¨\u0006\u0001R\u0013\u0010\t\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\n"},
         d2 = {"Lcom/android/deskclock/provider/ClockContract$AlarmSettingColumns$Companion;", "", "()V", "LABEL", "", "NO_RINGTONE", "NO_RINGTONE_URI", "Landroid/net/Uri;", "RINGTONE", "VIBRATE", "crossprocess_release"},
         k = 1,
         mv = {1, 6, 0},
         xi = 48
      )
      public static final class Companion {
         static final Companion $$INSTANCE = new Companion();

         private Companion() {
         }
      }
   }

   @Metadata(
      d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00032\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"},
      d2 = {"Lcom/android/deskclock/provider/ClockContract$AlarmsColumns;", "Lcom/android/deskclock/provider/ClockContract$AlarmSettingColumns;", "Landroid/provider/BaseColumns;", "Companion", "crossprocess_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface AlarmsColumns extends AlarmSettingColumns, BaseColumns {
      Companion Companion = ClockContract.AlarmsColumns.Companion.$$INSTANCE;
      String DAILY_CONTENT = "daily_content";
      String DAILY_ICON = "daily_icon";
      String DAILY_TIME = "daily_time";
      String DAYS_OF_WEEK = "daysofweek";
      String DELETE_AFTER_USE = "delete_after_use";
      String ENABLED = "enabled";
      String HOUR = "hour";
      String MINUTES = "minutes";
      String SNOOZE_LENGTH = "snooze_length";
      String TYPE = "type";

      @Metadata(
         d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"},
         d2 = {"Lcom/android/deskclock/provider/ClockContract$AlarmsColumns$Companion;", "", "()V", "ALARMS_WITH_INSTANCES_URI", "Landroid/net/Uri;", "getALARMS_WITH_INSTANCES_URI", "()Landroid/net/Uri;", "CONTENT_URI", "getCONTENT_URI", "DAILY_CONTENT", "", "DAILY_ICON", "DAILY_TIME", "DAYS_OF_WEEK", "DELETE_AFTER_USE", "ENABLED", "HOUR", "MINUTES", "SNOOZE_LENGTH", "TYPE", "crossprocess_release"},
         k = 1,
         mv = {1, 6, 0},
         xi = 48
      )
      public static final class Companion {
         static final Companion $$INSTANCE = new Companion();
         private static final Uri ALARMS_WITH_INSTANCES_URI;
         private static final Uri CONTENT_URI;
         public static final String DAILY_CONTENT = "daily_content";
         public static final String DAILY_ICON = "daily_icon";
         public static final String DAILY_TIME = "daily_time";
         public static final String DAYS_OF_WEEK = "daysofweek";
         public static final String DELETE_AFTER_USE = "delete_after_use";
         public static final String ENABLED = "enabled";
         public static final String HOUR = "hour";
         public static final String MINUTES = "minutes";
         public static final String SNOOZE_LENGTH = "snooze_length";
         public static final String TYPE = "type";

         static {
            Uri var0 = Uri.parse("content://com.android.com.android.deskclock/alarms");
            Intrinsics.checkNotNullExpressionValue(var0, "parse(\"content://$AUTHORITY/alarms\")");
            CONTENT_URI = var0;
            var0 = Uri.parse("content://com.android.com.android.deskclock/alarms_with_instances");
            Intrinsics.checkNotNullExpressionValue(var0, "parse(\"content://\" + AUT…\"/alarms_with_instances\")");
            ALARMS_WITH_INSTANCES_URI = var0;
         }

         private Companion() {
         }

         public final Uri getALARMS_WITH_INSTANCES_URI() {
            return ALARMS_WITH_INSTANCES_URI;
         }

         public final Uri getCONTENT_URI() {
            return CONTENT_URI;
         }
      }
   }

   @Metadata(
      d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00032\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"},
      d2 = {"Lcom/android/deskclock/provider/ClockContract$InstancesColumns;", "Lcom/android/deskclock/provider/ClockContract$AlarmSettingColumns;", "Landroid/provider/BaseColumns;", "Companion", "crossprocess_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public interface InstancesColumns extends AlarmSettingColumns, BaseColumns {
      String ALARM_ID = "alarm_id";
      String ALARM_STATE = "alarm_state";
      Companion Companion = ClockContract.InstancesColumns.Companion.$$INSTANCE;
      String DAILY_CONTENT = "daily_content";
      String DAILY_ICON = "daily_icon";
      String DAILY_TIME = "daily_time";
      String DAY = "day";
      int DISMISSED_STATE = 7;
      int FIRED_STATE = 5;
      int HIDE_NOTIFICATION_STATE = 2;
      int HIGH_NOTIFICATION_STATE = 3;
      String HOUR = "hour";
      int LOW_NOTIFICATION_STATE = 1;
      String MINUTES = "minutes";
      int MISSED_STATE = 6;
      String MONTH = "month";
      int PREDISMISSED_STATE = 8;
      int SILENT_STATE = 0;
      String SNOOZE_LENGTH = "snooze_length";
      int SNOOZE_STATE = 4;
      String TYPE = "type";
      String YEAR = "year";

      @Metadata(
         d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001e"},
         d2 = {"Lcom/android/deskclock/provider/ClockContract$InstancesColumns$Companion;", "", "()V", "ALARM_ID", "", "ALARM_STATE", "CONTENT_URI", "Landroid/net/Uri;", "getCONTENT_URI", "()Landroid/net/Uri;", "DAILY_CONTENT", "DAILY_ICON", "DAILY_TIME", "DAY", "DISMISSED_STATE", "", "FIRED_STATE", "HIDE_NOTIFICATION_STATE", "HIGH_NOTIFICATION_STATE", "HOUR", "LOW_NOTIFICATION_STATE", "MINUTES", "MISSED_STATE", "MONTH", "PREDISMISSED_STATE", "SILENT_STATE", "SNOOZE_LENGTH", "SNOOZE_STATE", "TYPE", "YEAR", "crossprocess_release"},
         k = 1,
         mv = {1, 6, 0},
         xi = 48
      )
      public static final class Companion {
         static final Companion $$INSTANCE = new Companion();
         public static final String ALARM_ID = "alarm_id";
         public static final String ALARM_STATE = "alarm_state";
         private static final Uri CONTENT_URI;
         public static final String DAILY_CONTENT = "daily_content";
         public static final String DAILY_ICON = "daily_icon";
         public static final String DAILY_TIME = "daily_time";
         public static final String DAY = "day";
         public static final int DISMISSED_STATE = 7;
         public static final int FIRED_STATE = 5;
         public static final int HIDE_NOTIFICATION_STATE = 2;
         public static final int HIGH_NOTIFICATION_STATE = 3;
         public static final String HOUR = "hour";
         public static final int LOW_NOTIFICATION_STATE = 1;
         public static final String MINUTES = "minutes";
         public static final int MISSED_STATE = 6;
         public static final String MONTH = "month";
         public static final int PREDISMISSED_STATE = 8;
         public static final int SILENT_STATE = 0;
         public static final String SNOOZE_LENGTH = "snooze_length";
         public static final int SNOOZE_STATE = 4;
         public static final String TYPE = "type";
         public static final String YEAR = "year";

         static {
            Uri var0 = Uri.parse("content://com.android.com.android.deskclock/instances");
            Intrinsics.checkNotNullExpressionValue(var0, "parse(\"content://$AUTHORITY/instances\")");
            CONTENT_URI = var0;
         }

         private Companion() {
         }

         public final Uri getCONTENT_URI() {
            return CONTENT_URI;
         }
      }
   }
}
