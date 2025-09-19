package com.mp4parser.iso14496.part30;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.sampleentry.AbstractSampleEntry;
import com.googlecode.mp4parser.DataSource;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

public class XMLSubtitleSampleEntry extends AbstractSampleEntry {
   public static final String TYPE = "stpp";
   private String auxiliaryMimeTypes = "";
   private String namespace = "";
   private String schemaLocation = "";

   public XMLSubtitleSampleEntry() {
      super("stpp");
   }

   public String getAuxiliaryMimeTypes() {
      return this.auxiliaryMimeTypes;
   }

   public void getBox(WritableByteChannel var1) throws IOException {
      var1.write(this.getHeader());
      ByteBuffer var2 = ByteBuffer.allocate(this.namespace.length() + 8 + this.schemaLocation.length() + this.auxiliaryMimeTypes.length() + 3);
      var2.position(6);
      IsoTypeWriter.writeUInt16(var2, this.dataReferenceIndex);
      IsoTypeWriter.writeZeroTermUtf8String(var2, this.namespace);
      IsoTypeWriter.writeZeroTermUtf8String(var2, this.schemaLocation);
      IsoTypeWriter.writeZeroTermUtf8String(var2, this.auxiliaryMimeTypes);
      var1.write((ByteBuffer)var2.rewind());
      this.writeContainer(var1);
   }

   public String getNamespace() {
      return this.namespace;
   }

   public String getSchemaLocation() {
      return this.schemaLocation;
   }

   public long getSize() {
      long var3 = this.getContainerSize();
      int var2 = this.namespace.length();
      byte var1 = 8;
      var3 += (long)(var2 + 8 + this.schemaLocation.length() + this.auxiliaryMimeTypes.length() + 3);
      if (this.largeBox || 8L + var3 >= 4294967296L) {
         var1 = 16;
      }

      return var3 + (long)var1;
   }

   public void parse(DataSource var1, ByteBuffer var2, long var3, BoxParser var5) throws IOException {
      ByteBuffer var8 = ByteBuffer.allocate(8);
      var1.read((ByteBuffer)var8.rewind());
      var8.position(6);
      this.dataReferenceIndex = IsoTypeReader.readUInt16(var8);
      long var6 = var1.position();
      var8 = ByteBuffer.allocate(1024);
      var1.read((ByteBuffer)var8.rewind());
      String var9 = IsoTypeReader.readString((ByteBuffer)var8.rewind());
      this.namespace = var9;
      var1.position((long)var9.length() + var6 + 1L);
      var1.read((ByteBuffer)var8.rewind());
      this.schemaLocation = IsoTypeReader.readString((ByteBuffer)var8.rewind());
      var1.position((long)this.namespace.length() + var6 + (long)this.schemaLocation.length() + 2L);
      var1.read((ByteBuffer)var8.rewind());
      this.auxiliaryMimeTypes = IsoTypeReader.readString((ByteBuffer)var8.rewind());
      var1.position(var6 + (long)this.namespace.length() + (long)this.schemaLocation.length() + (long)this.auxiliaryMimeTypes.length() + 3L);
      this.initContainer(var1, var3 - (long)(var2.remaining() + this.namespace.length() + this.schemaLocation.length() + this.auxiliaryMimeTypes.length() + 3), var5);
   }

   public void setAuxiliaryMimeTypes(String var1) {
      this.auxiliaryMimeTypes = var1;
   }

   public void setNamespace(String var1) {
      this.namespace = var1;
   }

   public void setSchemaLocation(String var1) {
      this.schemaLocation = var1;
   }
}
