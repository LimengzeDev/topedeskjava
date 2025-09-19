package com.tpln.clauncher.bean;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bHÆ\u0003J>\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001fJ\t\u0010 \u001a\u00020\u0003HÖ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\bHÖ\u0001J\u0019\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\r¨\u0006,"},
   d2 = {"Lcom/tpln/clauncher/bean/EnglishWeeklyReadPlanParam;", "Landroid/os/Parcelable;", "planNum", "", "planStudyTime", "", "type", "subjectType", "", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;)V", "getPlanNum", "()Ljava/lang/Integer;", "setPlanNum", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getPlanStudyTime", "()Ljava/lang/Long;", "setPlanStudyTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getSubjectType", "()Ljava/lang/String;", "setSubjectType", "(Ljava/lang/String;)V", "getType", "setType", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;)Lcom/tpln/clauncher/bean/EnglishWeeklyReadPlanParam;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class EnglishWeeklyReadPlanParam implements Parcelable {
   public static final Parcelable.Creator<EnglishWeeklyReadPlanParam> CREATOR = (Parcelable.Creator)(new Creator());
   private Integer planNum;
   private Long planStudyTime;
   private String subjectType;
   private Integer type;

   public EnglishWeeklyReadPlanParam() {
      this((Integer)null, (Long)null, (Integer)null, (String)null, 15, (DefaultConstructorMarker)null);
   }

   public EnglishWeeklyReadPlanParam(Integer var1, Long var2, Integer var3, String var4) {
      this.planNum = var1;
      this.planStudyTime = var2;
      this.type = var3;
      this.subjectType = var4;
   }

   // $FF: synthetic method
   public EnglishWeeklyReadPlanParam(Integer var1, Long var2, Integer var3, String var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 1) != 0) {
         var1 = null;
      }

      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static EnglishWeeklyReadPlanParam copy$default(EnglishWeeklyReadPlanParam var0, Integer var1, Long var2, Integer var3, String var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.planNum;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.planStudyTime;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.type;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.subjectType;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   public final Integer component1() {
      return this.planNum;
   }

   public final Long component2() {
      return this.planStudyTime;
   }

   public final Integer component3() {
      return this.type;
   }

   public final String component4() {
      return this.subjectType;
   }

   public final EnglishWeeklyReadPlanParam copy(Integer var1, Long var2, Integer var3, String var4) {
      return new EnglishWeeklyReadPlanParam(var1, var2, var3, var4);
   }

   public int describeContents() {
      return 0;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof EnglishWeeklyReadPlanParam)) {
         return false;
      } else {
         EnglishWeeklyReadPlanParam var2 = (EnglishWeeklyReadPlanParam)var1;
         if (!Intrinsics.areEqual(this.planNum, var2.planNum)) {
            return false;
         } else if (!Intrinsics.areEqual(this.planStudyTime, var2.planStudyTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.type, var2.type)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.subjectType, var2.subjectType);
         }
      }
   }

   public final Integer getPlanNum() {
      return this.planNum;
   }

   public final Long getPlanStudyTime() {
      return this.planStudyTime;
   }

   public final String getSubjectType() {
      return this.subjectType;
   }

   public final Integer getType() {
      return this.type;
   }

   public int hashCode() {
      Integer var5 = this.planNum;
      int var4 = 0;
      int var1;
      if (var5 == null) {
         var1 = 0;
      } else {
         var1 = var5.hashCode();
      }

      Long var6 = this.planStudyTime;
      int var2;
      if (var6 == null) {
         var2 = 0;
      } else {
         var2 = var6.hashCode();
      }

      var5 = this.type;
      int var3;
      if (var5 == null) {
         var3 = 0;
      } else {
         var3 = var5.hashCode();
      }

      String var7 = this.subjectType;
      if (var7 != null) {
         var4 = var7.hashCode();
      }

      return ((var1 * 31 + var2) * 31 + var3) * 31 + var4;
   }

   public final void setPlanNum(Integer var1) {
      this.planNum = var1;
   }

   public final void setPlanStudyTime(Long var1) {
      this.planStudyTime = var1;
   }

   public final void setSubjectType(String var1) {
      this.subjectType = var1;
   }

   public final void setType(Integer var1) {
      this.type = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("EnglishWeeklyReadPlanParam(planNum=");
      var1.append(this.planNum);
      var1.append(", planStudyTime=");
      var1.append(this.planStudyTime);
      var1.append(", type=");
      var1.append(this.type);
      var1.append(", subjectType=");
      var1.append(this.subjectType);
      var1.append(')');
      return var1.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "out");
      Integer var3 = this.planNum;
      if (var3 == null) {
         var1.writeInt(0);
      } else {
         var1.writeInt(1);
         var1.writeInt(var3);
      }

      Long var4 = this.planStudyTime;
      if (var4 == null) {
         var1.writeInt(0);
      } else {
         var1.writeInt(1);
         var1.writeLong(var4);
      }

      var3 = this.type;
      if (var3 == null) {
         var1.writeInt(0);
      } else {
         var1.writeInt(1);
         var1.writeInt(var3);
      }

      var1.writeString(this.subjectType);
   }

   @Metadata(
      k = 3,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Creator implements Parcelable.Creator<EnglishWeeklyReadPlanParam> {
      public final EnglishWeeklyReadPlanParam createFromParcel(Parcel var1) {
         Intrinsics.checkNotNullParameter(var1, "parcel");
         int var2 = var1.readInt();
         Integer var5 = null;
         Integer var3;
         if (var2 == 0) {
            var3 = null;
         } else {
            var3 = var1.readInt();
         }

         Long var4;
         if (var1.readInt() == 0) {
            var4 = null;
         } else {
            var4 = var1.readLong();
         }

         if (var1.readInt() != 0) {
            var5 = var1.readInt();
         }

         return new EnglishWeeklyReadPlanParam(var3, var4, var5, var1.readString());
      }

      public final EnglishWeeklyReadPlanParam[] newArray(int var1) {
         return new EnglishWeeklyReadPlanParam[var1];
      }
   }
}
