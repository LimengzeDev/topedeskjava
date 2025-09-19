package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
   public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new zab();
   private static Clock zae = DefaultClock.getInstance();
   private String mId;
   private final int versionCode;
   private String zaf;
   private String zag;
   private String zah;
   private Uri zai;
   private String zaj;
   private long zak;
   private String zal;
   private List<Scope> zam;
   private String zan;
   private String zao;
   private Set<Scope> zap = new HashSet();

   GoogleSignInAccount(int var1, String var2, String var3, String var4, String var5, Uri var6, String var7, long var8, String var10, List<Scope> var11, String var12, String var13) {
      this.versionCode = var1;
      this.mId = var2;
      this.zaf = var3;
      this.zag = var4;
      this.zah = var5;
      this.zai = var6;
      this.zaj = var7;
      this.zak = var8;
      this.zal = var10;
      this.zam = var11;
      this.zan = var12;
      this.zao = var13;
   }

   public static GoogleSignInAccount createDefault() {
      Account var0 = new Account("<<default account>>", "com.google");
      HashSet var1 = new HashSet();
      return zaa((String)null, (String)null, var0.name, (String)null, (String)null, (String)null, (Uri)null, 0L, var0.name, var1);
   }

   // $FF: synthetic method
   static final int zaa(Scope var0, Scope var1) {
      return var0.getScopeUri().compareTo(var1.getScopeUri());
   }

   public static GoogleSignInAccount zaa(String var0) throws JSONException {
      if (TextUtils.isEmpty(var0)) {
         return null;
      } else {
         JSONObject var5 = new JSONObject(var0);
         var0 = var5.optString("photoUrl", (String)null);
         Uri var8;
         if (!TextUtils.isEmpty(var0)) {
            var8 = Uri.parse(var0);
         } else {
            var8 = null;
         }

         long var3 = Long.parseLong(var5.getString("expirationTime"));
         HashSet var6 = new HashSet();
         JSONArray var7 = var5.getJSONArray("grantedScopes");
         int var2 = var7.length();

         for(int var1 = 0; var1 < var2; ++var1) {
            var6.add(new Scope(var7.getString(var1)));
         }

         GoogleSignInAccount var9 = zaa(var5.optString("id"), var5.optString("tokenId", (String)null), var5.optString("email", (String)null), var5.optString("displayName", (String)null), var5.optString("givenName", (String)null), var5.optString("familyName", (String)null), var8, var3, var5.getString("obfuscatedIdentifier"), var6);
         var9.zaj = var5.optString("serverAuthCode", (String)null);
         return var9;
      }
   }

   private static GoogleSignInAccount zaa(String var0, String var1, String var2, String var3, String var4, String var5, Uri var6, Long var7, String var8, Set<Scope> var9) {
      if (var7 == null) {
         var7 = zae.currentTimeMillis() / 1000L;
      }

      return new GoogleSignInAccount(3, var0, var1, var2, var3, var6, (String)null, var7, Preconditions.checkNotEmpty(var8), new ArrayList((Collection)Preconditions.checkNotNull(var9)), var4, var5);
   }

   private final JSONObject zad() {
      JSONObject var3 = new JSONObject();

      JSONException var10000;
      label110: {
         boolean var10001;
         try {
            if (this.getId() != null) {
               var3.put("id", this.getId());
            }
         } catch (JSONException var16) {
            var10000 = var16;
            var10001 = false;
            break label110;
         }

         try {
            if (this.getIdToken() != null) {
               var3.put("tokenId", this.getIdToken());
            }
         } catch (JSONException var15) {
            var10000 = var15;
            var10001 = false;
            break label110;
         }

         try {
            if (this.getEmail() != null) {
               var3.put("email", this.getEmail());
            }
         } catch (JSONException var14) {
            var10000 = var14;
            var10001 = false;
            break label110;
         }

         try {
            if (this.getDisplayName() != null) {
               var3.put("displayName", this.getDisplayName());
            }
         } catch (JSONException var13) {
            var10000 = var13;
            var10001 = false;
            break label110;
         }

         try {
            if (this.getGivenName() != null) {
               var3.put("givenName", this.getGivenName());
            }
         } catch (JSONException var12) {
            var10000 = var12;
            var10001 = false;
            break label110;
         }

         try {
            if (this.getFamilyName() != null) {
               var3.put("familyName", this.getFamilyName());
            }
         } catch (JSONException var11) {
            var10000 = var11;
            var10001 = false;
            break label110;
         }

         try {
            if (this.getPhotoUrl() != null) {
               var3.put("photoUrl", this.getPhotoUrl().toString());
            }
         } catch (JSONException var10) {
            var10000 = var10;
            var10001 = false;
            break label110;
         }

         try {
            if (this.getServerAuthCode() != null) {
               var3.put("serverAuthCode", this.getServerAuthCode());
            }
         } catch (JSONException var9) {
            var10000 = var9;
            var10001 = false;
            break label110;
         }

         int var2;
         JSONArray var4;
         Scope[] var18;
         try {
            var3.put("expirationTime", this.zak);
            var3.put("obfuscatedIdentifier", this.zal);
            var4 = new JSONArray();
            List var5 = this.zam;
            var18 = (Scope[])var5.toArray(new Scope[var5.size()]);
            Arrays.sort(var18, zaa.zaq);
            var2 = var18.length;
         } catch (JSONException var8) {
            var10000 = var8;
            var10001 = false;
            break label110;
         }

         for(int var1 = 0; var1 < var2; ++var1) {
            try {
               var4.put(var18[var1].getScopeUri());
            } catch (JSONException var7) {
               var10000 = var7;
               var10001 = false;
               break label110;
            }
         }

         try {
            var3.put("grantedScopes", var4);
            return var3;
         } catch (JSONException var6) {
            var10000 = var6;
            var10001 = false;
         }
      }

      JSONException var17 = var10000;
      throw new RuntimeException(var17);
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof GoogleSignInAccount)) {
         return false;
      } else {
         GoogleSignInAccount var2 = (GoogleSignInAccount)var1;
         return var2.zal.equals(this.zal) && var2.getRequestedScopes().equals(this.getRequestedScopes());
      }
   }

   public Account getAccount() {
      return this.zag == null ? null : new Account(this.zag, "com.google");
   }

   public String getDisplayName() {
      return this.zah;
   }

   public String getEmail() {
      return this.zag;
   }

   public String getFamilyName() {
      return this.zao;
   }

   public String getGivenName() {
      return this.zan;
   }

   public Set<Scope> getGrantedScopes() {
      return new HashSet(this.zam);
   }

   public String getId() {
      return this.mId;
   }

   public String getIdToken() {
      return this.zaf;
   }

   public Uri getPhotoUrl() {
      return this.zai;
   }

   public Set<Scope> getRequestedScopes() {
      HashSet var1 = new HashSet(this.zam);
      var1.addAll(this.zap);
      return var1;
   }

   public String getServerAuthCode() {
      return this.zaj;
   }

   public int hashCode() {
      return (this.zal.hashCode() + 527) * 31 + this.getRequestedScopes().hashCode();
   }

   public boolean isExpired() {
      return zae.currentTimeMillis() / 1000L >= this.zak - 300L;
   }

   public GoogleSignInAccount requestExtraScopes(Scope... var1) {
      if (var1 != null) {
         Collections.addAll(this.zap, var1);
      }

      return this;
   }

   public void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.versionCode);
      SafeParcelWriter.writeString(var1, 2, this.getId(), false);
      SafeParcelWriter.writeString(var1, 3, this.getIdToken(), false);
      SafeParcelWriter.writeString(var1, 4, this.getEmail(), false);
      SafeParcelWriter.writeString(var1, 5, this.getDisplayName(), false);
      SafeParcelWriter.writeParcelable(var1, 6, this.getPhotoUrl(), var2, false);
      SafeParcelWriter.writeString(var1, 7, this.getServerAuthCode(), false);
      SafeParcelWriter.writeLong(var1, 8, this.zak);
      SafeParcelWriter.writeString(var1, 9, this.zal, false);
      SafeParcelWriter.writeTypedList(var1, 10, this.zam, false);
      SafeParcelWriter.writeString(var1, 11, this.getGivenName(), false);
      SafeParcelWriter.writeString(var1, 12, this.getFamilyName(), false);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }

   public final String zab() {
      return this.zal;
   }

   public final String zac() {
      JSONObject var1 = this.zad();
      var1.remove("serverAuthCode");
      return var1.toString();
   }
}
