package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import java.util.ArrayList;

final class zaaq extends zaau {
   private final zaak zagj;
   private final ArrayList<Api.Client> zagp;

   public zaaq(zaak var1, ArrayList var2) {
      super(var1, (zaal)null);
      this.zagj = var1;
      this.zagp = var2;
   }

   public final void zaan() {
      zaak.zad(this.zagj).zaee.zaha = zaak.zag(this.zagj);
      ArrayList var3 = this.zagp;
      ArrayList var4 = (ArrayList)var3;
      int var2 = var3.size();
      int var1 = 0;

      while(var1 < var2) {
         Object var5 = var3.get(var1);
         ++var1;
         ((Api.Client)var5).getRemoteService(zaak.zah(this.zagj), zaak.zad(this.zagj).zaee.zaha);
      }

   }
}
