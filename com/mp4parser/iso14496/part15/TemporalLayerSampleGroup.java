package com.mp4parser.iso14496.part15;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.GroupEntry;
import java.nio.ByteBuffer;

public class TemporalLayerSampleGroup extends GroupEntry {
   public static final String TYPE = "tscl";
   int temporalLayerId;
   int tlAvgBitRate;
   int tlAvgFrameRate;
   int tlConstantFrameRate;
   int tlMaxBitRate;
   long tlconstraint_indicator_flags;
   int tllevel_idc;
   long tlprofile_compatibility_flags;
   int tlprofile_idc;
   int tlprofile_space;
   boolean tltier_flag;

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         TemporalLayerSampleGroup var2 = (TemporalLayerSampleGroup)var1;
         if (this.temporalLayerId != var2.temporalLayerId) {
            return false;
         } else if (this.tlAvgBitRate != var2.tlAvgBitRate) {
            return false;
         } else if (this.tlAvgFrameRate != var2.tlAvgFrameRate) {
            return false;
         } else if (this.tlConstantFrameRate != var2.tlConstantFrameRate) {
            return false;
         } else if (this.tlMaxBitRate != var2.tlMaxBitRate) {
            return false;
         } else if (this.tlconstraint_indicator_flags != var2.tlconstraint_indicator_flags) {
            return false;
         } else if (this.tllevel_idc != var2.tllevel_idc) {
            return false;
         } else if (this.tlprofile_compatibility_flags != var2.tlprofile_compatibility_flags) {
            return false;
         } else if (this.tlprofile_idc != var2.tlprofile_idc) {
            return false;
         } else if (this.tlprofile_space != var2.tlprofile_space) {
            return false;
         } else {
            return this.tltier_flag == var2.tltier_flag;
         }
      } else {
         return false;
      }
   }

   public ByteBuffer get() {
      ByteBuffer var3 = ByteBuffer.allocate(20);
      IsoTypeWriter.writeUInt8(var3, this.temporalLayerId);
      int var2 = this.tlprofile_space;
      byte var1;
      if (this.tltier_flag) {
         var1 = 32;
      } else {
         var1 = 0;
      }

      IsoTypeWriter.writeUInt8(var3, (var2 << 6) + var1 + this.tlprofile_idc);
      IsoTypeWriter.writeUInt32(var3, this.tlprofile_compatibility_flags);
      IsoTypeWriter.writeUInt48(var3, this.tlconstraint_indicator_flags);
      IsoTypeWriter.writeUInt8(var3, this.tllevel_idc);
      IsoTypeWriter.writeUInt16(var3, this.tlMaxBitRate);
      IsoTypeWriter.writeUInt16(var3, this.tlAvgBitRate);
      IsoTypeWriter.writeUInt8(var3, this.tlConstantFrameRate);
      IsoTypeWriter.writeUInt16(var3, this.tlAvgFrameRate);
      return (ByteBuffer)var3.rewind();
   }

   public int getTemporalLayerId() {
      return this.temporalLayerId;
   }

   public int getTlAvgBitRate() {
      return this.tlAvgBitRate;
   }

   public int getTlAvgFrameRate() {
      return this.tlAvgFrameRate;
   }

   public int getTlConstantFrameRate() {
      return this.tlConstantFrameRate;
   }

   public int getTlMaxBitRate() {
      return this.tlMaxBitRate;
   }

   public long getTlconstraint_indicator_flags() {
      return this.tlconstraint_indicator_flags;
   }

   public int getTllevel_idc() {
      return this.tllevel_idc;
   }

   public long getTlprofile_compatibility_flags() {
      return this.tlprofile_compatibility_flags;
   }

   public int getTlprofile_idc() {
      return this.tlprofile_idc;
   }

   public int getTlprofile_space() {
      return this.tlprofile_space;
   }

   public String getType() {
      return "tscl";
   }

   public int hashCode() {
      int var1 = this.temporalLayerId;
      int var2 = this.tlprofile_space;
      byte var4 = this.tltier_flag;
      int var3 = this.tlprofile_idc;
      long var6 = this.tlprofile_compatibility_flags;
      int var5 = (int)(var6 ^ var6 >>> 32);
      var6 = this.tlconstraint_indicator_flags;
      return (((((((((var1 * 31 + var2) * 31 + var4) * 31 + var3) * 31 + var5) * 31 + (int)(var6 ^ var6 >>> 32)) * 31 + this.tllevel_idc) * 31 + this.tlMaxBitRate) * 31 + this.tlAvgBitRate) * 31 + this.tlConstantFrameRate) * 31 + this.tlAvgFrameRate;
   }

   public boolean isTltier_flag() {
      return this.tltier_flag;
   }

   public void parse(ByteBuffer var1) {
      this.temporalLayerId = IsoTypeReader.readUInt8(var1);
      int var2 = IsoTypeReader.readUInt8(var1);
      this.tlprofile_space = (var2 & 192) >> 6;
      boolean var3;
      if ((var2 & 32) > 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.tltier_flag = var3;
      this.tlprofile_idc = var2 & 31;
      this.tlprofile_compatibility_flags = IsoTypeReader.readUInt32(var1);
      this.tlconstraint_indicator_flags = IsoTypeReader.readUInt48(var1);
      this.tllevel_idc = IsoTypeReader.readUInt8(var1);
      this.tlMaxBitRate = IsoTypeReader.readUInt16(var1);
      this.tlAvgBitRate = IsoTypeReader.readUInt16(var1);
      this.tlConstantFrameRate = IsoTypeReader.readUInt8(var1);
      this.tlAvgFrameRate = IsoTypeReader.readUInt16(var1);
   }

   public void setTemporalLayerId(int var1) {
      this.temporalLayerId = var1;
   }

   public void setTlAvgBitRate(int var1) {
      this.tlAvgBitRate = var1;
   }

   public void setTlAvgFrameRate(int var1) {
      this.tlAvgFrameRate = var1;
   }

   public void setTlConstantFrameRate(int var1) {
      this.tlConstantFrameRate = var1;
   }

   public void setTlMaxBitRate(int var1) {
      this.tlMaxBitRate = var1;
   }

   public void setTlconstraint_indicator_flags(long var1) {
      this.tlconstraint_indicator_flags = var1;
   }

   public void setTllevel_idc(int var1) {
      this.tllevel_idc = var1;
   }

   public void setTlprofile_compatibility_flags(long var1) {
      this.tlprofile_compatibility_flags = var1;
   }

   public void setTlprofile_idc(int var1) {
      this.tlprofile_idc = var1;
   }

   public void setTlprofile_space(int var1) {
      this.tlprofile_space = var1;
   }

   public void setTltier_flag(boolean var1) {
      this.tltier_flag = var1;
   }

   public int size() {
      return 20;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder("TemporalLayerSampleGroup{temporalLayerId=");
      var1.append(this.temporalLayerId);
      var1.append(", tlprofile_space=");
      var1.append(this.tlprofile_space);
      var1.append(", tltier_flag=");
      var1.append(this.tltier_flag);
      var1.append(", tlprofile_idc=");
      var1.append(this.tlprofile_idc);
      var1.append(", tlprofile_compatibility_flags=");
      var1.append(this.tlprofile_compatibility_flags);
      var1.append(", tlconstraint_indicator_flags=");
      var1.append(this.tlconstraint_indicator_flags);
      var1.append(", tllevel_idc=");
      var1.append(this.tllevel_idc);
      var1.append(", tlMaxBitRate=");
      var1.append(this.tlMaxBitRate);
      var1.append(", tlAvgBitRate=");
      var1.append(this.tlAvgBitRate);
      var1.append(", tlConstantFrameRate=");
      var1.append(this.tlConstantFrameRate);
      var1.append(", tlAvgFrameRate=");
      var1.append(this.tlAvgFrameRate);
      var1.append('}');
      return var1.toString();
   }
}
