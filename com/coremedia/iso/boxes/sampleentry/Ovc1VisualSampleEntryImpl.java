package com.coremedia.iso.boxes.sampleentry;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

public class Ovc1VisualSampleEntryImpl extends AbstractSampleEntry {
   public static final String TYPE = "ovc1";
   private byte[] vc1Content = new byte[0];

   public Ovc1VisualSampleEntryImpl() {
      super("ovc1");
   }

   public void getBox(WritableByteChannel var1) throws IOException {
      var1.write(this.getHeader());
      ByteBuffer var2 = ByteBuffer.allocate(8);
      var2.position(6);
      IsoTypeWriter.writeUInt16(var2, this.dataReferenceIndex);
      var1.write((ByteBuffer)var2.rewind());
      var1.write(ByteBuffer.wrap(this.vc1Content));
   }

   public long getSize() {
      boolean var3 = this.largeBox;
      byte var2 = 16;
      byte var1 = var2;
      if (!var3) {
         if ((long)(this.vc1Content.length + 16) >= 4294967296L) {
            var1 = var2;
         } else {
            var1 = 8;
         }
      }

      return (long)var1 + (long)this.vc1Content.length + 8L;
   }

   public byte[] getVc1Content() {
      return this.vc1Content;
   }

   public void parse(DataSource var1, ByteBuffer var2, long var3, BoxParser var5) throws IOException {
      var2 = ByteBuffer.allocate(CastUtils.l2i(var3));
      var1.read(var2);
      var2.position(6);
      this.dataReferenceIndex = IsoTypeReader.readUInt16(var2);
      byte[] var6 = new byte[var2.remaining()];
      this.vc1Content = var6;
      var2.get(var6);
   }

   public void setVc1Content(byte[] var1) {
      this.vc1Content = var1;
   }
}
