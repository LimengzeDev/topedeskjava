package com.googlecode.mp4parser.boxes.apple;

import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class AppleCoverBox extends AppleDataBox {
   private static final int IMAGE_TYPE_JPG = 13;
   private static final int IMAGE_TYPE_PNG = 14;
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private byte[] data;

   static {
      ajc$preClinit();
   }

   public AppleCoverBox() {
      super("covr", 1);
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("AppleCoverBox.java", AppleCoverBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getCoverData", "com.googlecode.mp4parser.boxes.apple.AppleCoverBox", "", "", "", "[B"), 21);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setJpg", "com.googlecode.mp4parser.boxes.apple.AppleCoverBox", "[B", "data", "", "void"), 25);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setPng", "com.googlecode.mp4parser.boxes.apple.AppleCoverBox", "[B", "data", "", "void"), 29);
   }

   private void setImageData(byte[] var1, int var2) {
      this.data = var1;
      this.dataType = var2;
   }

   public byte[] getCoverData() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.data;
   }

   protected int getDataLength() {
      return this.data.length;
   }

   protected void parseData(ByteBuffer var1) {
      byte[] var2 = new byte[var1.limit()];
      this.data = var2;
      var1.get(var2);
   }

   public void setJpg(byte[] var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.setImageData(var1, 13);
   }

   public void setPng(byte[] var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_2, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.setImageData(var1, 14);
   }

   protected byte[] writeData() {
      return this.data;
   }
}
