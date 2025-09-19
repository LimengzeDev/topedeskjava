package com.tpln.core.base.widget.bottom;

import com.tpln.core.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003JS\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0005HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013¨\u0006+"},
   d2 = {"Lcom/tpln/core/base/widget/bottom/BottomViewBuilder;", "", "text", "", "defaultResId", "", "pressResId", "defaultTextColorResId", "pressTextColorResId", "defaultResUrl", "pressResUrl", "(Ljava/lang/String;IIIILjava/lang/String;Ljava/lang/String;)V", "getDefaultResId", "()I", "setDefaultResId", "(I)V", "getDefaultResUrl", "()Ljava/lang/String;", "setDefaultResUrl", "(Ljava/lang/String;)V", "getDefaultTextColorResId", "setDefaultTextColorResId", "getPressResId", "setPressResId", "getPressResUrl", "setPressResUrl", "getPressTextColorResId", "setPressTextColorResId", "getText", "setText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class BottomViewBuilder {
   private int defaultResId;
   private String defaultResUrl;
   private int defaultTextColorResId;
   private int pressResId;
   private String pressResUrl;
   private int pressTextColorResId;
   private String text;

   public BottomViewBuilder(String var1, int var2, int var3, int var4, int var5, String var6, String var7) {
      Intrinsics.checkNotNullParameter(var1, "text");
      super();
      this.text = var1;
      this.defaultResId = var2;
      this.pressResId = var3;
      this.defaultTextColorResId = var4;
      this.pressTextColorResId = var5;
      this.defaultResUrl = var6;
      this.pressResUrl = var7;
   }

   // $FF: synthetic method
   public BottomViewBuilder(String var1, int var2, int var3, int var4, int var5, String var6, String var7, int var8, DefaultConstructorMarker var9) {
      byte var10 = 0;
      if ((var8 & 2) != 0) {
         var2 = 0;
      }

      if ((var8 & 4) != 0) {
         var3 = var10;
      }

      if ((var8 & 8) != 0) {
         var4 = R.color.black;
      }

      if ((var8 & 16) != 0) {
         var5 = R.color.black;
      }

      var9 = null;
      if ((var8 & 32) != 0) {
         var6 = null;
      }

      if ((var8 & 64) != 0) {
         var7 = var9;
      }

      this(var1, var2, var3, var4, var5, var6, var7);
   }

   // $FF: synthetic method
   public static BottomViewBuilder copy$default(BottomViewBuilder var0, String var1, int var2, int var3, int var4, int var5, String var6, String var7, int var8, Object var9) {
      if ((var8 & 1) != 0) {
         var1 = var0.text;
      }

      if ((var8 & 2) != 0) {
         var2 = var0.defaultResId;
      }

      if ((var8 & 4) != 0) {
         var3 = var0.pressResId;
      }

      if ((var8 & 8) != 0) {
         var4 = var0.defaultTextColorResId;
      }

      if ((var8 & 16) != 0) {
         var5 = var0.pressTextColorResId;
      }

      if ((var8 & 32) != 0) {
         var6 = var0.defaultResUrl;
      }

      if ((var8 & 64) != 0) {
         var7 = var0.pressResUrl;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7);
   }

   public final String component1() {
      return this.text;
   }

   public final int component2() {
      return this.defaultResId;
   }

   public final int component3() {
      return this.pressResId;
   }

   public final int component4() {
      return this.defaultTextColorResId;
   }

   public final int component5() {
      return this.pressTextColorResId;
   }

   public final String component6() {
      return this.defaultResUrl;
   }

   public final String component7() {
      return this.pressResUrl;
   }

   public final BottomViewBuilder copy(String var1, int var2, int var3, int var4, int var5, String var6, String var7) {
      Intrinsics.checkNotNullParameter(var1, "text");
      return new BottomViewBuilder(var1, var2, var3, var4, var5, var6, var7);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof BottomViewBuilder)) {
         return false;
      } else {
         BottomViewBuilder var2 = (BottomViewBuilder)var1;
         if (!Intrinsics.areEqual(this.text, var2.text)) {
            return false;
         } else if (this.defaultResId != var2.defaultResId) {
            return false;
         } else if (this.pressResId != var2.pressResId) {
            return false;
         } else if (this.defaultTextColorResId != var2.defaultTextColorResId) {
            return false;
         } else if (this.pressTextColorResId != var2.pressTextColorResId) {
            return false;
         } else if (!Intrinsics.areEqual(this.defaultResUrl, var2.defaultResUrl)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.pressResUrl, var2.pressResUrl);
         }
      }
   }

   public final int getDefaultResId() {
      return this.defaultResId;
   }

   public final String getDefaultResUrl() {
      return this.defaultResUrl;
   }

   public final int getDefaultTextColorResId() {
      return this.defaultTextColorResId;
   }

   public final int getPressResId() {
      return this.pressResId;
   }

   public final String getPressResUrl() {
      return this.pressResUrl;
   }

   public final int getPressTextColorResId() {
      return this.pressTextColorResId;
   }

   public final String getText() {
      return this.text;
   }

   public int hashCode() {
      int var3 = this.text.hashCode();
      int var4 = this.defaultResId;
      int var5 = this.pressResId;
      int var6 = this.defaultTextColorResId;
      int var7 = this.pressTextColorResId;
      String var8 = this.defaultResUrl;
      int var2 = 0;
      int var1;
      if (var8 == null) {
         var1 = 0;
      } else {
         var1 = var8.hashCode();
      }

      var8 = this.pressResUrl;
      if (var8 != null) {
         var2 = var8.hashCode();
      }

      return (((((var3 * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7) * 31 + var1) * 31 + var2;
   }

   public final void setDefaultResId(int var1) {
      this.defaultResId = var1;
   }

   public final void setDefaultResUrl(String var1) {
      this.defaultResUrl = var1;
   }

   public final void setDefaultTextColorResId(int var1) {
      this.defaultTextColorResId = var1;
   }

   public final void setPressResId(int var1) {
      this.pressResId = var1;
   }

   public final void setPressResUrl(String var1) {
      this.pressResUrl = var1;
   }

   public final void setPressTextColorResId(int var1) {
      this.pressTextColorResId = var1;
   }

   public final void setText(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.text = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("BottomViewBuilder(text=");
      var1.append(this.text);
      var1.append(", defaultResId=");
      var1.append(this.defaultResId);
      var1.append(", pressResId=");
      var1.append(this.pressResId);
      var1.append(", defaultTextColorResId=");
      var1.append(this.defaultTextColorResId);
      var1.append(", pressTextColorResId=");
      var1.append(this.pressTextColorResId);
      var1.append(", defaultResUrl=");
      var1.append(this.defaultResUrl);
      var1.append(", pressResUrl=");
      var1.append(this.pressResUrl);
      var1.append(')');
      return var1.toString();
   }
}
