package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.view.View;
import androidx.collection.ArraySet;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.signin.SignInOptions;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

public final class ClientSettings {
   public static final String KEY_CLIENT_SESSION_ID = "com.google.android.gms.common.internal.ClientSettings.sessionId";
   private final Set<Scope> zabr;
   private final int zabt;
   private final View zabu;
   private final String zabv;
   private final String zabw;
   private final boolean zaby;
   private final Set<Scope> zaob;
   private final Map<Api<?>, OptionalApiSettings> zaoc;
   private final SignInOptions zaod;
   private Integer zaoe;
   private final Account zax;

   public ClientSettings(Account var1, Set<Scope> var2, Map<Api<?>, OptionalApiSettings> var3, int var4, View var5, String var6, String var7, SignInOptions var8) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, false);
   }

   public ClientSettings(Account var1, Set<Scope> var2, Map<Api<?>, OptionalApiSettings> var3, int var4, View var5, String var6, String var7, SignInOptions var8, boolean var9) {
      this.zax = var1;
      if (var2 == null) {
         var2 = Collections.EMPTY_SET;
      } else {
         var2 = Collections.unmodifiableSet(var2);
      }

      this.zabr = var2;
      Map var10 = var3;
      if (var3 == null) {
         var10 = Collections.EMPTY_MAP;
      }

      this.zaoc = var10;
      this.zabu = var5;
      this.zabt = var4;
      this.zabv = var6;
      this.zabw = var7;
      this.zaod = var8;
      this.zaby = var9;
      HashSet var12 = new HashSet(var2);
      Iterator var11 = var10.values().iterator();

      while(var11.hasNext()) {
         var12.addAll(((OptionalApiSettings)var11.next()).mScopes);
      }

      this.zaob = Collections.unmodifiableSet(var12);
   }

   public static ClientSettings createDefault(Context var0) {
      return (new GoogleApiClient.Builder(var0)).buildClientSettings();
   }

   @Nullable
   public final Account getAccount() {
      return this.zax;
   }

   @Deprecated
   @Nullable
   public final String getAccountName() {
      Account var1 = this.zax;
      return var1 != null ? var1.name : null;
   }

   public final Account getAccountOrDefault() {
      Account var1 = this.zax;
      return var1 != null ? var1 : new Account("<<default account>>", "com.google");
   }

   public final Set<Scope> getAllRequestedScopes() {
      return this.zaob;
   }

   public final Set<Scope> getApplicableScopes(Api<?> var1) {
      OptionalApiSettings var2 = (OptionalApiSettings)this.zaoc.get(var1);
      if (var2 != null && !var2.mScopes.isEmpty()) {
         HashSet var3 = new HashSet(this.zabr);
         var3.addAll(var2.mScopes);
         return var3;
      } else {
         return this.zabr;
      }
   }

   @Nullable
   public final Integer getClientSessionId() {
      return this.zaoe;
   }

   public final int getGravityForPopups() {
      return this.zabt;
   }

   public final Map<Api<?>, OptionalApiSettings> getOptionalApiSettings() {
      return this.zaoc;
   }

   @Nullable
   public final String getRealClientClassName() {
      return this.zabw;
   }

   @Nullable
   public final String getRealClientPackageName() {
      return this.zabv;
   }

   public final Set<Scope> getRequiredScopes() {
      return this.zabr;
   }

   @Nullable
   public final SignInOptions getSignInOptions() {
      return this.zaod;
   }

   @Nullable
   public final View getViewForPopups() {
      return this.zabu;
   }

   public final boolean isSignInClientDisconnectFixEnabled() {
      return this.zaby;
   }

   public final void setClientSessionId(Integer var1) {
      this.zaoe = var1;
   }

   public static final class Builder {
      private int zabt = 0;
      private View zabu;
      private String zabv;
      private String zabw;
      private boolean zaby;
      private Map<Api<?>, OptionalApiSettings> zaoc;
      private SignInOptions zaod;
      private ArraySet<Scope> zaof;
      private Account zax;

      public Builder() {
         this.zaod = SignInOptions.DEFAULT;
      }

      public final Builder addAllRequiredScopes(Collection<Scope> var1) {
         if (this.zaof == null) {
            this.zaof = new ArraySet();
         }

         this.zaof.addAll(var1);
         return this;
      }

      public final Builder addRequiredScope(Scope var1) {
         if (this.zaof == null) {
            this.zaof = new ArraySet();
         }

         this.zaof.add(var1);
         return this;
      }

      public final ClientSettings build() {
         return new ClientSettings(this.zax, this.zaof, this.zaoc, this.zabt, this.zabu, this.zabv, this.zabw, this.zaod, this.zaby);
      }

      public final Builder enableSignInClientDisconnectFix() {
         this.zaby = true;
         return this;
      }

      public final Builder setAccount(Account var1) {
         this.zax = var1;
         return this;
      }

      public final Builder setGravityForPopups(int var1) {
         this.zabt = var1;
         return this;
      }

      public final Builder setOptionalApiSettingsMap(Map<Api<?>, OptionalApiSettings> var1) {
         this.zaoc = var1;
         return this;
      }

      public final Builder setRealClientClassName(String var1) {
         this.zabw = var1;
         return this;
      }

      public final Builder setRealClientPackageName(String var1) {
         this.zabv = var1;
         return this;
      }

      public final Builder setSignInOptions(SignInOptions var1) {
         this.zaod = var1;
         return this;
      }

      public final Builder setViewForPopups(View var1) {
         this.zabu = var1;
         return this;
      }
   }

   public static final class OptionalApiSettings {
      public final Set<Scope> mScopes;

      public OptionalApiSettings(Set<Scope> var1) {
         Preconditions.checkNotNull(var1);
         this.mScopes = Collections.unmodifiableSet(var1);
      }
   }
}
