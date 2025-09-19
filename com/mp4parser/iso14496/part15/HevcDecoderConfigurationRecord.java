package com.mp4parser.iso14496.part15;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class HevcDecoderConfigurationRecord {
   List<Array> arrays = new ArrayList();
   int avgFrameRate;
   int bitDepthChromaMinus8;
   int bitDepthLumaMinus8;
   int chromaFormat;
   int configurationVersion;
   int constantFrameRate;
   boolean frame_only_constraint_flag;
   long general_constraint_indicator_flags;
   int general_level_idc;
   long general_profile_compatibility_flags;
   int general_profile_idc;
   int general_profile_space;
   boolean general_tier_flag;
   boolean interlaced_source_flag;
   int lengthSizeMinusOne;
   int min_spatial_segmentation_idc;
   boolean non_packed_constraint_flag;
   int numTemporalLayers;
   int parallelismType;
   boolean progressive_source_flag;
   int reserved1 = 15;
   int reserved2 = 63;
   int reserved3 = 63;
   int reserved4 = 31;
   int reserved5 = 31;
   boolean temporalIdNested;

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         HevcDecoderConfigurationRecord var2 = (HevcDecoderConfigurationRecord)var1;
         if (this.avgFrameRate != var2.avgFrameRate) {
            return false;
         } else if (this.bitDepthChromaMinus8 != var2.bitDepthChromaMinus8) {
            return false;
         } else if (this.bitDepthLumaMinus8 != var2.bitDepthLumaMinus8) {
            return false;
         } else if (this.chromaFormat != var2.chromaFormat) {
            return false;
         } else if (this.configurationVersion != var2.configurationVersion) {
            return false;
         } else if (this.constantFrameRate != var2.constantFrameRate) {
            return false;
         } else if (this.general_constraint_indicator_flags != var2.general_constraint_indicator_flags) {
            return false;
         } else if (this.general_level_idc != var2.general_level_idc) {
            return false;
         } else if (this.general_profile_compatibility_flags != var2.general_profile_compatibility_flags) {
            return false;
         } else if (this.general_profile_idc != var2.general_profile_idc) {
            return false;
         } else if (this.general_profile_space != var2.general_profile_space) {
            return false;
         } else if (this.general_tier_flag != var2.general_tier_flag) {
            return false;
         } else if (this.lengthSizeMinusOne != var2.lengthSizeMinusOne) {
            return false;
         } else if (this.min_spatial_segmentation_idc != var2.min_spatial_segmentation_idc) {
            return false;
         } else if (this.numTemporalLayers != var2.numTemporalLayers) {
            return false;
         } else if (this.parallelismType != var2.parallelismType) {
            return false;
         } else if (this.reserved1 != var2.reserved1) {
            return false;
         } else if (this.reserved2 != var2.reserved2) {
            return false;
         } else if (this.reserved3 != var2.reserved3) {
            return false;
         } else if (this.reserved4 != var2.reserved4) {
            return false;
         } else if (this.reserved5 != var2.reserved5) {
            return false;
         } else if (this.temporalIdNested != var2.temporalIdNested) {
            return false;
         } else {
            List var3 = this.arrays;
            List var4 = var2.arrays;
            if (var3 != null) {
               if (!var3.equals(var4)) {
                  return false;
               }
            } else if (var4 != null) {
               return false;
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public List<Array> getArrays() {
      return this.arrays;
   }

   public int getAvgFrameRate() {
      return this.avgFrameRate;
   }

   public int getBitDepthChromaMinus8() {
      return this.bitDepthChromaMinus8;
   }

   public int getBitDepthLumaMinus8() {
      return this.bitDepthLumaMinus8;
   }

   public int getChromaFormat() {
      return this.chromaFormat;
   }

   public int getConfigurationVersion() {
      return this.configurationVersion;
   }

   public int getConstantFrameRate() {
      return this.constantFrameRate;
   }

   public long getGeneral_constraint_indicator_flags() {
      return this.general_constraint_indicator_flags;
   }

   public int getGeneral_level_idc() {
      return this.general_level_idc;
   }

   public long getGeneral_profile_compatibility_flags() {
      return this.general_profile_compatibility_flags;
   }

   public int getGeneral_profile_idc() {
      return this.general_profile_idc;
   }

   public int getGeneral_profile_space() {
      return this.general_profile_space;
   }

   public int getLengthSizeMinusOne() {
      return this.lengthSizeMinusOne;
   }

   public int getMin_spatial_segmentation_idc() {
      return this.min_spatial_segmentation_idc;
   }

   public int getNumTemporalLayers() {
      return this.numTemporalLayers;
   }

   public int getParallelismType() {
      return this.parallelismType;
   }

   public int getSize() {
      Iterator var2 = this.arrays.iterator();
      int var1 = 23;

      while(var2.hasNext()) {
         Array var3 = (Array)var2.next();
         var1 += 3;

         for(Iterator var4 = var3.nalUnits.iterator(); var4.hasNext(); var1 = var1 + 2 + ((byte[])var4.next()).length) {
         }
      }

      return var1;
   }

   public int hashCode() {
      int var10 = this.configurationVersion;
      int var9 = this.general_profile_space;
      byte var8 = this.general_tier_flag;
      int var23 = this.general_profile_idc;
      long var24 = this.general_profile_compatibility_flags;
      int var14 = (int)(var24 ^ var24 >>> 32);
      var24 = this.general_constraint_indicator_flags;
      int var22 = (int)(var24 ^ var24 >>> 32);
      int var4 = this.general_level_idc;
      int var17 = this.reserved1;
      int var6 = this.min_spatial_segmentation_idc;
      int var2 = this.reserved2;
      int var16 = this.parallelismType;
      int var20 = this.reserved3;
      int var3 = this.chromaFormat;
      int var11 = this.reserved4;
      int var7 = this.bitDepthLumaMinus8;
      int var12 = this.reserved5;
      int var5 = this.bitDepthChromaMinus8;
      int var15 = this.avgFrameRate;
      int var13 = this.constantFrameRate;
      int var18 = this.numTemporalLayers;
      byte var19 = this.temporalIdNested;
      int var21 = this.lengthSizeMinusOne;
      List var26 = this.arrays;
      int var1;
      if (var26 != null) {
         var1 = var26.hashCode();
      } else {
         var1 = 0;
      }

      return (((((((((((((((((((((var10 * 31 + var9) * 31 + var8) * 31 + var23) * 31 + var14) * 31 + var22) * 31 + var4) * 31 + var17) * 31 + var6) * 31 + var2) * 31 + var16) * 31 + var20) * 31 + var3) * 31 + var11) * 31 + var7) * 31 + var12) * 31 + var5) * 31 + var15) * 31 + var13) * 31 + var18) * 31 + var19) * 31 + var21) * 31 + var1;
   }

   public boolean isFrame_only_constraint_flag() {
      return this.frame_only_constraint_flag;
   }

   public boolean isGeneral_tier_flag() {
      return this.general_tier_flag;
   }

   public boolean isInterlaced_source_flag() {
      return this.interlaced_source_flag;
   }

   public boolean isNon_packed_constraint_flag() {
      return this.non_packed_constraint_flag;
   }

   public boolean isProgressive_source_flag() {
      return this.progressive_source_flag;
   }

   public boolean isTemporalIdNested() {
      return this.temporalIdNested;
   }

   public void parse(ByteBuffer var1) {
      this.configurationVersion = IsoTypeReader.readUInt8(var1);
      int var2 = IsoTypeReader.readUInt8(var1);
      this.general_profile_space = (var2 & 192) >> 6;
      boolean var6;
      if ((var2 & 32) > 0) {
         var6 = true;
      } else {
         var6 = false;
      }

      this.general_tier_flag = var6;
      this.general_profile_idc = var2 & 31;
      this.general_profile_compatibility_flags = IsoTypeReader.readUInt32(var1);
      long var7 = IsoTypeReader.readUInt48(var1);
      this.general_constraint_indicator_flags = var7;
      if ((var7 >> 44 & 8L) > 0L) {
         var6 = true;
      } else {
         var6 = false;
      }

      this.frame_only_constraint_flag = var6;
      if ((var7 >> 44 & 4L) > 0L) {
         var6 = true;
      } else {
         var6 = false;
      }

      this.non_packed_constraint_flag = var6;
      if ((var7 >> 44 & 2L) > 0L) {
         var6 = true;
      } else {
         var6 = false;
      }

      this.interlaced_source_flag = var6;
      if ((var7 >> 44 & 1L) > 0L) {
         var6 = true;
      } else {
         var6 = false;
      }

      this.progressive_source_flag = var6;
      this.general_constraint_indicator_flags = var7 & 140737488355327L;
      this.general_level_idc = IsoTypeReader.readUInt8(var1);
      var2 = IsoTypeReader.readUInt16(var1);
      this.reserved1 = ('\uf000' & var2) >> 12;
      this.min_spatial_segmentation_idc = var2 & 4095;
      var2 = IsoTypeReader.readUInt8(var1);
      this.reserved2 = (var2 & 252) >> 2;
      this.parallelismType = var2 & 3;
      var2 = IsoTypeReader.readUInt8(var1);
      this.reserved3 = (var2 & 252) >> 2;
      this.chromaFormat = var2 & 3;
      var2 = IsoTypeReader.readUInt8(var1);
      this.reserved4 = (var2 & 248) >> 3;
      this.bitDepthLumaMinus8 = var2 & 7;
      var2 = IsoTypeReader.readUInt8(var1);
      this.reserved5 = (var2 & 248) >> 3;
      this.bitDepthChromaMinus8 = var2 & 7;
      this.avgFrameRate = IsoTypeReader.readUInt16(var1);
      var2 = IsoTypeReader.readUInt8(var1);
      this.constantFrameRate = (var2 & 192) >> 6;
      this.numTemporalLayers = (var2 & 56) >> 3;
      if ((var2 & 4) > 0) {
         var6 = true;
      } else {
         var6 = false;
      }

      this.temporalIdNested = var6;
      this.lengthSizeMinusOne = var2 & 3;
      int var4 = IsoTypeReader.readUInt8(var1);
      this.arrays = new ArrayList();

      for(var2 = 0; var2 < var4; ++var2) {
         Array var10 = new Array();
         int var3 = IsoTypeReader.readUInt8(var1);
         if ((var3 & 128) > 0) {
            var6 = true;
         } else {
            var6 = false;
         }

         var10.array_completeness = var6;
         if ((var3 & 64) > 0) {
            var6 = true;
         } else {
            var6 = false;
         }

         var10.reserved = var6;
         var10.nal_unit_type = var3 & 63;
         int var5 = IsoTypeReader.readUInt16(var1);
         var10.nalUnits = new ArrayList();

         for(var3 = 0; var3 < var5; ++var3) {
            byte[] var9 = new byte[IsoTypeReader.readUInt16(var1)];
            var1.get(var9);
            var10.nalUnits.add(var9);
         }

         this.arrays.add(var10);
      }

   }

   public void setArrays(List<Array> var1) {
      this.arrays = var1;
   }

   public void setAvgFrameRate(int var1) {
      this.avgFrameRate = var1;
   }

   public void setBitDepthChromaMinus8(int var1) {
      this.bitDepthChromaMinus8 = var1;
   }

   public void setBitDepthLumaMinus8(int var1) {
      this.bitDepthLumaMinus8 = var1;
   }

   public void setChromaFormat(int var1) {
      this.chromaFormat = var1;
   }

   public void setConfigurationVersion(int var1) {
      this.configurationVersion = var1;
   }

   public void setConstantFrameRate(int var1) {
      this.constantFrameRate = var1;
   }

   public void setFrame_only_constraint_flag(boolean var1) {
      this.frame_only_constraint_flag = var1;
   }

   public void setGeneral_constraint_indicator_flags(long var1) {
      this.general_constraint_indicator_flags = var1;
   }

   public void setGeneral_level_idc(int var1) {
      this.general_level_idc = var1;
   }

   public void setGeneral_profile_compatibility_flags(long var1) {
      this.general_profile_compatibility_flags = var1;
   }

   public void setGeneral_profile_idc(int var1) {
      this.general_profile_idc = var1;
   }

   public void setGeneral_profile_space(int var1) {
      this.general_profile_space = var1;
   }

   public void setGeneral_tier_flag(boolean var1) {
      this.general_tier_flag = var1;
   }

   public void setInterlaced_source_flag(boolean var1) {
      this.interlaced_source_flag = var1;
   }

   public void setLengthSizeMinusOne(int var1) {
      this.lengthSizeMinusOne = var1;
   }

   public void setMin_spatial_segmentation_idc(int var1) {
      this.min_spatial_segmentation_idc = var1;
   }

   public void setNon_packed_constraint_flag(boolean var1) {
      this.non_packed_constraint_flag = var1;
   }

   public void setNumTemporalLayers(int var1) {
      this.numTemporalLayers = var1;
   }

   public void setParallelismType(int var1) {
      this.parallelismType = var1;
   }

   public void setProgressive_source_flag(boolean var1) {
      this.progressive_source_flag = var1;
   }

   public void setTemporalIdNested(boolean var1) {
      this.temporalIdNested = var1;
   }

   public String toString() {
      StringBuilder var4 = new StringBuilder("HEVCDecoderConfigurationRecord{configurationVersion=");
      var4.append(this.configurationVersion);
      var4.append(", general_profile_space=");
      var4.append(this.general_profile_space);
      var4.append(", general_tier_flag=");
      var4.append(this.general_tier_flag);
      var4.append(", general_profile_idc=");
      var4.append(this.general_profile_idc);
      var4.append(", general_profile_compatibility_flags=");
      var4.append(this.general_profile_compatibility_flags);
      var4.append(", general_constraint_indicator_flags=");
      var4.append(this.general_constraint_indicator_flags);
      var4.append(", general_level_idc=");
      var4.append(this.general_level_idc);
      int var1 = this.reserved1;
      String var3 = "";
      StringBuilder var2;
      String var5;
      if (var1 != 15) {
         var2 = new StringBuilder(", reserved1=");
         var2.append(this.reserved1);
         var5 = var2.toString();
      } else {
         var5 = "";
      }

      var4.append(var5);
      var4.append(", min_spatial_segmentation_idc=");
      var4.append(this.min_spatial_segmentation_idc);
      if (this.reserved2 != 63) {
         var2 = new StringBuilder(", reserved2=");
         var2.append(this.reserved2);
         var5 = var2.toString();
      } else {
         var5 = "";
      }

      var4.append(var5);
      var4.append(", parallelismType=");
      var4.append(this.parallelismType);
      if (this.reserved3 != 63) {
         var2 = new StringBuilder(", reserved3=");
         var2.append(this.reserved3);
         var5 = var2.toString();
      } else {
         var5 = "";
      }

      var4.append(var5);
      var4.append(", chromaFormat=");
      var4.append(this.chromaFormat);
      if (this.reserved4 != 31) {
         var2 = new StringBuilder(", reserved4=");
         var2.append(this.reserved4);
         var5 = var2.toString();
      } else {
         var5 = "";
      }

      var4.append(var5);
      var4.append(", bitDepthLumaMinus8=");
      var4.append(this.bitDepthLumaMinus8);
      var5 = var3;
      if (this.reserved5 != 31) {
         var2 = new StringBuilder(", reserved5=");
         var2.append(this.reserved5);
         var5 = var2.toString();
      }

      var4.append(var5);
      var4.append(", bitDepthChromaMinus8=");
      var4.append(this.bitDepthChromaMinus8);
      var4.append(", avgFrameRate=");
      var4.append(this.avgFrameRate);
      var4.append(", constantFrameRate=");
      var4.append(this.constantFrameRate);
      var4.append(", numTemporalLayers=");
      var4.append(this.numTemporalLayers);
      var4.append(", temporalIdNested=");
      var4.append(this.temporalIdNested);
      var4.append(", lengthSizeMinusOne=");
      var4.append(this.lengthSizeMinusOne);
      var4.append(", arrays=");
      var4.append(this.arrays);
      var4.append('}');
      return var4.toString();
   }

   public void write(ByteBuffer var1) {
      IsoTypeWriter.writeUInt8(var1, this.configurationVersion);
      int var3 = this.general_profile_space;
      short var2;
      if (this.general_tier_flag) {
         var2 = 32;
      } else {
         var2 = 0;
      }

      IsoTypeWriter.writeUInt8(var1, (var3 << 6) + var2 + this.general_profile_idc);
      IsoTypeWriter.writeUInt32(var1, this.general_profile_compatibility_flags);
      long var7 = this.general_constraint_indicator_flags;
      long var5 = var7;
      if (this.frame_only_constraint_flag) {
         var5 = var7 | 140737488355328L;
      }

      var7 = var5;
      if (this.non_packed_constraint_flag) {
         var7 = var5 | 70368744177664L;
      }

      var5 = var7;
      if (this.interlaced_source_flag) {
         var5 = var7 | 35184372088832L;
      }

      var7 = var5;
      if (this.progressive_source_flag) {
         var7 = var5 | 17592186044416L;
      }

      IsoTypeWriter.writeUInt48(var1, var7);
      IsoTypeWriter.writeUInt8(var1, this.general_level_idc);
      IsoTypeWriter.writeUInt16(var1, (this.reserved1 << 12) + this.min_spatial_segmentation_idc);
      IsoTypeWriter.writeUInt8(var1, (this.reserved2 << 2) + this.parallelismType);
      IsoTypeWriter.writeUInt8(var1, (this.reserved3 << 2) + this.chromaFormat);
      IsoTypeWriter.writeUInt8(var1, (this.reserved4 << 3) + this.bitDepthLumaMinus8);
      IsoTypeWriter.writeUInt8(var1, (this.reserved5 << 3) + this.bitDepthChromaMinus8);
      IsoTypeWriter.writeUInt16(var1, this.avgFrameRate);
      var3 = this.constantFrameRate;
      int var4 = this.numTemporalLayers;
      if (this.temporalIdNested) {
         var2 = 4;
      } else {
         var2 = 0;
      }

      IsoTypeWriter.writeUInt8(var1, (var3 << 6) + (var4 << 3) + var2 + this.lengthSizeMinusOne);
      IsoTypeWriter.writeUInt8(var1, this.arrays.size());
      Iterator var9 = this.arrays.iterator();

      while(var9.hasNext()) {
         Array var10 = (Array)var9.next();
         if (var10.array_completeness) {
            var2 = 128;
         } else {
            var2 = 0;
         }

         byte var12;
         if (var10.reserved) {
            var12 = 64;
         } else {
            var12 = 0;
         }

         IsoTypeWriter.writeUInt8(var1, var2 + var12 + var10.nal_unit_type);
         IsoTypeWriter.writeUInt16(var1, var10.nalUnits.size());
         Iterator var13 = var10.nalUnits.iterator();

         while(var13.hasNext()) {
            byte[] var11 = (byte[])var13.next();
            IsoTypeWriter.writeUInt16(var1, var11.length);
            var1.put(var11);
         }
      }

   }

   public static class Array {
      public boolean array_completeness;
      public List<byte[]> nalUnits;
      public int nal_unit_type;
      public boolean reserved;

      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            Array var3 = (Array)var1;
            if (this.array_completeness != var3.array_completeness) {
               return false;
            } else if (this.nal_unit_type != var3.nal_unit_type) {
               return false;
            } else if (this.reserved != var3.reserved) {
               return false;
            } else {
               ListIterator var6 = this.nalUnits.listIterator();
               ListIterator var5 = var3.nalUnits.listIterator();

               while(true) {
                  if (var6.hasNext() && var5.hasNext()) {
                     byte[] var4 = (byte[])var6.next();
                     byte[] var7 = (byte[])var5.next();
                     if (var4 == null) {
                        if (var7 == null) {
                           continue;
                        }
                     } else if (Arrays.equals(var4, var7)) {
                        continue;
                     }

                     return false;
                  }

                  if (var6.hasNext() || var5.hasNext()) {
                     var2 = false;
                  }

                  return var2;
               }
            }
         } else {
            return false;
         }
      }

      public int hashCode() {
         byte var4 = this.array_completeness;
         byte var2 = this.reserved;
         int var3 = this.nal_unit_type;
         List var5 = this.nalUnits;
         int var1;
         if (var5 != null) {
            var1 = var5.hashCode();
         } else {
            var1 = 0;
         }

         return ((var4 * 31 + var2) * 31 + var3) * 31 + var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("Array{nal_unit_type=");
         var1.append(this.nal_unit_type);
         var1.append(", reserved=");
         var1.append(this.reserved);
         var1.append(", array_completeness=");
         var1.append(this.array_completeness);
         var1.append(", num_nals=");
         var1.append(this.nalUnits.size());
         var1.append('}');
         return var1.toString();
      }
   }
}
