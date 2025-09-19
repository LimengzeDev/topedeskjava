package com.googlecode.mp4parser.boxes.apple;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class BaseMediaInfoAtom extends AbstractFullBox {
   public static final String TYPE = "gmin";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_10;
   private static final JoinPoint.StaticPart ajc$tjp_11;
   private static final JoinPoint.StaticPart ajc$tjp_12;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private static final JoinPoint.StaticPart ajc$tjp_7;
   private static final JoinPoint.StaticPart ajc$tjp_8;
   private static final JoinPoint.StaticPart ajc$tjp_9;
   short balance;
   short graphicsMode = 64;
   int opColorB = 32768;
   int opColorG = 32768;
   int opColorR = 32768;
   short reserved;

   static {
      ajc$preClinit();
   }

   public BaseMediaInfoAtom() {
      super("gmin");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("BaseMediaInfoAtom.java", BaseMediaInfoAtom.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getGraphicsMode", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", "", "", "", "short"), 54);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setGraphicsMode", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", "short", "graphicsMode", "", "void"), 58);
      ajc$tjp_10 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getReserved", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", "", "", "", "short"), 94);
      ajc$tjp_11 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setReserved", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", "short", "reserved", "", "void"), 98);
      ajc$tjp_12 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", "", "", "", "java.lang.String"), 103);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getOpColorR", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", "", "", "", "int"), 62);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setOpColorR", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", "int", "opColorR", "", "void"), 66);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getOpColorG", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", "", "", "", "int"), 70);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setOpColorG", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", "int", "opColorG", "", "void"), 74);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getOpColorB", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", "", "", "", "int"), 78);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setOpColorB", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", "int", "opColorB", "", "void"), 82);
      ajc$tjp_8 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getBalance", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", "", "", "", "short"), 86);
      ajc$tjp_9 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setBalance", "com.googlecode.mp4parser.boxes.apple.BaseMediaInfoAtom", "short", "balance", "", "void"), 90);
   }

   protected void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      this.graphicsMode = var1.getShort();
      this.opColorR = IsoTypeReader.readUInt16(var1);
      this.opColorG = IsoTypeReader.readUInt16(var1);
      this.opColorB = IsoTypeReader.readUInt16(var1);
      this.balance = var1.getShort();
      this.reserved = var1.getShort();
   }

   public short getBalance() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_8, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.balance;
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      var1.putShort(this.graphicsMode);
      IsoTypeWriter.writeUInt16(var1, this.opColorR);
      IsoTypeWriter.writeUInt16(var1, this.opColorG);
      IsoTypeWriter.writeUInt16(var1, this.opColorB);
      var1.putShort(this.balance);
      var1.putShort(this.reserved);
   }

   protected long getContentSize() {
      return 16L;
   }

   public short getGraphicsMode() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.graphicsMode;
   }

   public int getOpColorB() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.opColorB;
   }

   public int getOpColorG() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.opColorG;
   }

   public int getOpColorR() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.opColorR;
   }

   public short getReserved() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_10, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.reserved;
   }

   public void setBalance(short var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_9, this, this, Conversions.shortObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.balance = var1;
   }

   public void setGraphicsMode(short var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, Conversions.shortObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.graphicsMode = var1;
   }

   public void setOpColorB(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_7, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.opColorB = var1;
   }

   public void setOpColorG(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_5, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.opColorG = var1;
   }

   public void setOpColorR(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.opColorR = var1;
   }

   public void setReserved(short var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_11, this, this, Conversions.shortObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.reserved = var1;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_12, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder("BaseMediaInfoAtom{graphicsMode=");
      var2.append(this.graphicsMode);
      var2.append(", opColorR=");
      var2.append(this.opColorR);
      var2.append(", opColorG=");
      var2.append(this.opColorG);
      var2.append(", opColorB=");
      var2.append(this.opColorB);
      var2.append(", balance=");
      var2.append(this.balance);
      var2.append(", reserved=");
      var2.append(this.reserved);
      var2.append('}');
      return var2.toString();
   }
}
