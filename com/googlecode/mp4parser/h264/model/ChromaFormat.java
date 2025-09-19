package com.googlecode.mp4parser.h264.model;

public class ChromaFormat {
   public static ChromaFormat MONOCHROME = new ChromaFormat(0, 0, 0);
   public static ChromaFormat YUV_420 = new ChromaFormat(1, 2, 2);
   public static ChromaFormat YUV_422 = new ChromaFormat(2, 2, 1);
   public static ChromaFormat YUV_444 = new ChromaFormat(3, 1, 1);
   private int id;
   private int subHeight;
   private int subWidth;

   public ChromaFormat(int var1, int var2, int var3) {
      this.id = var1;
      this.subWidth = var2;
      this.subHeight = var3;
   }

   public static ChromaFormat fromId(int var0) {
      ChromaFormat var1 = MONOCHROME;
      if (var0 == var1.id) {
         return var1;
      } else {
         var1 = YUV_420;
         if (var0 == var1.id) {
            return var1;
         } else {
            var1 = YUV_422;
            if (var0 == var1.id) {
               return var1;
            } else {
               var1 = YUV_444;
               return var0 == var1.id ? var1 : null;
            }
         }
      }
   }

   public int getId() {
      return this.id;
   }

   public int getSubHeight() {
      return this.subHeight;
   }

   public int getSubWidth() {
      return this.subWidth;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("ChromaFormat{\nid=");
      var1.append(this.id);
      var1.append(",\n");
      var1.append(" subWidth=");
      var1.append(this.subWidth);
      var1.append(",\n");
      var1.append(" subHeight=");
      var1.append(this.subHeight);
      var1.append('}');
      return var1.toString();
   }
}
