package com.tpln.desktop_login.bean;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"},
   d2 = {"Lcom/tpln/desktop_login/bean/DeskLangBean;", "", "locale", "Ljava/util/Locale;", "name", "", "isSelected", "", "(Ljava/util/Locale;Ljava/lang/String;Z)V", "()Z", "setSelected", "(Z)V", "getLocale", "()Ljava/util/Locale;", "getName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class DeskLangBean {
   private boolean isSelected;
   private final Locale locale;
   private final String name;

   public DeskLangBean(Locale var1, String var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "locale");
      Intrinsics.checkNotNullParameter(var2, "name");
      super();
      this.locale = var1;
      this.name = var2;
      this.isSelected = var3;
   }

   // $FF: synthetic method
   public static DeskLangBean copy$default(DeskLangBean var0, Locale var1, String var2, boolean var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.locale;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.name;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.isSelected;
      }

      return var0.copy(var1, var2, var3);
   }

   public final Locale component1() {
      return this.locale;
   }

   public final String component2() {
      return this.name;
   }

   public final boolean component3() {
      return this.isSelected;
   }

   public final DeskLangBean copy(Locale var1, String var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "locale");
      Intrinsics.checkNotNullParameter(var2, "name");
      return new DeskLangBean(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof DeskLangBean)) {
         return false;
      } else {
         DeskLangBean var2 = (DeskLangBean)var1;
         if (!Intrinsics.areEqual(this.locale, var2.locale)) {
            return false;
         } else if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
         } else {
            return this.isSelected == var2.isSelected;
         }
      }
   }

   public final Locale getLocale() {
      return this.locale;
   }

   public final String getName() {
      return this.name;
   }

   public int hashCode() {
      int var3 = this.locale.hashCode();
      int var4 = this.name.hashCode();
      byte var2 = this.isSelected;
      byte var1 = var2;
      if (var2 != 0) {
         var1 = 1;
      }

      return (var3 * 31 + var4) * 31 + var1;
   }

   public final boolean isSelected() {
      return this.isSelected;
   }

   public final void setSelected(boolean var1) {
      this.isSelected = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DeskLangBean(locale=");
      var1.append(this.locale);
      var1.append(", name=");
      var1.append(this.name);
      var1.append(", isSelected=");
      var1.append(this.isSelected);
      var1.append(')');
      return var1.toString();
   }
}
