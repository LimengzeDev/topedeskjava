package com.googlecode.mp4parser.boxes;

import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitReaderBuffer;
import com.googlecode.mp4parser.boxes.mp4.objectdescriptors.BitWriterBuffer;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class MLPSpecificBox extends AbstractBox {
   public static final String TYPE = "dmlp";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private static final JoinPoint.StaticPart ajc$tjp_7;
   int format_info;
   int peak_data_rate;
   int reserved;
   int reserved2;

   static {
      ajc$preClinit();
   }

   public MLPSpecificBox() {
      super("dmlp");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("MLPSpecificBox.java", MLPSpecificBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getFormat_info", "com.googlecode.mp4parser.boxes.MLPSpecificBox", "", "", "", "int"), 49);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setFormat_info", "com.googlecode.mp4parser.boxes.MLPSpecificBox", "int", "format_info", "", "void"), 53);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getPeak_data_rate", "com.googlecode.mp4parser.boxes.MLPSpecificBox", "", "", "", "int"), 57);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setPeak_data_rate", "com.googlecode.mp4parser.boxes.MLPSpecificBox", "int", "peak_data_rate", "", "void"), 61);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getReserved", "com.googlecode.mp4parser.boxes.MLPSpecificBox", "", "", "", "int"), 65);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setReserved", "com.googlecode.mp4parser.boxes.MLPSpecificBox", "int", "reserved", "", "void"), 69);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getReserved2", "com.googlecode.mp4parser.boxes.MLPSpecificBox", "", "", "", "int"), 73);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setReserved2", "com.googlecode.mp4parser.boxes.MLPSpecificBox", "int", "reserved2", "", "void"), 77);
   }

   public void _parseDetails(ByteBuffer var1) {
      BitReaderBuffer var2 = new BitReaderBuffer(var1);
      this.format_info = var2.readBits(32);
      this.peak_data_rate = var2.readBits(15);
      this.reserved = var2.readBits(1);
      this.reserved2 = var2.readBits(32);
   }

   protected void getContent(ByteBuffer var1) {
      BitWriterBuffer var2 = new BitWriterBuffer(var1);
      var2.writeBits(this.format_info, 32);
      var2.writeBits(this.peak_data_rate, 15);
      var2.writeBits(this.reserved, 1);
      var2.writeBits(this.reserved2, 32);
   }

   protected long getContentSize() {
      return 10L;
   }

   public int getFormat_info() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.format_info;
   }

   public int getPeak_data_rate() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.peak_data_rate;
   }

   public int getReserved() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.reserved;
   }

   public int getReserved2() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.reserved2;
   }

   public void setFormat_info(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.format_info = var1;
   }

   public void setPeak_data_rate(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.peak_data_rate = var1;
   }

   public void setReserved(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_5, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.reserved = var1;
   }

   public void setReserved2(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_7, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.reserved2 = var1;
   }
}
