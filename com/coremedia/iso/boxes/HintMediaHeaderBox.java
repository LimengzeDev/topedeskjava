package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class HintMediaHeaderBox extends AbstractMediaHeaderBox {
   public static final String TYPE = "hmhd";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private long avgBitrate;
   private int avgPduSize;
   private long maxBitrate;
   private int maxPduSize;

   static {
      ajc$preClinit();
   }

   public HintMediaHeaderBox() {
      super("hmhd");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("HintMediaHeaderBox.java", HintMediaHeaderBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getMaxPduSize", "com.coremedia.iso.boxes.HintMediaHeaderBox", "", "", "", "int"), 42);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getAvgPduSize", "com.coremedia.iso.boxes.HintMediaHeaderBox", "", "", "", "int"), 46);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getMaxBitrate", "com.coremedia.iso.boxes.HintMediaHeaderBox", "", "", "", "long"), 50);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getAvgBitrate", "com.coremedia.iso.boxes.HintMediaHeaderBox", "", "", "", "long"), 54);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "toString", "com.coremedia.iso.boxes.HintMediaHeaderBox", "", "", "", "java.lang.String"), 84);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      this.maxPduSize = IsoTypeReader.readUInt16(var1);
      this.avgPduSize = IsoTypeReader.readUInt16(var1);
      this.maxBitrate = IsoTypeReader.readUInt32(var1);
      this.avgBitrate = IsoTypeReader.readUInt32(var1);
      IsoTypeReader.readUInt32(var1);
   }

   public long getAvgBitrate() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_3, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.avgBitrate;
   }

   public int getAvgPduSize() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_1, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.avgPduSize;
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeUInt16(var1, this.maxPduSize);
      IsoTypeWriter.writeUInt16(var1, this.avgPduSize);
      IsoTypeWriter.writeUInt32(var1, this.maxBitrate);
      IsoTypeWriter.writeUInt32(var1, this.avgBitrate);
      IsoTypeWriter.writeUInt32(var1, 0L);
   }

   protected long getContentSize() {
      return 20L;
   }

   public long getMaxBitrate() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.maxBitrate;
   }

   public int getMaxPduSize() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.maxPduSize;
   }

   public String toString() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      StringBuilder var2 = new StringBuilder("HintMediaHeaderBox{maxPduSize=");
      var2.append(this.maxPduSize);
      var2.append(", avgPduSize=");
      var2.append(this.avgPduSize);
      var2.append(", maxBitrate=");
      var2.append(this.maxBitrate);
      var2.append(", avgBitrate=");
      var2.append(this.avgBitrate);
      var2.append('}');
      return var2.toString();
   }
}
