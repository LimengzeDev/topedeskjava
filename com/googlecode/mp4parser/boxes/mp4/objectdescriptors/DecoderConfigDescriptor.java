package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

import com.coremedia.iso.Hex;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

@Descriptor(
   tags = {4}
)
public class DecoderConfigDescriptor extends BaseDescriptor {
   private static Logger log = Logger.getLogger(DecoderConfigDescriptor.class.getName());
   AudioSpecificConfig audioSpecificInfo;
   long avgBitRate;
   int bufferSizeDB;
   byte[] configDescriptorDeadBytes;
   DecoderSpecificInfo decoderSpecificInfo;
   long maxBitRate;
   int objectTypeIndication;
   List<ProfileLevelIndicationDescriptor> profileLevelIndicationDescriptors = new ArrayList();
   int streamType;
   int upStream;

   public DecoderConfigDescriptor() {
      this.tag = 4;
   }

   public AudioSpecificConfig getAudioSpecificInfo() {
      return this.audioSpecificInfo;
   }

   public long getAvgBitRate() {
      return this.avgBitRate;
   }

   public int getBufferSizeDB() {
      return this.bufferSizeDB;
   }

   int getContentSize() {
      AudioSpecificConfig var3 = this.audioSpecificInfo;
      int var2 = 0;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.getSize();
      }

      DecoderSpecificInfo var4 = this.decoderSpecificInfo;
      if (var4 != null) {
         var2 = var4.getSize();
      }

      var1 = var1 + 13 + var2;

      for(Iterator var5 = this.profileLevelIndicationDescriptors.iterator(); var5.hasNext(); var1 += ((ProfileLevelIndicationDescriptor)var5.next()).getSize()) {
      }

      return var1;
   }

   public DecoderSpecificInfo getDecoderSpecificInfo() {
      return this.decoderSpecificInfo;
   }

   public long getMaxBitRate() {
      return this.maxBitRate;
   }

   public int getObjectTypeIndication() {
      return this.objectTypeIndication;
   }

   public List<ProfileLevelIndicationDescriptor> getProfileLevelIndicationDescriptors() {
      return this.profileLevelIndicationDescriptors;
   }

   public int getStreamType() {
      return this.streamType;
   }

   public int getUpStream() {
      return this.upStream;
   }

   public void parseDetail(ByteBuffer var1) throws IOException {
      this.objectTypeIndication = IsoTypeReader.readUInt8(var1);
      int var2 = IsoTypeReader.readUInt8(var1);
      this.streamType = var2 >>> 2;
      this.upStream = var2 >> 1 & 1;
      this.bufferSizeDB = IsoTypeReader.readUInt24(var1);
      this.maxBitRate = IsoTypeReader.readUInt32(var1);
      this.avgBitRate = IsoTypeReader.readUInt32(var1);

      while(var1.remaining() > 2) {
         var2 = var1.position();
         BaseDescriptor var5 = ObjectDescriptorFactory.createFrom(this.objectTypeIndication, var1);
         var2 = var1.position() - var2;
         Logger var6 = log;
         StringBuilder var7 = new StringBuilder();
         var7.append(var5);
         var7.append(" - DecoderConfigDescr1 read: ");
         var7.append(var2);
         var7.append(", size: ");
         Integer var4;
         if (var5 != null) {
            var4 = var5.getSize();
         } else {
            var4 = null;
         }

         var7.append(var4);
         var6.finer(var7.toString());
         if (var5 != null) {
            int var3 = var5.getSize();
            if (var2 < var3) {
               byte[] var8 = new byte[var3 - var2];
               this.configDescriptorDeadBytes = var8;
               var1.get(var8);
            }
         }

         if (var5 instanceof DecoderSpecificInfo) {
            this.decoderSpecificInfo = (DecoderSpecificInfo)var5;
         } else if (var5 instanceof AudioSpecificConfig) {
            this.audioSpecificInfo = (AudioSpecificConfig)var5;
         } else if (var5 instanceof ProfileLevelIndicationDescriptor) {
            this.profileLevelIndicationDescriptors.add((ProfileLevelIndicationDescriptor)var5);
         }
      }

   }

   public ByteBuffer serialize() {
      ByteBuffer var1 = ByteBuffer.allocate(this.getSize());
      IsoTypeWriter.writeUInt8(var1, this.tag);
      this.writeSize(var1, this.getContentSize());
      IsoTypeWriter.writeUInt8(var1, this.objectTypeIndication);
      IsoTypeWriter.writeUInt8(var1, this.streamType << 2 | this.upStream << 1 | 1);
      IsoTypeWriter.writeUInt24(var1, this.bufferSizeDB);
      IsoTypeWriter.writeUInt32(var1, this.maxBitRate);
      IsoTypeWriter.writeUInt32(var1, this.avgBitRate);
      DecoderSpecificInfo var2 = this.decoderSpecificInfo;
      if (var2 != null) {
         var1.put(var2.serialize());
      }

      AudioSpecificConfig var3 = this.audioSpecificInfo;
      if (var3 != null) {
         var1.put(var3.serialize());
      }

      Iterator var4 = this.profileLevelIndicationDescriptors.iterator();

      while(var4.hasNext()) {
         var1.put(((ProfileLevelIndicationDescriptor)var4.next()).serialize());
      }

      return (ByteBuffer)var1.rewind();
   }

   public void setAudioSpecificInfo(AudioSpecificConfig var1) {
      this.audioSpecificInfo = var1;
   }

   public void setAvgBitRate(long var1) {
      this.avgBitRate = var1;
   }

   public void setBufferSizeDB(int var1) {
      this.bufferSizeDB = var1;
   }

   public void setDecoderSpecificInfo(DecoderSpecificInfo var1) {
      this.decoderSpecificInfo = var1;
   }

   public void setMaxBitRate(long var1) {
      this.maxBitRate = var1;
   }

   public void setObjectTypeIndication(int var1) {
      this.objectTypeIndication = var1;
   }

   public void setStreamType(int var1) {
      this.streamType = var1;
   }

   public void setUpStream(int var1) {
      this.upStream = var1;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("DecoderConfigDescriptor");
      var2.append("{objectTypeIndication=");
      var2.append(this.objectTypeIndication);
      var2.append(", streamType=");
      var2.append(this.streamType);
      var2.append(", upStream=");
      var2.append(this.upStream);
      var2.append(", bufferSizeDB=");
      var2.append(this.bufferSizeDB);
      var2.append(", maxBitRate=");
      var2.append(this.maxBitRate);
      var2.append(", avgBitRate=");
      var2.append(this.avgBitRate);
      var2.append(", decoderSpecificInfo=");
      var2.append(this.decoderSpecificInfo);
      var2.append(", audioSpecificInfo=");
      var2.append(this.audioSpecificInfo);
      var2.append(", configDescriptorDeadBytes=");
      byte[] var1 = this.configDescriptorDeadBytes;
      if (var1 == null) {
         var1 = new byte[0];
      }

      var2.append(Hex.encodeHex(var1));
      var2.append(", profileLevelIndicationDescriptors=");
      List var3 = this.profileLevelIndicationDescriptors;
      String var4;
      if (var3 == null) {
         var4 = "null";
      } else {
         var4 = Arrays.asList(var3).toString();
      }

      var2.append(var4);
      var2.append('}');
      return var2.toString();
   }
}
