package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import javax.annotation.Nullable;
import org.json.JSONException;

public class Storage {
   private static final Lock zaaj = new ReentrantLock();
   private static Storage zaak;
   private final Lock zaal = new ReentrantLock();
   private final SharedPreferences zaam;

   private Storage(Context var1) {
      this.zaam = var1.getSharedPreferences("com.google.android.gms.signin", 0);
   }

   public static Storage getInstance(Context var0) {
      Preconditions.checkNotNull(var0);
      Lock var1 = zaaj;
      var1.lock();
      boolean var4 = false;

      Storage var6;
      try {
         var4 = true;
         if (zaak == null) {
            Storage var2 = new Storage(var0.getApplicationContext());
            zaak = var2;
         }

         var6 = zaak;
         var4 = false;
      } finally {
         if (var4) {
            zaaj.unlock();
         }
      }

      var1.unlock();
      return var6;
   }

   private final void zaa(String var1, String var2) {
      this.zaal.lock();

      try {
         this.zaam.edit().putString(var1, var2).apply();
      } finally {
         this.zaal.unlock();
      }

   }

   private static String zab(String var0, String var1) {
      StringBuilder var2 = new StringBuilder(String.valueOf(var0).length() + 1 + String.valueOf(var1).length());
      var2.append(var0);
      var2.append(":");
      var2.append(var1);
      return var2.toString();
   }

   @Nullable
   private final GoogleSignInAccount zad(String var1) {
      if (TextUtils.isEmpty(var1)) {
         return null;
      } else {
         var1 = this.zaf(zab("googleSignInAccount", var1));
         if (var1 != null) {
            try {
               GoogleSignInAccount var3 = GoogleSignInAccount.zaa(var1);
               return var3;
            } catch (JSONException var2) {
            }
         }

         return null;
      }
   }

   @Nullable
   private final GoogleSignInOptions zae(String var1) {
      if (TextUtils.isEmpty(var1)) {
         return null;
      } else {
         var1 = this.zaf(zab("googleSignInOptions", var1));
         if (var1 != null) {
            try {
               GoogleSignInOptions var3 = GoogleSignInOptions.zab(var1);
               return var3;
            } catch (JSONException var2) {
            }
         }

         return null;
      }
   }

   @Nullable
   private final String zaf(String var1) {
      this.zaal.lock();

      try {
         var1 = this.zaam.getString(var1, (String)null);
      } finally {
         this.zaal.unlock();
      }

      return var1;
   }

   private final void zag(String var1) {
      this.zaal.lock();

      try {
         this.zaam.edit().remove(var1).apply();
      } finally {
         this.zaal.unlock();
      }

   }

   public void clear() {
      this.zaal.lock();

      try {
         this.zaam.edit().clear().apply();
      } finally {
         this.zaal.unlock();
      }

   }

   @Nullable
   public GoogleSignInAccount getSavedDefaultGoogleSignInAccount() {
      return this.zad(this.zaf("defaultGoogleSignInAccount"));
   }

   @Nullable
   public GoogleSignInOptions getSavedDefaultGoogleSignInOptions() {
      return this.zae(this.zaf("defaultGoogleSignInAccount"));
   }

   @Nullable
   public String getSavedRefreshToken() {
      return this.zaf("refreshToken");
   }

   public void saveDefaultGoogleSignInAccount(GoogleSignInAccount var1, GoogleSignInOptions var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      this.zaa("defaultGoogleSignInAccount", var1.zab());
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      String var3 = var1.zab();
      this.zaa(zab("googleSignInAccount", var3), var1.zac());
      this.zaa(zab("googleSignInOptions", var3), var2.zae());
   }

   public final void zaf() {
      String var1 = this.zaf("defaultGoogleSignInAccount");
      this.zag("defaultGoogleSignInAccount");
      if (!TextUtils.isEmpty(var1)) {
         this.zag(zab("googleSignInAccount", var1));
         this.zag(zab("googleSignInOptions", var1));
      }

   }
}
