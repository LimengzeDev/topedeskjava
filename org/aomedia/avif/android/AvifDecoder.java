package org.aomedia.avif.android;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;

public class AvifDecoder {
   private boolean alphaPresent;
   private long decoder;
   private int depth;
   private int frameCount;
   private double[] frameDurations;
   private int height;
   private int repetitionCount;
   private int width;

   static {
      try {
         System.loadLibrary("avif_android");
      } catch (UnsatisfiedLinkError var1) {
         var1.printStackTrace();
      }

   }

   private AvifDecoder(ByteBuffer var1, int var2) {
      this.decoder = this.createDecoder(var1, var1.remaining(), var2);
   }

   public static AvifDecoder create(ByteBuffer var0) {
      return create(var0, 1);
   }

   public static AvifDecoder create(ByteBuffer var0, int var1) {
      AvifDecoder var2 = new AvifDecoder(var0, var1);
      AvifDecoder var3 = var2;
      if (var2.decoder == 0L) {
         var3 = null;
      }

      return var3;
   }

   private native long createDecoder(ByteBuffer var1, int var2, int var3);

   public static boolean decode(ByteBuffer var0, int var1, Bitmap var2) {
      return decode(var0, var1, var2, 0);
   }

   public static native boolean decode(ByteBuffer var0, int var1, Bitmap var2, int var3);

   private native void destroyDecoder(long var1);

   public static native boolean getInfo(ByteBuffer var0, int var1, Info var2);

   public static boolean isAvifImage(ByteBuffer var0) {
      return isAvifImage(var0, var0.remaining());
   }

   private static native boolean isAvifImage(ByteBuffer var0, int var1);

   private native int nextFrame(long var1, Bitmap var3);

   private native int nextFrameIndex(long var1);

   private native int nthFrame(long var1, int var3, Bitmap var4);

   public static native String resultToString(int var0);

   public static native String versionString();

   public boolean getAlphaPresent() {
      return this.alphaPresent;
   }

   public int getDepth() {
      return this.depth;
   }

   public int getFrameCount() {
      return this.frameCount;
   }

   public double[] getFrameDurations() {
      return this.frameDurations;
   }

   public int getHeight() {
      return this.height;
   }

   public int getRepetitionCount() {
      return this.repetitionCount;
   }

   public int getWidth() {
      return this.width;
   }

   public int nextFrame(Bitmap var1) {
      return this.nextFrame(this.decoder, var1);
   }

   public int nextFrameIndex() {
      return this.nextFrameIndex(this.decoder);
   }

   public int nthFrame(int var1, Bitmap var2) {
      return this.nthFrame(this.decoder, var1, var2);
   }

   public void release() {
      long var1 = this.decoder;
      if (var1 != 0L) {
         this.destroyDecoder(var1);
      }

      this.decoder = 0L;
   }

   public static class Info {
      public boolean alphaPresent;
      public int depth;
      public int height;
      public int width;
   }
}
