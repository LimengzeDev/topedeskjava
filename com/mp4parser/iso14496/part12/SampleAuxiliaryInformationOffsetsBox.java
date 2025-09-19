package com.mp4parser.iso14496.part12;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.CastUtils;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class SampleAuxiliaryInformationOffsetsBox extends AbstractFullBox {
   public static final String TYPE = "saio";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private String auxInfoType;
   private String auxInfoTypeParameter;
   private long[] offsets = new long[0];

   static {
      ajc$preClinit();
   }

   public SampleAuxiliaryInformationOffsetsBox() {
      super("saio");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("SampleAuxiliaryInformationOffsetsBox.java", SampleAuxiliaryInformationOffsetsBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getAuxInfoType", "com.mp4parser.iso14496.part12.SampleAuxiliaryInformationOffsetsBox", "", "", "", "java.lang.String"), 107);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setAuxInfoType", "com.mp4parser.iso14496.part12.SampleAuxiliaryInformationOffsetsBox", "java.lang.String", "auxInfoType", "", "void"), 111);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getAuxInfoTypeParameter", "com.mp4parser.iso14496.part12.SampleAuxiliaryInformationOffsetsBox", "", "", "", "java.lang.String"), 115);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setAuxInfoTypeParameter", "com.mp4parser.iso14496.part12.SampleAuxiliaryInformationOffsetsBox", "java.lang.String", "auxInfoTypeParameter", "", "void"), 119);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getOffsets", "com.mp4parser.iso14496.part12.SampleAuxiliaryInformationOffsetsBox", "", "", "", "[J"), 123);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setOffsets", "com.mp4parser.iso14496.part12.SampleAuxiliaryInformationOffsetsBox", "[J", "offsets", "", "void"), 127);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      if ((this.getFlags() & 1) == 1) {
         this.auxInfoType = IsoTypeReader.read4cc(var1);
         this.auxInfoTypeParameter = IsoTypeReader.read4cc(var1);
      }

      int var3 = CastUtils.l2i(IsoTypeReader.readUInt32(var1));
      this.offsets = new long[var3];

      for(int var2 = 0; var2 < var3; ++var2) {
         if (this.getVersion() == 0) {
            this.offsets[var2] = IsoTypeReader.readUInt32(var1);
         } else {
            this.offsets[var2] = IsoTypeReader.readUInt64(var1);
         }
      }

   }

   public String getAuxInfoType() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.auxInfoType;
   }

   public String getAuxInfoTypeParameter() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.auxInfoTypeParameter;
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      if ((this.getFlags() & 1) == 1) {
         var1.put(IsoFile.fourCCtoBytes(this.auxInfoType));
         var1.put(IsoFile.fourCCtoBytes(this.auxInfoTypeParameter));
      }

      IsoTypeWriter.writeUInt32(var1, (long)this.offsets.length);
      long[] var4 = this.offsets;
      int var3 = var4.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Long var5 = var4[var2];
         if (this.getVersion() == 0) {
            IsoTypeWriter.writeUInt32(var1, var5);
         } else {
            IsoTypeWriter.writeUInt64(var1, var5);
         }
      }

   }

   protected long getContentSize() {
      int var1 = this.getVersion();
      byte var2 = 8;
      if (var1 == 0) {
         var1 = this.offsets.length * 4;
      } else {
         var1 = this.offsets.length * 8;
      }

      if ((this.getFlags() & 1) != 1) {
         var2 = 0;
      }

      return (long)(var1 + 8 + var2);
   }

   public long[] getOffsets() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.offsets;
   }

   public void setAuxInfoType(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.auxInfoType = var1;
   }

   public void setAuxInfoTypeParameter(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.auxInfoTypeParameter = var1;
   }

   public void setOffsets(long[] var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_5, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.offsets = var1;
   }
}
