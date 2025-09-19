package com.coremedia.iso.boxes.sampleentry;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.DataSource;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.Arrays;

public class MpegSampleEntry extends AbstractSampleEntry {
   public MpegSampleEntry() {
      super("mp4s");
   }

   public MpegSampleEntry(String var1) {
      super(var1);
   }

   public void getBox(WritableByteChannel var1) throws IOException {
      var1.write(this.getHeader());
      ByteBuffer var2 = ByteBuffer.allocate(8);
      var2.position(6);
      IsoTypeWriter.writeUInt16(var2, this.dataReferenceIndex);
      var1.write((ByteBuffer)var2.rewind());
      this.writeContainer(var1);
   }

   public long getSize() {
      long var2 = this.getContainerSize() + 8L;
      byte var1;
      if (!this.largeBox && var2 < 4294967296L) {
         var1 = 8;
      } else {
         var1 = 16;
      }

      return var2 + (long)var1;
   }

   public void parse(DataSource var1, ByteBuffer var2, long var3, BoxParser var5) throws IOException {
      var2 = ByteBuffer.allocate(8);
      var1.read(var2);
      var2.position(6);
      this.dataReferenceIndex = IsoTypeReader.readUInt16(var2);
      this.initContainer(var1, var3 - 8L, var5);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("MpegSampleEntry");
      var1.append(Arrays.asList(this.getBoxes()));
      return var1.toString();
   }
}
