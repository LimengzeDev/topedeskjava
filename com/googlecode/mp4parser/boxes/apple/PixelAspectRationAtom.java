package com.googlecode.mp4parser.boxes.apple;

import com.googlecode.mp4parser.AbstractBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class PixelAspectRationAtom extends AbstractBox {
   public static final String TYPE = "pasp";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private int hSpacing;
   private int vSpacing;

   static {
      ajc$preClinit();
   }

   public PixelAspectRationAtom() {
      super("pasp");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("PixelAspectRationAtom.java", PixelAspectRationAtom.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "gethSpacing", "com.googlecode.mp4parser.boxes.apple.PixelAspectRationAtom", "", "", "", "int"), 35);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "sethSpacing", "com.googlecode.mp4parser.boxes.apple.PixelAspectRationAtom", "int", "hSpacing", "", "void"), 39);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getvSpacing", "com.googlecode.mp4parser.boxes.apple.PixelAspectRationAtom", "", "", "", "int"), 43);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setvSpacing", "com.googlecode.mp4parser.boxes.apple.PixelAspectRationAtom", "int", "vSpacing", "", "void"), 47);
   }

   protected void _parseDetails(ByteBuffer var1) {
      this.hSpacing = var1.getInt();
      this.vSpacing = var1.getInt();
   }

   protected void getContent(ByteBuffer var1) {
      var1.putInt(this.hSpacing);
      var1.putInt(this.vSpacing);
   }

   protected long getContentSize() {
      return 8L;
   }

   public int gethSpacing() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.hSpacing;
   }

   public int getvSpacing() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.vSpacing;
   }

   public void sethSpacing(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.hSpacing = var1;
   }

   public void setvSpacing(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.vSpacing = var1;
   }
}
