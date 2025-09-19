package com.bumptech.glide.load;

import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class ImageHeaderParserUtils {
   private static final int MARK_READ_LIMIT = 5242880;

   private ImageHeaderParserUtils() {
   }

   public static int getOrientation(List<ImageHeaderParser> var0, ParcelFileDescriptorRewinder var1, ArrayPool var2) throws IOException {
      return getOrientationInternal(var0, new OrientationReader(var1, var2) {
         final ArrayPool val$byteArrayPool;
         final ParcelFileDescriptorRewinder val$parcelFileDescriptorRewinder;

         {
            this.val$parcelFileDescriptorRewinder = var1;
            this.val$byteArrayPool = var2;
         }

         public int getOrientationAndRewind(ImageHeaderParser var1) throws IOException {
            Object var3 = null;
            boolean var10 = false;

            RecyclableBufferedInputStream var4;
            try {
               var10 = true;
               FileInputStream var5 = new FileInputStream(this.val$parcelFileDescriptorRewinder.rewindAndGet().getFileDescriptor());
               var4 = new RecyclableBufferedInputStream(var5, this.val$byteArrayPool);
               var10 = false;
            } finally {
               if (var10) {
                  if (var3 != null) {
                     ((RecyclableBufferedInputStream)var3).release();
                  }

                  this.val$parcelFileDescriptorRewinder.rewindAndGet();
               }
            }

            int var2;
            try {
               var2 = var1.getOrientation((InputStream)var4, this.val$byteArrayPool);
            } finally {
               ;
            }

            var4.release();
            this.val$parcelFileDescriptorRewinder.rewindAndGet();
            return var2;
         }
      });
   }

   public static int getOrientation(List<ImageHeaderParser> var0, InputStream var1, ArrayPool var2) throws IOException {
      if (var1 == null) {
         return -1;
      } else {
         Object var3 = var1;
         if (!var1.markSupported()) {
            var3 = new RecyclableBufferedInputStream(var1, var2);
         }

         ((InputStream)var3).mark(5242880);
         return getOrientationInternal(var0, new OrientationReader((InputStream)var3, var2) {
            final ArrayPool val$byteArrayPool;
            final InputStream val$finalIs;

            {
               this.val$finalIs = var1;
               this.val$byteArrayPool = var2;
            }

            public int getOrientationAndRewind(ImageHeaderParser var1) throws IOException {
               int var2;
               try {
                  var2 = var1.getOrientation(this.val$finalIs, this.val$byteArrayPool);
               } finally {
                  this.val$finalIs.reset();
               }

               return var2;
            }
         });
      }
   }

   public static int getOrientation(List<ImageHeaderParser> var0, ByteBuffer var1, ArrayPool var2) throws IOException {
      return var1 == null ? -1 : getOrientationInternal(var0, new OrientationReader(var1, var2) {
         final ArrayPool val$arrayPool;
         final ByteBuffer val$buffer;

         {
            this.val$buffer = var1;
            this.val$arrayPool = var2;
         }

         public int getOrientationAndRewind(ImageHeaderParser var1) throws IOException {
            int var2;
            try {
               var2 = var1.getOrientation(this.val$buffer, this.val$arrayPool);
            } finally {
               ByteBufferUtil.rewind(this.val$buffer);
            }

            return var2;
         }
      });
   }

   private static int getOrientationInternal(List<ImageHeaderParser> var0, OrientationReader var1) throws IOException {
      int var3 = var0.size();

      for(int var2 = 0; var2 < var3; ++var2) {
         int var4 = var1.getOrientationAndRewind((ImageHeaderParser)var0.get(var2));
         if (var4 != -1) {
            return var4;
         }
      }

      return -1;
   }

   public static ImageHeaderParser.ImageType getType(List<ImageHeaderParser> var0, ParcelFileDescriptorRewinder var1, ArrayPool var2) throws IOException {
      return getTypeInternal(var0, new TypeReader(var1, var2) {
         final ArrayPool val$byteArrayPool;
         final ParcelFileDescriptorRewinder val$parcelFileDescriptorRewinder;

         {
            this.val$parcelFileDescriptorRewinder = var1;
            this.val$byteArrayPool = var2;
         }

         public ImageHeaderParser.ImageType getTypeAndRewind(ImageHeaderParser var1) throws IOException {
            Object var2 = null;
            boolean var9 = false;

            RecyclableBufferedInputStream var3;
            try {
               var9 = true;
               FileInputStream var4 = new FileInputStream(this.val$parcelFileDescriptorRewinder.rewindAndGet().getFileDescriptor());
               var3 = new RecyclableBufferedInputStream(var4, this.val$byteArrayPool);
               var9 = false;
            } finally {
               if (var9) {
                  if (var2 != null) {
                     ((RecyclableBufferedInputStream)var2).release();
                  }

                  this.val$parcelFileDescriptorRewinder.rewindAndGet();
               }
            }

            ImageHeaderParser.ImageType var12;
            try {
               var12 = var1.getType((InputStream)var3);
            } finally {
               ;
            }

            var3.release();
            this.val$parcelFileDescriptorRewinder.rewindAndGet();
            return var12;
         }
      });
   }

   public static ImageHeaderParser.ImageType getType(List<ImageHeaderParser> var0, InputStream var1, ArrayPool var2) throws IOException {
      if (var1 == null) {
         return ImageHeaderParser.ImageType.UNKNOWN;
      } else {
         Object var3 = var1;
         if (!var1.markSupported()) {
            var3 = new RecyclableBufferedInputStream(var1, var2);
         }

         ((InputStream)var3).mark(5242880);
         return getTypeInternal(var0, new TypeReader((InputStream)var3) {
            final InputStream val$finalIs;

            {
               this.val$finalIs = var1;
            }

            public ImageHeaderParser.ImageType getTypeAndRewind(ImageHeaderParser var1) throws IOException {
               ImageHeaderParser.ImageType var4;
               try {
                  var4 = var1.getType(this.val$finalIs);
               } finally {
                  this.val$finalIs.reset();
               }

               return var4;
            }
         });
      }
   }

   public static ImageHeaderParser.ImageType getType(List<ImageHeaderParser> var0, ByteBuffer var1) throws IOException {
      return var1 == null ? ImageHeaderParser.ImageType.UNKNOWN : getTypeInternal(var0, new TypeReader(var1) {
         final ByteBuffer val$buffer;

         {
            this.val$buffer = var1;
         }

         public ImageHeaderParser.ImageType getTypeAndRewind(ImageHeaderParser var1) throws IOException {
            ImageHeaderParser.ImageType var4;
            try {
               var4 = var1.getType(this.val$buffer);
            } finally {
               ByteBufferUtil.rewind(this.val$buffer);
            }

            return var4;
         }
      });
   }

   private static ImageHeaderParser.ImageType getTypeInternal(List<ImageHeaderParser> var0, TypeReader var1) throws IOException {
      int var3 = var0.size();

      for(int var2 = 0; var2 < var3; ++var2) {
         ImageHeaderParser.ImageType var4 = var1.getTypeAndRewind((ImageHeaderParser)var0.get(var2));
         if (var4 != ImageHeaderParser.ImageType.UNKNOWN) {
            return var4;
         }
      }

      return ImageHeaderParser.ImageType.UNKNOWN;
   }

   private interface OrientationReader {
      int getOrientationAndRewind(ImageHeaderParser var1) throws IOException;
   }

   private interface TypeReader {
      ImageHeaderParser.ImageType getTypeAndRewind(ImageHeaderParser var1) throws IOException;
   }
}
