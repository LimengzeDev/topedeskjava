package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.List;

public final class WakeLockEvent extends StatsEvent {
   public static final Parcelable.Creator<WakeLockEvent> CREATOR = new zza();
   private long durationMillis;
   private final int versionCode;
   private final long zzfo;
   private int zzfp;
   private final String zzfq;
   private final String zzfr;
   private final String zzfs;
   private final int zzft;
   private final List<String> zzfu;
   private final String zzfv;
   private final long zzfw;
   private int zzfx;
   private final String zzfy;
   private final float zzfz;
   private final long zzga;
   private final boolean zzgb;

   WakeLockEvent(int var1, long var2, int var4, String var5, int var6, List<String> var7, String var8, long var9, int var11, String var12, String var13, float var14, long var15, String var17, boolean var18) {
      this.versionCode = var1;
      this.zzfo = var2;
      this.zzfp = var4;
      this.zzfq = var5;
      this.zzfr = var12;
      this.zzfs = var17;
      this.zzft = var6;
      this.durationMillis = -1L;
      this.zzfu = var7;
      this.zzfv = var8;
      this.zzfw = var9;
      this.zzfx = var11;
      this.zzfy = var13;
      this.zzfz = var14;
      this.zzga = var15;
      this.zzgb = var18;
   }

   public WakeLockEvent(long var1, int var3, String var4, int var5, List<String> var6, String var7, long var8, int var10, String var11, String var12, float var13, long var14, String var16, boolean var17) {
      this(2, var1, var3, var4, var5, var6, var7, var8, var10, var11, var12, var13, var14, var16, var17);
   }

   public final int getEventType() {
      return this.zzfp;
   }

   public final long getTimeMillis() {
      return this.zzfo;
   }

   public final void writeToParcel(Parcel var1, int var2) {
      var2 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.versionCode);
      SafeParcelWriter.writeLong(var1, 2, this.getTimeMillis());
      SafeParcelWriter.writeString(var1, 4, this.zzfq, false);
      SafeParcelWriter.writeInt(var1, 5, this.zzft);
      SafeParcelWriter.writeStringList(var1, 6, this.zzfu, false);
      SafeParcelWriter.writeLong(var1, 8, this.zzfw);
      SafeParcelWriter.writeString(var1, 10, this.zzfr, false);
      SafeParcelWriter.writeInt(var1, 11, this.getEventType());
      SafeParcelWriter.writeString(var1, 12, this.zzfv, false);
      SafeParcelWriter.writeString(var1, 13, this.zzfy, false);
      SafeParcelWriter.writeInt(var1, 14, this.zzfx);
      SafeParcelWriter.writeFloat(var1, 15, this.zzfz);
      SafeParcelWriter.writeLong(var1, 16, this.zzga);
      SafeParcelWriter.writeString(var1, 17, this.zzfs, false);
      SafeParcelWriter.writeBoolean(var1, 18, this.zzgb);
      SafeParcelWriter.finishObjectHeader(var1, var2);
   }

   public final long zzu() {
      return this.durationMillis;
   }

   public final String zzv() {
      String var10 = this.zzfq;
      int var2 = this.zzft;
      List var5 = this.zzfu;
      String var8 = "";
      String var11;
      if (var5 == null) {
         var11 = "";
      } else {
         var11 = TextUtils.join(",", var5);
      }

      int var3 = this.zzfx;
      String var7 = this.zzfr;
      String var6 = var7;
      if (var7 == null) {
         var6 = "";
      }

      String var9 = this.zzfy;
      var7 = var9;
      if (var9 == null) {
         var7 = "";
      }

      float var1 = this.zzfz;
      var9 = this.zzfs;
      if (var9 != null) {
         var8 = var9;
      }

      boolean var4 = this.zzgb;
      StringBuilder var12 = new StringBuilder(String.valueOf(var10).length() + 51 + String.valueOf(var11).length() + String.valueOf(var6).length() + String.valueOf(var7).length() + String.valueOf(var8).length());
      var12.append("\t");
      var12.append(var10);
      var12.append("\t");
      var12.append(var2);
      var12.append("\t");
      var12.append(var11);
      var12.append("\t");
      var12.append(var3);
      var12.append("\t");
      var12.append(var6);
      var12.append("\t");
      var12.append(var7);
      var12.append("\t");
      var12.append(var1);
      var12.append("\t");
      var12.append(var8);
      var12.append("\t");
      var12.append(var4);
      return var12.toString();
   }
}
