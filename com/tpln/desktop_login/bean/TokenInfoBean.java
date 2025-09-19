package com.tpln.desktop_login.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.tope.db.tables.ApplicationEntity..ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b6\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 N2\u00020\u0001:\u0001NB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0081\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0014\u001a\u00020\b¢\u0006\u0002\u0010\u0015J\u000b\u00106\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010:\u001a\u00020\bHÆ\u0003J\t\u0010;\u001a\u00020\bHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010A\u001a\u00020\u000fHÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u009f\u0001\u0010C\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0014\u001a\u00020\bHÆ\u0001J\b\u0010D\u001a\u00020\bH\u0016J\u0013\u0010E\u001a\u00020F2\b\u0010G\u001a\u0004\u0018\u00010HHÖ\u0003J\t\u0010I\u001a\u00020\bHÖ\u0001J\t\u0010J\u001a\u00020\u0006HÖ\u0001J\u0018\u0010K\u001a\u00020L2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010M\u001a\u00020\bH\u0016R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0014\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0017\"\u0004\b%\u0010\u0019R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0017\"\u0004\b'\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010!\"\u0004\b-\u0010#R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0017\"\u0004\b/\u0010\u0019R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0017\"\u0004\b1\u0010\u0019R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0017\"\u0004\b3\u0010\u0019R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0017\"\u0004\b5\u0010\u0019¨\u0006O"},
   d2 = {"Lcom/tpln/desktop_login/bean/TokenInfoBean;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "expiresIn", "", "loginType", "", "loginId", "id", "accessToken", "expired", "accessTokenExpiration", "accessTokenExpiresIn", "", "scope", "tokenType", "refreshTokenExpiration", "refreshToken", "expirationTime", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getAccessToken", "()Ljava/lang/String;", "setAccessToken", "(Ljava/lang/String;)V", "getAccessTokenExpiration", "setAccessTokenExpiration", "getAccessTokenExpiresIn", "()J", "setAccessTokenExpiresIn", "(J)V", "getExpirationTime", "()I", "setExpirationTime", "(I)V", "getExpired", "setExpired", "getExpiresIn", "setExpiresIn", "getId", "setId", "getLoginId", "setLoginId", "getLoginType", "setLoginType", "getRefreshToken", "setRefreshToken", "getRefreshTokenExpiration", "setRefreshTokenExpiration", "getScope", "setScope", "getTokenType", "setTokenType", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "flags", "CREATOR", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class TokenInfoBean implements Parcelable {
   public static final CREATOR CREATOR = new CREATOR((DefaultConstructorMarker)null);
   private String accessToken;
   private String accessTokenExpiration;
   private long accessTokenExpiresIn;
   private int expirationTime;
   private String expired;
   private String expiresIn;
   private String id;
   private String loginId;
   private int loginType;
   private String refreshToken;
   private String refreshTokenExpiration;
   private String scope;
   private String tokenType;

   public TokenInfoBean(Parcel var1) {
      Intrinsics.checkNotNullParameter(var1, "parcel");
      this(var1.readString(), var1.readInt(), var1.readString(), var1.readString(), var1.readString(), var1.readString(), var1.readString(), var1.readLong(), var1.readString(), var1.readString(), var1.readString(), var1.readString(), var1.readInt());
   }

   public TokenInfoBean(String var1, int var2, String var3, String var4, String var5, String var6, String var7, long var8, String var10, String var11, String var12, String var13, int var14) {
      this.expiresIn = var1;
      this.loginType = var2;
      this.loginId = var3;
      this.id = var4;
      this.accessToken = var5;
      this.expired = var6;
      this.accessTokenExpiration = var7;
      this.accessTokenExpiresIn = var8;
      this.scope = var10;
      this.tokenType = var11;
      this.refreshTokenExpiration = var12;
      this.refreshToken = var13;
      this.expirationTime = var14;
   }

   // $FF: synthetic method
   public static TokenInfoBean copy$default(TokenInfoBean var0, String var1, int var2, String var3, String var4, String var5, String var6, String var7, long var8, String var10, String var11, String var12, String var13, int var14, int var15, Object var16) {
      if ((var15 & 1) != 0) {
         var1 = var0.expiresIn;
      }

      if ((var15 & 2) != 0) {
         var2 = var0.loginType;
      }

      if ((var15 & 4) != 0) {
         var3 = var0.loginId;
      }

      if ((var15 & 8) != 0) {
         var4 = var0.id;
      }

      if ((var15 & 16) != 0) {
         var5 = var0.accessToken;
      }

      if ((var15 & 32) != 0) {
         var6 = var0.expired;
      }

      if ((var15 & 64) != 0) {
         var7 = var0.accessTokenExpiration;
      }

      if ((var15 & 128) != 0) {
         var8 = var0.accessTokenExpiresIn;
      }

      if ((var15 & 256) != 0) {
         var10 = var0.scope;
      }

      if ((var15 & 512) != 0) {
         var11 = var0.tokenType;
      }

      if ((var15 & 1024) != 0) {
         var12 = var0.refreshTokenExpiration;
      }

      if ((var15 & 2048) != 0) {
         var13 = var0.refreshToken;
      }

      if ((var15 & 4096) != 0) {
         var14 = var0.expirationTime;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var10, var11, var12, var13, var14);
   }

   public final String component1() {
      return this.expiresIn;
   }

   public final String component10() {
      return this.tokenType;
   }

   public final String component11() {
      return this.refreshTokenExpiration;
   }

   public final String component12() {
      return this.refreshToken;
   }

   public final int component13() {
      return this.expirationTime;
   }

   public final int component2() {
      return this.loginType;
   }

   public final String component3() {
      return this.loginId;
   }

   public final String component4() {
      return this.id;
   }

   public final String component5() {
      return this.accessToken;
   }

   public final String component6() {
      return this.expired;
   }

   public final String component7() {
      return this.accessTokenExpiration;
   }

   public final long component8() {
      return this.accessTokenExpiresIn;
   }

   public final String component9() {
      return this.scope;
   }

   public final TokenInfoBean copy(String var1, int var2, String var3, String var4, String var5, String var6, String var7, long var8, String var10, String var11, String var12, String var13, int var14) {
      return new TokenInfoBean(var1, var2, var3, var4, var5, var6, var7, var8, var10, var11, var12, var13, var14);
   }

   public int describeContents() {
      return 0;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof TokenInfoBean)) {
         return false;
      } else {
         TokenInfoBean var2 = (TokenInfoBean)var1;
         if (!Intrinsics.areEqual(this.expiresIn, var2.expiresIn)) {
            return false;
         } else if (this.loginType != var2.loginType) {
            return false;
         } else if (!Intrinsics.areEqual(this.loginId, var2.loginId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.id, var2.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.accessToken, var2.accessToken)) {
            return false;
         } else if (!Intrinsics.areEqual(this.expired, var2.expired)) {
            return false;
         } else if (!Intrinsics.areEqual(this.accessTokenExpiration, var2.accessTokenExpiration)) {
            return false;
         } else if (this.accessTokenExpiresIn != var2.accessTokenExpiresIn) {
            return false;
         } else if (!Intrinsics.areEqual(this.scope, var2.scope)) {
            return false;
         } else if (!Intrinsics.areEqual(this.tokenType, var2.tokenType)) {
            return false;
         } else if (!Intrinsics.areEqual(this.refreshTokenExpiration, var2.refreshTokenExpiration)) {
            return false;
         } else if (!Intrinsics.areEqual(this.refreshToken, var2.refreshToken)) {
            return false;
         } else {
            return this.expirationTime == var2.expirationTime;
         }
      }
   }

   public final String getAccessToken() {
      return this.accessToken;
   }

   public final String getAccessTokenExpiration() {
      return this.accessTokenExpiration;
   }

   public final long getAccessTokenExpiresIn() {
      return this.accessTokenExpiresIn;
   }

   public final int getExpirationTime() {
      return this.expirationTime;
   }

   public final String getExpired() {
      return this.expired;
   }

   public final String getExpiresIn() {
      return this.expiresIn;
   }

   public final String getId() {
      return this.id;
   }

   public final String getLoginId() {
      return this.loginId;
   }

   public final int getLoginType() {
      return this.loginType;
   }

   public final String getRefreshToken() {
      return this.refreshToken;
   }

   public final String getRefreshTokenExpiration() {
      return this.refreshTokenExpiration;
   }

   public final String getScope() {
      return this.scope;
   }

   public final String getTokenType() {
      return this.tokenType;
   }

   public int hashCode() {
      String var13 = this.expiresIn;
      int var10 = 0;
      int var1;
      if (var13 == null) {
         var1 = 0;
      } else {
         var1 = var13.hashCode();
      }

      int var11 = this.loginType;
      var13 = this.loginId;
      int var2;
      if (var13 == null) {
         var2 = 0;
      } else {
         var2 = var13.hashCode();
      }

      var13 = this.id;
      int var3;
      if (var13 == null) {
         var3 = 0;
      } else {
         var3 = var13.hashCode();
      }

      var13 = this.accessToken;
      int var4;
      if (var13 == null) {
         var4 = 0;
      } else {
         var4 = var13.hashCode();
      }

      var13 = this.expired;
      int var5;
      if (var13 == null) {
         var5 = 0;
      } else {
         var5 = var13.hashCode();
      }

      var13 = this.accessTokenExpiration;
      int var6;
      if (var13 == null) {
         var6 = 0;
      } else {
         var6 = var13.hashCode();
      }

      int var12 = ExternalSyntheticBackport0.m(this.accessTokenExpiresIn);
      var13 = this.scope;
      int var7;
      if (var13 == null) {
         var7 = 0;
      } else {
         var7 = var13.hashCode();
      }

      var13 = this.tokenType;
      int var8;
      if (var13 == null) {
         var8 = 0;
      } else {
         var8 = var13.hashCode();
      }

      var13 = this.refreshTokenExpiration;
      int var9;
      if (var13 == null) {
         var9 = 0;
      } else {
         var9 = var13.hashCode();
      }

      var13 = this.refreshToken;
      if (var13 != null) {
         var10 = var13.hashCode();
      }

      return (((((((((((var1 * 31 + var11) * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var12) * 31 + var7) * 31 + var8) * 31 + var9) * 31 + var10) * 31 + this.expirationTime;
   }

   public final void setAccessToken(String var1) {
      this.accessToken = var1;
   }

   public final void setAccessTokenExpiration(String var1) {
      this.accessTokenExpiration = var1;
   }

   public final void setAccessTokenExpiresIn(long var1) {
      this.accessTokenExpiresIn = var1;
   }

   public final void setExpirationTime(int var1) {
      this.expirationTime = var1;
   }

   public final void setExpired(String var1) {
      this.expired = var1;
   }

   public final void setExpiresIn(String var1) {
      this.expiresIn = var1;
   }

   public final void setId(String var1) {
      this.id = var1;
   }

   public final void setLoginId(String var1) {
      this.loginId = var1;
   }

   public final void setLoginType(int var1) {
      this.loginType = var1;
   }

   public final void setRefreshToken(String var1) {
      this.refreshToken = var1;
   }

   public final void setRefreshTokenExpiration(String var1) {
      this.refreshTokenExpiration = var1;
   }

   public final void setScope(String var1) {
      this.scope = var1;
   }

   public final void setTokenType(String var1) {
      this.tokenType = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("TokenInfoBean(expiresIn=");
      var1.append(this.expiresIn);
      var1.append(", loginType=");
      var1.append(this.loginType);
      var1.append(", loginId=");
      var1.append(this.loginId);
      var1.append(", id=");
      var1.append(this.id);
      var1.append(", accessToken=");
      var1.append(this.accessToken);
      var1.append(", expired=");
      var1.append(this.expired);
      var1.append(", accessTokenExpiration=");
      var1.append(this.accessTokenExpiration);
      var1.append(", accessTokenExpiresIn=");
      var1.append(this.accessTokenExpiresIn);
      var1.append(", scope=");
      var1.append(this.scope);
      var1.append(", tokenType=");
      var1.append(this.tokenType);
      var1.append(", refreshTokenExpiration=");
      var1.append(this.refreshTokenExpiration);
      var1.append(", refreshToken=");
      var1.append(this.refreshToken);
      var1.append(", expirationTime=");
      var1.append(this.expirationTime);
      var1.append(')');
      return var1.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "parcel");
      var1.writeString(this.expiresIn);
      var1.writeInt(this.loginType);
      var1.writeString(this.loginId);
      var1.writeString(this.id);
      var1.writeString(this.accessToken);
      var1.writeString(this.expired);
      var1.writeString(this.accessTokenExpiration);
      var1.writeLong(this.accessTokenExpiresIn);
      var1.writeString(this.scope);
      var1.writeString(this.tokenType);
      var1.writeString(this.refreshTokenExpiration);
      var1.writeString(this.refreshToken);
      var1.writeInt(this.expirationTime);
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"},
      d2 = {"Lcom/tpln/desktop_login/bean/TokenInfoBean$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/tpln/desktop_login/bean/TokenInfoBean;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/tpln/desktop_login/bean/TokenInfoBean;", "desktop_login_release"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class CREATOR implements Parcelable.Creator<TokenInfoBean> {
      private CREATOR() {
      }

      // $FF: synthetic method
      public CREATOR(DefaultConstructorMarker var1) {
         this();
      }

      public TokenInfoBean createFromParcel(Parcel var1) {
         Intrinsics.checkNotNullParameter(var1, "parcel");
         return new TokenInfoBean(var1);
      }

      public TokenInfoBean[] newArray(int var1) {
         return new TokenInfoBean[var1];
      }
   }
}
