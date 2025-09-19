package com.tpln.desktop_login.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001c2\u00020\u00012\u00020\u0002:\u0001\u001cB\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B%\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\nJ\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0012H\u0016R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u001d"},
   d2 = {"Lcom/tpln/desktop_login/bean/NetWorkWhiteInfo;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "domainWhiteList", "", "", "ipWhiteList", "(Ljava/util/List;Ljava/util/List;)V", "getDomainWhiteList", "()Ljava/util/List;", "getIpWhiteList", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "flags", "CREATOR", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class NetWorkWhiteInfo implements Serializable, Parcelable {
   public static final CREATOR CREATOR = new CREATOR((DefaultConstructorMarker)null);
   private final List<String> domainWhiteList;
   private final List<String> ipWhiteList;

   public NetWorkWhiteInfo(Parcel var1) {
      Intrinsics.checkNotNullParameter(var1, "parcel");
      this((List)var1.createStringArrayList(), (List)var1.createStringArrayList());
   }

   public NetWorkWhiteInfo(List<String> var1, List<String> var2) {
      this.domainWhiteList = var1;
      this.ipWhiteList = var2;
   }

   // $FF: synthetic method
   public static NetWorkWhiteInfo copy$default(NetWorkWhiteInfo var0, List var1, List var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.domainWhiteList;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.ipWhiteList;
      }

      return var0.copy(var1, var2);
   }

   public final List<String> component1() {
      return this.domainWhiteList;
   }

   public final List<String> component2() {
      return this.ipWhiteList;
   }

   public final NetWorkWhiteInfo copy(List<String> var1, List<String> var2) {
      return new NetWorkWhiteInfo(var1, var2);
   }

   public int describeContents() {
      return 0;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof NetWorkWhiteInfo)) {
         return false;
      } else {
         NetWorkWhiteInfo var2 = (NetWorkWhiteInfo)var1;
         if (!Intrinsics.areEqual(this.domainWhiteList, var2.domainWhiteList)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.ipWhiteList, var2.ipWhiteList);
         }
      }
   }

   public final List<String> getDomainWhiteList() {
      return this.domainWhiteList;
   }

   public final List<String> getIpWhiteList() {
      return this.ipWhiteList;
   }

   public int hashCode() {
      List var3 = this.domainWhiteList;
      int var2 = 0;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      var3 = this.ipWhiteList;
      if (var3 != null) {
         var2 = var3.hashCode();
      }

      return var1 * 31 + var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("NetWorkWhiteInfo(domainWhiteList=");
      var1.append(this.domainWhiteList);
      var1.append(", ipWhiteList=");
      var1.append(this.ipWhiteList);
      var1.append(')');
      return var1.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parcel");
      var1.writeStringList(this.domainWhiteList);
      var1.writeStringList(this.ipWhiteList);
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"},
      d2 = {"Lcom/tpln/desktop_login/bean/NetWorkWhiteInfo$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/tpln/desktop_login/bean/NetWorkWhiteInfo;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/tpln/desktop_login/bean/NetWorkWhiteInfo;", "desktop_login_release"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class CREATOR implements Parcelable.Creator<NetWorkWhiteInfo> {
      private CREATOR() {
      }

      // $FF: synthetic method
      public CREATOR(DefaultConstructorMarker var1) {
         this();
      }

      public NetWorkWhiteInfo createFromParcel(Parcel var1) {
         Intrinsics.checkNotNullParameter(var1, "parcel");
         return new NetWorkWhiteInfo(var1);
      }

      public NetWorkWhiteInfo[] newArray(int var1) {
         return new NetWorkWhiteInfo[var1];
      }
   }
}
