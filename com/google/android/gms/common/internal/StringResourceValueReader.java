package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.common.R;
import javax.annotation.Nullable;

public class StringResourceValueReader {
   private final Resources zzeu;
   private final String zzev;

   public StringResourceValueReader(Context var1) {
      Preconditions.checkNotNull(var1);
      Resources var2 = var1.getResources();
      this.zzeu = var2;
      this.zzev = var2.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
   }

   @Nullable
   public String getString(String var1) {
      int var2 = this.zzeu.getIdentifier(var1, "string", this.zzev);
      return var2 == 0 ? null : this.zzeu.getString(var2);
   }
}
