package com.bumptech.glide.disklrucache;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

class StrictLineReader implements Closeable {
   private static final byte CR = 13;
   private static final byte LF = 10;
   private byte[] buf;
   private final Charset charset;
   private int end;
   private final InputStream in;
   private int pos;

   StrictLineReader(InputStream var1, int var2, Charset var3) {
      if (var1 != null && var3 != null) {
         if (var2 >= 0) {
            if (var3.equals(Util.US_ASCII)) {
               this.in = var1;
               this.charset = var3;
               this.buf = new byte[var2];
            } else {
               throw new IllegalArgumentException("Unsupported encoding");
            }
         } else {
            throw new IllegalArgumentException("capacity <= 0");
         }
      } else {
         throw null;
      }
   }

   StrictLineReader(InputStream var1, Charset var2) {
      this(var1, 8192, var2);
   }

   private void fillBuf() throws IOException {
      InputStream var2 = this.in;
      byte[] var3 = this.buf;
      int var1 = var2.read(var3, 0, var3.length);
      if (var1 != -1) {
         this.pos = 0;
         this.end = var1;
      } else {
         throw new EOFException();
      }
   }

   public void close() throws IOException {
      InputStream var2 = this.in;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (this.buf != null) {
               this.buf = null;
               this.in.close();
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var1 = var10000;

         try {
            throw var1;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   boolean hasUnterminatedLine() {
      boolean var1;
      if (this.end == -1) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   String readLine() throws IOException {
      InputStream var4 = this.in;
      synchronized(var4){}

      Throwable var10000;
      boolean var10001;
      label1649: {
         label1644: {
            try {
               if (this.buf != null) {
                  if (this.pos >= this.end) {
                     this.fillBuf();
                  }
                  break label1644;
               }
            } catch (Throwable var188) {
               var10000 = var188;
               var10001 = false;
               break label1649;
            }

            try {
               IOException var5 = new IOException("LineReader is closed");
               throw var5;
            } catch (Throwable var187) {
               var10000 = var187;
               var10001 = false;
               break label1649;
            }
         }

         int var1;
         try {
            var1 = this.pos;
         } catch (Throwable var185) {
            var10000 = var185;
            var10001 = false;
            break label1649;
         }

         int var2;
         while(true) {
            byte[] var189;
            try {
               if (var1 == this.end) {
                  break;
               }

               var189 = this.buf;
            } catch (Throwable var186) {
               var10000 = var186;
               var10001 = false;
               break label1649;
            }

            if (var189[var1] == 10) {
               int var3;
               try {
                  var3 = this.pos;
               } catch (Throwable var178) {
                  var10000 = var178;
                  var10001 = false;
                  break label1649;
               }

               label1590: {
                  if (var1 != var3) {
                     var2 = var1 - 1;
                     if (var189[var2] == 13) {
                        break label1590;
                     }
                  }

                  var2 = var1;
               }

               try {
                  String var6 = new String(var189, var3, var2 - var3, this.charset.name());
                  this.pos = var1 + 1;
                  return var6;
               } catch (Throwable var177) {
                  var10000 = var177;
                  var10001 = false;
                  break label1649;
               }
            }

            ++var1;
         }

         ByteArrayOutputStream var190;
         try {
            var190 = new ByteArrayOutputStream(this, this.end - this.pos + 80) {
               final StrictLineReader this$0;

               {
                  this.this$0 = var1;
               }

               public String toString() {
                  int var1;
                  if (this.count > 0 && this.buf[this.count - 1] == 13) {
                     var1 = this.count - 1;
                  } else {
                     var1 = this.count;
                  }

                  try {
                     String var2 = new String(this.buf, 0, var1, this.this$0.charset.name());
                     return var2;
                  } catch (UnsupportedEncodingException var3) {
                     throw new AssertionError(var3);
                  }
               }
            };
         } catch (Throwable var183) {
            var10000 = var183;
            var10001 = false;
            break label1649;
         }

         label1622:
         while(true) {
            byte[] var192;
            try {
               var192 = this.buf;
               var1 = this.pos;
               var190.write(var192, var1, this.end - var1);
               this.end = -1;
               this.fillBuf();
               var1 = this.pos;
            } catch (Throwable var182) {
               var10000 = var182;
               var10001 = false;
               break;
            }

            while(true) {
               try {
                  if (var1 == this.end) {
                     break;
                  }

                  var192 = this.buf;
               } catch (Throwable var184) {
                  var10000 = var184;
                  var10001 = false;
                  break label1622;
               }

               if (var192[var1] == 10) {
                  try {
                     var2 = this.pos;
                  } catch (Throwable var181) {
                     var10000 = var181;
                     var10001 = false;
                     break label1622;
                  }

                  if (var1 != var2) {
                     try {
                        var190.write(var192, var2, var1 - var2);
                     } catch (Throwable var180) {
                        var10000 = var180;
                        var10001 = false;
                        break label1622;
                     }
                  }

                  try {
                     this.pos = var1 + 1;
                     String var193 = var190.toString();
                     return var193;
                  } catch (Throwable var179) {
                     var10000 = var179;
                     var10001 = false;
                     break label1622;
                  }
               }

               ++var1;
            }
         }
      }

      while(true) {
         Throwable var191 = var10000;

         try {
            throw var191;
         } catch (Throwable var176) {
            var10000 = var176;
            var10001 = false;
            continue;
         }
      }
   }
}
