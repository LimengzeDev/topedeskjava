package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Objects;

public final class zai<O extends Api.ApiOptions> {
   private final Api<O> mApi;
   private final O zabh;
   private final boolean zacu;
   private final int zacv;

   private zai(Api<O> var1) {
      this.zacu = true;
      this.mApi = var1;
      this.zabh = null;
      this.zacv = System.identityHashCode(this);
   }

   private zai(Api<O> var1, O var2) {
      this.zacu = false;
      this.mApi = var1;
      this.zabh = var2;
      this.zacv = Objects.hashCode(var1, var2);
   }

   public static <O extends Api.ApiOptions> zai<O> zaa(Api<O> var0) {
      return new zai(var0);
   }

   public static <O extends Api.ApiOptions> zai<O> zaa(Api<O> var0, O var1) {
      return new zai(var0, var1);
   }

   public final boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof zai)) {
         return false;
      } else {
         zai var2 = (zai)var1;
         return !this.zacu && !var2.zacu && Objects.equal(this.mApi, var2.mApi) && Objects.equal(this.zabh, var2.zabh);
      }
   }

   public final int hashCode() {
      return this.zacv;
   }

   public final String zan() {
      return this.mApi.getName();
   }
}
