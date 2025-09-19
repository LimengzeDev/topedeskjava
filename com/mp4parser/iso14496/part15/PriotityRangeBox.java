package com.mp4parser.iso14496.part15;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class PriotityRangeBox extends AbstractBox {
   public static final String TYPE = "svpr";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private static final JoinPoint.StaticPart ajc$tjp_7;
   int max_priorityId;
   int min_priorityId;
   int reserved1 = 0;
   int reserved2 = 0;

   static {
      ajc$preClinit();
   }

   public PriotityRangeBox() {
      super("svpr");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("PriotityRangeBox.java", PriotityRangeBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getReserved1", "com.mp4parser.iso14496.part15.PriotityRangeBox", "", "", "", "int"), 45);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setReserved1", "com.mp4parser.iso14496.part15.PriotityRangeBox", "int", "reserved1", "", "void"), 49);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getMin_priorityId", "com.mp4parser.iso14496.part15.PriotityRangeBox", "", "", "", "int"), 53);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setMin_priorityId", "com.mp4parser.iso14496.part15.PriotityRangeBox", "int", "min_priorityId", "", "void"), 57);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getReserved2", "com.mp4parser.iso14496.part15.PriotityRangeBox", "", "", "", "int"), 61);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setReserved2", "com.mp4parser.iso14496.part15.PriotityRangeBox", "int", "reserved2", "", "void"), 65);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getMax_priorityId", "com.mp4parser.iso14496.part15.PriotityRangeBox", "", "", "", "int"), 69);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setMax_priorityId", "com.mp4parser.iso14496.part15.PriotityRangeBox", "int", "max_priorityId", "", "void"), 73);
   }

   protected void _parseDetails(ByteBuffer var1) {
      int var2 = IsoTypeReader.readUInt8(var1);
      this.min_priorityId = var2;
      this.reserved1 = (var2 & 192) >> 6;
      this.min_priorityId = var2 & 63;
      var2 = IsoTypeReader.readUInt8(var1);
      this.max_priorityId = var2;
      this.reserved2 = (var2 & 192) >> 6;
      this.max_priorityId = var2 & 63;
   }

   protected void getContent(ByteBuffer var1) {
      IsoTypeWriter.writeUInt8(var1, (this.reserved1 << 6) + this.min_priorityId);
      IsoTypeWriter.writeUInt8(var1, (this.reserved2 << 6) + this.max_priorityId);
   }

   protected long getContentSize() {
      return 2L;
   }

   public int getMax_priorityId() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.max_priorityId;
   }

   public int getMin_priorityId() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.min_priorityId;
   }

   public int getReserved1() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.reserved1;
   }

   public int getReserved2() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.reserved2;
   }

   public void setMax_priorityId(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_7, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.max_priorityId = var1;
   }

   public void setMin_priorityId(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.min_priorityId = var1;
   }

   public void setReserved1(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.reserved1 = var1;
   }

   public void setReserved2(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_5, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.reserved2 = var1;
   }
}
