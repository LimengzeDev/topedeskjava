package com.mp4parser.iso14496.part15;

import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import java.util.List;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class HevcConfigurationBox extends AbstractBox {
   public static final String TYPE = "hvcC";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_10;
   private static final JoinPoint.StaticPart ajc$tjp_11;
   private static final JoinPoint.StaticPart ajc$tjp_12;
   private static final JoinPoint.StaticPart ajc$tjp_13;
   private static final JoinPoint.StaticPart ajc$tjp_14;
   private static final JoinPoint.StaticPart ajc$tjp_15;
   private static final JoinPoint.StaticPart ajc$tjp_16;
   private static final JoinPoint.StaticPart ajc$tjp_17;
   private static final JoinPoint.StaticPart ajc$tjp_18;
   private static final JoinPoint.StaticPart ajc$tjp_19;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_20;
   private static final JoinPoint.StaticPart ajc$tjp_21;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private static final JoinPoint.StaticPart ajc$tjp_7;
   private static final JoinPoint.StaticPart ajc$tjp_8;
   private static final JoinPoint.StaticPart ajc$tjp_9;
   private HevcDecoderConfigurationRecord hevcDecoderConfigurationRecord = new HevcDecoderConfigurationRecord();

   static {
      ajc$preClinit();
   }

   public HevcConfigurationBox() {
      super("hvcC");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("HevcConfigurationBox.java", HevcConfigurationBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getHevcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "", "", "", "com.mp4parser.iso14496.part15.HevcDecoderConfigurationRecord"), 38);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setHevcDecoderConfigurationRecord", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "com.mp4parser.iso14496.part15.HevcDecoderConfigurationRecord", "hevcDecoderConfigurationRecord", "", "void"), 42);
      ajc$tjp_10 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getGeneral_level_idc", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "", "", "", "int"), 90);
      ajc$tjp_11 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getMin_spatial_segmentation_idc", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "", "", "", "int"), 94);
      ajc$tjp_12 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getParallelismType", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "", "", "", "int"), 98);
      ajc$tjp_13 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getChromaFormat", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "", "", "", "int"), 102);
      ajc$tjp_14 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getBitDepthLumaMinus8", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "", "", "", "int"), 106);
      ajc$tjp_15 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getBitDepthChromaMinus8", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "", "", "", "int"), 110);
      ajc$tjp_16 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getAvgFrameRate", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "", "", "", "int"), 114);
      ajc$tjp_17 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getNumTemporalLayers", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "", "", "", "int"), 118);
      ajc$tjp_18 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getLengthSizeMinusOne", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "", "", "", "int"), 122);
      ajc$tjp_19 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "isTemporalIdNested", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "", "", "", "boolean"), 126);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "equals", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "java.lang.Object", "o", "", "boolean"), 47);
      ajc$tjp_20 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getConstantFrameRate", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "", "", "", "int"), 130);
      ajc$tjp_21 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getArrays", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "", "", "", "java.util.List"), 134);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "hashCode", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "", "", "", "int"), 60);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getConfigurationVersion", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "", "", "", "int"), 65);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getGeneral_profile_space", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "", "", "", "int"), 69);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "isGeneral_tier_flag", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "", "", "", "boolean"), 73);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getGeneral_profile_idc", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "", "", "", "int"), 78);
      ajc$tjp_8 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getGeneral_profile_compatibility_flags", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "", "", "", "long"), 82);
      ajc$tjp_9 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getGeneral_constraint_indicator_flags", "com.mp4parser.iso14496.part15.HevcConfigurationBox", "", "", "", "long"), 86);
   }

   protected void _parseDetails(ByteBuffer var1) {
      this.hevcDecoderConfigurationRecord.parse(var1);
   }

   public boolean equals(Object var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_2, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         HevcConfigurationBox var4 = (HevcConfigurationBox)var1;
         HevcDecoderConfigurationRecord var3 = this.hevcDecoderConfigurationRecord;
         HevcDecoderConfigurationRecord var5 = var4.hevcDecoderConfigurationRecord;
         if (var3 != null) {
            if (!var3.equals(var5)) {
               return false;
            }
         } else if (var5 != null) {
            return false;
         }

         return true;
      } else {
         return false;
      }
   }

   public List<HevcDecoderConfigurationRecord.Array> getArrays() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_21, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.hevcDecoderConfigurationRecord.arrays;
   }

   public int getAvgFrameRate() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_16, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.hevcDecoderConfigurationRecord.avgFrameRate;
   }

   public int getBitDepthChromaMinus8() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_15, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.hevcDecoderConfigurationRecord.bitDepthChromaMinus8;
   }

   public int getBitDepthLumaMinus8() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_14, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.hevcDecoderConfigurationRecord.bitDepthLumaMinus8;
   }

   public int getChromaFormat() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_13, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.hevcDecoderConfigurationRecord.chromaFormat;
   }

   public int getConfigurationVersion() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.hevcDecoderConfigurationRecord.configurationVersion;
   }

   public int getConstantFrameRate() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_20, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.hevcDecoderConfigurationRecord.constantFrameRate;
   }

   protected void getContent(ByteBuffer var1) {
      this.hevcDecoderConfigurationRecord.write(var1);
   }

   protected long getContentSize() {
      return (long)this.hevcDecoderConfigurationRecord.getSize();
   }

   public long getGeneral_constraint_indicator_flags() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_9, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.hevcDecoderConfigurationRecord.general_constraint_indicator_flags;
   }

   public int getGeneral_level_idc() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_10, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.hevcDecoderConfigurationRecord.general_level_idc;
   }

   public long getGeneral_profile_compatibility_flags() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_8, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.hevcDecoderConfigurationRecord.general_profile_compatibility_flags;
   }

   public int getGeneral_profile_idc() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_7, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.hevcDecoderConfigurationRecord.general_profile_idc;
   }

   public int getGeneral_profile_space() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_5, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.hevcDecoderConfigurationRecord.general_profile_space;
   }

   public HevcDecoderConfigurationRecord getHevcDecoderConfigurationRecord() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.hevcDecoderConfigurationRecord;
   }

   public int getLengthSizeMinusOne() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_18, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.hevcDecoderConfigurationRecord.lengthSizeMinusOne;
   }

   public int getMin_spatial_segmentation_idc() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_11, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.hevcDecoderConfigurationRecord.min_spatial_segmentation_idc;
   }

   public int getNumTemporalLayers() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_17, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.hevcDecoderConfigurationRecord.numTemporalLayers;
   }

   public int getParallelismType() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_12, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.hevcDecoderConfigurationRecord.parallelismType;
   }

   public int hashCode() {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this);
      RequiresParseDetailAspect.aspectOf().before(var2);
      HevcDecoderConfigurationRecord var3 = this.hevcDecoderConfigurationRecord;
      int var1;
      if (var3 != null) {
         var1 = var3.hashCode();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public boolean isGeneral_tier_flag() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.hevcDecoderConfigurationRecord.general_tier_flag;
   }

   public boolean isTemporalIdNested() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_19, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.hevcDecoderConfigurationRecord.temporalIdNested;
   }

   public void setHevcDecoderConfigurationRecord(HevcDecoderConfigurationRecord var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.hevcDecoderConfigurationRecord = var1;
   }
}
