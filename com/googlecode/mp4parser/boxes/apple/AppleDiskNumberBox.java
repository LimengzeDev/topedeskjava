package com.googlecode.mp4parser.boxes.apple;

import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class AppleDiskNumberBox extends AppleDataBox {
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   int a;
   short b;

   static {
      ajc$preClinit();
   }

   public AppleDiskNumberBox() {
      super("disk", 0);
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("AppleDiskNumberBox.java", AppleDiskNumberBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getA", "com.googlecode.mp4parser.boxes.apple.AppleDiskNumberBox", "", "", "", "int"), 16);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setA", "com.googlecode.mp4parser.boxes.apple.AppleDiskNumberBox", "int", "a", "", "void"), 20);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getB", "com.googlecode.mp4parser.boxes.apple.AppleDiskNumberBox", "", "", "", "short"), 24);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setB", "com.googlecode.mp4parser.boxes.apple.AppleDiskNumberBox", "short", "b", "", "void"), 28);
   }

   public int getA() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.a;
   }

   public short getB() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.b;
   }

   protected int getDataLength() {
      return 6;
   }

   protected void parseData(ByteBuffer var1) {
      this.a = var1.getInt();
      this.b = var1.getShort();
   }

   public void setA(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.a = var1;
   }

   public void setB(short var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, Conversions.shortObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.b = var1;
   }

   protected byte[] writeData() {
      ByteBuffer var1 = ByteBuffer.allocate(6);
      var1.putInt(this.a);
      var1.putShort(this.b);
      return var1.array();
   }
}
