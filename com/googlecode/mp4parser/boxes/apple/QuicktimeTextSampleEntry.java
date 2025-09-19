package com.googlecode.mp4parser.boxes.apple;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.sampleentry.AbstractSampleEntry;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.List;

public class QuicktimeTextSampleEntry extends AbstractSampleEntry {
   public static final String TYPE = "text";
   int backgroundB;
   int backgroundG;
   int backgroundR;
   int dataReferenceIndex;
   long defaultTextBox;
   int displayFlags;
   short fontFace;
   String fontName = "";
   short fontNumber;
   int foregroundB = 65535;
   int foregroundG = 65535;
   int foregroundR = 65535;
   long reserved1;
   byte reserved2;
   short reserved3;
   int textJustification;

   public QuicktimeTextSampleEntry() {
      super("text");
   }

   public void addBox(Box var1) {
      throw new RuntimeException("QuicktimeTextSampleEntries may not have child boxes");
   }

   public int getBackgroundB() {
      return this.backgroundB;
   }

   public int getBackgroundG() {
      return this.backgroundG;
   }

   public int getBackgroundR() {
      return this.backgroundR;
   }

   public void getBox(WritableByteChannel var1) throws IOException {
      var1.write(this.getHeader());
      String var3 = this.fontName;
      int var2;
      if (var3 != null) {
         var2 = var3.length();
      } else {
         var2 = 0;
      }

      ByteBuffer var4 = ByteBuffer.allocate(var2 + 52);
      var4.position(6);
      IsoTypeWriter.writeUInt16(var4, this.dataReferenceIndex);
      var4.putInt(this.displayFlags);
      var4.putInt(this.textJustification);
      IsoTypeWriter.writeUInt16(var4, this.backgroundR);
      IsoTypeWriter.writeUInt16(var4, this.backgroundG);
      IsoTypeWriter.writeUInt16(var4, this.backgroundB);
      IsoTypeWriter.writeUInt64(var4, this.defaultTextBox);
      IsoTypeWriter.writeUInt64(var4, this.reserved1);
      var4.putShort(this.fontNumber);
      var4.putShort(this.fontFace);
      var4.put(this.reserved2);
      var4.putShort(this.reserved3);
      IsoTypeWriter.writeUInt16(var4, this.foregroundR);
      IsoTypeWriter.writeUInt16(var4, this.foregroundG);
      IsoTypeWriter.writeUInt16(var4, this.foregroundB);
      var3 = this.fontName;
      if (var3 != null) {
         IsoTypeWriter.writeUInt8(var4, var3.length());
         var4.put(this.fontName.getBytes());
      }

      var1.write((ByteBuffer)var4.rewind());
   }

   public long getDefaultTextBox() {
      return this.defaultTextBox;
   }

   public int getDisplayFlags() {
      return this.displayFlags;
   }

   public short getFontFace() {
      return this.fontFace;
   }

   public String getFontName() {
      return this.fontName;
   }

   public short getFontNumber() {
      return this.fontNumber;
   }

   public int getForegroundB() {
      return this.foregroundB;
   }

   public int getForegroundG() {
      return this.foregroundG;
   }

   public int getForegroundR() {
      return this.foregroundR;
   }

   public long getReserved1() {
      return this.reserved1;
   }

   public byte getReserved2() {
      return this.reserved2;
   }

   public short getReserved3() {
      return this.reserved3;
   }

   public long getSize() {
      long var2 = this.getContainerSize();
      String var4 = this.fontName;
      int var1;
      if (var4 != null) {
         var1 = var4.length();
      } else {
         var1 = 0;
      }

      var2 = var2 + 52L + (long)var1;
      byte var5;
      if (!this.largeBox && 8L + var2 < 4294967296L) {
         var5 = 8;
      } else {
         var5 = 16;
      }

      return var2 + (long)var5;
   }

   public int getTextJustification() {
      return this.textJustification;
   }

   public void parse(DataSource var1, ByteBuffer var2, long var3, BoxParser var5) throws IOException {
      var2 = ByteBuffer.allocate(CastUtils.l2i(var3));
      var1.read(var2);
      var2.position(6);
      this.dataReferenceIndex = IsoTypeReader.readUInt16(var2);
      this.displayFlags = var2.getInt();
      this.textJustification = var2.getInt();
      this.backgroundR = IsoTypeReader.readUInt16(var2);
      this.backgroundG = IsoTypeReader.readUInt16(var2);
      this.backgroundB = IsoTypeReader.readUInt16(var2);
      this.defaultTextBox = IsoTypeReader.readUInt64(var2);
      this.reserved1 = IsoTypeReader.readUInt64(var2);
      this.fontNumber = var2.getShort();
      this.fontFace = var2.getShort();
      this.reserved2 = var2.get();
      this.reserved3 = var2.getShort();
      this.foregroundR = IsoTypeReader.readUInt16(var2);
      this.foregroundG = IsoTypeReader.readUInt16(var2);
      this.foregroundB = IsoTypeReader.readUInt16(var2);
      if (var2.remaining() > 0) {
         byte[] var6 = new byte[IsoTypeReader.readUInt8(var2)];
         var2.get(var6);
         this.fontName = new String(var6);
      } else {
         this.fontName = null;
      }

   }

   public void setBackgroundB(int var1) {
      this.backgroundB = var1;
   }

   public void setBackgroundG(int var1) {
      this.backgroundG = var1;
   }

   public void setBackgroundR(int var1) {
      this.backgroundR = var1;
   }

   public void setBoxes(List<Box> var1) {
      throw new RuntimeException("QuicktimeTextSampleEntries may not have child boxes");
   }

   public void setDefaultTextBox(long var1) {
      this.defaultTextBox = var1;
   }

   public void setDisplayFlags(int var1) {
      this.displayFlags = var1;
   }

   public void setFontFace(short var1) {
      this.fontFace = var1;
   }

   public void setFontName(String var1) {
      this.fontName = var1;
   }

   public void setFontNumber(short var1) {
      this.fontNumber = var1;
   }

   public void setForegroundB(int var1) {
      this.foregroundB = var1;
   }

   public void setForegroundG(int var1) {
      this.foregroundG = var1;
   }

   public void setForegroundR(int var1) {
      this.foregroundR = var1;
   }

   public void setReserved1(long var1) {
      this.reserved1 = var1;
   }

   public void setReserved2(byte var1) {
      this.reserved2 = var1;
   }

   public void setReserved3(short var1) {
      this.reserved3 = var1;
   }

   public void setTextJustification(int var1) {
      this.textJustification = var1;
   }
}
