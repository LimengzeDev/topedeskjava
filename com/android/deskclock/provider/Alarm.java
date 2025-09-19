package com.android.deskclock.provider;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.Settings.System;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001$B\u001b\b\u0017\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0002\u0010\u0006B\u000f\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u001b\u001a\u00020\u0004H\u0016J\u0013\u0010\u001c\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0096\u0002J\b\u0010\u001f\u001a\u00020\u0004H\u0016J\b\u0010 \u001a\u00020\rH\u0016J\u0018\u0010!\u001a\u00020\"2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0004H\u0016R\u0014\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006%"},
   d2 = {"Lcom/android/deskclock/provider/Alarm;", "Landroid/os/Parcelable;", "Lcom/android/deskclock/provider/ClockContract$AlarmsColumns;", "hour", "", "minutes", "(II)V", "p", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "alert", "Landroid/net/Uri;", "dailyContent", "", "dailyIcon", "dailyTime", "daysOfWeek", "Lcom/android/deskclock/provider/Weekdays;", "deleteAfterUse", "", "enabled", "id", "", "label", "snoozeLength", "type", "vibrate", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "flags", "Companion", "crossprocess_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class Alarm implements Parcelable, ClockContract.AlarmsColumns {
   public static final Parcelable.Creator<Alarm> CREATOR = (Parcelable.Creator)(new Parcelable.Creator<Alarm>() {
      public Alarm createFromParcel(Parcel var1) {
         Intrinsics.checkNotNullParameter(var1, "p");
         return new Alarm(var1);
      }

      public Alarm[] newArray(int var1) {
         return new Alarm[var1];
      }
   });
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final long INVALID_ID = -1L;
   public static final int TYPE_DAILY = 3;
   public static final int TYPE_DAILY_PLAN = 4;
   public static final int TYPE_END = 2;
   public static final int TYPE_START = 1;
   public Uri alert;
   public String dailyContent;
   public String dailyIcon;
   public String dailyTime;
   public Weekdays daysOfWeek;
   public boolean deleteAfterUse;
   public boolean enabled;
   public int hour;
   public long id;
   public String label;
   public int minutes;
   public int snoozeLength;
   public int type;
   public boolean vibrate;

   public Alarm() {
      this(0, 0, 3, (DefaultConstructorMarker)null);
   }

   public Alarm(int var1) {
      this(var1, 0, 2, (DefaultConstructorMarker)null);
   }

   public Alarm(int var1, int var2) {
      this.id = -1L;
      this.enabled = false;
      this.hour = var1;
      this.minutes = var2;
      this.daysOfWeek = Weekdays.NONE;
      this.vibrate = true;
      this.label = "";
      this.alert = System.DEFAULT_ALARM_ALERT_URI;
      this.deleteAfterUse = false;
      this.type = 0;
      this.snoozeLength = 0;
      this.dailyTime = "";
      this.dailyContent = "";
      this.dailyIcon = "";
   }

   // $FF: synthetic method
   public Alarm(int var1, int var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = 0;
      }

      if ((var3 & 2) != 0) {
         var2 = 0;
      }

      this(var1, var2);
   }

   public Alarm(Parcel var1) {
      Intrinsics.checkNotNullParameter(var1, "p");
      super();
      this.id = var1.readLong();
      int var2 = var1.readInt();
      boolean var4 = false;
      boolean var3;
      if (var2 == 1) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.enabled = var3;
      this.hour = var1.readInt();
      this.minutes = var1.readInt();
      this.daysOfWeek = Weekdays.Companion.fromBits(var1.readInt());
      if (var1.readInt() == 1) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.vibrate = var3;
      this.label = var1.readString();
      this.alert = (Uri)var1.readParcelable((ClassLoader)null);
      var3 = var4;
      if (var1.readInt() == 1) {
         var3 = true;
      }

      this.deleteAfterUse = var3;
      this.type = var1.readInt();
      this.snoozeLength = var1.readInt();
      this.dailyTime = var1.readString();
      this.dailyContent = var1.readString();
      this.dailyIcon = var1.readString();
   }

   public int describeContents() {
      return 0;
   }

   public boolean equals(Object var1) {
      boolean var3 = var1 instanceof Alarm;
      boolean var2 = false;
      if (!var3) {
         return false;
      } else {
         if (this.id == ((Alarm)var1).id) {
            var2 = true;
         }

         return var2;
      }
   }

   public int hashCode() {
      return Long.valueOf(this.id).hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Alarm(id=");
      var1.append(this.id);
      var1.append(", enabled=");
      var1.append(this.enabled);
      var1.append(", hour=");
      var1.append(this.hour);
      var1.append(", minutes=");
      var1.append(this.minutes);
      var1.append(", daysOfWeek=");
      var1.append(this.daysOfWeek);
      var1.append(", vibrate=");
      var1.append(this.vibrate);
      var1.append(", label=");
      var1.append(this.label);
      var1.append(", alert=");
      var1.append(this.alert);
      var1.append(", deleteAfterUse=");
      var1.append(this.deleteAfterUse);
      var1.append(", type=");
      var1.append(this.type);
      var1.append(", snoozeLength=");
      var1.append(this.snoozeLength);
      var1.append(", dailyTime=");
      var1.append(this.dailyTime);
      var1.append(", dailyContent=");
      var1.append(this.dailyContent);
      var1.append(", dailyIcon=");
      var1.append(this.dailyIcon);
      var1.append(')');
      return var1.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "p");
      var1.writeLong(this.id);
      var1.writeInt(this.enabled);
      var1.writeInt(this.hour);
      var1.writeInt(this.minutes);
      var1.writeInt(this.daysOfWeek.getBits());
      var1.writeInt(this.vibrate);
      var1.writeString(this.label);
      var1.writeParcelable((Parcelable)this.alert, var2);
      var1.writeInt(this.deleteAfterUse);
      var1.writeInt(this.type);
      var1.writeInt(this.snoozeLength);
      var1.writeString(this.dailyTime);
      var1.writeString(this.dailyContent);
      var1.writeString(this.dailyIcon);
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u00020\t8\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\t8\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\t8\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u00020\t8\u0006X\u0087D¢\u0006\u0002\n\u0000¨\u0006\r"},
      d2 = {"Lcom/android/deskclock/provider/Alarm$Companion;", "", "()V", "CREATOR", "Landroid/os/Parcelable$Creator;", "Lcom/android/deskclock/provider/Alarm;", "INVALID_ID", "", "TYPE_DAILY", "", "TYPE_DAILY_PLAN", "TYPE_END", "TYPE_START", "crossprocess_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
