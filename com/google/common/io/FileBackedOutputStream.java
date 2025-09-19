package com.google.common.io;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class FileBackedOutputStream extends OutputStream {
   @NullableDecl
   private File file;
   private final int fileThreshold;
   private MemoryOutput memory;
   private OutputStream out;
   private final boolean resetOnFinalize;
   private final ByteSource source;

   public FileBackedOutputStream(int var1) {
      this(var1, false);
   }

   public FileBackedOutputStream(int var1, boolean var2) {
      this.fileThreshold = var1;
      this.resetOnFinalize = var2;
      MemoryOutput var3 = new MemoryOutput();
      this.memory = var3;
      this.out = var3;
      if (var2) {
         this.source = new ByteSource(this) {
            final FileBackedOutputStream this$0;

            {
               this.this$0 = var1;
            }

            protected void finalize() {
               try {
                  this.this$0.reset();
               } catch (Throwable var3) {
                  var3.printStackTrace(System.err);
                  return;
               }

            }

            public InputStream openStream() throws IOException {
               return this.this$0.openInputStream();
            }
         };
      } else {
         this.source = new ByteSource(this) {
            final FileBackedOutputStream this$0;

            {
               this.this$0 = var1;
            }

            public InputStream openStream() throws IOException {
               return this.this$0.openInputStream();
            }
         };
      }

   }

   private InputStream openInputStream() throws IOException {
      synchronized(this){}

      FileInputStream var1;
      try {
         if (this.file == null) {
            ByteArrayInputStream var4 = new ByteArrayInputStream(this.memory.getBuffer(), 0, this.memory.getCount());
            return var4;
         }

         var1 = new FileInputStream(this.file);
      } finally {
         ;
      }

      return var1;
   }

   private void update(int var1) throws IOException {
      if (this.file == null && this.memory.getCount() + var1 > this.fileThreshold) {
         File var2 = File.createTempFile("FileBackedOutputStream", (String)null);
         if (this.resetOnFinalize) {
            var2.deleteOnExit();
         }

         FileOutputStream var3 = new FileOutputStream(var2);
         var3.write(this.memory.getBuffer(), 0, this.memory.getCount());
         var3.flush();
         this.out = var3;
         this.file = var2;
         this.memory = null;
      }

   }

   public ByteSource asByteSource() {
      return this.source;
   }

   public void close() throws IOException {
      synchronized(this){}

      try {
         this.out.close();
      } finally {
         ;
      }

   }

   public void flush() throws IOException {
      synchronized(this){}

      try {
         this.out.flush();
      } finally {
         ;
      }

   }

   File getFile() {
      synchronized(this){}

      File var1;
      try {
         var1 = this.file;
      } finally {
         ;
      }

      return var1;
   }

   public void reset() throws IOException {
      synchronized(this){}
      boolean var148 = false;

      Throwable var10000;
      label1133: {
         MemoryOutput var1;
         boolean var10001;
         try {
            var148 = true;
            this.close();
            var148 = false;
         } finally {
            if (var148) {
               label1099: {
                  try {
                     if (this.memory == null) {
                        var1 = new MemoryOutput();
                        this.memory = var1;
                        break label1099;
                     }
                  } catch (Throwable var153) {
                     var10000 = var153;
                     var10001 = false;
                     break label1133;
                  }

                  try {
                     this.memory.reset();
                  } catch (Throwable var152) {
                     var10000 = var152;
                     var10001 = false;
                     break label1133;
                  }
               }

               File var161;
               try {
                  this.out = this.memory;
                  var161 = this.file;
               } catch (Throwable var151) {
                  var10000 = var151;
                  var10001 = false;
                  break label1133;
               }

               if (var161 != null) {
                  try {
                     this.file = null;
                     if (!var161.delete()) {
                        StringBuilder var165 = new StringBuilder();
                        var165.append("Could not delete: ");
                        var165.append(var161);
                        IOException var163 = new IOException(var165.toString());
                        throw var163;
                     }
                  } catch (Throwable var150) {
                     var10000 = var150;
                     var10001 = false;
                     break label1133;
                  }
               }

               try {
                  ;
               } catch (Throwable var149) {
                  var10000 = var149;
                  var10001 = false;
                  break label1133;
               }
            }
         }

         try {
            var1 = this.memory;
         } catch (Throwable var158) {
            var10000 = var158;
            var10001 = false;
            break label1133;
         }

         if (var1 == null) {
            try {
               var1 = new MemoryOutput();
               this.memory = var1;
            } catch (Throwable var157) {
               var10000 = var157;
               var10001 = false;
               break label1133;
            }
         } else {
            try {
               var1.reset();
            } catch (Throwable var156) {
               var10000 = var156;
               var10001 = false;
               break label1133;
            }
         }

         File var2;
         try {
            this.out = this.memory;
            var2 = this.file;
         } catch (Throwable var155) {
            var10000 = var155;
            var10001 = false;
            break label1133;
         }

         if (var2 == null) {
            return;
         }

         try {
            this.file = null;
            if (var2.delete()) {
               return;
            }
         } catch (Throwable var160) {
            var10000 = var160;
            var10001 = false;
            break label1133;
         }

         try {
            StringBuilder var164 = new StringBuilder();
            var164.append("Could not delete: ");
            var164.append(var2);
            IOException var3 = new IOException(var164.toString());
            throw var3;
         } catch (Throwable var154) {
            var10000 = var154;
            var10001 = false;
            break label1133;
         }
      }

      Throwable var162 = var10000;
      throw var162;
   }

   public void write(int var1) throws IOException {
      synchronized(this){}

      try {
         this.update(1);
         this.out.write(var1);
      } finally {
         ;
      }

   }

   public void write(byte[] var1) throws IOException {
      synchronized(this){}

      try {
         this.write(var1, 0, var1.length);
      } finally {
         ;
      }

   }

   public void write(byte[] var1, int var2, int var3) throws IOException {
      synchronized(this){}

      try {
         this.update(var3);
         this.out.write(var1, var2, var3);
      } finally {
         ;
      }

   }

   private static class MemoryOutput extends ByteArrayOutputStream {
      private MemoryOutput() {
      }

      // $FF: synthetic method
      MemoryOutput(Object var1) {
         this();
      }

      byte[] getBuffer() {
         return this.buf;
      }

      int getCount() {
         return this.count;
      }
   }
}
