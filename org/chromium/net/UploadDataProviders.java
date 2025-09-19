package org.chromium.net;

import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

public final class UploadDataProviders {
   private UploadDataProviders() {
   }

   public static UploadDataProvider create(ParcelFileDescriptor var0) {
      return new FileUploadProvider(new FileChannelProvider(var0) {
         final ParcelFileDescriptor val$fd;

         {
            this.val$fd = var1;
         }

         public FileChannel getChannel() throws IOException {
            if (this.val$fd.getStatSize() != -1L) {
               return (new ParcelFileDescriptor.AutoCloseInputStream(this.val$fd)).getChannel();
            } else {
               this.val$fd.close();
               StringBuilder var1 = new StringBuilder();
               var1.append("Not a file: ");
               var1.append(this.val$fd);
               throw new IllegalArgumentException(var1.toString());
            }
         }
      });
   }

   public static UploadDataProvider create(File var0) {
      return new FileUploadProvider(new FileChannelProvider(var0) {
         final File val$file;

         {
            this.val$file = var1;
         }

         public FileChannel getChannel() throws IOException {
            return (new FileInputStream(this.val$file)).getChannel();
         }
      });
   }

   public static UploadDataProvider create(ByteBuffer var0) {
      return new ByteBufferUploadProvider(var0.slice());
   }

   public static UploadDataProvider create(byte[] var0) {
      return create(var0, 0, var0.length);
   }

   public static UploadDataProvider create(byte[] var0, int var1, int var2) {
      return new ByteBufferUploadProvider(ByteBuffer.wrap(var0, var1, var2).slice());
   }

   private static final class ByteBufferUploadProvider extends UploadDataProvider {
      private final ByteBuffer mUploadBuffer;

      private ByteBufferUploadProvider(ByteBuffer var1) {
         this.mUploadBuffer = var1;
      }

      // $FF: synthetic method
      ByteBufferUploadProvider(ByteBuffer var1, Object var2) {
         this(var1);
      }

      public long getLength() {
         return (long)this.mUploadBuffer.limit();
      }

      public void read(UploadDataSink var1, ByteBuffer var2) {
         if (var2.hasRemaining()) {
            if (var2.remaining() >= this.mUploadBuffer.remaining()) {
               var2.put(this.mUploadBuffer);
            } else {
               int var3 = this.mUploadBuffer.limit();
               ByteBuffer var4 = this.mUploadBuffer;
               var4.limit(var4.position() + var2.remaining());
               var2.put(this.mUploadBuffer);
               this.mUploadBuffer.limit(var3);
            }

            var1.onReadSucceeded(false);
         } else {
            throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
         }
      }

      public void rewind(UploadDataSink var1) {
         this.mUploadBuffer.position(0);
         var1.onRewindSucceeded();
      }
   }

   private interface FileChannelProvider {
      FileChannel getChannel() throws IOException;
   }

   private static final class FileUploadProvider extends UploadDataProvider {
      private volatile FileChannel mChannel;
      private final Object mLock;
      private final FileChannelProvider mProvider;

      private FileUploadProvider(FileChannelProvider var1) {
         this.mLock = new Object();
         this.mProvider = var1;
      }

      // $FF: synthetic method
      FileUploadProvider(FileChannelProvider var1, Object var2) {
         this(var1);
      }

      private FileChannel getChannel() throws IOException {
         if (this.mChannel == null) {
            Object var1 = this.mLock;
            synchronized(var1){}

            Throwable var10000;
            boolean var10001;
            label144: {
               try {
                  if (this.mChannel == null) {
                     this.mChannel = this.mProvider.getChannel();
                  }
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label144;
               }

               label141:
               try {
                  return this.mChannel;
               } catch (Throwable var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label141;
               }
            }

            while(true) {
               Throwable var2 = var10000;

               try {
                  throw var2;
               } catch (Throwable var12) {
                  var10000 = var12;
                  var10001 = false;
                  continue;
               }
            }
         } else {
            return this.mChannel;
         }
      }

      public void close() throws IOException {
         FileChannel var1 = this.mChannel;
         if (var1 != null) {
            var1.close();
         }

      }

      public long getLength() throws IOException {
         return this.getChannel().size();
      }

      public void read(UploadDataSink var1, ByteBuffer var2) throws IOException {
         if (!var2.hasRemaining()) {
            throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
         } else {
            FileChannel var5 = this.getChannel();

            int var4;
            for(int var3 = 0; var3 == 0; var3 += var4) {
               var4 = var5.read(var2);
               if (var4 == -1) {
                  break;
               }
            }

            var1.onReadSucceeded(false);
         }
      }

      public void rewind(UploadDataSink var1) throws IOException {
         this.getChannel().position(0L);
         var1.onRewindSucceeded();
      }
   }
}
