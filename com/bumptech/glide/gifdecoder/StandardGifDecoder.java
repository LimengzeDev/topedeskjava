package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

public class StandardGifDecoder implements GifDecoder {
   private static final int BYTES_PER_INTEGER = 4;
   private static final int COLOR_TRANSPARENT_BLACK = 0;
   private static final int INITIAL_FRAME_POINTER = -1;
   private static final int MASK_INT_LOWEST_BYTE = 255;
   private static final int MAX_STACK_SIZE = 4096;
   private static final int NULL_CODE = -1;
   private static final String TAG = "StandardGifDecoder";
   private int[] act;
   private Bitmap.Config bitmapConfig;
   private final GifDecoder.BitmapProvider bitmapProvider;
   private byte[] block;
   private int downsampledHeight;
   private int downsampledWidth;
   private int framePointer;
   private GifHeader header;
   private Boolean isFirstFrameTransparent;
   private byte[] mainPixels;
   private int[] mainScratch;
   private GifHeaderParser parser;
   private final int[] pct;
   private byte[] pixelStack;
   private short[] prefix;
   private Bitmap previousImage;
   private ByteBuffer rawData;
   private int sampleSize;
   private boolean savePrevious;
   private int status;
   private byte[] suffix;

   public StandardGifDecoder(GifDecoder.BitmapProvider var1) {
      this.pct = new int[256];
      this.bitmapConfig = Config.ARGB_8888;
      this.bitmapProvider = var1;
      this.header = new GifHeader();
   }

   public StandardGifDecoder(GifDecoder.BitmapProvider var1, GifHeader var2, ByteBuffer var3) {
      this(var1, var2, var3, 1);
   }

   public StandardGifDecoder(GifDecoder.BitmapProvider var1, GifHeader var2, ByteBuffer var3, int var4) {
      this(var1);
      this.setData(var2, var3, var4);
   }

   private int averageColorsNear(int var1, int var2, int var3) {
      int var9 = var1;
      int var8 = 0;
      int var7 = 0;
      int var6 = 0;
      int var5 = 0;

      int var4;
      int var10;
      int var11;
      int var12;
      int var13;
      int var14;
      byte[] var16;
      for(var4 = 0; var9 < this.sampleSize + var1; var4 = var10) {
         var16 = this.mainPixels;
         if (var9 >= var16.length || var9 >= var2) {
            break;
         }

         var10 = var16[var9];
         int var15 = this.act[var10 & 255];
         var14 = var8;
         var13 = var7;
         var12 = var6;
         var11 = var5;
         var10 = var4;
         if (var15 != 0) {
            var14 = var8 + (var15 >> 24 & 255);
            var13 = var7 + (var15 >> 16 & 255);
            var12 = var6 + (var15 >> 8 & 255);
            var11 = var5 + (var15 & 255);
            var10 = var4 + 1;
         }

         ++var9;
         var8 = var14;
         var7 = var13;
         var6 = var12;
         var5 = var11;
      }

      var13 = var1 + var3;
      var1 = var13;
      var9 = var7;

      for(var11 = var8; var1 < this.sampleSize + var13; var4 = var3) {
         var16 = this.mainPixels;
         if (var1 >= var16.length || var1 >= var2) {
            break;
         }

         byte var17 = var16[var1];
         var14 = this.act[var17 & 255];
         var12 = var11;
         var10 = var9;
         var8 = var6;
         var7 = var5;
         var3 = var4;
         if (var14 != 0) {
            var12 = var11 + (var14 >> 24 & 255);
            var10 = var9 + (var14 >> 16 & 255);
            var8 = var6 + (var14 >> 8 & 255);
            var7 = var5 + (var14 & 255);
            var3 = var4 + 1;
         }

         ++var1;
         var11 = var12;
         var9 = var10;
         var6 = var8;
         var5 = var7;
      }

      return var4 == 0 ? 0 : var11 / var4 << 24 | var9 / var4 << 16 | var6 / var4 << 8 | var5 / var4;
   }

   private void copyCopyIntoScratchRobust(GifFrame var1) {
      int[] var25 = this.mainScratch;
      int var10 = var1.ih / this.sampleSize;
      int var3 = var1.iy / this.sampleSize;
      int var5 = var1.iw / this.sampleSize;
      int var2 = var1.ix;
      int var17 = this.sampleSize;
      int var18 = var2 / var17;
      var2 = this.framePointer;
      Boolean var24 = true;
      boolean var9;
      if (var2 == 0) {
         var9 = true;
      } else {
         var9 = false;
      }

      int var20 = this.downsampledWidth;
      int var19 = this.downsampledHeight;
      byte[] var27 = this.mainPixels;
      int[] var26 = this.act;
      Boolean var22 = this.isFirstFrameTransparent;
      byte var6 = 8;
      int var7 = 0;
      int var4 = 0;

      int var11;
      for(var2 = 1; var7 < var10; var2 = var11) {
         int var8;
         if (var1.interlace) {
            if (var4 >= var10) {
               ++var2;
               if (var2 != 2) {
                  if (var2 != 3) {
                     if (var2 == 4) {
                        var4 = 1;
                        var6 = 2;
                     }
                  } else {
                     var4 = 2;
                     var6 = 4;
                  }
               } else {
                  var4 = 4;
               }
            }

            var8 = var4 + var6;
            var11 = var2;
         } else {
            var8 = var4;
            var4 = var7;
            var11 = var2;
         }

         var4 += var3;
         boolean var28;
         if (var17 == 1) {
            var28 = true;
         } else {
            var28 = false;
         }

         Boolean var23;
         label91: {
            if (var4 < var19) {
               int var12 = var4 * var20;
               int var13 = var12 + var18;
               var4 = var13 + var5;
               int var14 = var12 + var20;
               var12 = var4;
               if (var14 < var4) {
                  var12 = var14;
               }

               var14 = var7 * var17 * var1.iw;
               if (!var28) {
                  int var15 = var3;
                  var2 = var14;
                  var3 = var5;
                  var5 = var13;

                  while(true) {
                     int var16 = var2;
                     var4 = var15;
                     var23 = var22;
                     var2 = var3;
                     if (var5 >= var12) {
                        break label91;
                     }

                     var2 = this.averageColorsNear(var16, (var12 - var13) * var17 + var14, var1.iw);
                     if (var2 != 0) {
                        var25[var5] = var2;
                        var23 = var22;
                     } else {
                        var23 = var22;
                        if (var9) {
                           var23 = var22;
                           if (var22 == null) {
                              var23 = var24;
                           }
                        }
                     }

                     var2 = var16 + var17;
                     ++var5;
                     var22 = var23;
                  }
               }

               var4 = var13;

               while(true) {
                  var2 = var3;
                  var23 = var22;
                  if (var4 >= var12) {
                     break;
                  }

                  var2 = var26[var27[var14] & 255];
                  if (var2 != 0) {
                     var25[var4] = var2;
                     var23 = var22;
                  } else {
                     var23 = var22;
                     if (var9) {
                        var23 = var22;
                        if (var22 == null) {
                           var23 = var24;
                        }
                     }
                  }

                  var14 += var17;
                  ++var4;
                  var22 = var23;
               }
            } else {
               var23 = var22;
               var2 = var3;
            }

            var4 = var2;
            var2 = var5;
         }

         var22 = var23;
         ++var7;
         var3 = var4;
         var4 = var8;
         var5 = var2;
      }

      if (this.isFirstFrameTransparent == null) {
         boolean var21;
         if (var22 == null) {
            var21 = false;
         } else {
            var21 = var22;
         }

         this.isFirstFrameTransparent = var21;
      }

   }

   private void copyIntoScratchFast(GifFrame var1) {
      int[] var17 = this.mainScratch;
      int var5 = var1.ih;
      int var12 = var1.iy;
      int var11 = var1.iw;
      int var13 = var1.ix;
      boolean var2;
      if (this.framePointer == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      int var14 = this.downsampledWidth;
      byte[] var19 = this.mainPixels;
      int[] var18 = this.act;
      int var3 = 0;

      byte var6;
      for(var6 = -1; var3 < var5; ++var3) {
         int var4 = (var3 + var12) * var14;
         int var7 = var4 + var13;
         int var8 = var7 + var11;
         int var9 = var4 + var14;
         var4 = var8;
         if (var9 < var8) {
            var4 = var9;
         }

         byte var21;
         for(var8 = var1.iw * var3; var7 < var4; var6 = var21) {
            byte var10 = var19[var8];
            int var15 = var10 & 255;
            var21 = var6;
            if (var15 != var6) {
               var9 = var18[var15];
               if (var9 != 0) {
                  var17[var7] = var9;
                  var21 = var6;
               } else {
                  var21 = var10;
               }
            }

            ++var8;
            ++var7;
         }
      }

      Boolean var20 = this.isFirstFrameTransparent;
      boolean var16;
      if ((var20 == null || !var20) && (this.isFirstFrameTransparent != null || !var2 || var6 == -1)) {
         var16 = false;
      } else {
         var16 = true;
      }

      this.isFirstFrameTransparent = var16;
   }

   private void decodeBitmapData(GifFrame var1) {
      if (var1 != null) {
         this.rawData.position(var1.bufferFrameStart);
      }

      int var3;
      int var16;
      if (var1 == null) {
         var16 = this.header.width * this.header.height;
      } else {
         var3 = var1.iw;
         var16 = var1.ih * var3;
      }

      byte[] var28 = this.mainPixels;
      if (var28 == null || var28.length < var16) {
         this.mainPixels = this.bitmapProvider.obtainByteArray(var16);
      }

      byte[] var26 = this.mainPixels;
      if (this.prefix == null) {
         this.prefix = new short[4096];
      }

      short[] var27 = this.prefix;
      if (this.suffix == null) {
         this.suffix = new byte[4096];
      }

      byte[] var25 = this.suffix;
      if (this.pixelStack == null) {
         this.pixelStack = new byte[4097];
      }

      var28 = this.pixelStack;
      var3 = this.readByte();
      int var23 = 1 << var3;
      int var7 = var23 + 2;
      int var9 = var3 + 1;
      int var17 = (1 << var9) - 1;
      int var18 = 0;

      for(var3 = 0; var3 < var23; ++var3) {
         var27[var3] = 0;
         var25[var3] = (byte)var3;
      }

      byte[] var24 = this.block;
      int var4 = var9;
      var3 = var7;
      int var12 = var17;
      int var11 = 0;
      int var14 = 0;
      int var8 = 0;
      int var15 = 0;
      int var10 = 0;
      int var5 = -1;
      int var13 = 0;
      int var6 = 0;

      label94:
      while(var18 < var16) {
         int var19 = var11;
         if (var11 == 0) {
            var19 = this.readBlock();
            if (var19 <= 0) {
               this.status = 3;
               break;
            }

            var14 = 0;
         }

         var15 += (var24[var14] & 255) << var8;
         int var21 = var14 + 1;
         int var22 = var19 - 1;
         var19 = var8 + 8;
         var8 = var3;
         var3 = var5;
         var5 = var4;
         var14 = var6;
         var11 = var18;
         var4 = var7;
         var6 = var8;
         var7 = var14;
         var8 = var19;

         while(true) {
            int var20;
            while(var8 >= var5) {
               var14 = var15 & var12;
               var15 >>= var5;
               var8 -= var5;
               if (var14 == var23) {
                  var12 = var17;
                  var5 = var9;
                  byte var29 = -1;
                  var6 = var4;
                  var4 = var4;
                  var3 = var29;
               } else {
                  if (var14 == var23 + 1) {
                     var19 = var7;
                     var7 = var4;
                     var4 = var5;
                     var5 = var3;
                     var18 = var11;
                     var11 = var22;
                     var14 = var21;
                     var3 = var6;
                     var6 = var19;
                     continue label94;
                  }

                  if (var3 == -1) {
                     var26[var10] = var25[var14];
                     ++var10;
                     ++var11;
                     var7 = var14;
                     var3 = var14;
                  } else {
                     if (var14 >= var6) {
                        var28[var13] = (byte)var7;
                        var7 = var13 + 1;
                        var13 = var3;
                     } else {
                        var7 = var13;
                        var13 = var14;
                     }

                     while(var13 >= var23) {
                        var28[var7] = var25[var13];
                        ++var7;
                        var13 = var27[var13];
                     }

                     var20 = var25[var13] & 255;
                     byte var2 = (byte)var20;
                     var26[var10] = var2;
                     var13 = var7;

                     while(true) {
                        ++var10;
                        ++var11;
                        if (var13 <= 0) {
                           var7 = var5;
                           var19 = var6;
                           var18 = var12;
                           if (var6 < 4096) {
                              var27[var6] = (short)var3;
                              var25[var6] = var2;
                              var3 = var6 + 1;
                              var7 = var5;
                              var19 = var3;
                              var18 = var12;
                              if ((var3 & var12) == 0) {
                                 var7 = var5;
                                 var19 = var3;
                                 var18 = var12;
                                 if (var3 < 4096) {
                                    var7 = var5 + 1;
                                    var18 = var12 + var3;
                                    var19 = var3;
                                 }
                              }
                           }

                           var3 = var14;
                           var5 = var7;
                           var7 = var20;
                           var6 = var19;
                           var12 = var18;
                           break;
                        }

                        --var13;
                        var26[var10] = var28[var13];
                     }
                  }
               }
            }

            var19 = var5;
            var5 = var6;
            var6 = var7;
            var20 = var3;
            var7 = var4;
            var18 = var11;
            var11 = var22;
            var14 = var21;
            var3 = var5;
            var5 = var20;
            var4 = var19;
            break;
         }
      }

      Arrays.fill(var26, var10, var16, (byte)0);
   }

   private GifHeaderParser getHeaderParser() {
      if (this.parser == null) {
         this.parser = new GifHeaderParser();
      }

      return this.parser;
   }

   private Bitmap getNextBitmap() {
      Boolean var1 = this.isFirstFrameTransparent;
      Bitmap.Config var2;
      if (var1 != null && !var1) {
         var2 = this.bitmapConfig;
      } else {
         var2 = Config.ARGB_8888;
      }

      Bitmap var3 = this.bitmapProvider.obtain(this.downsampledWidth, this.downsampledHeight, var2);
      var3.setHasAlpha(true);
      return var3;
   }

   private int readBlock() {
      int var1 = this.readByte();
      if (var1 <= 0) {
         return var1;
      } else {
         ByteBuffer var2 = this.rawData;
         var2.get(this.block, 0, Math.min(var1, var2.remaining()));
         return var1;
      }
   }

   private int readByte() {
      return this.rawData.get() & 255;
   }

   private Bitmap setPixels(GifFrame var1, GifFrame var2) {
      int[] var10 = this.mainScratch;
      int var3 = 0;
      if (var2 == null) {
         Bitmap var11 = this.previousImage;
         if (var11 != null) {
            this.bitmapProvider.release(var11);
         }

         this.previousImage = null;
         Arrays.fill(var10, 0);
      }

      if (var2 != null && var2.dispose == 3 && this.previousImage == null) {
         Arrays.fill(var10, 0);
      }

      if (var2 != null && var2.dispose > 0) {
         if (var2.dispose == 2) {
            int var4 = var3;
            if (!var1.transparency) {
               var4 = this.header.bgColor;
               if (var1.lct != null && this.header.bgIndex == var1.transIndex) {
                  var4 = var3;
               }
            }

            int var8 = var2.ih / this.sampleSize;
            int var5 = var2.iy / this.sampleSize;
            int var9 = var2.iw / this.sampleSize;
            var3 = var2.ix / this.sampleSize;
            int var7 = this.downsampledWidth;
            int var6 = var5 * var7 + var3;

            for(var3 = var6; var3 < var8 * var7 + var6; var3 += this.downsampledWidth) {
               for(var5 = var3; var5 < var3 + var9; ++var5) {
                  var10[var5] = var4;
               }
            }
         } else if (var2.dispose == 3) {
            Bitmap var13 = this.previousImage;
            if (var13 != null) {
               var3 = this.downsampledWidth;
               var13.getPixels(var10, 0, var3, 0, 0, var3, this.downsampledHeight);
            }
         }
      }

      this.decodeBitmapData(var1);
      if (!var1.interlace && this.sampleSize == 1) {
         this.copyIntoScratchFast(var1);
      } else {
         this.copyCopyIntoScratchRobust(var1);
      }

      Bitmap var12;
      if (this.savePrevious && (var1.dispose == 0 || var1.dispose == 1)) {
         if (this.previousImage == null) {
            this.previousImage = this.getNextBitmap();
         }

         var12 = this.previousImage;
         var3 = this.downsampledWidth;
         var12.setPixels(var10, 0, var3, 0, 0, var3, this.downsampledHeight);
      }

      var12 = this.getNextBitmap();
      var3 = this.downsampledWidth;
      var12.setPixels(var10, 0, var3, 0, 0, var3, this.downsampledHeight);
      return var12;
   }

   public void advance() {
      this.framePointer = (this.framePointer + 1) % this.header.frameCount;
   }

   public void clear() {
      this.header = null;
      byte[] var1 = this.mainPixels;
      if (var1 != null) {
         this.bitmapProvider.release(var1);
      }

      int[] var2 = this.mainScratch;
      if (var2 != null) {
         this.bitmapProvider.release(var2);
      }

      Bitmap var3 = this.previousImage;
      if (var3 != null) {
         this.bitmapProvider.release(var3);
      }

      this.previousImage = null;
      this.rawData = null;
      this.isFirstFrameTransparent = null;
      var1 = this.block;
      if (var1 != null) {
         this.bitmapProvider.release(var1);
      }

   }

   public int getByteSize() {
      return this.rawData.limit() + this.mainPixels.length + this.mainScratch.length * 4;
   }

   public int getCurrentFrameIndex() {
      return this.framePointer;
   }

   public ByteBuffer getData() {
      return this.rawData;
   }

   public int getDelay(int var1) {
      if (var1 >= 0 && var1 < this.header.frameCount) {
         var1 = ((GifFrame)this.header.frames.get(var1)).delay;
      } else {
         var1 = -1;
      }

      return var1;
   }

   public int getFrameCount() {
      return this.header.frameCount;
   }

   public int getHeight() {
      return this.header.height;
   }

   @Deprecated
   public int getLoopCount() {
      return this.header.loopCount == -1 ? 1 : this.header.loopCount;
   }

   public int getNetscapeLoopCount() {
      return this.header.loopCount;
   }

   public int getNextDelay() {
      if (this.header.frameCount > 0) {
         int var1 = this.framePointer;
         if (var1 >= 0) {
            return this.getDelay(var1);
         }
      }

      return 0;
   }

   public Bitmap getNextFrame() {
      synchronized(this){}

      Throwable var10000;
      label2232: {
         StringBuilder var2;
         String var3;
         boolean var10001;
         label2233: {
            try {
               if (this.header.frameCount > 0 && this.framePointer >= 0) {
                  break label2233;
               }
            } catch (Throwable var243) {
               var10000 = var243;
               var10001 = false;
               break label2232;
            }

            try {
               var3 = TAG;
               if (Log.isLoggable(var3, 3)) {
                  var2 = new StringBuilder();
                  var2.append("Unable to decode frame, frameCount=");
                  var2.append(this.header.frameCount);
                  var2.append(", framePointer=");
                  var2.append(this.framePointer);
                  Log.d(var3, var2.toString());
               }
            } catch (Throwable var244) {
               var10000 = var244;
               var10001 = false;
               break label2232;
            }

            try {
               this.status = 1;
            } catch (Throwable var242) {
               var10000 = var242;
               var10001 = false;
               break label2232;
            }
         }

         int var1;
         try {
            var1 = this.status;
         } catch (Throwable var241) {
            var10000 = var241;
            var10001 = false;
            break label2232;
         }

         if (var1 != 1 && var1 != 2) {
            label2237: {
               try {
                  this.status = 0;
                  if (this.block == null) {
                     this.block = this.bitmapProvider.obtainByteArray(255);
                  }
               } catch (Throwable var239) {
                  var10000 = var239;
                  var10001 = false;
                  break label2237;
               }

               GifFrame var4;
               try {
                  var4 = (GifFrame)this.header.frames.get(this.framePointer);
                  var1 = this.framePointer - 1;
               } catch (Throwable var238) {
                  var10000 = var238;
                  var10001 = false;
                  break label2237;
               }

               GifFrame var245;
               if (var1 >= 0) {
                  try {
                     var245 = (GifFrame)this.header.frames.get(var1);
                  } catch (Throwable var237) {
                     var10000 = var237;
                     var10001 = false;
                     break label2237;
                  }
               } else {
                  var245 = null;
               }

               int[] var247;
               label2191: {
                  try {
                     if (var4.lct != null) {
                        var247 = var4.lct;
                        break label2191;
                     }
                  } catch (Throwable var236) {
                     var10000 = var236;
                     var10001 = false;
                     break label2237;
                  }

                  try {
                     var247 = this.header.gct;
                  } catch (Throwable var235) {
                     var10000 = var235;
                     var10001 = false;
                     break label2237;
                  }
               }

               try {
                  this.act = var247;
               } catch (Throwable var234) {
                  var10000 = var234;
                  var10001 = false;
                  break label2237;
               }

               if (var247 == null) {
                  label2235: {
                     try {
                        var3 = TAG;
                        if (Log.isLoggable(var3, 3)) {
                           var2 = new StringBuilder();
                           var2.append("No valid color table found for frame #");
                           var2.append(this.framePointer);
                           Log.d(var3, var2.toString());
                        }
                     } catch (Throwable var231) {
                        var10000 = var231;
                        var10001 = false;
                        break label2235;
                     }

                     try {
                        this.status = 1;
                     } catch (Throwable var230) {
                        var10000 = var230;
                        var10001 = false;
                        break label2235;
                     }

                     return null;
                  }
               } else {
                  label2236: {
                     try {
                        if (var4.transparency) {
                           var247 = this.act;
                           System.arraycopy(var247, 0, this.pct, 0, var247.length);
                           var247 = this.pct;
                           this.act = var247;
                           var247[var4.transIndex] = 0;
                           if (var4.dispose == 2 && this.framePointer == 0) {
                              this.isFirstFrameTransparent = true;
                           }
                        }
                     } catch (Throwable var233) {
                        var10000 = var233;
                        var10001 = false;
                        break label2236;
                     }

                     Bitmap var248;
                     try {
                        var248 = this.setPixels(var4, var245);
                     } catch (Throwable var232) {
                        var10000 = var232;
                        var10001 = false;
                        break label2236;
                     }

                     return var248;
                  }
               }
            }
         } else {
            label2238: {
               try {
                  var3 = TAG;
                  if (Log.isLoggable(var3, 3)) {
                     var2 = new StringBuilder();
                     var2.append("Unable to decode frame, status=");
                     var2.append(this.status);
                     Log.d(var3, var2.toString());
                  }
               } catch (Throwable var240) {
                  var10000 = var240;
                  var10001 = false;
                  break label2238;
               }

               return null;
            }
         }
      }

      Throwable var246 = var10000;
      throw var246;
   }

   public int getStatus() {
      return this.status;
   }

   public int getTotalIterationCount() {
      if (this.header.loopCount == -1) {
         return 1;
      } else {
         return this.header.loopCount == 0 ? 0 : this.header.loopCount + 1;
      }
   }

   public int getWidth() {
      return this.header.width;
   }

   public int read(InputStream var1, int var2) {
      if (var1 != null) {
         label54: {
            if (var2 > 0) {
               var2 += 4096;
            } else {
               var2 = 16384;
            }

            IOException var10000;
            label48: {
               byte[] var3;
               ByteArrayOutputStream var4;
               boolean var10001;
               try {
                  var4 = new ByteArrayOutputStream(var2);
                  var3 = new byte[16384];
               } catch (IOException var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label48;
               }

               while(true) {
                  try {
                     var2 = var1.read(var3, 0, 16384);
                  } catch (IOException var7) {
                     var10000 = var7;
                     var10001 = false;
                     break;
                  }

                  if (var2 == -1) {
                     try {
                        var4.flush();
                        this.read(var4.toByteArray());
                        break label54;
                     } catch (IOException var6) {
                        var10000 = var6;
                        var10001 = false;
                        break;
                     }
                  }

                  try {
                     var4.write(var3, 0, var2);
                  } catch (IOException var8) {
                     var10000 = var8;
                     var10001 = false;
                     break;
                  }
               }
            }

            IOException var10 = var10000;
            Log.w(TAG, "Error reading data from stream", var10);
         }
      } else {
         this.status = 2;
      }

      if (var1 != null) {
         try {
            var1.close();
         } catch (IOException var5) {
            Log.w(TAG, "Error closing stream", var5);
         }
      }

      return this.status;
   }

   public int read(byte[] var1) {
      synchronized(this){}

      Throwable var10000;
      label116: {
         boolean var10001;
         GifHeader var3;
         try {
            var3 = this.getHeaderParser().setData(var1).parseHeader();
            this.header = var3;
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label116;
         }

         if (var1 != null) {
            try {
               this.setData(var3, var1);
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label116;
            }
         }

         label104:
         try {
            int var2 = this.status;
            return var2;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label104;
         }
      }

      Throwable var16 = var10000;
      throw var16;
   }

   public void resetFrameIndex() {
      this.framePointer = -1;
   }

   public void setData(GifHeader var1, ByteBuffer var2) {
      synchronized(this){}

      try {
         this.setData(var1, var2, 1);
      } finally {
         ;
      }

   }

   public void setData(GifHeader var1, ByteBuffer var2, int var3) {
      synchronized(this){}
      Throwable var10000;
      boolean var10001;
      if (var3 > 0) {
         label190: {
            Iterator var26;
            try {
               var3 = Integer.highestOneBit(var3);
               this.status = 0;
               this.header = var1;
               this.framePointer = -1;
               var2 = var2.asReadOnlyBuffer();
               this.rawData = var2;
               var2.position(0);
               this.rawData.order(ByteOrder.LITTLE_ENDIAN);
               this.savePrevious = false;
               var26 = var1.frames.iterator();
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label190;
            }

            try {
               while(var26.hasNext()) {
                  if (((GifFrame)var26.next()).dispose == 3) {
                     this.savePrevious = true;
                     break;
                  }
               }
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label190;
            }

            try {
               this.sampleSize = var3;
               this.downsampledWidth = var1.width / var3;
               this.downsampledHeight = var1.height / var3;
               this.mainPixels = this.bitmapProvider.obtainByteArray(var1.width * var1.height);
               this.mainScratch = this.bitmapProvider.obtainIntArray(this.downsampledWidth * this.downsampledHeight);
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               break label190;
            }

            return;
         }
      } else {
         label187:
         try {
            StringBuilder var27 = new StringBuilder();
            var27.append("Sample size must be >=0, not: ");
            var27.append(var3);
            IllegalArgumentException var25 = new IllegalArgumentException(var27.toString());
            throw var25;
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label187;
         }
      }

      Throwable var24 = var10000;
      throw var24;
   }

   public void setData(GifHeader var1, byte[] var2) {
      synchronized(this){}

      try {
         this.setData(var1, ByteBuffer.wrap(var2));
      } finally {
         ;
      }

   }

   public void setDefaultBitmapConfig(Bitmap.Config var1) {
      if (var1 != Config.ARGB_8888 && var1 != Config.RGB_565) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Unsupported format: ");
         var2.append(var1);
         var2.append(", must be one of ");
         var2.append(Config.ARGB_8888);
         var2.append(" or ");
         var2.append(Config.RGB_565);
         throw new IllegalArgumentException(var2.toString());
      } else {
         this.bitmapConfig = var1;
      }
   }
}
