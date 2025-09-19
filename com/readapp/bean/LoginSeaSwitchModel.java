package com.readapp.bean;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\t\u0010\f\u001a\u00020\u0006HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0010H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u001b"},
   d2 = {"Lcom/readapp/bean/LoginSeaSwitchModel;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "functionCode", "", "switchStatus", "(Ljava/lang/String;Ljava/lang/String;)V", "getFunctionCode", "()Ljava/lang/String;", "getSwitchStatus", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "flags", "CREATOR", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class LoginSeaSwitchModel implements Parcelable {
   public static final CREATOR CREATOR = new CREATOR((DefaultConstructorMarker)null);
   private final String functionCode;
   private final String switchStatus;

   public LoginSeaSwitchModel() {
      this((String)null, (String)null, 3, (DefaultConstructorMarker)null);
   }

   public LoginSeaSwitchModel(Parcel var1) {
      Intrinsics.checkNotNullParameter(var1, "parcel");
      String var4 = var1.readString();
      String var3 = "";
      String var2 = var4;
      if (var4 == null) {
         var2 = "";
      }

      String var5 = var1.readString();
      if (var5 == null) {
         var5 = var3;
      }

      this(var2, var5);
   }

   public LoginSeaSwitchModel(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "functionCode");
      Intrinsics.checkNotNullParameter(var2, "switchStatus");
      super();
      this.functionCode = var1;
      this.switchStatus = var2;
   }

   // $FF: synthetic method
   public LoginSeaSwitchModel(String var1, String var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = "";
      }

      if ((var3 & 2) != 0) {
         var2 = "";
      }

      this(var1, var2);
   }

   // $FF: synthetic method
   public static LoginSeaSwitchModel copy$default(LoginSeaSwitchModel var0, String var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.functionCode;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.switchStatus;
      }

      return var0.copy(var1, var2);
   }

   public final String component1() {
      return this.functionCode;
   }

   public final String component2() {
      return this.switchStatus;
   }

   public final LoginSeaSwitchModel copy(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "functionCode");
      Intrinsics.checkNotNullParameter(var2, "switchStatus");
      return new LoginSeaSwitchModel(var1, var2);
   }

   public int describeContents() {
      return 0;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof LoginSeaSwitchModel)) {
         return false;
      } else {
         LoginSeaSwitchModel var2 = (LoginSeaSwitchModel)var1;
         if (!Intrinsics.areEqual(this.functionCode, var2.functionCode)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.switchStatus, var2.switchStatus);
         }
      }
   }

   public final String getFunctionCode() {
      return this.functionCode;
   }

   public final String getSwitchStatus() {
      return this.switchStatus;
   }

   public int hashCode() {
      return this.functionCode.hashCode() * 31 + this.switchStatus.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("LoginSeaSwitchModel(functionCode=");
      var1.append(this.functionCode);
      var1.append(", switchStatus=");
      var1.append(this.switchStatus);
      var1.append(')');
      return var1.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parcel");
      var1.writeString(this.functionCode);
      var1.writeString(this.switchStatus);
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"},
      d2 = {"Lcom/readapp/bean/LoginSeaSwitchModel$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/readapp/bean/LoginSeaSwitchModel;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/readapp/bean/LoginSeaSwitchModel;", "desktop_login_release"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class CREATOR implements Parcelable.Creator<LoginSeaSwitchModel> {
      private CREATOR() {
      }

      // $FF: synthetic method
      public CREATOR(DefaultConstructorMarker var1) {
         this();
      }

      public LoginSeaSwitchModel createFromParcel(Parcel var1) {
         Intrinsics.checkNotNullParameter(var1, "parcel");
         return new LoginSeaSwitchModel(var1);
      }

      public LoginSeaSwitchModel[] newArray(int var1) {
         return new LoginSeaSwitchModel[var1];
      }
   }
}
