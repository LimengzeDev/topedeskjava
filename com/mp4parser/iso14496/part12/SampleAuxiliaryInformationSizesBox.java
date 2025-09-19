package com.mp4parser.iso14496.part12;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.CastUtils;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class SampleAuxiliaryInformationSizesBox extends AbstractFullBox {
   static final boolean $assertionsDisabled = false;
   public static final String TYPE = "saiz";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_10;
   private static final JoinPoint.StaticPart ajc$tjp_11;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private static final JoinPoint.StaticPart ajc$tjp_7;
   private static final JoinPoint.StaticPart ajc$tjp_8;
   private static final JoinPoint.StaticPart ajc$tjp_9;
   private String auxInfoType;
   private String auxInfoTypeParameter;
   private short defaultSampleInfoSize;
   private int sampleCount;
   private short[] sampleInfoSizes = new short[0];

   static {
      ajc$preClinit();
   }

   public SampleAuxiliaryInformationSizesBox() {
      super("saiz");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("SampleAuxiliaryInformationSizesBox.java", SampleAuxiliaryInformationSizesBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getSize", "com.mp4parser.iso14496.part12.SampleAuxiliaryInformationSizesBox", "int", "index", "", "short"), 57);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getAuxInfoType", "com.mp4parser.iso14496.part12.SampleAuxiliaryInformationSizesBox", "", "", "", "java.lang.String"), 106);
      ajc$tjp_10 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setSampleCount", "com.mp4parser.iso14496.part12.SampleAuxiliaryInformationSizesBox", "int", "sampleCount", "", "void"), 146);
      ajc$tjp_11 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.mp4parser.iso14496.part12.SampleAuxiliaryInformationSizesBox", "", "", "", "java.lang.String"), 151);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setAuxInfoType", "com.mp4parser.iso14496.part12.SampleAuxiliaryInformationSizesBox", "java.lang.String", "auxInfoType", "", "void"), 110);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getAuxInfoTypeParameter", "com.mp4parser.iso14496.part12.SampleAuxiliaryInformationSizesBox", "", "", "", "java.lang.String"), 114);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setAuxInfoTypeParameter", "com.mp4parser.iso14496.part12.SampleAuxiliaryInformationSizesBox", "java.lang.String", "auxInfoTypeParameter", "", "void"), 118);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getDefaultSampleInfoSize", "com.mp4parser.iso14496.part12.SampleAuxiliaryInformationSizesBox", "", "", "", "int"), 122);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setDefaultSampleInfoSize", "com.mp4parser.iso14496.part12.SampleAuxiliaryInformationSizesBox", "int", "defaultSampleInfoSize", "", "void"), 126);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getSampleInfoSizes", "com.mp4parser.iso14496.part12.SampleAuxiliaryInformationSizesBox", "", "", "", "[S"), 131);
      ajc$tjp_8 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setSampleInfoSizes", "com.mp4parser.iso14496.part12.SampleAuxiliaryInformationSizesBox", "[S", "sampleInfoSizes", "", "void"), 137);
      ajc$tjp_9 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getSampleCount", "com.mp4parser.iso14496.part12.SampleAuxiliaryInformationSizesBox", "", "", "", "int"), 142);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      if ((this.getFlags() & 1) == 1) {
         this.auxInfoType = IsoTypeReader.read4cc(var1);
         this.auxInfoTypeParameter = IsoTypeReader.read4cc(var1);
      }

      this.defaultSampleInfoSize = (short)IsoTypeReader.readUInt8(var1);
      int var2 = CastUtils.l2i(IsoTypeReader.readUInt32(var1));
      this.sampleCount = var2;
      if (this.defaultSampleInfoSize == 0) {
         this.sampleInfoSizes = new short[var2];

         for(var2 = 0; var2 < this.sampleCount; ++var2) {
            this.sampleInfoSizes[var2] = (short)IsoTypeReader.readUInt8(var1);
         }
      }

   }

   public String getAuxInfoType() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_1, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.auxInfoType;
   }

   public String getAuxInfoTypeParameter() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_3, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.auxInfoTypeParameter;
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      if ((this.getFlags() & 1) == 1) {
         var1.put(IsoFile.fourCCtoBytes(this.auxInfoType));
         var1.put(IsoFile.fourCCtoBytes(this.auxInfoTypeParameter));
      }

      IsoTypeWriter.writeUInt8(var1, this.defaultSampleInfoSize);
      if (this.defaultSampleInfoSize == 0) {
         IsoTypeWriter.writeUInt32(var1, (long)this.sampleInfoSizes.length);
         short[] var4 = this.sampleInfoSizes;
         int var3 = var4.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            IsoTypeWriter.writeUInt8(var1, var4[var2]);
         }
      } else {
         IsoTypeWriter.writeUInt32(var1, (long)this.sampleCount);
      }

   }

   protected long getContentSize() {
      byte var1;
      if ((this.getFlags() & 1) == 1) {
         var1 = 12;
      } else {
         var1 = 4;
      }

      int var2;
      if (this.defaultSampleInfoSize == 0) {
         var2 = this.sampleInfoSizes.length;
      } else {
         var2 = 0;
      }

      return (long)(var1 + 5 + var2);
   }

   public int getDefaultSampleInfoSize() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_5, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.defaultSampleInfoSize;
   }

   public int getSampleCount() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_9, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.sampleCount;
   }

   public short[] getSampleInfoSizes() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_7, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      short[] var3 = this.sampleInfoSizes;
      short[] var2 = new short[var3.length];
      System.arraycopy(var3, 0, var2, 0, var3.length);
      return var2;
   }

   public short getSize(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_0, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      return this.getDefaultSampleInfoSize() == 0 ? this.sampleInfoSizes[var1] : this.defaultSampleInfoSize;
   }

   public void setAuxInfoType(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_2, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.auxInfoType = var1;
   }

   public void setAuxInfoTypeParameter(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_4, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.auxInfoTypeParameter = var1;
   }

   public void setDefaultSampleInfoSize(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_6, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.defaultSampleInfoSize = (short)var1;
   }

   public void setSampleCount(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_10, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.sampleCount = var1;
   }

   public void setSampleInfoSizes(short[] var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_8, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      short[] var3 = new short[var1.length];
      this.sampleInfoSizes = var3;
      System.arraycopy(var1, 0, var3, 0, var1.length);
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_11, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder("SampleAuxiliaryInformationSizesBox{defaultSampleInfoSize=");
      var2.append(this.defaultSampleInfoSize);
      var2.append(", sampleCount=");
      var2.append(this.sampleCount);
      var2.append(", auxInfoType='");
      var2.append(this.auxInfoType);
      var2.append('\'');
      var2.append(", auxInfoTypeParameter='");
      var2.append(this.auxInfoTypeParameter);
      var2.append('\'');
      var2.append('}');
      return var2.toString();
   }
}
