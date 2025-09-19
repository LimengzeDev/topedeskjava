package com.google.android.gms.common.util;

import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public final class ScopeUtil {
   private ScopeUtil() {
   }

   public static Set<Scope> fromScopeString(Collection<String> var0) {
      Preconditions.checkNotNull(var0, "scopeStrings can't be null.");
      return fromScopeString((String[])var0.toArray(new String[var0.size()]));
   }

   public static Set<Scope> fromScopeString(String... var0) {
      Preconditions.checkNotNull(var0, "scopeStrings can't be null.");
      HashSet var4 = new HashSet(var0.length);
      int var2 = var0.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         String var3 = var0[var1];
         if (!TextUtils.isEmpty(var3)) {
            var4.add(new Scope(var3));
         }
      }

      return var4;
   }

   public static String[] toScopeString(Set<Scope> var0) {
      Preconditions.checkNotNull(var0, "scopes can't be null.");
      return toScopeString((Scope[])var0.toArray(new Scope[var0.size()]));
   }

   public static String[] toScopeString(Scope[] var0) {
      Preconditions.checkNotNull(var0, "scopes can't be null.");
      String[] var2 = new String[var0.length];

      for(int var1 = 0; var1 < var0.length; ++var1) {
         var2[var1] = var0[var1].getScopeUri();
      }

      return var2;
   }
}
