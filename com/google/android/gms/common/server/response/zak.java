package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public final class zak extends AbstractSafeParcelable {
   public static final Parcelable.Creator<zak> CREATOR = new zan();
   private final int zalf;
   private final HashMap<String, Map<String, FastJsonResponse.Field<?, ?>>> zaqv;
   private final ArrayList<zal> zaqw;
   private final String zaqx;

   zak(int var1, ArrayList<zal> var2, String var3) {
      this.zalf = var1;
      this.zaqw = null;
      HashMap var7 = new HashMap();
      int var5 = var2.size();

      for(var1 = 0; var1 < var5; ++var1) {
         zal var11 = (zal)var2.get(var1);
         String var8 = var11.className;
         HashMap var10 = new HashMap();
         int var6 = var11.zaqy.size();

         for(int var4 = 0; var4 < var6; ++var4) {
            zam var9 = (zam)var11.zaqy.get(var4);
            var10.put(var9.zaqz, var9.zara);
         }

         var7.put(var8, var10);
      }

      this.zaqv = var7;
      this.zaqx = (String)Preconditions.checkNotNull(var3);
      this.zacr();
   }

   public zak(java.lang.Class<? extends FastJsonResponse> var1) {
      this.zalf = 1;
      this.zaqw = null;
      this.zaqv = new HashMap();
      this.zaqx = var1.getCanonicalName();
   }

   public final String toString() {
      StringBuilder var2 = new StringBuilder();
      Iterator var1 = this.zaqv.keySet().iterator();

      while(var1.hasNext()) {
         String var3 = (String)var1.next();
         var2.append(var3);
         var2.append(":\n");
         Map var4 = (Map)this.zaqv.get(var3);
         Iterator var5 = var4.keySet().iterator();

         while(var5.hasNext()) {
            var3 = (String)var5.next();
            var2.append("  ");
            var2.append(var3);
            var2.append(": ");
            var2.append(var4.get(var3));
         }
      }

      return var2.toString();
   }

   public final void writeToParcel(Parcel var1, int var2) {
      var2 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zalf);
      ArrayList var5 = new ArrayList();
      Iterator var4 = this.zaqv.keySet().iterator();

      while(var4.hasNext()) {
         String var3 = (String)var4.next();
         var5.add(new zal(var3, (Map)this.zaqv.get(var3)));
      }

      SafeParcelWriter.writeTypedList(var1, 2, var5, false);
      SafeParcelWriter.writeString(var1, 3, this.zaqx, false);
      SafeParcelWriter.finishObjectHeader(var1, var2);
   }

   public final void zaa(java.lang.Class<? extends FastJsonResponse> var1, Map<String, FastJsonResponse.Field<?, ?>> var2) {
      this.zaqv.put(var1.getCanonicalName(), var2);
   }

   public final boolean zaa(java.lang.Class<? extends FastJsonResponse> var1) {
      return this.zaqv.containsKey(var1.getCanonicalName());
   }

   public final void zacr() {
      Iterator var1 = this.zaqv.keySet().iterator();

      while(var1.hasNext()) {
         String var2 = (String)var1.next();
         Map var3 = (Map)this.zaqv.get(var2);
         Iterator var4 = var3.keySet().iterator();

         while(var4.hasNext()) {
            ((FastJsonResponse.Field)var3.get((String)var4.next())).zaa(this);
         }
      }

   }

   public final void zacs() {
      Iterator var1 = this.zaqv.keySet().iterator();

      while(var1.hasNext()) {
         String var4 = (String)var1.next();
         Map var3 = (Map)this.zaqv.get(var4);
         HashMap var2 = new HashMap();
         Iterator var6 = var3.keySet().iterator();

         while(var6.hasNext()) {
            String var5 = (String)var6.next();
            var2.put(var5, ((FastJsonResponse.Field)var3.get(var5)).zacl());
         }

         this.zaqv.put(var4, var2);
      }

   }

   public final String zact() {
      return this.zaqx;
   }

   public final Map<String, FastJsonResponse.Field<?, ?>> zai(String var1) {
      return (Map)this.zaqv.get(var1);
   }
}
