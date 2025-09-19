package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.server.response.FastJsonResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public final class StringToIntConverter extends AbstractSafeParcelable implements FastJsonResponse.FieldConverter<String, Integer> {
   public static final Parcelable.Creator<StringToIntConverter> CREATOR = new zac();
   private final int zalf;
   private final HashMap<String, Integer> zapm;
   private final SparseArray<String> zapn;
   private final ArrayList<zaa> zapo;

   public StringToIntConverter() {
      this.zalf = 1;
      this.zapm = new HashMap();
      this.zapn = new SparseArray();
      this.zapo = null;
   }

   StringToIntConverter(int var1, ArrayList<zaa> var2) {
      this.zalf = var1;
      this.zapm = new HashMap();
      this.zapn = new SparseArray();
      this.zapo = null;
      ArrayList var4 = (ArrayList)var2;
      int var3 = var2.size();
      var1 = 0;

      while(var1 < var3) {
         Object var5 = var2.get(var1);
         ++var1;
         zaa var6 = (zaa)var5;
         this.add(var6.zapp, var6.zapq);
      }

   }

   public final StringToIntConverter add(String var1, int var2) {
      this.zapm.put(var1, var2);
      this.zapn.put(var2, var1);
      return this;
   }

   // $FF: synthetic method
   public final Object convert(Object var1) {
      String var3 = (String)var1;
      Integer var2 = (Integer)this.zapm.get(var3);
      Integer var4 = var2;
      if (var2 == null) {
         var4 = (Integer)this.zapm.get("gms_unknown");
      }

      return var4;
   }

   // $FF: synthetic method
   public final Object convertBack(Object var1) {
      Integer var2 = (Integer)var1;
      String var3 = (String)this.zapn.get(var2);
      return var3 == null && this.zapm.containsKey("gms_unknown") ? "gms_unknown" : var3;
   }

   public final void writeToParcel(Parcel var1, int var2) {
      var2 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zalf);
      ArrayList var5 = new ArrayList();
      Iterator var3 = this.zapm.keySet().iterator();

      while(var3.hasNext()) {
         String var4 = (String)var3.next();
         var5.add(new zaa(var4, (Integer)this.zapm.get(var4)));
      }

      SafeParcelWriter.writeTypedList(var1, 2, var5, false);
      SafeParcelWriter.finishObjectHeader(var1, var2);
   }

   public final int zacj() {
      return 7;
   }

   public final int zack() {
      return 0;
   }

   public static final class zaa extends AbstractSafeParcelable {
      public static final Parcelable.Creator<zaa> CREATOR = new zad();
      private final int versionCode;
      final String zapp;
      final int zapq;

      zaa(int var1, String var2, int var3) {
         this.versionCode = var1;
         this.zapp = var2;
         this.zapq = var3;
      }

      zaa(String var1, int var2) {
         this.versionCode = 1;
         this.zapp = var1;
         this.zapq = var2;
      }

      public final void writeToParcel(Parcel var1, int var2) {
         var2 = SafeParcelWriter.beginObjectHeader(var1);
         SafeParcelWriter.writeInt(var1, 1, this.versionCode);
         SafeParcelWriter.writeString(var1, 2, this.zapp, false);
         SafeParcelWriter.writeInt(var1, 3, this.zapq);
         SafeParcelWriter.finishObjectHeader(var1, var2);
      }
   }
}
