package okio;

import java.io.Closeable;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0002()B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\u000eH$J\b\u0010\u0016\u001a\u00020\u000eH$J(\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\bH$J\u0010\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0011H$J\b\u0010\u001f\u001a\u00020\u0011H$J(\u0010 \u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\bH$J&\u0010!\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\bJ\u001e\u0010!\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u0011J \u0010#\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u0011H\u0002J\u0016\u0010$\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010$\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010%\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0011J\u0010\u0010\u0012\u001a\u00020\f2\b\b\u0002\u0010\u0018\u001a\u00020\u0011J\u0006\u0010\u001e\u001a\u00020\u0011J\u0010\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u0011J&\u0010&\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\bJ\u001e\u0010&\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u0011J \u0010'\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\"2\u0006\u0010\u001c\u001a\u00020\u0011H\u0002R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006*"},
   d2 = {"Lokio/FileHandle;", "Ljava/io/Closeable;", "Lokio/Closeable;", "readWrite", "", "(Z)V", "closed", "openStreamCount", "", "getReadWrite", "()Z", "appendingSink", "Lokio/Sink;", "close", "", "flush", "position", "", "sink", "source", "Lokio/Source;", "protectedClose", "protectedFlush", "protectedRead", "fileOffset", "array", "", "arrayOffset", "byteCount", "protectedResize", "size", "protectedSize", "protectedWrite", "read", "Lokio/Buffer;", "readNoCloseCheck", "reposition", "resize", "write", "writeNoCloseCheck", "FileHandleSink", "FileHandleSource", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public abstract class FileHandle implements Closeable {
   private boolean closed;
   private int openStreamCount;
   private final boolean readWrite;

   public FileHandle(boolean var1) {
      this.readWrite = var1;
   }

   private final long readNoCloseCheck(long var1, Buffer var3, long var4) {
      boolean var6;
      if (var4 >= 0L) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (!var6) {
         throw (Throwable)(new IllegalArgumentException(Intrinsics.stringPlus("byteCount < 0: ", var4).toString()));
      } else {
         long var7 = var1 + var4;
         var4 = var1;

         while(var4 < var7) {
            Segment var11 = var3.writableSegment$okio(1);
            int var12 = this.protectedRead(var4, var11.data, var11.limit, (int)Math.min(var7 - var4, (long)(8192 - var11.limit)));
            if (var12 == -1) {
               if (var11.pos == var11.limit) {
                  var3.head = var11.pop();
                  SegmentPool.recycle(var11);
               }

               if (var1 == var4) {
                  return -1L;
               }
               break;
            }

            var11.limit += var12;
            long var9 = (long)var12;
            var4 += var9;
            var3.setSize$okio(var3.size() + var9);
         }

         return var4 - var1;
      }
   }

   // $FF: synthetic method
   public static Sink sink$default(FileHandle var0, long var1, int var3, Object var4) throws IOException {
      if (var4 == null) {
         if ((var3 & 1) != 0) {
            var1 = 0L;
         }

         return var0.sink(var1);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
      }
   }

   // $FF: synthetic method
   public static Source source$default(FileHandle var0, long var1, int var3, Object var4) throws IOException {
      if (var4 == null) {
         if ((var3 & 1) != 0) {
            var1 = 0L;
         }

         return var0.source(var1);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: source");
      }
   }

   private final void writeNoCloseCheck(long var1, Buffer var3, long var4) {
      _UtilKt.checkOffsetAndCount(var3.size(), 0L, var4);
      long var7 = var4 + var1;

      while(var1 < var7) {
         Segment var11 = var3.head;
         Intrinsics.checkNotNull(var11);
         int var6 = (int)Math.min(var7 - var1, (long)(var11.limit - var11.pos));
         this.protectedWrite(var1, var11.data, var11.pos, var6);
         var11.pos += var6;
         long var9 = (long)var6;
         var4 = var1 + var9;
         var3.setSize$okio(var3.size() - var9);
         var1 = var4;
         if (var11.pos == var11.limit) {
            var3.head = var11.pop();
            SegmentPool.recycle(var11);
            var1 = var4;
         }
      }

   }

   public final Sink appendingSink() throws IOException {
      return this.sink(this.size());
   }

   public final void close() throws IOException {
      synchronized(this){}

      Throwable var10000;
      label140: {
         boolean var10001;
         boolean var2;
         try {
            var2 = this.closed;
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label140;
         }

         if (var2) {
            return;
         }

         int var1;
         try {
            this.closed = true;
            var1 = this.openStreamCount;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label140;
         }

         if (var1 != 0) {
            return;
         }

         try {
            Unit var16 = Unit.INSTANCE;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label140;
         }

         this.protectedClose();
         return;
      }

      Throwable var3 = var10000;
      throw var3;
   }

   public final void flush() throws IOException {
      if (this.readWrite) {
         synchronized(this){}

         try {
            if (!(this.closed ^ true)) {
               IllegalStateException var4 = new IllegalStateException("closed".toString());
               throw (Throwable)var4;
            }

            Unit var1 = Unit.INSTANCE;
         } finally {
            ;
         }

         this.protectedFlush();
      } else {
         throw (Throwable)(new IllegalStateException("file handle is read-only".toString()));
      }
   }

   public final boolean getReadWrite() {
      return this.readWrite;
   }

   public final long position(Sink var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "sink");
      long var3;
      if (var1 instanceof RealBufferedSink) {
         RealBufferedSink var5 = (RealBufferedSink)var1;
         var3 = var5.bufferField.size();
         var1 = var5.sink;
      } else {
         var3 = 0L;
      }

      boolean var2;
      if (var1 instanceof FileHandleSink && ((FileHandleSink)var1).getFileHandle() == this) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         FileHandleSink var6 = (FileHandleSink)var1;
         if (var6.getClosed() ^ true) {
            return var6.getPosition() + var3;
         } else {
            throw (Throwable)(new IllegalStateException("closed".toString()));
         }
      } else {
         throw (Throwable)(new IllegalArgumentException("sink was not created by this FileHandle".toString()));
      }
   }

   public final long position(Source var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "source");
      long var3;
      if (var1 instanceof RealBufferedSource) {
         RealBufferedSource var5 = (RealBufferedSource)var1;
         var3 = var5.bufferField.size();
         var1 = var5.source;
      } else {
         var3 = 0L;
      }

      boolean var2;
      if (var1 instanceof FileHandleSource && ((FileHandleSource)var1).getFileHandle() == this) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         FileHandleSource var6 = (FileHandleSource)var1;
         if (var6.getClosed() ^ true) {
            return var6.getPosition() - var3;
         } else {
            throw (Throwable)(new IllegalStateException("closed".toString()));
         }
      } else {
         throw (Throwable)(new IllegalArgumentException("source was not created by this FileHandle".toString()));
      }
   }

   protected abstract void protectedClose() throws IOException;

   protected abstract void protectedFlush() throws IOException;

   protected abstract int protectedRead(long var1, byte[] var3, int var4, int var5) throws IOException;

   protected abstract void protectedResize(long var1) throws IOException;

   protected abstract long protectedSize() throws IOException;

   protected abstract void protectedWrite(long var1, byte[] var3, int var4, int var5) throws IOException;

   public final int read(long var1, byte[] var3, int var4, int var5) throws IOException {
      Intrinsics.checkNotNullParameter(var3, "array");
      synchronized(this){}

      try {
         if (!(this.closed ^ true)) {
            IllegalStateException var9 = new IllegalStateException("closed".toString());
            throw (Throwable)var9;
         }

         Unit var6 = Unit.INSTANCE;
      } finally {
         ;
      }

      return this.protectedRead(var1, var3, var4, var5);
   }

   public final long read(long var1, Buffer var3, long var4) throws IOException {
      Intrinsics.checkNotNullParameter(var3, "sink");
      synchronized(this){}

      try {
         if (!(this.closed ^ true)) {
            IllegalStateException var9 = new IllegalStateException("closed".toString());
            throw (Throwable)var9;
         }

         Unit var6 = Unit.INSTANCE;
      } finally {
         ;
      }

      return this.readNoCloseCheck(var1, var3, var4);
   }

   public final void reposition(Sink var1, long var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "sink");
      boolean var7 = var1 instanceof RealBufferedSink;
      boolean var6 = false;
      boolean var5 = false;
      boolean var4;
      if (var7) {
         RealBufferedSink var9 = (RealBufferedSink)var1;
         Sink var8 = var9.sink;
         var4 = var5;
         if (var8 instanceof FileHandleSink) {
            var4 = var5;
            if (((FileHandleSink)var8).getFileHandle() == this) {
               var4 = true;
            }
         }

         if (!var4) {
            throw (Throwable)(new IllegalArgumentException("sink was not created by this FileHandle".toString()));
         }

         FileHandleSink var11 = (FileHandleSink)var8;
         if (!(var11.getClosed() ^ true)) {
            throw (Throwable)(new IllegalStateException("closed".toString()));
         }

         var9.emit();
         var11.setPosition(var2);
      } else {
         var4 = var6;
         if (var1 instanceof FileHandleSink) {
            var4 = var6;
            if (((FileHandleSink)var1).getFileHandle() == this) {
               var4 = true;
            }
         }

         if (!var4) {
            throw (Throwable)(new IllegalArgumentException("sink was not created by this FileHandle".toString()));
         }

         FileHandleSink var10 = (FileHandleSink)var1;
         if (!(var10.getClosed() ^ true)) {
            throw (Throwable)(new IllegalStateException("closed".toString()));
         }

         var10.setPosition(var2);
      }

   }

   public final void reposition(Source var1, long var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "source");
      boolean var7 = var1 instanceof RealBufferedSource;
      boolean var6 = false;
      boolean var5 = false;
      boolean var4;
      if (var7) {
         RealBufferedSource var13 = (RealBufferedSource)var1;
         Source var12 = var13.source;
         if (var12 instanceof FileHandleSource && ((FileHandleSource)var12).getFileHandle() == this) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (!var4) {
            throw (Throwable)(new IllegalArgumentException("source was not created by this FileHandle".toString()));
         }

         FileHandleSource var15 = (FileHandleSource)var12;
         if (!(var15.getClosed() ^ true)) {
            throw (Throwable)(new IllegalStateException("closed".toString()));
         }

         long var8 = var13.bufferField.size();
         long var10 = var2 - (var15.getPosition() - var8);
         var4 = var5;
         if (0L <= var10) {
            var4 = var5;
            if (var10 < var8) {
               var4 = true;
            }
         }

         if (var4) {
            var13.skip(var10);
         } else {
            var13.bufferField.clear();
            var15.setPosition(var2);
         }
      } else {
         var4 = var6;
         if (var1 instanceof FileHandleSource) {
            var4 = var6;
            if (((FileHandleSource)var1).getFileHandle() == this) {
               var4 = true;
            }
         }

         if (!var4) {
            throw (Throwable)(new IllegalArgumentException("source was not created by this FileHandle".toString()));
         }

         FileHandleSource var14 = (FileHandleSource)var1;
         if (!(var14.getClosed() ^ true)) {
            throw (Throwable)(new IllegalStateException("closed".toString()));
         }

         var14.setPosition(var2);
      }

   }

   public final void resize(long var1) throws IOException {
      if (this.readWrite) {
         synchronized(this){}

         try {
            if (!(this.closed ^ true)) {
               IllegalStateException var6 = new IllegalStateException("closed".toString());
               throw (Throwable)var6;
            }

            Unit var3 = Unit.INSTANCE;
         } finally {
            ;
         }

         this.protectedResize(var1);
      } else {
         throw (Throwable)(new IllegalStateException("file handle is read-only".toString()));
      }
   }

   public final Sink sink(long var1) throws IOException {
      if (this.readWrite) {
         synchronized(this){}

         try {
            if (!(this.closed ^ true)) {
               IllegalStateException var3 = new IllegalStateException("closed".toString());
               throw (Throwable)var3;
            }

            ++this.openStreamCount;
         } finally {
            ;
         }

         return (Sink)(new FileHandleSink(this, var1));
      } else {
         throw (Throwable)(new IllegalStateException("file handle is read-only".toString()));
      }
   }

   public final long size() throws IOException {
      synchronized(this){}

      try {
         if (!(this.closed ^ true)) {
            IllegalStateException var4 = new IllegalStateException("closed".toString());
            throw (Throwable)var4;
         }

         Unit var1 = Unit.INSTANCE;
      } finally {
         ;
      }

      return this.protectedSize();
   }

   public final Source source(long var1) throws IOException {
      synchronized(this){}

      try {
         if (!(this.closed ^ true)) {
            IllegalStateException var3 = new IllegalStateException("closed".toString());
            throw (Throwable)var3;
         }

         ++this.openStreamCount;
      } finally {
         ;
      }

      return (Source)(new FileHandleSource(this, var1));
   }

   public final void write(long var1, Buffer var3, long var4) throws IOException {
      Intrinsics.checkNotNullParameter(var3, "source");
      if (this.readWrite) {
         synchronized(this){}

         try {
            if (!(this.closed ^ true)) {
               IllegalStateException var9 = new IllegalStateException("closed".toString());
               throw (Throwable)var9;
            }

            Unit var6 = Unit.INSTANCE;
         } finally {
            ;
         }

         this.writeNoCloseCheck(var1, var3, var4);
      } else {
         throw (Throwable)(new IllegalStateException("file handle is read-only".toString()));
      }
   }

   public final void write(long var1, byte[] var3, int var4, int var5) {
      Intrinsics.checkNotNullParameter(var3, "array");
      if (this.readWrite) {
         synchronized(this){}

         try {
            if (!(this.closed ^ true)) {
               IllegalStateException var9 = new IllegalStateException("closed".toString());
               throw (Throwable)var9;
            }

            Unit var6 = Unit.INSTANCE;
         } finally {
            ;
         }

         this.protectedWrite(var1, var3, var4, var5);
      } else {
         throw (Throwable)(new IllegalStateException("file handle is read-only".toString()));
      }
   }

   @Metadata(
      d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0018\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0005H\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001c"},
      d2 = {"Lokio/FileHandle$FileHandleSink;", "Lokio/Sink;", "fileHandle", "Lokio/FileHandle;", "position", "", "(Lokio/FileHandle;J)V", "closed", "", "getClosed", "()Z", "setClosed", "(Z)V", "getFileHandle", "()Lokio/FileHandle;", "getPosition", "()J", "setPosition", "(J)V", "close", "", "flush", "timeout", "Lokio/Timeout;", "write", "source", "Lokio/Buffer;", "byteCount", "okio"},
      k = 1,
      mv = {1, 5, 1},
      xi = 48
   )
   private static final class FileHandleSink implements Sink {
      private boolean closed;
      private final FileHandle fileHandle;
      private long position;

      public FileHandleSink(FileHandle var1, long var2) {
         Intrinsics.checkNotNullParameter(var1, "fileHandle");
         super();
         this.fileHandle = var1;
         this.position = var2;
      }

      public void close() {
         if (!this.closed) {
            this.closed = true;
            FileHandle var1 = this.fileHandle;
            synchronized(var1){}

            label49: {
               try {
                  FileHandle var2 = this.getFileHandle();
                  var2.openStreamCount = var2.openStreamCount - 1;
                  if (this.getFileHandle().openStreamCount == 0 && this.getFileHandle().closed) {
                     Unit var5 = Unit.INSTANCE;
                     break label49;
                  }
               } finally {
                  ;
               }

               return;
            }

            this.fileHandle.protectedClose();
         }
      }

      public void flush() {
         if (this.closed ^ true) {
            this.fileHandle.protectedFlush();
         } else {
            throw (Throwable)(new IllegalStateException("closed".toString()));
         }
      }

      public final boolean getClosed() {
         return this.closed;
      }

      public final FileHandle getFileHandle() {
         return this.fileHandle;
      }

      public final long getPosition() {
         return this.position;
      }

      public final void setClosed(boolean var1) {
         this.closed = var1;
      }

      public final void setPosition(long var1) {
         this.position = var1;
      }

      public Timeout timeout() {
         return Timeout.NONE;
      }

      public void write(Buffer var1, long var2) {
         Intrinsics.checkNotNullParameter(var1, "source");
         if (this.closed ^ true) {
            this.fileHandle.writeNoCloseCheck(this.position, var1, var2);
            this.position += var2;
         } else {
            throw (Throwable)(new IllegalStateException("closed".toString()));
         }
      }
   }

   @Metadata(
      d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0005H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001b"},
      d2 = {"Lokio/FileHandle$FileHandleSource;", "Lokio/Source;", "fileHandle", "Lokio/FileHandle;", "position", "", "(Lokio/FileHandle;J)V", "closed", "", "getClosed", "()Z", "setClosed", "(Z)V", "getFileHandle", "()Lokio/FileHandle;", "getPosition", "()J", "setPosition", "(J)V", "close", "", "read", "sink", "Lokio/Buffer;", "byteCount", "timeout", "Lokio/Timeout;", "okio"},
      k = 1,
      mv = {1, 5, 1},
      xi = 48
   )
   private static final class FileHandleSource implements Source {
      private boolean closed;
      private final FileHandle fileHandle;
      private long position;

      public FileHandleSource(FileHandle var1, long var2) {
         Intrinsics.checkNotNullParameter(var1, "fileHandle");
         super();
         this.fileHandle = var1;
         this.position = var2;
      }

      public void close() {
         if (!this.closed) {
            this.closed = true;
            FileHandle var1 = this.fileHandle;
            synchronized(var1){}

            try {
               FileHandle var2 = this.getFileHandle();
               var2.openStreamCount = var2.openStreamCount - 1;
               if (this.getFileHandle().openStreamCount != 0 || !this.getFileHandle().closed) {
                  return;
               }

               Unit var5 = Unit.INSTANCE;
            } finally {
               ;
            }

            this.fileHandle.protectedClose();
         }
      }

      public final boolean getClosed() {
         return this.closed;
      }

      public final FileHandle getFileHandle() {
         return this.fileHandle;
      }

      public final long getPosition() {
         return this.position;
      }

      public long read(Buffer var1, long var2) {
         Intrinsics.checkNotNullParameter(var1, "sink");
         if (this.closed ^ true) {
            var2 = this.fileHandle.readNoCloseCheck(this.position, var1, var2);
            if (var2 != -1L) {
               this.position += var2;
            }

            return var2;
         } else {
            throw (Throwable)(new IllegalStateException("closed".toString()));
         }
      }

      public final void setClosed(boolean var1) {
         this.closed = var1;
      }

      public final void setPosition(long var1) {
         this.position = var1;
      }

      public Timeout timeout() {
         return Timeout.NONE;
      }
   }
}
