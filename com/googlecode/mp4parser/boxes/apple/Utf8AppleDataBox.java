package com.googlecode.mp4parser.boxes.apple;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.annotations.DoNotParseDetail;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public abstract class Utf8AppleDataBox extends AppleDataBox {
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   String value;

   static {
      ajc$preClinit();
   }

   protected Utf8AppleDataBox(String var1) {
      super(var1, 1);
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("Utf8AppleDataBox.java", Utf8AppleDataBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getValue", "com.googlecode.mp4parser.boxes.apple.Utf8AppleDataBox", "", "", "", "java.lang.String"), 21);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setValue", "com.googlecode.mp4parser.boxes.apple.Utf8AppleDataBox", "java.lang.String", "value", "", "void"), 30);
   }

   protected int getDataLength() {
      return this.value.getBytes(Charset.forName("UTF-8")).length;
   }

   public String getValue() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      if (!this.isParsed()) {
         this.parseDetails();
      }

      return this.value;
   }

   protected void parseData(ByteBuffer var1) {
      this.value = IsoTypeReader.readString(var1, var1.remaining());
   }

   public void setValue(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.value = var1;
   }

   @DoNotParseDetail
   public byte[] writeData() {
      return Utf8.convert(this.value);
   }
}
