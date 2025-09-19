package com.coremedia.iso.boxes.sampleentry;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.DataSource;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.Arrays;

public class TextSampleEntry extends AbstractSampleEntry {
   public static final String TYPE1 = "tx3g";
   public static final String TYPE_ENCRYPTED = "enct";
   private int[] backgroundColorRgba = new int[4];
   private BoxRecord boxRecord = new BoxRecord();
   private long displayFlags;
   private int horizontalJustification;
   private StyleRecord styleRecord = new StyleRecord();
   private int verticalJustification;

   public TextSampleEntry() {
      super("tx3g");
   }

   public TextSampleEntry(String var1) {
      super(var1);
   }

   public int[] getBackgroundColorRgba() {
      return this.backgroundColorRgba;
   }

   public void getBox(WritableByteChannel var1) throws IOException {
      var1.write(this.getHeader());
      ByteBuffer var2 = ByteBuffer.allocate(38);
      var2.position(6);
      IsoTypeWriter.writeUInt16(var2, this.dataReferenceIndex);
      IsoTypeWriter.writeUInt32(var2, this.displayFlags);
      IsoTypeWriter.writeUInt8(var2, this.horizontalJustification);
      IsoTypeWriter.writeUInt8(var2, this.verticalJustification);
      IsoTypeWriter.writeUInt8(var2, this.backgroundColorRgba[0]);
      IsoTypeWriter.writeUInt8(var2, this.backgroundColorRgba[1]);
      IsoTypeWriter.writeUInt8(var2, this.backgroundColorRgba[2]);
      IsoTypeWriter.writeUInt8(var2, this.backgroundColorRgba[3]);
      this.boxRecord.getContent(var2);
      this.styleRecord.getContent(var2);
      var1.write((ByteBuffer)var2.rewind());
      this.writeContainer(var1);
   }

   public BoxRecord getBoxRecord() {
      return this.boxRecord;
   }

   public int getHorizontalJustification() {
      return this.horizontalJustification;
   }

   public long getSize() {
      long var2 = this.getContainerSize() + 38L;
      byte var1;
      if (!this.largeBox && var2 < 4294967296L) {
         var1 = 8;
      } else {
         var1 = 16;
      }

      return var2 + (long)var1;
   }

   public StyleRecord getStyleRecord() {
      return this.styleRecord;
   }

   public int getVerticalJustification() {
      return this.verticalJustification;
   }

   public boolean isContinuousKaraoke() {
      return (this.displayFlags & 2048L) == 2048L;
   }

   public boolean isFillTextRegion() {
      return (this.displayFlags & 262144L) == 262144L;
   }

   public boolean isScrollDirection() {
      return (this.displayFlags & 384L) == 384L;
   }

   public boolean isScrollIn() {
      return (this.displayFlags & 32L) == 32L;
   }

   public boolean isScrollOut() {
      return (this.displayFlags & 64L) == 64L;
   }

   public boolean isWriteTextVertically() {
      return (this.displayFlags & 131072L) == 131072L;
   }

   public void parse(DataSource var1, ByteBuffer var2, long var3, BoxParser var5) throws IOException {
      var2 = ByteBuffer.allocate(38);
      var1.read(var2);
      var2.position(6);
      this.dataReferenceIndex = IsoTypeReader.readUInt16(var2);
      this.displayFlags = IsoTypeReader.readUInt32(var2);
      this.horizontalJustification = IsoTypeReader.readUInt8(var2);
      this.verticalJustification = IsoTypeReader.readUInt8(var2);
      int[] var6 = new int[4];
      this.backgroundColorRgba = var6;
      var6[0] = IsoTypeReader.readUInt8(var2);
      this.backgroundColorRgba[1] = IsoTypeReader.readUInt8(var2);
      this.backgroundColorRgba[2] = IsoTypeReader.readUInt8(var2);
      this.backgroundColorRgba[3] = IsoTypeReader.readUInt8(var2);
      BoxRecord var7 = new BoxRecord();
      this.boxRecord = var7;
      var7.parse(var2);
      StyleRecord var8 = new StyleRecord();
      this.styleRecord = var8;
      var8.parse(var2);
      this.initContainer(var1, var3 - 38L, var5);
   }

   public void setBackgroundColorRgba(int[] var1) {
      this.backgroundColorRgba = var1;
   }

   public void setBoxRecord(BoxRecord var1) {
      this.boxRecord = var1;
   }

   public void setContinuousKaraoke(boolean var1) {
      if (var1) {
         this.displayFlags |= 2048L;
      } else {
         this.displayFlags &= -2049L;
      }

   }

   public void setFillTextRegion(boolean var1) {
      if (var1) {
         this.displayFlags |= 262144L;
      } else {
         this.displayFlags &= -262145L;
      }

   }

   public void setHorizontalJustification(int var1) {
      this.horizontalJustification = var1;
   }

   public void setScrollDirection(boolean var1) {
      if (var1) {
         this.displayFlags |= 384L;
      } else {
         this.displayFlags &= -385L;
      }

   }

   public void setScrollIn(boolean var1) {
      if (var1) {
         this.displayFlags |= 32L;
      } else {
         this.displayFlags &= -33L;
      }

   }

   public void setScrollOut(boolean var1) {
      if (var1) {
         this.displayFlags |= 64L;
      } else {
         this.displayFlags &= -65L;
      }

   }

   public void setStyleRecord(StyleRecord var1) {
      this.styleRecord = var1;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public void setVerticalJustification(int var1) {
      this.verticalJustification = var1;
   }

   public void setWriteTextVertically(boolean var1) {
      if (var1) {
         this.displayFlags |= 131072L;
      } else {
         this.displayFlags &= -131073L;
      }

   }

   public String toString() {
      return "TextSampleEntry";
   }

   public static class BoxRecord {
      int bottom;
      int left;
      int right;
      int top;

      public BoxRecord() {
      }

      public BoxRecord(int var1, int var2, int var3, int var4) {
         this.top = var1;
         this.left = var2;
         this.bottom = var3;
         this.right = var4;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            BoxRecord var2 = (BoxRecord)var1;
            if (this.bottom != var2.bottom) {
               return false;
            } else if (this.left != var2.left) {
               return false;
            } else if (this.right != var2.right) {
               return false;
            } else {
               return this.top == var2.top;
            }
         } else {
            return false;
         }
      }

      public void getContent(ByteBuffer var1) {
         IsoTypeWriter.writeUInt16(var1, this.top);
         IsoTypeWriter.writeUInt16(var1, this.left);
         IsoTypeWriter.writeUInt16(var1, this.bottom);
         IsoTypeWriter.writeUInt16(var1, this.right);
      }

      public int getSize() {
         return 8;
      }

      public int hashCode() {
         return ((this.top * 31 + this.left) * 31 + this.bottom) * 31 + this.right;
      }

      public void parse(ByteBuffer var1) {
         this.top = IsoTypeReader.readUInt16(var1);
         this.left = IsoTypeReader.readUInt16(var1);
         this.bottom = IsoTypeReader.readUInt16(var1);
         this.right = IsoTypeReader.readUInt16(var1);
      }
   }

   public static class StyleRecord {
      int endChar;
      int faceStyleFlags;
      int fontId;
      int fontSize;
      int startChar;
      int[] textColor = new int[]{255, 255, 255, 255};

      public StyleRecord() {
      }

      public StyleRecord(int var1, int var2, int var3, int var4, int var5, int[] var6) {
         this.startChar = var1;
         this.endChar = var2;
         this.fontId = var3;
         this.faceStyleFlags = var4;
         this.fontSize = var5;
         this.textColor = var6;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            StyleRecord var2 = (StyleRecord)var1;
            if (this.endChar != var2.endChar) {
               return false;
            } else if (this.faceStyleFlags != var2.faceStyleFlags) {
               return false;
            } else if (this.fontId != var2.fontId) {
               return false;
            } else if (this.fontSize != var2.fontSize) {
               return false;
            } else if (this.startChar != var2.startChar) {
               return false;
            } else {
               return Arrays.equals(this.textColor, var2.textColor);
            }
         } else {
            return false;
         }
      }

      public void getContent(ByteBuffer var1) {
         IsoTypeWriter.writeUInt16(var1, this.startChar);
         IsoTypeWriter.writeUInt16(var1, this.endChar);
         IsoTypeWriter.writeUInt16(var1, this.fontId);
         IsoTypeWriter.writeUInt8(var1, this.faceStyleFlags);
         IsoTypeWriter.writeUInt8(var1, this.fontSize);
         IsoTypeWriter.writeUInt8(var1, this.textColor[0]);
         IsoTypeWriter.writeUInt8(var1, this.textColor[1]);
         IsoTypeWriter.writeUInt8(var1, this.textColor[2]);
         IsoTypeWriter.writeUInt8(var1, this.textColor[3]);
      }

      public int getSize() {
         return 12;
      }

      public int hashCode() {
         int var2 = this.startChar;
         int var5 = this.endChar;
         int var6 = this.fontId;
         int var4 = this.faceStyleFlags;
         int var3 = this.fontSize;
         int[] var7 = this.textColor;
         int var1;
         if (var7 != null) {
            var1 = Arrays.hashCode(var7);
         } else {
            var1 = 0;
         }

         return ((((var2 * 31 + var5) * 31 + var6) * 31 + var4) * 31 + var3) * 31 + var1;
      }

      public void parse(ByteBuffer var1) {
         this.startChar = IsoTypeReader.readUInt16(var1);
         this.endChar = IsoTypeReader.readUInt16(var1);
         this.fontId = IsoTypeReader.readUInt16(var1);
         this.faceStyleFlags = IsoTypeReader.readUInt8(var1);
         this.fontSize = IsoTypeReader.readUInt8(var1);
         int[] var2 = new int[4];
         this.textColor = var2;
         var2[0] = IsoTypeReader.readUInt8(var1);
         this.textColor[1] = IsoTypeReader.readUInt8(var1);
         this.textColor[2] = IsoTypeReader.readUInt8(var1);
         this.textColor[3] = IsoTypeReader.readUInt8(var1);
      }
   }
}
