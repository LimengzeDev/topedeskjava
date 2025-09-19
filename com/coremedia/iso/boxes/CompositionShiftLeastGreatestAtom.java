package com.coremedia.iso.boxes;

import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class CompositionShiftLeastGreatestAtom extends AbstractFullBox {
   public static final String TYPE = "cslg";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private static final JoinPoint.StaticPart ajc$tjp_7;
   private static final JoinPoint.StaticPart ajc$tjp_8;
   private static final JoinPoint.StaticPart ajc$tjp_9;
   int compositionOffsetToDisplayOffsetShift;
   int displayEndTime;
   int displayStartTime;
   int greatestDisplayOffset;
   int leastDisplayOffset;

   static {
      ajc$preClinit();
   }

   public CompositionShiftLeastGreatestAtom() {
      super("cslg");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("CompositionShiftLeastGreatestAtom.java", CompositionShiftLeastGreatestAtom.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getCompositionOffsetToDisplayOffsetShift", "com.coremedia.iso.boxes.CompositionShiftLeastGreatestAtom", "", "", "", "int"), 66);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setCompositionOffsetToDisplayOffsetShift", "com.coremedia.iso.boxes.CompositionShiftLeastGreatestAtom", "int", "compositionOffsetToDisplayOffsetShift", "", "void"), 70);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getLeastDisplayOffset", "com.coremedia.iso.boxes.CompositionShiftLeastGreatestAtom", "", "", "", "int"), 74);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setLeastDisplayOffset", "com.coremedia.iso.boxes.CompositionShiftLeastGreatestAtom", "int", "leastDisplayOffset", "", "void"), 78);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getGreatestDisplayOffset", "com.coremedia.iso.boxes.CompositionShiftLeastGreatestAtom", "", "", "", "int"), 82);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setGreatestDisplayOffset", "com.coremedia.iso.boxes.CompositionShiftLeastGreatestAtom", "int", "greatestDisplayOffset", "", "void"), 86);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getDisplayStartTime", "com.coremedia.iso.boxes.CompositionShiftLeastGreatestAtom", "", "", "", "int"), 90);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setDisplayStartTime", "com.coremedia.iso.boxes.CompositionShiftLeastGreatestAtom", "int", "displayStartTime", "", "void"), 94);
      ajc$tjp_8 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getDisplayEndTime", "com.coremedia.iso.boxes.CompositionShiftLeastGreatestAtom", "", "", "", "int"), 98);
      ajc$tjp_9 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setDisplayEndTime", "com.coremedia.iso.boxes.CompositionShiftLeastGreatestAtom", "int", "displayEndTime", "", "void"), 102);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      this.compositionOffsetToDisplayOffsetShift = var1.getInt();
      this.leastDisplayOffset = var1.getInt();
      this.greatestDisplayOffset = var1.getInt();
      this.displayStartTime = var1.getInt();
      this.displayEndTime = var1.getInt();
   }

   public int getCompositionOffsetToDisplayOffsetShift() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.compositionOffsetToDisplayOffsetShift;
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      var1.putInt(this.compositionOffsetToDisplayOffsetShift);
      var1.putInt(this.leastDisplayOffset);
      var1.putInt(this.greatestDisplayOffset);
      var1.putInt(this.displayStartTime);
      var1.putInt(this.displayEndTime);
   }

   protected long getContentSize() {
      return 24L;
   }

   public int getDisplayEndTime() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_8, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.displayEndTime;
   }

   public int getDisplayStartTime() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.displayStartTime;
   }

   public int getGreatestDisplayOffset() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.greatestDisplayOffset;
   }

   public int getLeastDisplayOffset() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.leastDisplayOffset;
   }

   public void setCompositionOffsetToDisplayOffsetShift(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.compositionOffsetToDisplayOffsetShift = var1;
   }

   public void setDisplayEndTime(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_9, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.displayEndTime = var1;
   }

   public void setDisplayStartTime(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_7, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.displayStartTime = var1;
   }

   public void setGreatestDisplayOffset(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_5, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.greatestDisplayOffset = var1;
   }

   public void setLeastDisplayOffset(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.leastDisplayOffset = var1;
   }
}
