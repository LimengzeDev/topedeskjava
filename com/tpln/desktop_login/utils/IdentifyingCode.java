package com.tpln.desktop_login.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Bitmap.Config;
import java.util.Random;

public class IdentifyingCode {
   private static final int BASE_PADDING_LEFT = 34;
   private static final int BASE_PADDING_TOP = 68;
   private static final char[] CHARS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'j', 'k', 'm', 'n', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
   private static final int CODE_LENGTH = 4;
   private static final int DEFAULT_HEIGHT = 108;
   private static final int DEFAULT_WIDTH = 270;
   private static final int FONT_SIZE = 68;
   private static IdentifyingCode IdentifyingCode;
   private static final int LINE_NUMBER = 10;
   private static final int RANGE_PADDING_LEFT = 27;
   private static final int RANGE_PADDING_TOP = 14;
   private int base_padding_left = 34;
   private int base_padding_top = 68;
   private String code;
   private int codeLength = 4;
   private int font_size = 68;
   private int height = 108;
   private int line_number = 10;
   private int padding_left;
   private int padding_top;
   private Random random = new Random();
   private int range_padding_left = 27;
   private int range_padding_top = 14;
   private int width = 270;

   private String createCode() {
      StringBuilder var3 = new StringBuilder();

      for(int var1 = 0; var1 < this.codeLength; ++var1) {
         char[] var2 = CHARS;
         var3.append(var2[this.random.nextInt(var2.length)]);
      }

      return var3.toString();
   }

   private void drawLine(Canvas var1, Paint var2) {
      int var4 = this.randomColor();
      int var5 = this.random.nextInt(this.width);
      int var7 = this.random.nextInt(this.height);
      int var6 = this.random.nextInt(this.width);
      int var3 = this.random.nextInt(this.height);
      var2.setStrokeWidth(1.0F);
      var2.setColor(var4);
      var1.drawLine((float)var5, (float)var7, (float)var6, (float)var3, var2);
   }

   public static IdentifyingCode getInstance() {
      if (IdentifyingCode == null) {
         IdentifyingCode = new IdentifyingCode();
      }

      return IdentifyingCode;
   }

   private int randomColor() {
      return this.randomColor(1);
   }

   private int randomColor(int var1) {
      return Color.rgb(this.random.nextInt(256) / var1, this.random.nextInt(256) / var1, this.random.nextInt(256) / var1);
   }

   private void randomPadding() {
      this.padding_left += this.base_padding_left + this.random.nextInt(this.range_padding_left);
      this.padding_top = this.base_padding_top + this.random.nextInt(this.range_padding_top);
   }

   private void randomTextStyle(Paint var1) {
      var1.setColor(this.randomColor());
      var1.setFakeBoldText(this.random.nextBoolean());
      int var2 = this.random.nextInt(11) / 10;
      this.random.nextBoolean();
   }

   public Bitmap createBitmap() {
      byte var3 = 0;
      this.padding_left = 0;
      this.padding_top = 0;
      Bitmap var6 = Bitmap.createBitmap(this.width, this.height, Config.ARGB_8888);
      Canvas var5 = new Canvas(var6);
      this.code = this.createCode();
      var5.drawColor(Color.parseColor("#FFC8A4"));
      Paint var7 = new Paint();
      var7.setAntiAlias(true);
      var7.setTextSize((float)this.font_size);
      int var1 = 0;

      while(true) {
         int var2 = var3;
         if (var1 >= this.code.length()) {
            while(var2 < this.line_number) {
               this.drawLine(var5, var7);
               ++var2;
            }

            var5.save();
            var5.restore();
            return var6;
         }

         this.randomTextStyle(var7);
         this.randomPadding();
         StringBuilder var4 = new StringBuilder();
         var4.append(this.code.charAt(var1));
         var4.append("");
         var5.drawText(var4.toString(), (float)this.padding_left, (float)this.padding_top, var7);
         ++var1;
      }
   }

   public String getCode() {
      return this.code;
   }
}
