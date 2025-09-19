package com.tpln.desktop_login.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"},
   d2 = {"Lcom/tpln/desktop_login/bean/VersionUpdateEntity;", "", "editionVO", "Lcom/tpln/desktop_login/bean/EditionVO;", "hasVersion", "", "(Lcom/tpln/desktop_login/bean/EditionVO;Z)V", "getEditionVO", "()Lcom/tpln/desktop_login/bean/EditionVO;", "getHasVersion", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class VersionUpdateEntity {
   private final EditionVO editionVO;
   private final boolean hasVersion;

   public VersionUpdateEntity() {
      this((EditionVO)null, false, 3, (DefaultConstructorMarker)null);
   }

   public VersionUpdateEntity(EditionVO var1, boolean var2) {
      this.editionVO = var1;
      this.hasVersion = var2;
   }

   // $FF: synthetic method
   public VersionUpdateEntity(EditionVO var1, boolean var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 1) != 0) {
         var1 = null;
      }

      if ((var3 & 2) != 0) {
         var2 = false;
      }

      this(var1, var2);
   }

   // $FF: synthetic method
   public static VersionUpdateEntity copy$default(VersionUpdateEntity var0, EditionVO var1, boolean var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.editionVO;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.hasVersion;
      }

      return var0.copy(var1, var2);
   }

   public final EditionVO component1() {
      return this.editionVO;
   }

   public final boolean component2() {
      return this.hasVersion;
   }

   public final VersionUpdateEntity copy(EditionVO var1, boolean var2) {
      return new VersionUpdateEntity(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof VersionUpdateEntity)) {
         return false;
      } else {
         VersionUpdateEntity var2 = (VersionUpdateEntity)var1;
         if (!Intrinsics.areEqual(this.editionVO, var2.editionVO)) {
            return false;
         } else {
            return this.hasVersion == var2.hasVersion;
         }
      }
   }

   public final EditionVO getEditionVO() {
      return this.editionVO;
   }

   public final boolean getHasVersion() {
      return this.hasVersion;
   }

   public int hashCode() {
      EditionVO var4 = this.editionVO;
      int var1;
      if (var4 == null) {
         var1 = 0;
      } else {
         var1 = var4.hashCode();
      }

      byte var3 = this.hasVersion;
      byte var2 = var3;
      if (var3 != 0) {
         var2 = 1;
      }

      return var1 * 31 + var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("VersionUpdateEntity(editionVO=");
      var1.append(this.editionVO);
      var1.append(", hasVersion=");
      var1.append(this.hasVersion);
      var1.append(')');
      return var1.toString();
   }
}
