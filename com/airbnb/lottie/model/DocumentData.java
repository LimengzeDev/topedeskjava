package com.airbnb.lottie.model;

public class DocumentData {
   public final float baselineShift;
   public final int color;
   public final String fontName;
   public final Justification justification;
   public final float lineHeight;
   public final float size;
   public final int strokeColor;
   public final boolean strokeOverFill;
   public final float strokeWidth;
   public final String text;
   public final int tracking;

   public DocumentData(String var1, String var2, float var3, Justification var4, int var5, float var6, float var7, int var8, int var9, float var10, boolean var11) {
      this.text = var1;
      this.fontName = var2;
      this.size = var3;
      this.justification = var4;
      this.tracking = var5;
      this.lineHeight = var6;
      this.baselineShift = var7;
      this.color = var8;
      this.strokeColor = var9;
      this.strokeWidth = var10;
      this.strokeOverFill = var11;
   }

   public int hashCode() {
      int var1 = (int)((float)((this.text.hashCode() * 31 + this.fontName.hashCode()) * 31) + this.size);
      int var2 = this.justification.ordinal();
      int var3 = this.tracking;
      long var4 = (long)Float.floatToRawIntBits(this.lineHeight);
      return (((var1 * 31 + var2) * 31 + var3) * 31 + (int)(var4 ^ var4 >>> 32)) * 31 + this.color;
   }

   public static enum Justification {
      private static final Justification[] $VALUES;
      CENTER,
      LEFT_ALIGN,
      RIGHT_ALIGN;

      static {
         Justification var2 = new Justification("LEFT_ALIGN", 0);
         LEFT_ALIGN = var2;
         Justification var0 = new Justification("RIGHT_ALIGN", 1);
         RIGHT_ALIGN = var0;
         Justification var1 = new Justification("CENTER", 2);
         CENTER = var1;
         $VALUES = new Justification[]{var2, var0, var1};
      }
   }
}
