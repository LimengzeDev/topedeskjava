package com.mp4parser.iso14496.part15;

import com.coremedia.iso.Hex;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.authoring.tracks.CleanInputStream;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitWriterBuffer;
import com.googlecode.mp4parser.h264.model.PictureParameterSet;
import com.googlecode.mp4parser.h264.model.SeqParameterSet;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class AvcDecoderConfigurationRecord {
   public int avcLevelIndication;
   public int avcProfileIndication;
   public int bitDepthChromaMinus8;
   public int bitDepthChromaMinus8PaddingBits;
   public int bitDepthLumaMinus8;
   public int bitDepthLumaMinus8PaddingBits;
   public int chromaFormat = 1;
   public int chromaFormatPaddingBits;
   public int configurationVersion;
   public boolean hasExts = true;
   public int lengthSizeMinusOne;
   public int lengthSizeMinusOnePaddingBits;
   public int numberOfSequenceParameterSetsPaddingBits;
   public List<byte[]> pictureParameterSets = new ArrayList();
   public int profileCompatibility;
   public List<byte[]> sequenceParameterSetExts;
   public List<byte[]> sequenceParameterSets = new ArrayList();

   public AvcDecoderConfigurationRecord() {
      this.bitDepthLumaMinus8 = 0;
      this.bitDepthChromaMinus8 = 0;
      this.sequenceParameterSetExts = new ArrayList();
      this.lengthSizeMinusOnePaddingBits = 63;
      this.numberOfSequenceParameterSetsPaddingBits = 7;
      this.chromaFormatPaddingBits = 31;
      this.bitDepthLumaMinus8PaddingBits = 31;
      this.bitDepthChromaMinus8PaddingBits = 31;
   }

   public AvcDecoderConfigurationRecord(ByteBuffer var1) {
      byte var3 = 0;
      this.bitDepthLumaMinus8 = 0;
      this.bitDepthChromaMinus8 = 0;
      this.sequenceParameterSetExts = new ArrayList();
      this.lengthSizeMinusOnePaddingBits = 63;
      this.numberOfSequenceParameterSetsPaddingBits = 7;
      this.chromaFormatPaddingBits = 31;
      this.bitDepthLumaMinus8PaddingBits = 31;
      this.bitDepthChromaMinus8PaddingBits = 31;
      this.configurationVersion = IsoTypeReader.readUInt8(var1);
      this.avcProfileIndication = IsoTypeReader.readUInt8(var1);
      this.profileCompatibility = IsoTypeReader.readUInt8(var1);
      this.avcLevelIndication = IsoTypeReader.readUInt8(var1);
      BitReaderBuffer var7 = new BitReaderBuffer(var1);
      this.lengthSizeMinusOnePaddingBits = var7.readBits(6);
      this.lengthSizeMinusOne = var7.readBits(2);
      this.numberOfSequenceParameterSetsPaddingBits = var7.readBits(3);
      int var4 = var7.readBits(5);

      int var2;
      byte[] var8;
      for(var2 = 0; var2 < var4; ++var2) {
         var8 = new byte[IsoTypeReader.readUInt16(var1)];
         var1.get(var8);
         this.sequenceParameterSets.add(var8);
      }

      long var5 = (long)IsoTypeReader.readUInt8(var1);

      for(var2 = 0; (long)var2 < var5; ++var2) {
         var8 = new byte[IsoTypeReader.readUInt16(var1)];
         var1.get(var8);
         this.pictureParameterSets.add(var8);
      }

      if (var1.remaining() < 4) {
         this.hasExts = false;
      }

      if (this.hasExts) {
         var2 = this.avcProfileIndication;
         if (var2 == 100 || var2 == 110 || var2 == 122 || var2 == 144) {
            var7 = new BitReaderBuffer(var1);
            this.chromaFormatPaddingBits = var7.readBits(6);
            this.chromaFormat = var7.readBits(2);
            this.bitDepthLumaMinus8PaddingBits = var7.readBits(5);
            this.bitDepthLumaMinus8 = var7.readBits(3);
            this.bitDepthChromaMinus8PaddingBits = var7.readBits(5);
            this.bitDepthChromaMinus8 = var7.readBits(3);
            var5 = (long)IsoTypeReader.readUInt8(var1);

            for(var2 = var3; (long)var2 < var5; ++var2) {
               var8 = new byte[IsoTypeReader.readUInt16(var1)];
               var1.get(var8);
               this.sequenceParameterSetExts.add(var8);
            }

            return;
         }
      }

      this.chromaFormat = -1;
      this.bitDepthLumaMinus8 = -1;
      this.bitDepthChromaMinus8 = -1;
   }

   public void getContent(ByteBuffer var1) {
      IsoTypeWriter.writeUInt8(var1, this.configurationVersion);
      IsoTypeWriter.writeUInt8(var1, this.avcProfileIndication);
      IsoTypeWriter.writeUInt8(var1, this.profileCompatibility);
      IsoTypeWriter.writeUInt8(var1, this.avcLevelIndication);
      BitWriterBuffer var3 = new BitWriterBuffer(var1);
      var3.writeBits(this.lengthSizeMinusOnePaddingBits, 6);
      var3.writeBits(this.lengthSizeMinusOne, 2);
      var3.writeBits(this.numberOfSequenceParameterSetsPaddingBits, 3);
      var3.writeBits(this.pictureParameterSets.size(), 5);
      Iterator var5 = this.sequenceParameterSets.iterator();

      byte[] var4;
      while(var5.hasNext()) {
         var4 = (byte[])var5.next();
         IsoTypeWriter.writeUInt16(var1, var4.length);
         var1.put(var4);
      }

      IsoTypeWriter.writeUInt8(var1, this.pictureParameterSets.size());
      var5 = this.pictureParameterSets.iterator();

      while(var5.hasNext()) {
         var4 = (byte[])var5.next();
         IsoTypeWriter.writeUInt16(var1, var4.length);
         var1.put(var4);
      }

      if (this.hasExts) {
         int var2 = this.avcProfileIndication;
         if (var2 == 100 || var2 == 110 || var2 == 122 || var2 == 144) {
            var3 = new BitWriterBuffer(var1);
            var3.writeBits(this.chromaFormatPaddingBits, 6);
            var3.writeBits(this.chromaFormat, 2);
            var3.writeBits(this.bitDepthLumaMinus8PaddingBits, 5);
            var3.writeBits(this.bitDepthLumaMinus8, 3);
            var3.writeBits(this.bitDepthChromaMinus8PaddingBits, 5);
            var3.writeBits(this.bitDepthChromaMinus8, 3);
            var5 = this.sequenceParameterSetExts.iterator();

            while(var5.hasNext()) {
               var4 = (byte[])var5.next();
               IsoTypeWriter.writeUInt16(var1, var4.length);
               var1.put(var4);
            }
         }
      }

   }

   public long getContentSize() {
      Iterator var6 = this.sequenceParameterSets.iterator();

      long var2;
      for(var2 = 6L; var6.hasNext(); var2 = var2 + 2L + (long)((byte[])var6.next()).length) {
      }

      ++var2;

      for(var6 = this.pictureParameterSets.iterator(); var6.hasNext(); var2 = var2 + 2L + (long)((byte[])var6.next()).length) {
      }

      long var4 = var2;
      if (this.hasExts) {
         int var1 = this.avcProfileIndication;
         if (var1 != 100 && var1 != 110 && var1 != 122) {
            var4 = var2;
            if (var1 != 144) {
               return var4;
            }
         }

         var2 += 4L;

         for(var6 = this.sequenceParameterSetExts.iterator(); var6.hasNext(); var2 = var2 + 2L + (long)((byte[])var6.next()).length) {
         }

         var4 = var2;
      }

      return var4;
   }

   public String[] getPPS() {
      ArrayList var2 = new ArrayList();

      String var6;
      for(Iterator var1 = this.pictureParameterSets.iterator(); var1.hasNext(); var2.add(var6)) {
         byte[] var3 = (byte[])var1.next();

         try {
            ByteArrayInputStream var4 = new ByteArrayInputStream(var3, 1, var3.length - 1);
            var6 = PictureParameterSet.read((InputStream)var4).toString();
         } catch (IOException var5) {
            throw new RuntimeException(var5);
         }
      }

      return (String[])var2.toArray(new String[var2.size()]);
   }

   public List<String> getPictureParameterSetsAsStrings() {
      ArrayList var1 = new ArrayList(this.pictureParameterSets.size());
      Iterator var2 = this.pictureParameterSets.iterator();

      while(var2.hasNext()) {
         var1.add(Hex.encodeHex((byte[])var2.next()));
      }

      return var1;
   }

   public String[] getSPS() {
      ArrayList var2 = new ArrayList();

      String var7;
      for(Iterator var3 = this.sequenceParameterSets.iterator(); var3.hasNext(); var2.add(var7)) {
         byte[] var1 = (byte[])var3.next();

         try {
            ByteArrayInputStream var5 = new ByteArrayInputStream(var1, 1, var1.length - 1);
            CleanInputStream var4 = new CleanInputStream(var5);
            var7 = SeqParameterSet.read((InputStream)var4).toString();
         } catch (IOException var6) {
            var7 = "not parsable";
         }
      }

      return (String[])var2.toArray(new String[var2.size()]);
   }

   public List<String> getSequenceParameterSetExtsAsStrings() {
      ArrayList var2 = new ArrayList(this.sequenceParameterSetExts.size());
      Iterator var1 = this.sequenceParameterSetExts.iterator();

      while(var1.hasNext()) {
         var2.add(Hex.encodeHex((byte[])var1.next()));
      }

      return var2;
   }

   public List<String> getSequenceParameterSetsAsStrings() {
      ArrayList var1 = new ArrayList(this.sequenceParameterSets.size());
      Iterator var2 = this.sequenceParameterSets.iterator();

      while(var2.hasNext()) {
         var1.add(Hex.encodeHex((byte[])var2.next()));
      }

      return var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("AvcDecoderConfigurationRecord{configurationVersion=");
      var1.append(this.configurationVersion);
      var1.append(", avcProfileIndication=");
      var1.append(this.avcProfileIndication);
      var1.append(", profileCompatibility=");
      var1.append(this.profileCompatibility);
      var1.append(", avcLevelIndication=");
      var1.append(this.avcLevelIndication);
      var1.append(", lengthSizeMinusOne=");
      var1.append(this.lengthSizeMinusOne);
      var1.append(", hasExts=");
      var1.append(this.hasExts);
      var1.append(", chromaFormat=");
      var1.append(this.chromaFormat);
      var1.append(", bitDepthLumaMinus8=");
      var1.append(this.bitDepthLumaMinus8);
      var1.append(", bitDepthChromaMinus8=");
      var1.append(this.bitDepthChromaMinus8);
      var1.append(", lengthSizeMinusOnePaddingBits=");
      var1.append(this.lengthSizeMinusOnePaddingBits);
      var1.append(", numberOfSequenceParameterSetsPaddingBits=");
      var1.append(this.numberOfSequenceParameterSetsPaddingBits);
      var1.append(", chromaFormatPaddingBits=");
      var1.append(this.chromaFormatPaddingBits);
      var1.append(", bitDepthLumaMinus8PaddingBits=");
      var1.append(this.bitDepthLumaMinus8PaddingBits);
      var1.append(", bitDepthChromaMinus8PaddingBits=");
      var1.append(this.bitDepthChromaMinus8PaddingBits);
      var1.append('}');
      return var1.toString();
   }
}
