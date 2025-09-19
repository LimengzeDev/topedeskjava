package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.Objects;

public abstract class AbstractDiskHttpData extends AbstractHttpData {
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(AbstractDiskHttpData.class);
   private File file;
   private FileChannel fileChannel;
   private boolean isRenamed;

   protected AbstractDiskHttpData(String var1, Charset var2, long var3) {
      super(var1, var2, var3);
   }

   private static byte[] readFrom(File var0) throws IOException {
      long var3 = var0.length();
      if (var3 <= 2147483647L) {
         FileInputStream var14 = new FileInputStream(var0);
         byte[] var7 = new byte[(int)var3];

         Throwable var10000;
         label104: {
            ByteBuffer var5;
            FileChannel var6;
            boolean var10001;
            try {
               var6 = var14.getChannel();
               var5 = ByteBuffer.wrap(var7);
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label104;
            }

            int var1 = 0;

            while(true) {
               if ((long)var1 >= var3) {
                  var14.close();
                  return var7;
               }

               int var2;
               try {
                  var2 = var6.read(var5);
               } catch (Throwable var12) {
                  var10000 = var12;
                  var10001 = false;
                  break;
               }

               var1 += var2;
            }
         }

         Throwable var15 = var10000;
         var14.close();
         throw var15;
      } else {
         throw new IllegalArgumentException("File too big to be loaded in memory");
      }
   }

   private File tempFile() throws IOException {
      String var2 = this.getDiskFilename();
      String var3;
      if (var2 != null) {
         StringBuilder var1 = new StringBuilder();
         var1.append('_');
         var1.append(var2);
         var3 = var1.toString();
      } else {
         var3 = this.getPostfix();
      }

      File var4;
      if (this.getBaseDirectory() == null) {
         var4 = File.createTempFile(this.getPrefix(), var3);
      } else {
         var4 = File.createTempFile(this.getPrefix(), var3, new File(this.getBaseDirectory()));
      }

      if (this.deleteOnExit()) {
         var4.deleteOnExit();
      }

      return var4;
   }

   public void addContent(ByteBuf var1, boolean var2) throws IOException {
      Throwable var10000;
      label998: {
         if (var1 != null) {
            int var4;
            long var7;
            boolean var10001;
            try {
               var4 = var1.readableBytes();
               var7 = this.size;
            } catch (Throwable var97) {
               var10000 = var97;
               var10001 = false;
               break label998;
            }

            long var5 = (long)var4;

            label1001: {
               label982:
               try {
                  this.checkSize(var7 + var5);
                  if (this.definedSize > 0L && this.definedSize < this.size + var5) {
                     break label982;
                  }
                  break label1001;
               } catch (Throwable var100) {
                  var10000 = var100;
                  var10001 = false;
                  break label998;
               }

               try {
                  StringBuilder var102 = new StringBuilder();
                  var102.append("Out of size: ");
                  var102.append(this.size + var5);
                  var102.append(" > ");
                  var102.append(this.definedSize);
                  IOException var103 = new IOException(var102.toString());
                  throw var103;
               } catch (Throwable var92) {
                  var10000 = var92;
                  var10001 = false;
                  break label998;
               }
            }

            ByteBuffer var9;
            label1002: {
               try {
                  if (var1.nioBufferCount() == 1) {
                     var9 = var1.nioBuffer();
                     break label1002;
                  }
               } catch (Throwable var99) {
                  var10000 = var99;
                  var10001 = false;
                  break label998;
               }

               try {
                  var9 = var1.copy().nioBuffer();
               } catch (Throwable var96) {
                  var10000 = var96;
                  var10001 = false;
                  break label998;
               }
            }

            try {
               if (this.file == null) {
                  this.file = this.tempFile();
               }
            } catch (Throwable var95) {
               var10000 = var95;
               var10001 = false;
               break label998;
            }

            try {
               if (this.fileChannel == null) {
                  FileOutputStream var10 = new FileOutputStream(this.file);
                  this.fileChannel = var10.getChannel();
               }
            } catch (Throwable var98) {
               var10000 = var98;
               var10001 = false;
               break label998;
            }

            int var3 = 0;

            while(var3 < var4) {
               try {
                  var3 += this.fileChannel.write(var9);
               } catch (Throwable var94) {
                  var10000 = var94;
                  var10001 = false;
                  break label998;
               }
            }

            try {
               this.size += var5;
               var1.readerIndex(var1.readerIndex() + var3);
            } catch (Throwable var93) {
               var10000 = var93;
               var10001 = false;
               break label998;
            }

            var1.release();
         }

         if (var2) {
            if (this.file == null) {
               this.file = this.tempFile();
            }

            if (this.fileChannel == null) {
               this.fileChannel = (new FileOutputStream(this.file)).getChannel();
            }

            this.fileChannel.force(false);
            this.fileChannel.close();
            this.fileChannel = null;
            this.setCompleted();
         } else {
            Objects.requireNonNull(var1, "buffer");
         }

         return;
      }

      Throwable var101 = var10000;
      var1.release();
      throw var101;
   }

   public void delete() {
      FileChannel var1 = this.fileChannel;
      if (var1 != null) {
         try {
            var1.force(false);
            this.fileChannel.close();
         } catch (IOException var2) {
            logger.warn("Failed to close a file.", (Throwable)var2);
         }

         this.fileChannel = null;
      }

      if (!this.isRenamed) {
         File var3 = this.file;
         if (var3 != null && var3.exists() && !this.file.delete()) {
            logger.warn("Failed to delete: {}", (Object)this.file);
         }

         this.file = null;
      }

   }

   protected abstract boolean deleteOnExit();

   public byte[] get() throws IOException {
      File var1 = this.file;
      return var1 == null ? EmptyArrays.EMPTY_BYTES : readFrom(var1);
   }

   protected abstract String getBaseDirectory();

   public ByteBuf getByteBuf() throws IOException {
      File var1 = this.file;
      return var1 == null ? Unpooled.EMPTY_BUFFER : Unpooled.wrappedBuffer(readFrom(var1));
   }

   public ByteBuf getChunk(int var1) throws IOException {
      if (this.file != null && var1 != 0) {
         if (this.fileChannel == null) {
            this.fileChannel = (new FileInputStream(this.file)).getChannel();
         }

         ByteBuffer var4 = ByteBuffer.allocate(var1);

         int var2;
         int var3;
         for(var2 = 0; var2 < var1; var2 += var3) {
            var3 = this.fileChannel.read(var4);
            if (var3 == -1) {
               this.fileChannel.close();
               this.fileChannel = null;
               break;
            }
         }

         if (var2 == 0) {
            return Unpooled.EMPTY_BUFFER;
         } else {
            var4.flip();
            ByteBuf var5 = Unpooled.wrappedBuffer(var4);
            var5.readerIndex(0);
            var5.writerIndex(var2);
            return var5;
         }
      } else {
         return Unpooled.EMPTY_BUFFER;
      }
   }

   protected abstract String getDiskFilename();

   public File getFile() throws IOException {
      return this.file;
   }

   protected abstract String getPostfix();

   protected abstract String getPrefix();

   public String getString() throws IOException {
      return this.getString(HttpConstants.DEFAULT_CHARSET);
   }

   public String getString(Charset var1) throws IOException {
      File var2 = this.file;
      if (var2 == null) {
         return "";
      } else {
         return var1 == null ? new String(readFrom(var2), HttpConstants.DEFAULT_CHARSET.name()) : new String(readFrom(var2), var1.name());
      }
   }

   public boolean isInMemory() {
      return false;
   }

   public boolean renameTo(File param1) throws IOException {
      // $FF: Couldn't be decompiled
   }

   public void setContent(ByteBuf var1) throws IOException {
      Objects.requireNonNull(var1, "buffer");

      Throwable var10000;
      label1214: {
         StringBuilder var4;
         IOException var5;
         boolean var10001;
         label1218: {
            label1207:
            try {
               this.size = (long)var1.readableBytes();
               this.checkSize(this.size);
               if (this.definedSize > 0L && this.definedSize < this.size) {
                  break label1207;
               }
               break label1218;
            } catch (Throwable var138) {
               var10000 = var138;
               var10001 = false;
               break label1214;
            }

            try {
               var4 = new StringBuilder();
               var4.append("Out of size: ");
               var4.append(this.size);
               var4.append(" > ");
               var4.append(this.definedSize);
               var5 = new IOException(var4.toString());
               throw var5;
            } catch (Throwable var129) {
               var10000 = var129;
               var10001 = false;
               break label1214;
            }
         }

         try {
            if (this.file == null) {
               this.file = this.tempFile();
            }
         } catch (Throwable var137) {
            var10000 = var137;
            var10001 = false;
            break label1214;
         }

         label1215: {
            boolean var3;
            try {
               if (var1.readableBytes() != 0) {
                  break label1215;
               }

               var3 = this.file.createNewFile();
            } catch (Throwable var136) {
               var10000 = var136;
               var10001 = false;
               break label1214;
            }

            if (var3) {
               var1.release();
               return;
            }

            try {
               var4 = new StringBuilder();
               var4.append("file exists already: ");
               var4.append(this.file);
               var5 = new IOException(var4.toString());
               throw var5;
            } catch (Throwable var130) {
               var10000 = var130;
               var10001 = false;
               break label1214;
            }
         }

         FileOutputStream var139;
         try {
            var139 = new FileOutputStream(this.file);
         } catch (Throwable var135) {
            var10000 = var135;
            var10001 = false;
            break label1214;
         }

         label1216: {
            label1217: {
               ByteBuffer var6;
               FileChannel var141;
               try {
                  var141 = var139.getChannel();
                  var6 = var1.nioBuffer();
               } catch (Throwable var134) {
                  var10000 = var134;
                  var10001 = false;
                  break label1217;
               }

               int var2 = 0;

               while(true) {
                  try {
                     if ((long)var2 >= this.size) {
                        break;
                     }

                     var2 += var141.write(var6);
                  } catch (Throwable var133) {
                     var10000 = var133;
                     var10001 = false;
                     break label1217;
                  }
               }

               label1173:
               try {
                  var1.readerIndex(var1.readerIndex() + var2);
                  var141.force(false);
                  break label1216;
               } catch (Throwable var132) {
                  var10000 = var132;
                  var10001 = false;
                  break label1173;
               }
            }

            Throwable var142 = var10000;

            try {
               var139.close();
               throw var142;
            } catch (Throwable var128) {
               var10000 = var128;
               var10001 = false;
               break label1214;
            }
         }

         try {
            var139.close();
            this.setCompleted();
         } catch (Throwable var131) {
            var10000 = var131;
            var10001 = false;
            break label1214;
         }

         var1.release();
         return;
      }

      Throwable var140 = var10000;
      var1.release();
      throw var140;
   }

   public void setContent(File var1) throws IOException {
      if (this.file != null) {
         this.delete();
      }

      this.file = var1;
      this.size = var1.length();
      this.checkSize(this.size);
      this.isRenamed = true;
      this.setCompleted();
   }

   public void setContent(InputStream var1) throws IOException {
      Objects.requireNonNull(var1, "inputStream");
      if (this.file != null) {
         this.delete();
      }

      this.file = this.tempFile();
      FileOutputStream var4 = new FileOutputStream(this.file);

      int var2;
      label187: {
         Throwable var10000;
         label193: {
            int var3;
            FileChannel var5;
            byte[] var6;
            ByteBuffer var7;
            boolean var10001;
            try {
               var5 = var4.getChannel();
               var6 = new byte[16384];
               var7 = ByteBuffer.wrap(var6);
               var3 = var1.read(var6);
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               break label193;
            }

            var2 = 0;

            while(var3 > 0) {
               try {
                  var7.position(var3).flip();
                  var2 += var5.write(var7);
                  this.checkSize((long)var2);
                  var3 = var1.read(var6);
               } catch (Throwable var18) {
                  var10000 = var18;
                  var10001 = false;
                  break label193;
               }
            }

            label175:
            try {
               var5.force(false);
               break label187;
            } catch (Throwable var17) {
               var10000 = var17;
               var10001 = false;
               break label175;
            }
         }

         Throwable var20 = var10000;
         var4.close();
         throw var20;
      }

      var4.close();
      this.size = (long)var2;
      if (this.definedSize > 0L && this.definedSize < this.size) {
         if (!this.file.delete()) {
            logger.warn("Failed to delete: {}", (Object)this.file);
         }

         this.file = null;
         StringBuilder var21 = new StringBuilder();
         var21.append("Out of size: ");
         var21.append(this.size);
         var21.append(" > ");
         var21.append(this.definedSize);
         throw new IOException(var21.toString());
      } else {
         this.isRenamed = true;
         this.setCompleted();
      }
   }

   public HttpData touch() {
      return this;
   }

   public HttpData touch(Object var1) {
      return this;
   }
}
