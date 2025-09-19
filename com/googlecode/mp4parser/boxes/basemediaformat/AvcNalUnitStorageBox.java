package com.googlecode.mp4parser.boxes.basemediaformat;

import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.mp4parser.iso14496.part15.AvcConfigurationBox;
import com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord;
import java.nio.ByteBuffer;
import java.util.List;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class AvcNalUnitStorageBox extends AbstractBox {
   public static final String TYPE = "avcn";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private static final JoinPoint.StaticPart ajc$tjp_7;
   AvcDecoderConfigurationRecord avcDecoderConfigurationRecord;

   static {
      ajc$preClinit();
   }

   public AvcNalUnitStorageBox() {
      super("avcn");
   }

   public AvcNalUnitStorageBox(AvcConfigurationBox var1) {
      super("avcn");
      this.avcDecoderConfigurationRecord = var1.getavcDecoderConfigurationRecord();
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("AvcNalUnitStorageBox.java", AvcNalUnitStorageBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getAvcDecoderConfigurationRecord", "com.googlecode.mp4parser.boxes.basemediaformat.AvcNalUnitStorageBox", "", "", "", "com.mp4parser.iso14496.part15.AvcDecoderConfigurationRecord"), 44);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getLengthSizeMinusOne", "com.googlecode.mp4parser.boxes.basemediaformat.AvcNalUnitStorageBox", "", "", "", "int"), 49);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getSPS", "com.googlecode.mp4parser.boxes.basemediaformat.AvcNalUnitStorageBox", "", "", "", "[Ljava.lang.String;"), 53);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getPPS", "com.googlecode.mp4parser.boxes.basemediaformat.AvcNalUnitStorageBox", "", "", "", "[Ljava.lang.String;"), 57);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getSequenceParameterSetsAsStrings", "com.googlecode.mp4parser.boxes.basemediaformat.AvcNalUnitStorageBox", "", "", "", "java.util.List"), 61);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getSequenceParameterSetExtsAsStrings", "com.googlecode.mp4parser.boxes.basemediaformat.AvcNalUnitStorageBox", "", "", "", "java.util.List"), 65);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getPictureParameterSetsAsStrings", "com.googlecode.mp4parser.boxes.basemediaformat.AvcNalUnitStorageBox", "", "", "", "java.util.List"), 69);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.googlecode.mp4parser.boxes.basemediaformat.AvcNalUnitStorageBox", "", "", "", "java.lang.String"), 89);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.avcDecoderConfigurationRecord = new AvcDecoderConfigurationRecord(var1);
   }

   public AvcDecoderConfigurationRecord getAvcDecoderConfigurationRecord() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.avcDecoderConfigurationRecord;
   }

   protected void getContent(ByteBuffer var1) {
      this.avcDecoderConfigurationRecord.getContent(var1);
   }

   protected long getContentSize() {
      return this.avcDecoderConfigurationRecord.getContentSize();
   }

   public int getLengthSizeMinusOne() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_1, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.avcDecoderConfigurationRecord.lengthSizeMinusOne;
   }

   public String[] getPPS() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_3, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.avcDecoderConfigurationRecord.getPPS();
   }

   public List<String> getPictureParameterSetsAsStrings() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.avcDecoderConfigurationRecord.getPictureParameterSetsAsStrings();
   }

   public String[] getSPS() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.avcDecoderConfigurationRecord.getSPS();
   }

   public List<String> getSequenceParameterSetExtsAsStrings() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_5, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.avcDecoderConfigurationRecord.getSequenceParameterSetExtsAsStrings();
   }

   public List<String> getSequenceParameterSetsAsStrings() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.avcDecoderConfigurationRecord.getSequenceParameterSetsAsStrings();
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_7, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder("AvcNalUnitStorageBox{SPS=");
      var2.append(this.avcDecoderConfigurationRecord.getSequenceParameterSetsAsStrings());
      var2.append(",PPS=");
      var2.append(this.avcDecoderConfigurationRecord.getPictureParameterSetsAsStrings());
      var2.append(",lengthSize=");
      var2.append(this.avcDecoderConfigurationRecord.lengthSizeMinusOne + 1);
      var2.append('}');
      return var2.toString();
   }
}
