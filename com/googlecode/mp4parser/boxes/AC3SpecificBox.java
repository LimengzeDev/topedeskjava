package com.googlecode.mp4parser.boxes;

import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitWriterBuffer;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class AC3SpecificBox extends AbstractBox {
   public static final String TYPE = "dac3";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_10;
   private static final JoinPoint.StaticPart ajc$tjp_11;
   private static final JoinPoint.StaticPart ajc$tjp_12;
   private static final JoinPoint.StaticPart ajc$tjp_13;
   private static final JoinPoint.StaticPart ajc$tjp_14;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private static final JoinPoint.StaticPart ajc$tjp_7;
   private static final JoinPoint.StaticPart ajc$tjp_8;
   private static final JoinPoint.StaticPart ajc$tjp_9;
   int acmod;
   int bitRateCode;
   int bsid;
   int bsmod;
   int fscod;
   int lfeon;
   int reserved;

   static {
      ajc$preClinit();
   }

   public AC3SpecificBox() {
      super("dac3");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("AC3SpecificBox.java", AC3SpecificBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getFscod", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "", "", "", "int"), 55);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setFscod", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "int", "fscod", "", "void"), 59);
      ajc$tjp_10 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getBitRateCode", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "", "", "", "int"), 95);
      ajc$tjp_11 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setBitRateCode", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "int", "bitRateCode", "", "void"), 99);
      ajc$tjp_12 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getReserved", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "", "", "", "int"), 103);
      ajc$tjp_13 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setReserved", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "int", "reserved", "", "void"), 107);
      ajc$tjp_14 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "", "", "", "java.lang.String"), 112);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getBsid", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "", "", "", "int"), 63);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setBsid", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "int", "bsid", "", "void"), 67);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getBsmod", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "", "", "", "int"), 71);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setBsmod", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "int", "bsmod", "", "void"), 75);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getAcmod", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "", "", "", "int"), 79);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setAcmod", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "int", "acmod", "", "void"), 83);
      ajc$tjp_8 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getLfeon", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "", "", "", "int"), 87);
      ajc$tjp_9 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setLfeon", "com.googlecode.mp4parser.boxes.AC3SpecificBox", "int", "lfeon", "", "void"), 91);
   }

   public void _parseDetails(ByteBuffer var1) {
      BitReaderBuffer var2 = new BitReaderBuffer(var1);
      this.fscod = var2.readBits(2);
      this.bsid = var2.readBits(5);
      this.bsmod = var2.readBits(3);
      this.acmod = var2.readBits(3);
      this.lfeon = var2.readBits(1);
      this.bitRateCode = var2.readBits(5);
      this.reserved = var2.readBits(5);
   }

   public int getAcmod() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.acmod;
   }

   public int getBitRateCode() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_10, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.bitRateCode;
   }

   public int getBsid() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.bsid;
   }

   public int getBsmod() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.bsmod;
   }

   protected void getContent(ByteBuffer var1) {
      BitWriterBuffer var2 = new BitWriterBuffer(var1);
      var2.writeBits(this.fscod, 2);
      var2.writeBits(this.bsid, 5);
      var2.writeBits(this.bsmod, 3);
      var2.writeBits(this.acmod, 3);
      var2.writeBits(this.lfeon, 1);
      var2.writeBits(this.bitRateCode, 5);
      var2.writeBits(this.reserved, 5);
   }

   protected long getContentSize() {
      return 3L;
   }

   public int getFscod() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.fscod;
   }

   public int getLfeon() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_8, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.lfeon;
   }

   public int getReserved() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_12, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.reserved;
   }

   public void setAcmod(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_7, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.acmod = var1;
   }

   public void setBitRateCode(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_11, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.bitRateCode = var1;
   }

   public void setBsid(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.bsid = var1;
   }

   public void setBsmod(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_5, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.bsmod = var1;
   }

   public void setFscod(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.fscod = var1;
   }

   public void setLfeon(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_9, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.lfeon = var1;
   }

   public void setReserved(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_13, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.reserved = var1;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_14, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder("AC3SpecificBox{fscod=");
      var2.append(this.fscod);
      var2.append(", bsid=");
      var2.append(this.bsid);
      var2.append(", bsmod=");
      var2.append(this.bsmod);
      var2.append(", acmod=");
      var2.append(this.acmod);
      var2.append(", lfeon=");
      var2.append(this.lfeon);
      var2.append(", bitRateCode=");
      var2.append(this.bitRateCode);
      var2.append(", reserved=");
      var2.append(this.reserved);
      var2.append('}');
      return var2.toString();
   }
}
