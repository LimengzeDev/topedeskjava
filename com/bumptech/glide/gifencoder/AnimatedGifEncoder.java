package com.bumptech.glide.gifencoder;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Bitmap.Config;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class AnimatedGifEncoder {
   private static final double MIN_TRANSPARENT_PERCENTAGE = 4.0;
   private static final String TAG = "AnimatedGifEncoder";
   private boolean closeStream = false;
   private int colorDepth;
   private byte[] colorTab;
   private int delay = 0;
   private int dispose = -1;
   private boolean firstFrame = true;
   private int fixedHeight;
   private int fixedWidth;
   private boolean hasTransparentPixels;
   private int height;
   private Bitmap image;
   private byte[] indexedPixels;
   private OutputStream out;
   private int palSize = 7;
   private byte[] pixels;
   private int repeat = -1;
   private int sample = 10;
   private boolean sizeSet = false;
   private boolean started = false;
   private int transIndex;
   private Integer transparent = null;
   private boolean[] usedEntry = new boolean[256];
   private int width;

   private void analyzePixels() {
      byte[] var7 = this.pixels;
      int var2 = var7.length;
      int var4 = var2 / 3;
      this.indexedPixels = new byte[var4];
      NeuQuant var9 = new NeuQuant(var7, var2, this.sample);
      this.colorTab = var9.process();
      var2 = 0;

      while(true) {
         byte[] var8 = this.colorTab;
         int var3;
         if (var2 >= var8.length) {
            var2 = 0;

            for(var3 = 0; var2 < var4; ++var3) {
               var8 = this.pixels;
               int var5 = var3 + 1;
               byte var6 = var8[var3];
               var3 = var5 + 1;
               var5 = var9.map(var6 & 255, var8[var5] & 255, var8[var3] & 255);
               this.usedEntry[var5] = true;
               this.indexedPixels[var2] = (byte)var5;
               ++var2;
            }

            this.pixels = null;
            this.colorDepth = 8;
            this.palSize = 7;
            Integer var10 = this.transparent;
            if (var10 != null) {
               this.transIndex = this.findClosest(var10);
            } else if (this.hasTransparentPixels) {
               this.transIndex = this.findClosest(0);
            }

            return;
         }

         byte var1 = var8[var2];
         var3 = var2 + 2;
         var8[var2] = var8[var3];
         var8[var3] = var1;
         this.usedEntry[var2 / 3] = false;
         var2 += 3;
      }
   }

   private int findClosest(int var1) {
      if (this.colorTab == null) {
         return -1;
      } else {
         int var8 = Color.red(var1);
         int var7 = Color.green(var1);
         int var9 = Color.blue(var1);
         int var2 = 16777216;
         int var10 = this.colorTab.length;
         int var4 = 0;

         int var3;
         for(var1 = 0; var4 < var10; var1 = var3) {
            byte[] var12 = this.colorTab;
            int var5 = var4 + 1;
            var3 = var8 - (var12[var4] & 255);
            int var11 = var5 + 1;
            var4 = var7 - (var12[var5] & 255);
            var5 = var9 - (var12[var11] & 255);
            int var6 = var3 * var3 + var4 * var4 + var5 * var5;
            var5 = var11 / 3;
            var4 = var2;
            var3 = var1;
            if (this.usedEntry[var5]) {
               var4 = var2;
               var3 = var1;
               if (var6 < var2) {
                  var4 = var6;
                  var3 = var5;
               }
            }

            var1 = var11 + 1;
            var2 = var4;
            var4 = var1;
         }

         return var1;
      }
   }

   private void getImagePixels() {
      int var4 = this.image.getWidth();
      int var3 = this.image.getHeight();
      int var5 = this.width;
      if (var4 != var5 || var3 != this.height) {
         Bitmap var10 = Bitmap.createBitmap(var5, this.height, Config.ARGB_8888);
         (new Canvas(var10)).drawBitmap(var10, 0.0F, 0.0F, (Paint)null);
         this.image = var10;
      }

      int var7 = var4 * var3;
      int[] var12 = new int[var7];
      this.image.getPixels(var12, 0, var4, 0, 0, var4, var3);
      this.pixels = new byte[var7 * 3];
      boolean var9 = false;
      this.hasTransparentPixels = false;
      var3 = 0;
      int var6 = 0;

      for(var5 = 0; var3 < var7; var6 = var4) {
         int var8 = var12[var3];
         var4 = var6;
         if (var8 == 0) {
            var4 = var6 + 1;
         }

         byte[] var11 = this.pixels;
         var6 = var5 + 1;
         var11[var5] = (byte)(var8 & 255);
         var5 = var6 + 1;
         var11[var6] = (byte)(var8 >> 8 & 255);
         var11[var5] = (byte)(var8 >> 16 & 255);
         ++var3;
         ++var5;
      }

      double var1 = (double)(var6 * 100) / (double)var7;
      if (var1 > 4.0) {
         var9 = true;
      }

      this.hasTransparentPixels = var9;
      if (Log.isLoggable("AnimatedGifEncoder", 3)) {
         StringBuilder var13 = new StringBuilder();
         var13.append("got pixels for frame with ");
         var13.append(var1);
         var13.append("% transparent pixels");
         Log.d("AnimatedGifEncoder", var13.toString());
      }

   }

   private void setFrameSize(int var1, int var2) {
      this.width = var1;
      this.height = var2;
   }

   private void writeGraphicCtrlExt() throws IOException {
      this.out.write(33);
      this.out.write(249);
      this.out.write(4);
      int var1;
      byte var2;
      if (this.transparent == null && !this.hasTransparentPixels) {
         var2 = 0;
         var1 = 0;
      } else {
         var2 = 1;
         var1 = 2;
      }

      int var3 = this.dispose;
      if (var3 >= 0) {
         var1 = var3 & 7;
      }

      this.out.write(var2 | var1 << 2 | 0 | 0);
      this.writeShort(this.delay);
      this.out.write(this.transIndex);
      this.out.write(0);
   }

   private void writeImageDesc(int var1, int var2) throws IOException {
      this.out.write(44);
      this.writeShort(var1);
      this.writeShort(var2);
      this.writeShort(this.width);
      this.writeShort(this.height);
      if (this.firstFrame) {
         this.out.write(0);
      } else {
         this.out.write(this.palSize | 128);
      }

   }

   private void writeLSD() throws IOException {
      this.writeShort(this.width);
      this.writeShort(this.height);
      this.out.write(this.palSize | 240);
      this.out.write(0);
      this.out.write(0);
   }

   private void writeNetscapeExt() throws IOException {
      this.out.write(33);
      this.out.write(255);
      this.out.write(11);
      this.writeString("NETSCAPE2.0");
      this.out.write(3);
      this.out.write(1);
      this.writeShort(this.repeat);
      this.out.write(0);
   }

   private void writePalette() throws IOException {
      OutputStream var4 = this.out;
      byte[] var3 = this.colorTab;
      var4.write(var3, 0, var3.length);
      int var2 = this.colorTab.length;

      for(int var1 = 0; var1 < 768 - var2; ++var1) {
         this.out.write(0);
      }

   }

   private void writePixels() throws IOException {
      (new LZWEncoder(this.width, this.height, this.indexedPixels, this.colorDepth)).encode(this.out);
   }

   private void writeShort(int var1) throws IOException {
      this.out.write(var1 & 255);
      this.out.write(var1 >> 8 & 255);
   }

   private void writeString(String var1) throws IOException {
      for(int var2 = 0; var2 < var1.length(); ++var2) {
         this.out.write((byte)var1.charAt(var2));
      }

   }

   public boolean addFrame(Bitmap var1) {
      return this.addFrame(var1, 0, 0);
   }

   public boolean addFrame(Bitmap var1, int var2, int var3) {
      boolean var5 = false;
      boolean var4 = var5;
      if (var1 != null) {
         if (!this.started) {
            var4 = var5;
         } else {
            label67: {
               label63: {
                  boolean var10001;
                  label54: {
                     try {
                        if (this.sizeSet) {
                           this.setFrameSize(this.fixedWidth, this.fixedHeight);
                           break label54;
                        }
                     } catch (IOException var10) {
                        var10001 = false;
                        break label63;
                     }

                     try {
                        this.setFrameSize(var1.getWidth(), var1.getHeight());
                     } catch (IOException var9) {
                        var10001 = false;
                        break label63;
                     }
                  }

                  try {
                     this.image = var1;
                     this.getImagePixels();
                     this.analyzePixels();
                     if (this.firstFrame) {
                        this.writeLSD();
                        this.writePalette();
                        if (this.repeat >= 0) {
                           this.writeNetscapeExt();
                        }
                     }
                  } catch (IOException var8) {
                     var10001 = false;
                     break label63;
                  }

                  try {
                     this.writeGraphicCtrlExt();
                     this.writeImageDesc(var2, var3);
                     if (!this.firstFrame) {
                        this.writePalette();
                     }
                  } catch (IOException var7) {
                     var10001 = false;
                     break label63;
                  }

                  try {
                     this.writePixels();
                     this.firstFrame = false;
                     break label67;
                  } catch (IOException var6) {
                     var10001 = false;
                  }
               }

               var4 = var5;
               return var4;
            }

            var4 = true;
         }
      }

      return var4;
   }

   public boolean finish() {
      if (!this.started) {
         return false;
      } else {
         this.started = false;

         boolean var1;
         label19: {
            try {
               this.out.write(59);
               this.out.flush();
               if (this.closeStream) {
                  this.out.close();
               }
            } catch (IOException var3) {
               var1 = false;
               break label19;
            }

            var1 = true;
         }

         this.transIndex = 0;
         this.out = null;
         this.image = null;
         this.pixels = null;
         this.indexedPixels = null;
         this.colorTab = null;
         this.closeStream = false;
         this.firstFrame = true;
         return var1;
      }
   }

   public void setDelay(int var1) {
      this.delay = Math.round((float)var1 / 10.0F);
   }

   public void setDispose(int var1) {
      if (var1 >= 0) {
         this.dispose = var1;
      }

   }

   public void setFrameRate(float var1) {
      if (var1 != 0.0F) {
         this.delay = Math.round(100.0F / var1);
      }

   }

   public void setQuality(int var1) {
      int var2 = var1;
      if (var1 < 1) {
         var2 = 1;
      }

      this.sample = var2;
   }

   public void setRepeat(int var1) {
      if (var1 >= 0) {
         this.repeat = var1;
      }

   }

   public void setSize(int var1, int var2) {
      if (!this.started) {
         this.fixedWidth = var1;
         this.fixedHeight = var2;
         if (var1 < 1) {
            this.fixedWidth = 320;
         }

         if (var2 < 1) {
            this.fixedHeight = 240;
         }

         this.sizeSet = true;
      }
   }

   public void setTransparent(int var1) {
      this.transparent = var1;
   }

   public boolean start(OutputStream var1) {
      boolean var2 = false;
      if (var1 == null) {
         return false;
      } else {
         this.closeStream = false;
         this.out = var1;

         label15: {
            try {
               this.writeString("GIF89a");
            } catch (IOException var3) {
               break label15;
            }

            var2 = true;
         }

         this.started = var2;
         return var2;
      }
   }

   public boolean start(String var1) {
      boolean var2;
      try {
         FileOutputStream var4 = new FileOutputStream(var1);
         BufferedOutputStream var3 = new BufferedOutputStream(var4);
         this.out = var3;
         var2 = this.start((OutputStream)var3);
         this.closeStream = true;
      } catch (IOException var5) {
         var2 = false;
      }

      this.started = var2;
      return var2;
   }
}
