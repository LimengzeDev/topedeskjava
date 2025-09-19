package com.coremedia.iso.boxes;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractContainerBox;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.MemoryDataSourceImpl;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

public class MetaBox extends AbstractContainerBox {
   public static final String TYPE = "meta";
   private int flags;
   private boolean isFullBox = true;
   private int version;

   public MetaBox() {
      super("meta");
   }

   public void getBox(WritableByteChannel var1) throws IOException {
      var1.write(this.getHeader());
      if (this.isFullBox) {
         ByteBuffer var2 = ByteBuffer.allocate(4);
         this.writeVersionAndFlags(var2);
         var1.write((ByteBuffer)var2.rewind());
      }

      this.writeContainer(var1);
   }

   public int getFlags() {
      return this.flags;
   }

   public long getSize() {
      long var4 = this.getContainerSize();
      long var2;
      if (this.isFullBox) {
         var2 = 4L;
      } else {
         var2 = 0L;
      }

      var2 += var4;
      byte var1;
      if (!this.largeBox && var2 < 4294967296L) {
         var1 = 8;
      } else {
         var1 = 16;
      }

      return var2 + (long)var1;
   }

   public int getVersion() {
      return this.version;
   }

   public void parse(DataSource var1, ByteBuffer var2, long var3, BoxParser var5) throws IOException {
      var2 = ByteBuffer.allocate(CastUtils.l2i(var3));
      var1.read(var2);
      var2.position(4);
      if ("hdlr".equals(IsoTypeReader.read4cc(var2))) {
         this.isFullBox = false;
         this.initContainer(new MemoryDataSourceImpl((ByteBuffer)var2.rewind()), var3, var5);
      } else {
         this.isFullBox = true;
         this.parseVersionAndFlags((ByteBuffer)var2.rewind());
         this.initContainer(new MemoryDataSourceImpl(var2), var3 - 4L, var5);
      }

   }

   protected final long parseVersionAndFlags(ByteBuffer var1) {
      this.version = IsoTypeReader.readUInt8(var1);
      this.flags = IsoTypeReader.readUInt24(var1);
      return 4L;
   }

   public void setFlags(int var1) {
      this.flags = var1;
   }

   public void setVersion(int var1) {
      this.version = var1;
   }

   protected final void writeVersionAndFlags(ByteBuffer var1) {
      IsoTypeWriter.writeUInt8(var1, this.version);
      IsoTypeWriter.writeUInt24(var1, this.flags);
   }
}
