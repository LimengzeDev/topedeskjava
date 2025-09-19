package com.googlecode.mp4parser.authoring.tracks.webvtt.sampleboxes;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeWriter;
import com.mp4parser.streaming.WriteOnlyBox;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

public class VTTCueBox extends WriteOnlyBox {
   CueIDBox cueIDBox;
   CuePayloadBox cuePayloadBox;
   CueSettingsBox cueSettingsBox;
   CueSourceIDBox cueSourceIDBox;
   CueTimeBox cueTimeBox;

   public VTTCueBox() {
      super("vtcc");
   }

   public void getBox(WritableByteChannel var1) throws IOException {
      ByteBuffer var2 = ByteBuffer.allocate(8);
      IsoTypeWriter.writeUInt32(var2, this.getSize());
      var2.put(IsoFile.fourCCtoBytes(this.getType()));
      var1.write((ByteBuffer)var2.rewind());
      CueSourceIDBox var3 = this.cueSourceIDBox;
      if (var3 != null) {
         var3.getBox(var1);
      }

      CueIDBox var4 = this.cueIDBox;
      if (var4 != null) {
         var4.getBox(var1);
      }

      CueTimeBox var5 = this.cueTimeBox;
      if (var5 != null) {
         var5.getBox(var1);
      }

      CueSettingsBox var6 = this.cueSettingsBox;
      if (var6 != null) {
         var6.getBox(var1);
      }

      CuePayloadBox var7 = this.cuePayloadBox;
      if (var7 != null) {
         var7.getBox(var1);
      }

   }

   public CueIDBox getCueIDBox() {
      return this.cueIDBox;
   }

   public CuePayloadBox getCuePayloadBox() {
      return this.cuePayloadBox;
   }

   public CueSettingsBox getCueSettingsBox() {
      return this.cueSettingsBox;
   }

   public CueSourceIDBox getCueSourceIDBox() {
      return this.cueSourceIDBox;
   }

   public CueTimeBox getCueTimeBox() {
      return this.cueTimeBox;
   }

   public long getSize() {
      CueSourceIDBox var11 = this.cueSourceIDBox;
      long var9 = 0L;
      long var1;
      if (var11 != null) {
         var1 = var11.getSize();
      } else {
         var1 = 0L;
      }

      CueIDBox var12 = this.cueIDBox;
      long var3;
      if (var12 != null) {
         var3 = var12.getSize();
      } else {
         var3 = 0L;
      }

      CueTimeBox var13 = this.cueTimeBox;
      long var5;
      if (var13 != null) {
         var5 = var13.getSize();
      } else {
         var5 = 0L;
      }

      CueSettingsBox var14 = this.cueSettingsBox;
      long var7;
      if (var14 != null) {
         var7 = var14.getSize();
      } else {
         var7 = 0L;
      }

      CuePayloadBox var15 = this.cuePayloadBox;
      if (var15 != null) {
         var9 = var15.getSize();
      }

      return var1 + 8L + var3 + var5 + var7 + var9;
   }

   public void setCueIDBox(CueIDBox var1) {
      this.cueIDBox = var1;
   }

   public void setCuePayloadBox(CuePayloadBox var1) {
      this.cuePayloadBox = var1;
   }

   public void setCueSettingsBox(CueSettingsBox var1) {
      this.cueSettingsBox = var1;
   }

   public void setCueSourceIDBox(CueSourceIDBox var1) {
      this.cueSourceIDBox = var1;
   }

   public void setCueTimeBox(CueTimeBox var1) {
      this.cueTimeBox = var1;
   }
}
