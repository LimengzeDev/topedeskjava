package com.tpln.desktop_login.bean;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001d\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u000b\u0010\f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0010H\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u001b"},
   d2 = {"Lcom/tpln/desktop_login/bean/RegionalVersionBean;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "regionalVersion", "", "regionalName", "(Ljava/lang/String;Ljava/lang/String;)V", "getRegionalName", "()Ljava/lang/String;", "getRegionalVersion", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "flags", "CREATOR", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class RegionalVersionBean implements Parcelable {
   public static final CREATOR CREATOR = new CREATOR((DefaultConstructorMarker)null);
   private final String regionalName;
   private final String regionalVersion;

   public RegionalVersionBean() {
      this((String)null, (String)null, 3, (DefaultConstructorMarker)null);
   }

   public RegionalVersionBean(Parcel var1) {
      Intrinsics.checkNotNullParameter(var1, "parcel");
      this(var1.readString(), var1.readString());
   }

   public RegionalVersionBean(String var1, String var2) {
      this.regionalVersion = var1;
      this.regionalName = var2;
   }

   // $FF: synthetic method
   public RegionalVersionBean(String var1, String var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = null;
      }

      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   // $FF: synthetic method
   public static RegionalVersionBean copy$default(RegionalVersionBean var0, String var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.regionalVersion;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.regionalName;
      }

      return var0.copy(var1, var2);
   }

   public final String component1() {
      return this.regionalVersion;
   }

   public final String component2() {
      return this.regionalName;
   }

   public final RegionalVersionBean copy(String var1, String var2) {
      return new RegionalVersionBean(var1, var2);
   }

   public int describeContents() {
      return 0;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof RegionalVersionBean)) {
         return false;
      } else {
         RegionalVersionBean var2 = (RegionalVersionBean)var1;
         if (!Intrinsics.areEqual(this.regionalVersion, var2.regionalVersion)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.regionalName, var2.regionalName);
         }
      }
   }

   public final String getRegionalName() {
      return this.regionalName;
   }

   public final String getRegionalVersion() {
      return this.regionalVersion;
   }

   public int hashCode() {
      String var3 = this.regionalVersion;
      int var2 = 0;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      var3 = this.regionalName;
      if (var3 != null) {
         var2 = var3.hashCode();
      }

      return var1 * 31 + var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("RegionalVersionBean(regionalVersion=");
      var1.append(this.regionalVersion);
      var1.append(", regionalName=");
      var1.append(this.regionalName);
      var1.append(')');
      return var1.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parcel");
      var1.writeString(this.regionalVersion);
      var1.writeString(this.regionalName);
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"},
      d2 = {"Lcom/tpln/desktop_login/bean/RegionalVersionBean$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/tpln/desktop_login/bean/RegionalVersionBean;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/tpln/desktop_login/bean/RegionalVersionBean;", "desktop_login_release"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class CREATOR implements Parcelable.Creator<RegionalVersionBean> {
      private CREATOR() {
      }

      // $FF: synthetic method
      public CREATOR(DefaultConstructorMarker var1) {
         this();
      }

      public RegionalVersionBean createFromParcel(Parcel var1) {
         Intrinsics.checkNotNullParameter(var1, "parcel");
         return new RegionalVersionBean(var1);
      }

      public RegionalVersionBean[] newArray(int var1) {
         return new RegionalVersionBean[var1];
      }
   }
}
