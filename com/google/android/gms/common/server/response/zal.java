package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

public final class zal extends AbstractSafeParcelable {
   public static final Parcelable.Creator<zal> CREATOR = new zao();
   final String className;
   private final int versionCode;
   final ArrayList<zam> zaqy;

   zal(int var1, String var2, ArrayList<zam> var3) {
      this.versionCode = var1;
      this.className = var2;
      this.zaqy = var3;
   }

   zal(String var1, Map<String, FastJsonResponse.Field<?, ?>> var2) {
      this.versionCode = 1;
      this.className = var1;
      ArrayList var5;
      if (var2 == null) {
         var5 = null;
      } else {
         ArrayList var3 = new ArrayList();
         Iterator var4 = var2.keySet().iterator();

         while(true) {
            var5 = var3;
            if (!var4.hasNext()) {
               break;
            }

            var1 = (String)var4.next();
            var3.add(new zam(var1, (FastJsonResponse.Field)var2.get(var1)));
         }
      }

      this.zaqy = var5;
   }

   public final void writeToParcel(Parcel var1, int var2) {
      var2 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.versionCode);
      SafeParcelWriter.writeString(var1, 2, this.className, false);
      SafeParcelWriter.writeTypedList(var1, 3, this.zaqy, false);
      SafeParcelWriter.finishObjectHeader(var1, var2);
   }
}
