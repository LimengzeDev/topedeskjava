package com.googlecode.mp4parser.authoring.tracks.webvtt.sampleboxes;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.util.CastUtils;
import com.mp4parser.streaming.WriteOnlyBox;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

public abstract class AbstractCueBox extends WriteOnlyBox {
   String content = "";

   public AbstractCueBox(String var1) {
      super(var1);
   }

   public void getBox(WritableByteChannel var1) throws IOException {
      ByteBuffer var2 = ByteBuffer.allocate(CastUtils.l2i(this.getSize()));
      IsoTypeWriter.writeUInt32(var2, this.getSize());
      var2.put(IsoFile.fourCCtoBytes(this.getType()));
      var2.put(Utf8.convert(this.content));
      var1.write((ByteBuffer)var2.rewind());
   }

   public String getContent() {
      return this.content;
   }

   public long getSize() {
      return (long)(Utf8.utf8StringLengthInBytes(this.content) + 8);
   }

   public void setContent(String var1) {
      this.content = var1;
   }
}
