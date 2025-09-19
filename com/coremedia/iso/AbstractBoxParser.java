package com.coremedia.iso;

import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.DataSource;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.logging.Logger;

public abstract class AbstractBoxParser implements BoxParser {
   private static Logger LOG = Logger.getLogger(AbstractBoxParser.class.getName());
   ThreadLocal<ByteBuffer> header = new ThreadLocal<ByteBuffer>(this) {
      final AbstractBoxParser this$0;

      {
         this.this$0 = var1;
      }

      protected ByteBuffer initialValue() {
         return ByteBuffer.allocate(32);
      }
   };

   public abstract Box createBox(String var1, byte[] var2, String var3);

   public Box parseBox(DataSource var1, Container var2) throws IOException {
      long var4 = var1.position();
      ((ByteBuffer)this.header.get()).rewind().limit(8);

      int var3;
      do {
         var3 = var1.read((ByteBuffer)this.header.get());
         if (var3 == 8) {
            ((ByteBuffer)this.header.get()).rewind();
            var4 = IsoTypeReader.readUInt32((ByteBuffer)this.header.get());
            if (var4 < 8L && var4 > 1L) {
               Logger var9 = LOG;
               StringBuilder var10 = new StringBuilder("Plausibility check failed: size < 8 (size = ");
               var10.append(var4);
               var10.append("). Stop parsing!");
               var9.severe(var10.toString());
               return null;
            } else {
               String var8 = IsoTypeReader.read4cc((ByteBuffer)this.header.get());
               if (var4 == 1L) {
                  ((ByteBuffer)this.header.get()).limit(16);
                  var1.read((ByteBuffer)this.header.get());
                  ((ByteBuffer)this.header.get()).position(8);
                  var4 = IsoTypeReader.readUInt64((ByteBuffer)this.header.get()) - 16L;
               } else if (var4 == 0L) {
                  var4 = var1.size() - var1.position();
               } else {
                  var4 -= 8L;
               }

               byte[] var6;
               if ("uuid".equals(var8)) {
                  ((ByteBuffer)this.header.get()).limit(((ByteBuffer)this.header.get()).limit() + 16);
                  var1.read((ByteBuffer)this.header.get());
                  var6 = new byte[16];

                  for(var3 = ((ByteBuffer)this.header.get()).position() - 16; var3 < ((ByteBuffer)this.header.get()).position(); ++var3) {
                     var6[var3 - (((ByteBuffer)this.header.get()).position() - 16)] = ((ByteBuffer)this.header.get()).get(var3);
                  }

                  var4 -= 16L;
               } else {
                  var6 = null;
               }

               String var7;
               if (var2 instanceof Box) {
                  var7 = ((Box)var2).getType();
               } else {
                  var7 = "";
               }

               Box var11 = this.createBox(var8, var6, var7);
               var11.setParent(var2);
               ((ByteBuffer)this.header.get()).rewind();
               var11.parse(var1, (ByteBuffer)this.header.get(), var4, this);
               return var11;
            }
         }
      } while(var3 >= 0);

      var1.position(var4);
      throw new EOFException();
   }
}
