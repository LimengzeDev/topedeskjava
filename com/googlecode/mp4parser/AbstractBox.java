package com.googlecode.mp4parser;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.Hex;
import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.annotations.DoNotParseDetail;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Logger;
import com.googlecode.mp4parser.util.Path;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

public abstract class AbstractBox implements Box {
   static final boolean $assertionsDisabled = false;
   private static Logger LOG = Logger.getLogger(AbstractBox.class);
   private ByteBuffer content;
   DataSource dataSource;
   private ByteBuffer deadBytes = null;
   boolean isParsed;
   long offset;
   private Container parent;
   protected String type;
   private byte[] userType;

   protected AbstractBox(String var1) {
      this.type = var1;
      this.isParsed = true;
   }

   protected AbstractBox(String var1, byte[] var2) {
      this.type = var1;
      this.userType = var2;
      this.isParsed = true;
   }

   private void getHeader(ByteBuffer var1) {
      if (this.isSmallBox()) {
         IsoTypeWriter.writeUInt32(var1, this.getSize());
         var1.put(IsoFile.fourCCtoBytes(this.getType()));
      } else {
         IsoTypeWriter.writeUInt32(var1, 1L);
         var1.put(IsoFile.fourCCtoBytes(this.getType()));
         IsoTypeWriter.writeUInt64(var1, this.getSize());
      }

      if ("uuid".equals(this.getType())) {
         var1.put(this.getUserType());
      }

   }

   private boolean isSmallBox() {
      byte var1;
      if ("uuid".equals(this.getType())) {
         var1 = 24;
      } else {
         var1 = 8;
      }

      if (this.isParsed) {
         long var3 = this.getContentSize();
         ByteBuffer var5 = this.deadBytes;
         int var2;
         if (var5 != null) {
            var2 = var5.limit();
         } else {
            var2 = 0;
         }

         return var3 + (long)var2 + (long)var1 < 4294967296L;
      } else {
         return (long)(this.content.limit() + var1) < 4294967296L;
      }
   }

   private boolean verify(ByteBuffer var1) {
      long var7 = this.getContentSize();
      ByteBuffer var9 = this.deadBytes;
      int var4;
      if (var9 != null) {
         var4 = var9.limit();
      } else {
         var4 = 0;
      }

      var9 = ByteBuffer.allocate(CastUtils.l2i(var7 + (long)var4));
      this.getContent(var9);
      ByteBuffer var10 = this.deadBytes;
      if (var10 != null) {
         var10.rewind();

         while(this.deadBytes.remaining() > 0) {
            var9.put(this.deadBytes);
         }
      }

      var1.rewind();
      var9.rewind();
      if (var1.remaining() != var9.remaining()) {
         PrintStream var15 = System.err;
         StringBuilder var17 = new StringBuilder(String.valueOf(this.getType()));
         var17.append(": remaining differs ");
         var17.append(var1.remaining());
         var17.append(" vs. ");
         var17.append(var9.remaining());
         var15.print(var17.toString());
         Logger var18 = LOG;
         StringBuilder var16 = new StringBuilder(String.valueOf(this.getType()));
         var16.append(": remaining differs ");
         var16.append(var1.remaining());
         var16.append(" vs. ");
         var16.append(var9.remaining());
         var18.logError(var16.toString());
         return false;
      } else {
         int var6 = var1.position();
         int var5 = var1.limit() - 1;

         for(var4 = var9.limit() - 1; var5 >= var6; --var4) {
            byte var2 = var1.get(var5);
            byte var3 = var9.get(var4);
            if (var2 != var3) {
               LOG.logError(String.format("%s: buffers differ at %d: %2X/%2X", this.getType(), var5, var2, var3));
               byte[] var11 = new byte[var1.remaining()];
               byte[] var14 = new byte[var9.remaining()];
               var1.get(var11);
               var9.get(var14);
               PrintStream var12 = System.err;
               StringBuilder var13 = new StringBuilder("original      : ");
               var13.append(Hex.encodeHex(var11, 4));
               var12.println(var13.toString());
               var12 = System.err;
               var13 = new StringBuilder("reconstructed : ");
               var13.append(Hex.encodeHex(var14, 4));
               var12.println(var13.toString());
               return false;
            }

            --var5;
         }

         return true;
      }
   }

   protected abstract void _parseDetails(ByteBuffer var1);

   public void getBox(WritableByteChannel var1) throws IOException {
      ByteBuffer var5;
      if (this.isParsed) {
         ByteBuffer var6 = ByteBuffer.allocate(CastUtils.l2i(this.getSize()));
         this.getHeader(var6);
         this.getContent(var6);
         var5 = this.deadBytes;
         if (var5 != null) {
            var5.rewind();

            while(this.deadBytes.remaining() > 0) {
               var6.put(this.deadBytes);
            }
         }

         var1.write((ByteBuffer)var6.rewind());
      } else {
         boolean var4 = this.isSmallBox();
         byte var3 = 16;
         byte var2;
         if (var4) {
            var2 = 8;
         } else {
            var2 = 16;
         }

         if (!"uuid".equals(this.getType())) {
            var3 = 0;
         }

         var5 = ByteBuffer.allocate(var2 + var3);
         this.getHeader(var5);
         var1.write((ByteBuffer)var5.rewind());
         var1.write((ByteBuffer)this.content.position(0));
      }

   }

   protected abstract void getContent(ByteBuffer var1);

   protected abstract long getContentSize();

   public long getOffset() {
      return this.offset;
   }

   @DoNotParseDetail
   public Container getParent() {
      return this.parent;
   }

   @DoNotParseDetail
   public String getPath() {
      return Path.createPath(this);
   }

   public long getSize() {
      boolean var8 = this.isParsed;
      byte var3 = 0;
      int var1;
      long var4;
      ByteBuffer var9;
      if (var8) {
         var4 = this.getContentSize();
      } else {
         var9 = this.content;
         if (var9 != null) {
            var1 = var9.limit();
         } else {
            var1 = 0;
         }

         var4 = (long)var1;
      }

      byte var10;
      if (var4 >= 4294967288L) {
         var10 = 8;
      } else {
         var10 = 0;
      }

      byte var2;
      if ("uuid".equals(this.getType())) {
         var2 = 16;
      } else {
         var2 = 0;
      }

      long var6 = (long)(var10 + 8 + var2);
      var9 = this.deadBytes;
      if (var9 == null) {
         var1 = var3;
      } else {
         var1 = var9.limit();
      }

      return var4 + var6 + (long)var1;
   }

   @DoNotParseDetail
   public String getType() {
      return this.type;
   }

   @DoNotParseDetail
   public byte[] getUserType() {
      return this.userType;
   }

   public boolean isParsed() {
      return this.isParsed;
   }

   @DoNotParseDetail
   public void parse(DataSource var1, ByteBuffer var2, long var3, BoxParser var5) throws IOException {
      this.offset = var1.position() - (long)var2.remaining();
      this.dataSource = var1;
      this.content = ByteBuffer.allocate(CastUtils.l2i(var3));

      while(this.content.remaining() > 0) {
         var1.read(this.content);
      }

      this.content.position(0);
      this.isParsed = false;
   }

   public final void parseDetails() {
      synchronized(this){}

      Throwable var10000;
      label136: {
         boolean var10001;
         ByteBuffer var15;
         try {
            Logger var1 = LOG;
            StringBuilder var2 = new StringBuilder("parsing details of ");
            var2.append(this.getType());
            var1.logDebug(var2.toString());
            var15 = this.content;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label136;
         }

         if (var15 == null) {
            return;
         }

         try {
            this.isParsed = true;
            var15.rewind();
            this._parseDetails(var15);
            if (var15.remaining() > 0) {
               this.deadBytes = var15.slice();
            }
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label136;
         }

         label124:
         try {
            this.content = null;
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            break label124;
         }
      }

      Throwable var16 = var10000;
      throw var16;
   }

   @DoNotParseDetail
   public void setParent(Container var1) {
      this.parent = var1;
   }
}
