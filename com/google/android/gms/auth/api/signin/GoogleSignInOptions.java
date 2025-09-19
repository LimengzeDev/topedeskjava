package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.auth.api.signin.internal.HashAccumulator;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class GoogleSignInOptions extends AbstractSafeParcelable implements Api.ApiOptions.Optional, ReflectedParcelable {
   public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;
   public static final GoogleSignInOptions DEFAULT_GAMES_SIGN_IN;
   public static final GoogleSignInOptions DEFAULT_SIGN_IN;
   private static Comparator<Scope> zaaf;
   public static final Scope zar = new Scope("profile");
   public static final Scope zas = new Scope("email");
   public static final Scope zat = new Scope("openid");
   public static final Scope zau;
   public static final Scope zav;
   private final int versionCode;
   private final boolean zaaa;
   private String zaab;
   private String zaac;
   private ArrayList<GoogleSignInOptionsExtensionParcelable> zaad;
   private Map<Integer, GoogleSignInOptionsExtensionParcelable> zaae;
   private final ArrayList<Scope> zaw;
   private Account zax;
   private boolean zay;
   private final boolean zaz;

   static {
      Scope var0 = new Scope("https://www.googleapis.com/auth/games_lite");
      zau = var0;
      zav = new Scope("https://www.googleapis.com/auth/games");
      DEFAULT_SIGN_IN = (new Builder()).requestId().requestProfile().build();
      DEFAULT_GAMES_SIGN_IN = (new Builder()).requestScopes(var0).build();
      CREATOR = new zad();
      zaaf = new zac();
   }

   GoogleSignInOptions(int var1, ArrayList<Scope> var2, Account var3, boolean var4, boolean var5, boolean var6, String var7, String var8, ArrayList<GoogleSignInOptionsExtensionParcelable> var9) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, zaa((List)var9));
   }

   private GoogleSignInOptions(int var1, ArrayList<Scope> var2, Account var3, boolean var4, boolean var5, boolean var6, String var7, String var8, Map<Integer, GoogleSignInOptionsExtensionParcelable> var9) {
      this.versionCode = var1;
      this.zaw = var2;
      this.zax = var3;
      this.zay = var4;
      this.zaz = var5;
      this.zaaa = var6;
      this.zaab = var7;
      this.zaac = var8;
      this.zaad = new ArrayList(var9.values());
      this.zaae = var9;
   }

   // $FF: synthetic method
   GoogleSignInOptions(int var1, ArrayList var2, Account var3, boolean var4, boolean var5, boolean var6, String var7, String var8, Map var9, zac var10) {
      this(3, var2, var3, var4, var5, var6, var7, var8, (Map)var9);
   }

   private static Map<Integer, GoogleSignInOptionsExtensionParcelable> zaa(List<GoogleSignInOptionsExtensionParcelable> var0) {
      HashMap var1 = new HashMap();
      if (var0 == null) {
         return var1;
      } else {
         Iterator var2 = var0.iterator();

         while(var2.hasNext()) {
            GoogleSignInOptionsExtensionParcelable var3 = (GoogleSignInOptionsExtensionParcelable)var2.next();
            var1.put(var3.getType(), var3);
         }

         return var1;
      }
   }

   public static GoogleSignInOptions zab(String var0) throws JSONException {
      if (TextUtils.isEmpty(var0)) {
         return null;
      } else {
         JSONObject var3 = new JSONObject(var0);
         HashSet var4 = new HashSet();
         JSONArray var5 = var3.getJSONArray("scopes");
         int var2 = var5.length();

         for(int var1 = 0; var1 < var2; ++var1) {
            var4.add(new Scope(var5.getString(var1)));
         }

         var0 = var3.optString("accountName", (String)null);
         Account var6;
         if (!TextUtils.isEmpty(var0)) {
            var6 = new Account(var0, "com.google");
         } else {
            var6 = null;
         }

         return new GoogleSignInOptions(3, new ArrayList(var4), var6, var3.getBoolean("idTokenRequested"), var3.getBoolean("serverAuthRequested"), var3.getBoolean("forceCodeForRefreshToken"), var3.optString("serverClientId", (String)null), var3.optString("hostedDomain", (String)null), new HashMap());
      }
   }

   private final JSONObject zad() {
      JSONObject var3 = new JSONObject();

      JSONException var10000;
      label71: {
         int var2;
         JSONArray var4;
         ArrayList var5;
         boolean var10001;
         try {
            var4 = new JSONArray();
            Collections.sort(this.zaw, zaaf);
            var5 = this.zaw;
            ArrayList var6 = (ArrayList)var5;
            var2 = var5.size();
         } catch (JSONException var13) {
            var10000 = var13;
            var10001 = false;
            break label71;
         }

         int var1 = 0;

         while(var1 < var2) {
            Object var16;
            try {
               var16 = var5.get(var1);
            } catch (JSONException var12) {
               var10000 = var12;
               var10001 = false;
               break label71;
            }

            ++var1;

            try {
               var4.put(((Scope)var16).getScopeUri());
            } catch (JSONException var11) {
               var10000 = var11;
               var10001 = false;
               break label71;
            }
         }

         Account var15;
         try {
            var3.put("scopes", var4);
            var15 = this.zax;
         } catch (JSONException var10) {
            var10000 = var10;
            var10001 = false;
            break label71;
         }

         if (var15 != null) {
            try {
               var3.put("accountName", var15.name);
            } catch (JSONException var9) {
               var10000 = var9;
               var10001 = false;
               break label71;
            }
         }

         try {
            var3.put("idTokenRequested", this.zay);
            var3.put("forceCodeForRefreshToken", this.zaaa);
            var3.put("serverAuthRequested", this.zaz);
            if (!TextUtils.isEmpty(this.zaab)) {
               var3.put("serverClientId", this.zaab);
            }
         } catch (JSONException var8) {
            var10000 = var8;
            var10001 = false;
            break label71;
         }

         try {
            if (!TextUtils.isEmpty(this.zaac)) {
               var3.put("hostedDomain", this.zaac);
            }

            return var3;
         } catch (JSONException var7) {
            var10000 = var7;
            var10001 = false;
         }
      }

      JSONException var14 = var10000;
      throw new RuntimeException(var14);
   }

   public boolean equals(Object var1) {
      if (var1 == null) {
         return false;
      } else {
         boolean var10001;
         GoogleSignInOptions var4;
         try {
            var4 = (GoogleSignInOptions)var1;
            if (this.zaad.size() > 0 || var4.zaad.size() > 0) {
               return false;
            }
         } catch (ClassCastException var12) {
            var10001 = false;
            return false;
         }

         try {
            if (this.zaw.size() != var4.getScopes().size() || !this.zaw.containsAll(var4.getScopes())) {
               return false;
            }
         } catch (ClassCastException var11) {
            var10001 = false;
            return false;
         }

         Account var13;
         try {
            var13 = this.zax;
         } catch (ClassCastException var10) {
            var10001 = false;
            return false;
         }

         if (var13 == null) {
            try {
               if (var4.getAccount() != null) {
                  return false;
               }
            } catch (ClassCastException var9) {
               var10001 = false;
               return false;
            }
         } else {
            try {
               if (!var13.equals(var4.getAccount())) {
                  return false;
               }
            } catch (ClassCastException var8) {
               var10001 = false;
               return false;
            }
         }

         label73: {
            try {
               if (TextUtils.isEmpty(this.zaab)) {
                  if (!TextUtils.isEmpty(var4.getServerClientId())) {
                     return false;
                  }
                  break label73;
               }
            } catch (ClassCastException var7) {
               var10001 = false;
               return false;
            }

            try {
               if (!this.zaab.equals(var4.getServerClientId())) {
                  return false;
               }
            } catch (ClassCastException var6) {
               var10001 = false;
               return false;
            }
         }

         boolean var2;
         boolean var3;
         try {
            if (this.zaaa != var4.isForceCodeForRefreshToken() || this.zay != var4.isIdTokenRequested()) {
               return false;
            }

            var3 = this.zaz;
            var2 = var4.isServerAuthCodeRequested();
         } catch (ClassCastException var5) {
            var10001 = false;
            return false;
         }

         if (var3 == var2) {
            return true;
         } else {
            return false;
         }
      }
   }

   public Account getAccount() {
      return this.zax;
   }

   public ArrayList<GoogleSignInOptionsExtensionParcelable> getExtensions() {
      return this.zaad;
   }

   public Scope[] getScopeArray() {
      ArrayList var1 = this.zaw;
      return (Scope[])var1.toArray(new Scope[var1.size()]);
   }

   public ArrayList<Scope> getScopes() {
      return new ArrayList(this.zaw);
   }

   public String getServerClientId() {
      return this.zaab;
   }

   public int hashCode() {
      ArrayList var3 = new ArrayList();
      ArrayList var4 = this.zaw;
      ArrayList var5 = (ArrayList)var4;
      int var2 = var4.size();
      int var1 = 0;

      while(var1 < var2) {
         Object var6 = var4.get(var1);
         ++var1;
         var3.add(((Scope)var6).getScopeUri());
      }

      Collections.sort(var3);
      return (new HashAccumulator()).addObject(var3).addObject(this.zax).addObject(this.zaab).zaa(this.zaaa).zaa(this.zay).zaa(this.zaz).hash();
   }

   public boolean isForceCodeForRefreshToken() {
      return this.zaaa;
   }

   public boolean isIdTokenRequested() {
      return this.zay;
   }

   public boolean isServerAuthCodeRequested() {
      return this.zaz;
   }

   public void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.versionCode);
      SafeParcelWriter.writeTypedList(var1, 2, this.getScopes(), false);
      SafeParcelWriter.writeParcelable(var1, 3, this.getAccount(), var2, false);
      SafeParcelWriter.writeBoolean(var1, 4, this.isIdTokenRequested());
      SafeParcelWriter.writeBoolean(var1, 5, this.isServerAuthCodeRequested());
      SafeParcelWriter.writeBoolean(var1, 6, this.isForceCodeForRefreshToken());
      SafeParcelWriter.writeString(var1, 7, this.getServerClientId(), false);
      SafeParcelWriter.writeString(var1, 8, this.zaac, false);
      SafeParcelWriter.writeTypedList(var1, 9, this.getExtensions(), false);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }

   public final String zae() {
      return this.zad().toString();
   }

   public static final class Builder {
      private Set<Scope> mScopes = new HashSet();
      private boolean zaaa;
      private String zaab;
      private String zaac;
      private Map<Integer, GoogleSignInOptionsExtensionParcelable> zaag = new HashMap();
      private Account zax;
      private boolean zay;
      private boolean zaz;

      public Builder() {
      }

      public Builder(GoogleSignInOptions var1) {
         Preconditions.checkNotNull(var1);
         this.mScopes = new HashSet(var1.zaw);
         this.zaz = var1.zaz;
         this.zaaa = var1.zaaa;
         this.zay = var1.zay;
         this.zaab = var1.zaab;
         this.zax = var1.zax;
         this.zaac = var1.zaac;
         this.zaag = GoogleSignInOptions.zaa((List)var1.zaad);
      }

      private final String zac(String var1) {
         Preconditions.checkNotEmpty(var1);
         String var3 = this.zaab;
         boolean var2;
         if (var3 != null && !var3.equals(var1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         Preconditions.checkArgument(var2, "two different server client ids provided");
         return var1;
      }

      public final Builder addExtension(GoogleSignInOptionsExtension var1) {
         if (!this.zaag.containsKey(var1.getExtensionType())) {
            if (var1.getImpliedScopes() != null) {
               this.mScopes.addAll(var1.getImpliedScopes());
            }

            this.zaag.put(var1.getExtensionType(), new GoogleSignInOptionsExtensionParcelable(var1));
            return this;
         } else {
            throw new IllegalStateException("Only one extension per type may be added");
         }
      }

      public final GoogleSignInOptions build() {
         if (this.mScopes.contains(GoogleSignInOptions.zav) && this.mScopes.contains(GoogleSignInOptions.zau)) {
            this.mScopes.remove(GoogleSignInOptions.zau);
         }

         if (this.zay && (this.zax == null || !this.mScopes.isEmpty())) {
            this.requestId();
         }

         return new GoogleSignInOptions(3, new ArrayList(this.mScopes), this.zax, this.zay, this.zaz, this.zaaa, this.zaab, this.zaac, this.zaag, (zac)null);
      }

      public final Builder requestEmail() {
         this.mScopes.add(GoogleSignInOptions.zas);
         return this;
      }

      public final Builder requestId() {
         this.mScopes.add(GoogleSignInOptions.zat);
         return this;
      }

      public final Builder requestIdToken(String var1) {
         this.zay = true;
         this.zaab = this.zac(var1);
         return this;
      }

      public final Builder requestProfile() {
         this.mScopes.add(GoogleSignInOptions.zar);
         return this;
      }

      public final Builder requestScopes(Scope var1, Scope... var2) {
         this.mScopes.add(var1);
         this.mScopes.addAll(Arrays.asList(var2));
         return this;
      }

      public final Builder requestServerAuthCode(String var1) {
         return this.requestServerAuthCode(var1, false);
      }

      public final Builder requestServerAuthCode(String var1, boolean var2) {
         this.zaz = true;
         this.zaab = this.zac(var1);
         this.zaaa = var2;
         return this;
      }

      public final Builder setAccountName(String var1) {
         this.zax = new Account(Preconditions.checkNotEmpty(var1), "com.google");
         return this;
      }

      public final Builder setHostedDomain(String var1) {
         this.zaac = Preconditions.checkNotEmpty(var1);
         return this;
      }
   }
}
