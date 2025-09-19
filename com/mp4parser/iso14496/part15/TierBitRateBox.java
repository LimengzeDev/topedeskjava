package com.mp4parser.iso14496.part15;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class TierBitRateBox extends AbstractBox {
   public static final String TYPE = "tibr";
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
   long avgBitRate;
   long baseBitRate;
   long maxBitRate;
   long tierAvgBitRate;
   long tierBaseBitRate;
   long tierMaxBitRate;

   static {
      ajc$preClinit();
   }

   public TierBitRateBox() {
      super("tibr");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("TierBitRateBox.java", TierBitRateBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getBaseBitRate", "com.mp4parser.iso14496.part15.TierBitRateBox", "", "", "", "long"), 52);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setBaseBitRate", "com.mp4parser.iso14496.part15.TierBitRateBox", "long", "baseBitRate", "", "void"), 56);
      ajc$tjp_10 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getTierAvgBitRate", "com.mp4parser.iso14496.part15.TierBitRateBox", "", "", "", "long"), 92);
      ajc$tjp_11 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setTierAvgBitRate", "com.mp4parser.iso14496.part15.TierBitRateBox", "long", "tierAvgBitRate", "", "void"), 96);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getMaxBitRate", "com.mp4parser.iso14496.part15.TierBitRateBox", "", "", "", "long"), 60);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setMaxBitRate", "com.mp4parser.iso14496.part15.TierBitRateBox", "long", "maxBitRate", "", "void"), 64);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getAvgBitRate", "com.mp4parser.iso14496.part15.TierBitRateBox", "", "", "", "long"), 68);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setAvgBitRate", "com.mp4parser.iso14496.part15.TierBitRateBox", "long", "avgBitRate", "", "void"), 72);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getTierBaseBitRate", "com.mp4parser.iso14496.part15.TierBitRateBox", "", "", "", "long"), 76);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setTierBaseBitRate", "com.mp4parser.iso14496.part15.TierBitRateBox", "long", "tierBaseBitRate", "", "void"), 80);
      ajc$tjp_8 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getTierMaxBitRate", "com.mp4parser.iso14496.part15.TierBitRateBox", "", "", "", "long"), 84);
      ajc$tjp_9 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setTierMaxBitRate", "com.mp4parser.iso14496.part15.TierBitRateBox", "long", "tierMaxBitRate", "", "void"), 88);
   }

   protected void _parseDetails(ByteBuffer var1) {
      this.baseBitRate = IsoTypeReader.readUInt32(var1);
      this.maxBitRate = IsoTypeReader.readUInt32(var1);
      this.avgBitRate = IsoTypeReader.readUInt32(var1);
      this.tierBaseBitRate = IsoTypeReader.readUInt32(var1);
      this.tierMaxBitRate = IsoTypeReader.readUInt32(var1);
      this.tierAvgBitRate = IsoTypeReader.readUInt32(var1);
   }

   public long getAvgBitRate() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.avgBitRate;
   }

   public long getBaseBitRate() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.baseBitRate;
   }

   protected void getContent(ByteBuffer var1) {
      IsoTypeWriter.writeUInt32(var1, this.baseBitRate);
      IsoTypeWriter.writeUInt32(var1, this.maxBitRate);
      IsoTypeWriter.writeUInt32(var1, this.avgBitRate);
      IsoTypeWriter.writeUInt32(var1, this.tierBaseBitRate);
      IsoTypeWriter.writeUInt32(var1, this.tierMaxBitRate);
      IsoTypeWriter.writeUInt32(var1, this.tierAvgBitRate);
   }

   protected long getContentSize() {
      return 24L;
   }

   public long getMaxBitRate() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.maxBitRate;
   }

   public long getTierAvgBitRate() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_10, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.tierAvgBitRate;
   }

   public long getTierBaseBitRate() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.tierBaseBitRate;
   }

   public long getTierMaxBitRate() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_8, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.tierMaxBitRate;
   }

   public void setAvgBitRate(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_5, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.avgBitRate = var1;
   }

   public void setBaseBitRate(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_1, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.baseBitRate = var1;
   }

   public void setMaxBitRate(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_3, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.maxBitRate = var1;
   }

   public void setTierAvgBitRate(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_11, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.tierAvgBitRate = var1;
   }

   public void setTierBaseBitRate(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_7, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.tierBaseBitRate = var1;
   }

   public void setTierMaxBitRate(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_9, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.tierMaxBitRate = var1;
   }
}
