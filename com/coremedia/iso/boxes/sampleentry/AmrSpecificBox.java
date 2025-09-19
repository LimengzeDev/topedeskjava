package com.coremedia.iso.boxes.sampleentry;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class AmrSpecificBox extends AbstractBox {
   public static final String TYPE = "damr";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private int decoderVersion;
   private int framesPerSample;
   private int modeChangePeriod;
   private int modeSet;
   private String vendor;

   static {
      ajc$preClinit();
   }

   public AmrSpecificBox() {
      super("damr");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("AmrSpecificBox.java", AmrSpecificBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getVendor", "com.coremedia.iso.boxes.sampleentry.AmrSpecificBox", "", "", "", "java.lang.String"), 46);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getDecoderVersion", "com.coremedia.iso.boxes.sampleentry.AmrSpecificBox", "", "", "", "int"), 50);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getModeSet", "com.coremedia.iso.boxes.sampleentry.AmrSpecificBox", "", "", "", "int"), 54);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getModeChangePeriod", "com.coremedia.iso.boxes.sampleentry.AmrSpecificBox", "", "", "", "int"), 58);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getFramesPerSample", "com.coremedia.iso.boxes.sampleentry.AmrSpecificBox", "", "", "", "int"), 62);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getContent", "com.coremedia.iso.boxes.sampleentry.AmrSpecificBox", "java.nio.ByteBuffer", "byteBuffer", "", "void"), 84);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.sampleentry.AmrSpecificBox", "", "", "", "java.lang.String"), 92);
   }

   public void _parseDetails(ByteBuffer var1) {
      byte[] var2 = new byte[4];
      var1.get(var2);
      this.vendor = IsoFile.bytesToFourCC(var2);
      this.decoderVersion = IsoTypeReader.readUInt8(var1);
      this.modeSet = IsoTypeReader.readUInt16(var1);
      this.modeChangePeriod = IsoTypeReader.readUInt8(var1);
      this.framesPerSample = IsoTypeReader.readUInt8(var1);
   }

   public void getContent(ByteBuffer var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_5, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      var1.put(IsoFile.fourCCtoBytes(this.vendor));
      IsoTypeWriter.writeUInt8(var1, this.decoderVersion);
      IsoTypeWriter.writeUInt16(var1, this.modeSet);
      IsoTypeWriter.writeUInt8(var1, this.modeChangePeriod);
      IsoTypeWriter.writeUInt8(var1, this.framesPerSample);
   }

   protected long getContentSize() {
      return 9L;
   }

   public int getDecoderVersion() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_1, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.decoderVersion;
   }

   public int getFramesPerSample() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.framesPerSample;
   }

   public int getModeChangePeriod() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_3, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.modeChangePeriod;
   }

   public int getModeSet() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.modeSet;
   }

   public String getVendor() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.vendor;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder();
      var2.append("AmrSpecificBox[vendor=");
      var2.append(this.getVendor());
      var2.append(";decoderVersion=");
      var2.append(this.getDecoderVersion());
      var2.append(";modeSet=");
      var2.append(this.getModeSet());
      var2.append(";modeChangePeriod=");
      var2.append(this.getModeChangePeriod());
      var2.append(";framesPerSample=");
      var2.append(this.getFramesPerSample());
      var2.append("]");
      return var2.toString();
   }
}
