package okio;

import java.io.RandomAccessFile;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014J(\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0014J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\rH\u0014J\b\u0010\u0014\u001a\u00020\rH\u0014J(\u0010\u0015\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"},
   d2 = {"Lokio/JvmFileHandle;", "Lokio/FileHandle;", "readWrite", "", "randomAccessFile", "Ljava/io/RandomAccessFile;", "(ZLjava/io/RandomAccessFile;)V", "protectedClose", "", "protectedFlush", "protectedRead", "", "fileOffset", "", "array", "", "arrayOffset", "byteCount", "protectedResize", "size", "protectedSize", "protectedWrite", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class JvmFileHandle extends FileHandle {
   private final RandomAccessFile randomAccessFile;

   public JvmFileHandle(boolean var1, RandomAccessFile var2) {
      Intrinsics.checkNotNullParameter(var2, "randomAccessFile");
      super(var1);
      this.randomAccessFile = var2;
   }

   protected void protectedClose() {
      synchronized(this){}

      try {
         this.randomAccessFile.close();
      } finally {
         ;
      }

   }

   protected void protectedFlush() {
      synchronized(this){}

      try {
         this.randomAccessFile.getFD().sync();
      } finally {
         ;
      }

   }

   protected int protectedRead(long var1, byte[] var3, int var4, int var5) {
      synchronized(this){}

      Throwable var10000;
      label110: {
         boolean var10001;
         try {
            Intrinsics.checkNotNullParameter(var3, "array");
            this.randomAccessFile.seek(var1);
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label110;
         }

         int var6 = 0;

         while(true) {
            if (var6 >= var5) {
               return var6;
            }

            int var7;
            try {
               var7 = this.randomAccessFile.read(var3, var4, var5 - var6);
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break;
            }

            if (var7 == -1) {
               if (var6 == 0) {
                  return -1;
               }

               return var6;
            }

            var6 += var7;
         }
      }

      Throwable var14 = var10000;
      throw var14;
   }

   protected void protectedResize(long var1) {
      synchronized(this){}

      Throwable var10000;
      label121: {
         boolean var10001;
         long var4;
         try {
            var4 = this.size();
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label121;
         }

         long var6 = var1 - var4;
         if (var6 > 0L) {
            int var3 = (int)var6;

            try {
               this.protectedWrite(var4, new byte[var3], 0, var3);
            } catch (Throwable var18) {
               var10000 = var18;
               var10001 = false;
               break label121;
            }
         } else {
            try {
               this.randomAccessFile.setLength(var1);
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               break label121;
            }
         }

         return;
      }

      Throwable var8 = var10000;
      throw var8;
   }

   protected long protectedSize() {
      synchronized(this){}

      long var1;
      try {
         var1 = this.randomAccessFile.length();
      } finally {
         ;
      }

      return var1;
   }

   protected void protectedWrite(long var1, byte[] var3, int var4, int var5) {
      synchronized(this){}

      try {
         Intrinsics.checkNotNullParameter(var3, "array");
         this.randomAccessFile.seek(var1);
         this.randomAccessFile.write(var3, var4, var5);
      } finally {
         ;
      }

   }
}
