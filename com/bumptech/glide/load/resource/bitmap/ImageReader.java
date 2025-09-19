package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.data.InputStreamRewinder;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.util.ByteBufferUtil;
import com.bumptech.glide.util.Preconditions;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

interface ImageReader {
   Bitmap decodeBitmap(BitmapFactory.Options var1) throws IOException;

   int getImageOrientation() throws IOException;

   ImageHeaderParser.ImageType getImageType() throws IOException;

   void stopGrowingBuffers();

   public static final class ByteArrayReader implements ImageReader {
      private final ArrayPool byteArrayPool;
      private final byte[] bytes;
      private final List<ImageHeaderParser> parsers;

      ByteArrayReader(byte[] var1, List<ImageHeaderParser> var2, ArrayPool var3) {
         this.bytes = var1;
         this.parsers = var2;
         this.byteArrayPool = var3;
      }

      public Bitmap decodeBitmap(BitmapFactory.Options var1) {
         return GlideBitmapFactory.decodeByteArray(this.bytes, var1);
      }

      public int getImageOrientation() throws IOException {
         return ImageHeaderParserUtils.getOrientation(this.parsers, ByteBuffer.wrap(this.bytes), this.byteArrayPool);
      }

      public ImageHeaderParser.ImageType getImageType() throws IOException {
         return ImageHeaderParserUtils.getType(this.parsers, ByteBuffer.wrap(this.bytes));
      }

      public void stopGrowingBuffers() {
      }
   }

   public static final class ByteBufferReader implements ImageReader {
      private final ByteBuffer buffer;
      private final ArrayPool byteArrayPool;
      private final List<ImageHeaderParser> parsers;

      ByteBufferReader(ByteBuffer var1, List<ImageHeaderParser> var2, ArrayPool var3) {
         this.buffer = var1;
         this.parsers = var2;
         this.byteArrayPool = var3;
      }

      private InputStream stream() {
         return ByteBufferUtil.toStream(ByteBufferUtil.rewind(this.buffer));
      }

      public Bitmap decodeBitmap(BitmapFactory.Options var1) {
         return GlideBitmapFactory.decodeStream(this.stream(), var1);
      }

      public int getImageOrientation() throws IOException {
         return ImageHeaderParserUtils.getOrientation(this.parsers, ByteBufferUtil.rewind(this.buffer), this.byteArrayPool);
      }

      public ImageHeaderParser.ImageType getImageType() throws IOException {
         return ImageHeaderParserUtils.getType(this.parsers, ByteBufferUtil.rewind(this.buffer));
      }

      public void stopGrowingBuffers() {
      }
   }

   public static final class FileReader implements ImageReader {
      private final ArrayPool byteArrayPool;
      private final File file;
      private final List<ImageHeaderParser> parsers;

      FileReader(File var1, List<ImageHeaderParser> var2, ArrayPool var3) {
         this.file = var1;
         this.parsers = var2;
         this.byteArrayPool = var3;
      }

      public Bitmap decodeBitmap(BitmapFactory.Options var1) throws FileNotFoundException {
         Object var2 = null;
         boolean var13 = false;

         RecyclableBufferedInputStream var3;
         try {
            var13 = true;
            FileInputStream var4 = new FileInputStream(this.file);
            var3 = new RecyclableBufferedInputStream(var4, this.byteArrayPool);
            var13 = false;
         } finally {
            if (var13) {
               if (var2 != null) {
                  try {
                     ((InputStream)var2).close();
                  } catch (IOException var14) {
                  }
               }

            }
         }

         Bitmap var18;
         try {
            var18 = GlideBitmapFactory.decodeStream(var3, var1);
         } finally {
            ;
         }

         try {
            var3.close();
         } catch (IOException var15) {
         }

         return var18;
      }

      public int getImageOrientation() throws IOException {
         // $FF: Couldn't be decompiled
      }

      public ImageHeaderParser.ImageType getImageType() throws IOException {
         // $FF: Couldn't be decompiled
      }

      public void stopGrowingBuffers() {
      }
   }

   public static final class InputStreamImageReader implements ImageReader {
      private final ArrayPool byteArrayPool;
      private final InputStreamRewinder dataRewinder;
      private final List<ImageHeaderParser> parsers;

      InputStreamImageReader(InputStream var1, List<ImageHeaderParser> var2, ArrayPool var3) {
         this.byteArrayPool = (ArrayPool)Preconditions.checkNotNull(var3);
         this.parsers = (List)Preconditions.checkNotNull(var2);
         this.dataRewinder = new InputStreamRewinder(var1, var3);
      }

      public Bitmap decodeBitmap(BitmapFactory.Options var1) throws IOException {
         return GlideBitmapFactory.decodeStream(this.dataRewinder.rewindAndGet(), var1);
      }

      public int getImageOrientation() throws IOException {
         return ImageHeaderParserUtils.getOrientation(this.parsers, this.dataRewinder.rewindAndGet(), this.byteArrayPool);
      }

      public ImageHeaderParser.ImageType getImageType() throws IOException {
         return ImageHeaderParserUtils.getType(this.parsers, this.dataRewinder.rewindAndGet(), this.byteArrayPool);
      }

      public void stopGrowingBuffers() {
         this.dataRewinder.fixMarkLimits();
      }
   }

   public static final class ParcelFileDescriptorImageReader implements ImageReader {
      private final ArrayPool byteArrayPool;
      private final ParcelFileDescriptorRewinder dataRewinder;
      private final List<ImageHeaderParser> parsers;

      ParcelFileDescriptorImageReader(ParcelFileDescriptor var1, List<ImageHeaderParser> var2, ArrayPool var3) {
         this.byteArrayPool = (ArrayPool)Preconditions.checkNotNull(var3);
         this.parsers = (List)Preconditions.checkNotNull(var2);
         this.dataRewinder = new ParcelFileDescriptorRewinder(var1);
      }

      public Bitmap decodeBitmap(BitmapFactory.Options var1) throws IOException {
         return GlideBitmapFactory.decodeFileDescriptor(this.dataRewinder.rewindAndGet().getFileDescriptor(), var1);
      }

      public int getImageOrientation() throws IOException {
         return ImageHeaderParserUtils.getOrientation(this.parsers, this.dataRewinder, this.byteArrayPool);
      }

      public ImageHeaderParser.ImageType getImageType() throws IOException {
         return ImageHeaderParserUtils.getType(this.parsers, this.dataRewinder, this.byteArrayPool);
      }

      public void stopGrowingBuffers() {
      }
   }
}
