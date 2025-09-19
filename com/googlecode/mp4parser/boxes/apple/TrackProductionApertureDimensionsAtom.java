package com.googlecode.mp4parser.boxes.apple;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class TrackProductionApertureDimensionsAtom extends AbstractFullBox {
   public static final String TYPE = "prof";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   double height;
   double width;

   static {
      ajc$preClinit();
   }

   public TrackProductionApertureDimensionsAtom() {
      super("prof");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("TrackProductionApertureDimensionsAtom.java", TrackProductionApertureDimensionsAtom.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getWidth", "com.googlecode.mp4parser.boxes.apple.TrackProductionApertureDimensionsAtom", "", "", "", "double"), 44);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setWidth", "com.googlecode.mp4parser.boxes.apple.TrackProductionApertureDimensionsAtom", "double", "width", "", "void"), 48);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getHeight", "com.googlecode.mp4parser.boxes.apple.TrackProductionApertureDimensionsAtom", "", "", "", "double"), 52);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setHeight", "com.googlecode.mp4parser.boxes.apple.TrackProductionApertureDimensionsAtom", "double", "height", "", "void"), 56);
   }

   protected void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      this.width = IsoTypeReader.readFixedPoint1616(var1);
      this.height = IsoTypeReader.readFixedPoint1616(var1);
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeFixedPoint1616(var1, this.width);
      IsoTypeWriter.writeFixedPoint1616(var1, this.height);
   }

   protected long getContentSize() {
      return 12L;
   }

   public double getHeight() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.height;
   }

   public double getWidth() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.width;
   }

   public void setHeight(double var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_3, this, this, Conversions.doubleObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.height = var1;
   }

   public void setWidth(double var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_1, this, this, Conversions.doubleObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.width = var1;
   }
}
