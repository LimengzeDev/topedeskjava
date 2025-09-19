package com.mp4parser.iso14496.part12;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.sampleentry.AbstractSampleEntry;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

public class HintSampleEntry extends AbstractSampleEntry {
   protected byte[] data;

   public HintSampleEntry(String var1) {
      super(var1);
   }

   public void getBox(WritableByteChannel var1) throws IOException {
      var1.write(this.getHeader());
      ByteBuffer var2 = ByteBuffer.allocate(8);
      var2.position(6);
      IsoTypeWriter.writeUInt16(var2, this.dataReferenceIndex);
      var2.rewind();
      var1.write(var2);
      var1.write(ByteBuffer.wrap(this.data));
   }

   public byte[] getData() {
      return this.data;
   }

   public long getSize() {
      int var2 = this.data.length;
      byte var1 = 8;
      long var3 = (long)(var2 + 8);
      if (this.largeBox || 8L + var3 >= 4294967296L) {
         var1 = 16;
      }

      return var3 + (long)var1;
   }

   public void parse(DataSource var1, ByteBuffer var2, long var3, BoxParser var5) throws IOException {
      var2 = ByteBuffer.allocate(8);
      var1.read(var2);
      var2.position(6);
      this.dataReferenceIndex = IsoTypeReader.readUInt16(var2);
      byte[] var6 = new byte[CastUtils.l2i(var3 - 8L)];
      this.data = var6;
      var1.read(ByteBuffer.wrap(var6));
   }

   public void setData(byte[] var1) {
      this.data = var1;
   }
}
