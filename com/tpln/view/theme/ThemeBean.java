package com.tpln.view.theme;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000b¨\u0006\u0018"},
   d2 = {"Lcom/tpln/view/theme/ThemeBean;", "", "colors", "", "Lcom/tpln/view/theme/ColorBean;", "icons", "Lcom/tpln/view/theme/IconBean;", "(Ljava/util/List;Ljava/util/List;)V", "getColors", "()Ljava/util/List;", "setColors", "(Ljava/util/List;)V", "getIcons", "setIcons", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ThemeBean {
   private List<ColorBean> colors;
   private List<IconBean> icons;

   public ThemeBean(List<ColorBean> var1, List<IconBean> var2) {
      this.colors = var1;
      this.icons = var2;
   }

   // $FF: synthetic method
   public static ThemeBean copy$default(ThemeBean var0, List var1, List var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.colors;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.icons;
      }

      return var0.copy(var1, var2);
   }

   public final List<ColorBean> component1() {
      return this.colors;
   }

   public final List<IconBean> component2() {
      return this.icons;
   }

   public final ThemeBean copy(List<ColorBean> var1, List<IconBean> var2) {
      return new ThemeBean(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ThemeBean)) {
         return false;
      } else {
         ThemeBean var2 = (ThemeBean)var1;
         if (!Intrinsics.areEqual((Object)this.colors, (Object)var2.colors)) {
            return false;
         } else {
            return Intrinsics.areEqual((Object)this.icons, (Object)var2.icons);
         }
      }
   }

   public final List<ColorBean> getColors() {
      return this.colors;
   }

   public final List<IconBean> getIcons() {
      return this.icons;
   }

   public int hashCode() {
      List var3 = this.colors;
      int var2 = 0;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      var3 = this.icons;
      if (var3 != null) {
         var2 = var3.hashCode();
      }

      return var1 * 31 + var2;
   }

   public final void setColors(List<ColorBean> var1) {
      this.colors = var1;
   }

   public final void setIcons(List<IconBean> var1) {
      this.icons = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ThemeBean(colors=");
      var1.append(this.colors);
      var1.append(", icons=");
      var1.append(this.icons);
      var1.append(')');
      return var1.toString();
   }
}
