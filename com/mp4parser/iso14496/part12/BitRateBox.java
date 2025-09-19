package com.mp4parser.iso14496.part12;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public final class BitRateBox extends AbstractBox {
   public static final String TYPE = "btrt";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private long avgBitrate;
   private long bufferSizeDb;
   private long maxBitrate;

   static {
      ajc$preClinit();
   }

   public BitRateBox() {
      super("btrt");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("BitRateBox.java", BitRateBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getBufferSizeDb", "com.mp4parser.iso14496.part12.BitRateBox", "", "", "", "long"), 74);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setBufferSizeDb", "com.mp4parser.iso14496.part12.BitRateBox", "long", "bufferSizeDb", "", "void"), 82);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getMaxBitrate", "com.mp4parser.iso14496.part12.BitRateBox", "", "", "", "long"), 90);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setMaxBitrate", "com.mp4parser.iso14496.part12.BitRateBox", "long", "maxBitrate", "", "void"), 98);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getAvgBitrate", "com.mp4parser.iso14496.part12.BitRateBox", "", "", "", "long"), 106);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setAvgBitrate", "com.mp4parser.iso14496.part12.BitRateBox", "long", "avgBitrate", "", "void"), 114);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.bufferSizeDb = IsoTypeReader.readUInt32(var1);
      this.maxBitrate = IsoTypeReader.readUInt32(var1);
      this.avgBitrate = IsoTypeReader.readUInt32(var1);
   }

   public long getAvgBitrate() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.avgBitrate;
   }

   public long getBufferSizeDb() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.bufferSizeDb;
   }

   protected void getContent(ByteBuffer var1) {
      IsoTypeWriter.writeUInt32(var1, this.bufferSizeDb);
      IsoTypeWriter.writeUInt32(var1, this.maxBitrate);
      IsoTypeWriter.writeUInt32(var1, this.avgBitrate);
   }

   protected long getContentSize() {
      return 12L;
   }

   public long getMaxBitrate() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.maxBitrate;
   }

   public void setAvgBitrate(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_5, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.avgBitrate = var1;
   }

   public void setBufferSizeDb(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_1, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.bufferSizeDb = var1;
   }

   public void setMaxBitrate(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_3, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.maxBitrate = var1;
   }
}
