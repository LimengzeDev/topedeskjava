package io.netty.channel;

import io.netty.util.AbstractReferenceCounted;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.WritableByteChannel;
import java.util.Objects;

public class DefaultFileRegion extends AbstractReferenceCounted implements FileRegion {
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(DefaultFileRegion.class);
   private final long count;
   private final File f;
   private FileChannel file;
   private final long position;
   private long transferred;

   public DefaultFileRegion(File var1, long var2, long var4) {
      Objects.requireNonNull(var1, "f");
      StringBuilder var6;
      if (var2 >= 0L) {
         if (var4 >= 0L) {
            this.position = var2;
            this.count = var4;
            this.f = var1;
         } else {
            var6 = new StringBuilder();
            var6.append("count must be >= 0 but was ");
            var6.append(var4);
            throw new IllegalArgumentException(var6.toString());
         }
      } else {
         var6 = new StringBuilder();
         var6.append("position must be >= 0 but was ");
         var6.append(var2);
         throw new IllegalArgumentException(var6.toString());
      }
   }

   public DefaultFileRegion(FileChannel var1, long var2, long var4) {
      Objects.requireNonNull(var1, "file");
      StringBuilder var6;
      if (var2 >= 0L) {
         if (var4 >= 0L) {
            this.file = var1;
            this.position = var2;
            this.count = var4;
            this.f = null;
         } else {
            var6 = new StringBuilder();
            var6.append("count must be >= 0 but was ");
            var6.append(var4);
            throw new IllegalArgumentException(var6.toString());
         }
      } else {
         var6 = new StringBuilder();
         var6.append("position must be >= 0 but was ");
         var6.append(var2);
         throw new IllegalArgumentException(var6.toString());
      }
   }

   public long count() {
      return this.count;
   }

   protected void deallocate() {
      FileChannel var1 = this.file;
      if (var1 != null) {
         this.file = null;

         try {
            var1.close();
         } catch (IOException var2) {
            if (logger.isWarnEnabled()) {
               logger.warn("Failed to close a file.", (Throwable)var2);
            }
         }

      }
   }

   public boolean isOpen() {
      boolean var1;
      if (this.file != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void open() throws IOException {
      if (!this.isOpen() && this.refCnt() > 0) {
         this.file = (new RandomAccessFile(this.f, "r")).getChannel();
      }

   }

   public long position() {
      return this.position;
   }

   public FileRegion retain() {
      super.retain();
      return this;
   }

   public FileRegion retain(int var1) {
      super.retain(var1);
      return this;
   }

   public FileRegion touch() {
      return this;
   }

   public FileRegion touch(Object var1) {
      return this;
   }

   public long transferTo(WritableByteChannel var1, long var2) throws IOException {
      long var5 = this.count - var2;
      long var8;
      int var4 = (var8 = var5 - 0L) == 0L ? 0 : (var8 < 0L ? -1 : 1);
      if (var4 >= 0 && var2 >= 0L) {
         if (var4 == 0) {
            return 0L;
         } else if (this.refCnt() != 0) {
            this.open();
            var2 = this.file.transferTo(this.position + var2, var5, var1);
            if (var2 > 0L) {
               this.transferred += var2;
            }

            return var2;
         } else {
            throw new IllegalReferenceCountException(0);
         }
      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append("position out of range: ");
         var7.append(var2);
         var7.append(" (expected: 0 - ");
         var7.append(this.count - 1L);
         var7.append(')');
         throw new IllegalArgumentException(var7.toString());
      }
   }

   @Deprecated
   public long transfered() {
      return this.transferred;
   }

   public long transferred() {
      return this.transferred;
   }
}
