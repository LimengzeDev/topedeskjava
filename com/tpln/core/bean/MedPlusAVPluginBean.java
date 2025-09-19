package com.tpln.core.bean;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"},
   d2 = {"Lcom/tpln/core/bean/MedPlusAVPluginBean;", "Ljava/io/Serializable;", "episodeId", "", "fromPackage", "", "(Ljava/lang/Long;Ljava/lang/String;)V", "getEpisodeId", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFromPackage", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Long;Ljava/lang/String;)Lcom/tpln/core/bean/MedPlusAVPluginBean;", "equals", "", "other", "", "hashCode", "", "toString", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class MedPlusAVPluginBean implements Serializable {
   private final Long episodeId;
   private final String fromPackage;

   public MedPlusAVPluginBean(Long var1, String var2) {
      this.episodeId = var1;
      this.fromPackage = var2;
   }

   // $FF: synthetic method
   public static MedPlusAVPluginBean copy$default(MedPlusAVPluginBean var0, Long var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.episodeId;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.fromPackage;
      }

      return var0.copy(var1, var2);
   }

   public final Long component1() {
      return this.episodeId;
   }

   public final String component2() {
      return this.fromPackage;
   }

   public final MedPlusAVPluginBean copy(Long var1, String var2) {
      return new MedPlusAVPluginBean(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof MedPlusAVPluginBean)) {
         return false;
      } else {
         MedPlusAVPluginBean var2 = (MedPlusAVPluginBean)var1;
         if (!Intrinsics.areEqual(this.episodeId, var2.episodeId)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.fromPackage, var2.fromPackage);
         }
      }
   }

   public final Long getEpisodeId() {
      return this.episodeId;
   }

   public final String getFromPackage() {
      return this.fromPackage;
   }

   public int hashCode() {
      Long var3 = this.episodeId;
      int var2 = 0;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      String var4 = this.fromPackage;
      if (var4 != null) {
         var2 = var4.hashCode();
      }

      return var1 * 31 + var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("MedPlusAVPluginBean(episodeId=");
      var1.append(this.episodeId);
      var1.append(", fromPackage=");
      var1.append(this.fromPackage);
      var1.append(')');
      return var1.toString();
   }
}
