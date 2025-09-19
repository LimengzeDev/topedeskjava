package com.coremedia.iso.boxes;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.sampleentry.AbstractSampleEntry;
import com.googlecode.mp4parser.AbstractContainerBox;
import com.googlecode.mp4parser.DataSource;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.Iterator;

public class SampleDescriptionBox extends AbstractContainerBox implements FullBox {
   public static final String TYPE = "stsd";
   private int flags;
   private int version;

   public SampleDescriptionBox() {
      super("stsd");
   }

   public void getBox(WritableByteChannel var1) throws IOException {
      var1.write(this.getHeader());
      ByteBuffer var2 = ByteBuffer.allocate(8);
      IsoTypeWriter.writeUInt8(var2, this.version);
      IsoTypeWriter.writeUInt24(var2, this.flags);
      IsoTypeWriter.writeUInt32(var2, (long)this.getBoxes().size());
      var1.write((ByteBuffer)var2.rewind());
      this.writeContainer(var1);
   }

   public int getFlags() {
      return this.flags;
   }

   public AbstractSampleEntry getSampleEntry() {
      Iterator var1 = this.getBoxes(AbstractSampleEntry.class).iterator();
      return var1.hasNext() ? (AbstractSampleEntry)var1.next() : null;
   }

   public long getSize() {
      long var2 = this.getContainerSize() + 8L;
      byte var1;
      if (!this.largeBox && 8L + var2 < 4294967296L) {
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
      var2 = ByteBuffer.allocate(8);
      var1.read(var2);
      var2.rewind();
      this.version = IsoTypeReader.readUInt8(var2);
      this.flags = IsoTypeReader.readUInt24(var2);
      this.initContainer(var1, var3 - 8L, var5);
   }

   public void setFlags(int var1) {
      this.flags = var1;
   }

   public void setVersion(int var1) {
      this.version = var1;
   }
}
