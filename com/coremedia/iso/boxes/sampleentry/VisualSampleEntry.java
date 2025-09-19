package com.coremedia.iso.boxes.sampleentry;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

public final class VisualSampleEntry extends AbstractSampleEntry implements Container {
   static final boolean $assertionsDisabled = false;
   public static final String TYPE1 = "mp4v";
   public static final String TYPE2 = "s263";
   public static final String TYPE3 = "avc1";
   public static final String TYPE4 = "avc3";
   public static final String TYPE5 = "drmi";
   public static final String TYPE6 = "hvc1";
   public static final String TYPE7 = "hev1";
   public static final String TYPE_ENCRYPTED = "encv";
   private String compressorname = "";
   private int depth = 24;
   private int frameCount = 1;
   private int height;
   private double horizresolution = 72.0;
   private long[] predefined = new long[3];
   private double vertresolution = 72.0;
   private int width;

   public VisualSampleEntry() {
      super("avc1");
   }

   public VisualSampleEntry(String var1) {
      super(var1);
   }

   public void getBox(WritableByteChannel var1) throws IOException {
      var1.write(this.getHeader());
      ByteBuffer var3 = ByteBuffer.allocate(78);
      var3.position(6);
      IsoTypeWriter.writeUInt16(var3, this.dataReferenceIndex);
      IsoTypeWriter.writeUInt16(var3, 0);
      IsoTypeWriter.writeUInt16(var3, 0);
      IsoTypeWriter.writeUInt32(var3, this.predefined[0]);
      IsoTypeWriter.writeUInt32(var3, this.predefined[1]);
      IsoTypeWriter.writeUInt32(var3, this.predefined[2]);
      IsoTypeWriter.writeUInt16(var3, this.getWidth());
      IsoTypeWriter.writeUInt16(var3, this.getHeight());
      IsoTypeWriter.writeFixedPoint1616(var3, this.getHorizresolution());
      IsoTypeWriter.writeFixedPoint1616(var3, this.getVertresolution());
      IsoTypeWriter.writeUInt32(var3, 0L);
      IsoTypeWriter.writeUInt16(var3, this.getFrameCount());
      IsoTypeWriter.writeUInt8(var3, Utf8.utf8StringLengthInBytes(this.getCompressorname()));
      var3.put(Utf8.convert(this.getCompressorname()));
      int var2 = Utf8.utf8StringLengthInBytes(this.getCompressorname());

      while(var2 < 31) {
         ++var2;
         var3.put((byte)0);
      }

      IsoTypeWriter.writeUInt16(var3, this.getDepth());
      IsoTypeWriter.writeUInt16(var3, 65535);
      var1.write((ByteBuffer)var3.rewind());
      this.writeContainer(var1);
   }

   public String getCompressorname() {
      return this.compressorname;
   }

   public int getDepth() {
      return this.depth;
   }

   public int getFrameCount() {
      return this.frameCount;
   }

   public int getHeight() {
      return this.height;
   }

   public double getHorizresolution() {
      return this.horizresolution;
   }

   public long getSize() {
      long var2 = this.getContainerSize() + 78L;
      byte var1;
      if (!this.largeBox && 8L + var2 < 4294967296L) {
         var1 = 8;
      } else {
         var1 = 16;
      }

      return var2 + (long)var1;
   }

   public double getVertresolution() {
      return this.vertresolution;
   }

   public int getWidth() {
      return this.width;
   }

   public void parse(DataSource var1, ByteBuffer var2, long var3, BoxParser var5) throws IOException {
      long var8 = var1.position();
      var2 = ByteBuffer.allocate(78);
      var1.read(var2);
      var2.position(6);
      this.dataReferenceIndex = IsoTypeReader.readUInt16(var2);
      IsoTypeReader.readUInt16(var2);
      IsoTypeReader.readUInt16(var2);
      this.predefined[0] = IsoTypeReader.readUInt32(var2);
      this.predefined[1] = IsoTypeReader.readUInt32(var2);
      this.predefined[2] = IsoTypeReader.readUInt32(var2);
      this.width = IsoTypeReader.readUInt16(var2);
      this.height = IsoTypeReader.readUInt16(var2);
      this.horizresolution = IsoTypeReader.readFixedPoint1616(var2);
      this.vertresolution = IsoTypeReader.readFixedPoint1616(var2);
      IsoTypeReader.readUInt32(var2);
      this.frameCount = IsoTypeReader.readUInt16(var2);
      int var7 = IsoTypeReader.readUInt8(var2);
      int var6 = var7;
      if (var7 > 31) {
         var6 = 31;
      }

      byte[] var10 = new byte[var6];
      var2.get(var10);
      this.compressorname = Utf8.convert(var10);
      if (var6 < 31) {
         var2.get(new byte[31 - var6]);
      }

      this.depth = IsoTypeReader.readUInt16(var2);
      IsoTypeReader.readUInt16(var2);
      this.initContainer(new DataSource(this, var8 + var3, var1) {
         final VisualSampleEntry this$0;
         private final DataSource val$dataSource;
         private final long val$endPosition;

         {
            this.this$0 = var1;
            this.val$endPosition = var2;
            this.val$dataSource = var4;
         }

         public void close() throws IOException {
            this.val$dataSource.close();
         }

         public ByteBuffer map(long var1, long var3) throws IOException {
            return this.val$dataSource.map(var1, var3);
         }

         public long position() throws IOException {
            return this.val$dataSource.position();
         }

         public void position(long var1) throws IOException {
            this.val$dataSource.position(var1);
         }

         public int read(ByteBuffer var1) throws IOException {
            if (this.val$endPosition == this.val$dataSource.position()) {
               return -1;
            } else if ((long)var1.remaining() > this.val$endPosition - this.val$dataSource.position()) {
               ByteBuffer var2 = ByteBuffer.allocate(CastUtils.l2i(this.val$endPosition - this.val$dataSource.position()));
               this.val$dataSource.read(var2);
               var1.put((ByteBuffer)var2.rewind());
               return var2.capacity();
            } else {
               return this.val$dataSource.read(var1);
            }
         }

         public long size() throws IOException {
            return this.val$endPosition;
         }

         public long transferTo(long var1, long var3, WritableByteChannel var5) throws IOException {
            return this.val$dataSource.transferTo(var1, var3, var5);
         }
      }, var3 - 78L, var5);
   }

   public void setCompressorname(String var1) {
      this.compressorname = var1;
   }

   public void setDepth(int var1) {
      this.depth = var1;
   }

   public void setFrameCount(int var1) {
      this.frameCount = var1;
   }

   public void setHeight(int var1) {
      this.height = var1;
   }

   public void setHorizresolution(double var1) {
      this.horizresolution = var1;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public void setVertresolution(double var1) {
      this.vertresolution = var1;
   }

   public void setWidth(int var1) {
      this.width = var1;
   }
}
