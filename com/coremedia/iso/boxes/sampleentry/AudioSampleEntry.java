package com.coremedia.iso.boxes.sampleentry;

import com.coremedia.iso.BoxParser;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.boxes.Box;
import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.DataSource;
import com.googlecode.mp4parser.util.CastUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

public final class AudioSampleEntry extends AbstractSampleEntry {
   static final boolean $assertionsDisabled = false;
   public static final String TYPE1 = "samr";
   public static final String TYPE10 = "mlpa";
   public static final String TYPE11 = "dtsl";
   public static final String TYPE12 = "dtsh";
   public static final String TYPE13 = "dtse";
   public static final String TYPE2 = "sawb";
   public static final String TYPE3 = "mp4a";
   public static final String TYPE4 = "drms";
   public static final String TYPE5 = "alac";
   public static final String TYPE7 = "owma";
   public static final String TYPE8 = "ac-3";
   public static final String TYPE9 = "ec-3";
   public static final String TYPE_ENCRYPTED = "enca";
   private long bytesPerFrame;
   private long bytesPerPacket;
   private long bytesPerSample;
   private int channelCount;
   private int compressionId;
   private int packetSize;
   private int reserved1;
   private long reserved2;
   private long sampleRate;
   private int sampleSize;
   private long samplesPerPacket;
   private int soundVersion;
   private byte[] soundVersion2Data;

   public AudioSampleEntry(String var1) {
      super(var1);
   }

   public void getBox(WritableByteChannel var1) throws IOException {
      var1.write(this.getHeader());
      int var4 = this.soundVersion;
      byte var3 = 0;
      byte var2;
      if (var4 == 1) {
         var2 = 16;
      } else {
         var2 = 0;
      }

      if (var4 == 2) {
         var3 = 36;
      }

      ByteBuffer var5 = ByteBuffer.allocate(var2 + 28 + var3);
      var5.position(6);
      IsoTypeWriter.writeUInt16(var5, this.dataReferenceIndex);
      IsoTypeWriter.writeUInt16(var5, this.soundVersion);
      IsoTypeWriter.writeUInt16(var5, this.reserved1);
      IsoTypeWriter.writeUInt32(var5, this.reserved2);
      IsoTypeWriter.writeUInt16(var5, this.channelCount);
      IsoTypeWriter.writeUInt16(var5, this.sampleSize);
      IsoTypeWriter.writeUInt16(var5, this.compressionId);
      IsoTypeWriter.writeUInt16(var5, this.packetSize);
      if (this.type.equals("mlpa")) {
         IsoTypeWriter.writeUInt32(var5, this.getSampleRate());
      } else {
         IsoTypeWriter.writeUInt32(var5, this.getSampleRate() << 16);
      }

      if (this.soundVersion == 1) {
         IsoTypeWriter.writeUInt32(var5, this.samplesPerPacket);
         IsoTypeWriter.writeUInt32(var5, this.bytesPerPacket);
         IsoTypeWriter.writeUInt32(var5, this.bytesPerFrame);
         IsoTypeWriter.writeUInt32(var5, this.bytesPerSample);
      }

      if (this.soundVersion == 2) {
         IsoTypeWriter.writeUInt32(var5, this.samplesPerPacket);
         IsoTypeWriter.writeUInt32(var5, this.bytesPerPacket);
         IsoTypeWriter.writeUInt32(var5, this.bytesPerFrame);
         IsoTypeWriter.writeUInt32(var5, this.bytesPerSample);
         var5.put(this.soundVersion2Data);
      }

      var1.write((ByteBuffer)var5.rewind());
      this.writeContainer(var1);
   }

   public long getBytesPerFrame() {
      return this.bytesPerFrame;
   }

   public long getBytesPerPacket() {
      return this.bytesPerPacket;
   }

   public long getBytesPerSample() {
      return this.bytesPerSample;
   }

   public int getChannelCount() {
      return this.channelCount;
   }

   public int getCompressionId() {
      return this.compressionId;
   }

   public int getPacketSize() {
      return this.packetSize;
   }

   public int getReserved1() {
      return this.reserved1;
   }

   public long getReserved2() {
      return this.reserved2;
   }

   public long getSampleRate() {
      return this.sampleRate;
   }

   public int getSampleSize() {
      return this.sampleSize;
   }

   public long getSamplesPerPacket() {
      return this.samplesPerPacket;
   }

   public long getSize() {
      int var4 = this.soundVersion;
      byte var3 = 16;
      byte var2 = 0;
      byte var1;
      if (var4 == 1) {
         var1 = 16;
      } else {
         var1 = 0;
      }

      if (var4 == 2) {
         var2 = 36;
      }

      long var5 = (long)(var1 + 28 + var2) + this.getContainerSize();
      var1 = var3;
      if (!this.largeBox) {
         if (8L + var5 >= 4294967296L) {
            var1 = var3;
         } else {
            var1 = 8;
         }
      }

      return var5 + (long)var1;
   }

   public int getSoundVersion() {
      return this.soundVersion;
   }

   public byte[] getSoundVersion2Data() {
      return this.soundVersion2Data;
   }

   public void parse(DataSource var1, ByteBuffer var2, long var3, BoxParser var5) throws IOException {
      var2 = ByteBuffer.allocate(28);
      var1.read(var2);
      var2.position(6);
      this.dataReferenceIndex = IsoTypeReader.readUInt16(var2);
      this.soundVersion = IsoTypeReader.readUInt16(var2);
      this.reserved1 = IsoTypeReader.readUInt16(var2);
      this.reserved2 = IsoTypeReader.readUInt32(var2);
      this.channelCount = IsoTypeReader.readUInt16(var2);
      this.sampleSize = IsoTypeReader.readUInt16(var2);
      this.compressionId = IsoTypeReader.readUInt16(var2);
      this.packetSize = IsoTypeReader.readUInt16(var2);
      this.sampleRate = IsoTypeReader.readUInt32(var2);
      boolean var11 = this.type.equals("mlpa");
      byte var7 = 16;
      if (!var11) {
         this.sampleRate >>>= 16;
      }

      if (this.soundVersion == 1) {
         var2 = ByteBuffer.allocate(16);
         var1.read(var2);
         var2.rewind();
         this.samplesPerPacket = IsoTypeReader.readUInt32(var2);
         this.bytesPerPacket = IsoTypeReader.readUInt32(var2);
         this.bytesPerFrame = IsoTypeReader.readUInt32(var2);
         this.bytesPerSample = IsoTypeReader.readUInt32(var2);
      }

      int var8 = this.soundVersion;
      byte var6 = 36;
      if (var8 == 2) {
         var2 = ByteBuffer.allocate(36);
         var1.read(var2);
         var2.rewind();
         this.samplesPerPacket = IsoTypeReader.readUInt32(var2);
         this.bytesPerPacket = IsoTypeReader.readUInt32(var2);
         this.bytesPerFrame = IsoTypeReader.readUInt32(var2);
         this.bytesPerSample = IsoTypeReader.readUInt32(var2);
         byte[] var12 = new byte[20];
         this.soundVersion2Data = var12;
         var2.get(var12);
      }

      long var9;
      if ("owma".equals(this.type)) {
         System.err.println("owma");
         var8 = this.soundVersion;
         if (var8 != 1) {
            var7 = 0;
         }

         var9 = (long)var7;
         if (var8 != 2) {
            var6 = 0;
         }

         var3 = var3 - 28L - var9 - (long)var6;
         var2 = ByteBuffer.allocate(CastUtils.l2i(var3));
         var1.read(var2);
         this.addBox(new Box(this, var3, var2) {
            final AudioSampleEntry this$0;
            private final ByteBuffer val$owmaSpecifics;
            private final long val$remaining;

            {
               this.this$0 = var1;
               this.val$remaining = var2;
               this.val$owmaSpecifics = var4;
            }

            public void getBox(WritableByteChannel var1) throws IOException {
               this.val$owmaSpecifics.rewind();
               var1.write(this.val$owmaSpecifics);
            }

            public long getOffset() {
               return 0L;
            }

            public Container getParent() {
               return this.this$0;
            }

            public long getSize() {
               return this.val$remaining;
            }

            public String getType() {
               return "----";
            }

            public void parse(DataSource var1, ByteBuffer var2, long var3, BoxParser var5) throws IOException {
               throw new RuntimeException("NotImplemented");
            }

            public void setParent(Container var1) {
               if (!AudioSampleEntry.$assertionsDisabled && var1 != this.this$0) {
                  throw new AssertionError("you cannot diswown this special box");
               }
            }
         });
      } else {
         var8 = this.soundVersion;
         if (var8 != 1) {
            var7 = 0;
         }

         var9 = (long)var7;
         if (var8 != 2) {
            var6 = 0;
         }

         this.initContainer(var1, var3 - 28L - var9 - (long)var6, var5);
      }

   }

   public void setBytesPerFrame(long var1) {
      this.bytesPerFrame = var1;
   }

   public void setBytesPerPacket(long var1) {
      this.bytesPerPacket = var1;
   }

   public void setBytesPerSample(long var1) {
      this.bytesPerSample = var1;
   }

   public void setChannelCount(int var1) {
      this.channelCount = var1;
   }

   public void setCompressionId(int var1) {
      this.compressionId = var1;
   }

   public void setPacketSize(int var1) {
      this.packetSize = var1;
   }

   public void setReserved1(int var1) {
      this.reserved1 = var1;
   }

   public void setReserved2(long var1) {
      this.reserved2 = var1;
   }

   public void setSampleRate(long var1) {
      this.sampleRate = var1;
   }

   public void setSampleSize(int var1) {
      this.sampleSize = var1;
   }

   public void setSamplesPerPacket(long var1) {
      this.samplesPerPacket = var1;
   }

   public void setSoundVersion(int var1) {
      this.soundVersion = var1;
   }

   public void setSoundVersion2Data(byte[] var1) {
      this.soundVersion2Data = var1;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("AudioSampleEntry{bytesPerSample=");
      var1.append(this.bytesPerSample);
      var1.append(", bytesPerFrame=");
      var1.append(this.bytesPerFrame);
      var1.append(", bytesPerPacket=");
      var1.append(this.bytesPerPacket);
      var1.append(", samplesPerPacket=");
      var1.append(this.samplesPerPacket);
      var1.append(", packetSize=");
      var1.append(this.packetSize);
      var1.append(", compressionId=");
      var1.append(this.compressionId);
      var1.append(", soundVersion=");
      var1.append(this.soundVersion);
      var1.append(", sampleRate=");
      var1.append(this.sampleRate);
      var1.append(", sampleSize=");
      var1.append(this.sampleSize);
      var1.append(", channelCount=");
      var1.append(this.channelCount);
      var1.append(", boxes=");
      var1.append(this.getBoxes());
      var1.append('}');
      return var1.toString();
   }
}
