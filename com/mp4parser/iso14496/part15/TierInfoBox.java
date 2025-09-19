package com.mp4parser.iso14496.part15;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class TierInfoBox extends AbstractBox {
   public static final String TYPE = "tiri";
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
   int constantFrameRate;
   int discardable;
   int frameRate;
   int levelIndication;
   int profileIndication;
   int profile_compatibility;
   int reserved1 = 0;
   int reserved2 = 0;
   int tierID;
   int visualHeight;
   int visualWidth;

   static {
      ajc$preClinit();
   }

   public TierInfoBox() {
      super("tiri");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("TierInfoBox.java", TierInfoBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getTierID", "com.mp4parser.iso14496.part15.TierInfoBox", "", "", "", "int"), 69);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setTierID", "com.mp4parser.iso14496.part15.TierInfoBox", "int", "tierID", "", "void"), 73);
      ajc$tjp_10 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getVisualWidth", "com.mp4parser.iso14496.part15.TierInfoBox", "", "", "", "int"), 109);
      ajc$tjp_11 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setVisualWidth", "com.mp4parser.iso14496.part15.TierInfoBox", "int", "visualWidth", "", "void"), 113);
      ajc$tjp_12 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getVisualHeight", "com.mp4parser.iso14496.part15.TierInfoBox", "", "", "", "int"), 117);
      ajc$tjp_13 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setVisualHeight", "com.mp4parser.iso14496.part15.TierInfoBox", "int", "visualHeight", "", "void"), 121);
      ajc$tjp_14 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getDiscardable", "com.mp4parser.iso14496.part15.TierInfoBox", "", "", "", "int"), 125);
      ajc$tjp_15 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setDiscardable", "com.mp4parser.iso14496.part15.TierInfoBox", "int", "discardable", "", "void"), 129);
      ajc$tjp_16 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getConstantFrameRate", "com.mp4parser.iso14496.part15.TierInfoBox", "", "", "", "int"), 133);
      ajc$tjp_17 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setConstantFrameRate", "com.mp4parser.iso14496.part15.TierInfoBox", "int", "constantFrameRate", "", "void"), 137);
      ajc$tjp_18 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getReserved2", "com.mp4parser.iso14496.part15.TierInfoBox", "", "", "", "int"), 141);
      ajc$tjp_19 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setReserved2", "com.mp4parser.iso14496.part15.TierInfoBox", "int", "reserved2", "", "void"), 145);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getProfileIndication", "com.mp4parser.iso14496.part15.TierInfoBox", "", "", "", "int"), 77);
      ajc$tjp_20 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getFrameRate", "com.mp4parser.iso14496.part15.TierInfoBox", "", "", "", "int"), 149);
      ajc$tjp_21 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setFrameRate", "com.mp4parser.iso14496.part15.TierInfoBox", "int", "frameRate", "", "void"), 153);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setProfileIndication", "com.mp4parser.iso14496.part15.TierInfoBox", "int", "profileIndication", "", "void"), 81);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getProfile_compatibility", "com.mp4parser.iso14496.part15.TierInfoBox", "", "", "", "int"), 85);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setProfile_compatibility", "com.mp4parser.iso14496.part15.TierInfoBox", "int", "profile_compatibility", "", "void"), 89);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getLevelIndication", "com.mp4parser.iso14496.part15.TierInfoBox", "", "", "", "int"), 93);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setLevelIndication", "com.mp4parser.iso14496.part15.TierInfoBox", "int", "levelIndication", "", "void"), 97);
      ajc$tjp_8 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getReserved1", "com.mp4parser.iso14496.part15.TierInfoBox", "", "", "", "int"), 101);
      ajc$tjp_9 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setReserved1", "com.mp4parser.iso14496.part15.TierInfoBox", "int", "reserved1", "", "void"), 105);
   }

   protected void _parseDetails(ByteBuffer var1) {
      this.tierID = IsoTypeReader.readUInt16(var1);
      this.profileIndication = IsoTypeReader.readUInt8(var1);
      this.profile_compatibility = IsoTypeReader.readUInt8(var1);
      this.levelIndication = IsoTypeReader.readUInt8(var1);
      this.reserved1 = IsoTypeReader.readUInt8(var1);
      this.visualWidth = IsoTypeReader.readUInt16(var1);
      this.visualHeight = IsoTypeReader.readUInt16(var1);
      int var2 = IsoTypeReader.readUInt8(var1);
      this.discardable = (var2 & 192) >> 6;
      this.constantFrameRate = (var2 & 48) >> 4;
      this.reserved2 = var2 & 15;
      this.frameRate = IsoTypeReader.readUInt16(var1);
   }

   public int getConstantFrameRate() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_16, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.constantFrameRate;
   }

   protected void getContent(ByteBuffer var1) {
      IsoTypeWriter.writeUInt16(var1, this.tierID);
      IsoTypeWriter.writeUInt8(var1, this.profileIndication);
      IsoTypeWriter.writeUInt8(var1, this.profile_compatibility);
      IsoTypeWriter.writeUInt8(var1, this.levelIndication);
      IsoTypeWriter.writeUInt8(var1, this.reserved1);
      IsoTypeWriter.writeUInt16(var1, this.visualWidth);
      IsoTypeWriter.writeUInt16(var1, this.visualHeight);
      IsoTypeWriter.writeUInt8(var1, (this.discardable << 6) + (this.constantFrameRate << 4) + this.reserved2);
      IsoTypeWriter.writeUInt16(var1, this.frameRate);
   }

   protected long getContentSize() {
      return 13L;
   }

   public int getDiscardable() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_14, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.discardable;
   }

   public int getFrameRate() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_20, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.frameRate;
   }

   public int getLevelIndication() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.levelIndication;
   }

   public int getProfileIndication() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.profileIndication;
   }

   public int getProfile_compatibility() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.profile_compatibility;
   }

   public int getReserved1() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_8, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.reserved1;
   }

   public int getReserved2() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_18, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.reserved2;
   }

   public int getTierID() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.tierID;
   }

   public int getVisualHeight() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_12, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.visualHeight;
   }

   public int getVisualWidth() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_10, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.visualWidth;
   }

   public void setConstantFrameRate(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_17, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.constantFrameRate = var1;
   }

   public void setDiscardable(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_15, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.discardable = var1;
   }

   public void setFrameRate(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_21, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.frameRate = var1;
   }

   public void setLevelIndication(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_7, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.levelIndication = var1;
   }

   public void setProfileIndication(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.profileIndication = var1;
   }

   public void setProfile_compatibility(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_5, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.profile_compatibility = var1;
   }

   public void setReserved1(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_9, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.reserved1 = var1;
   }

   public void setReserved2(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_19, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.reserved2 = var1;
   }

   public void setTierID(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.tierID = var1;
   }

   public void setVisualHeight(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_13, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.visualHeight = var1;
   }

   public void setVisualWidth(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_11, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.visualWidth = var1;
   }
}
