package com.coremedia.iso.boxes;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public final class OmaDrmAccessUnitFormatBox extends AbstractFullBox {
   public static final String TYPE = "odaf";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private byte allBits;
   private int initVectorLength;
   private int keyIndicatorLength;
   private boolean selectiveEncryption;

   static {
      ajc$preClinit();
   }

   public OmaDrmAccessUnitFormatBox() {
      super("odaf");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("OmaDrmAccessUnitFormatBox.java", OmaDrmAccessUnitFormatBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "isSelectiveEncryption", "com.coremedia.iso.boxes.OmaDrmAccessUnitFormatBox", "", "", "", "boolean"), 46);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getKeyIndicatorLength", "com.coremedia.iso.boxes.OmaDrmAccessUnitFormatBox", "", "", "", "int"), 50);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getInitVectorLength", "com.coremedia.iso.boxes.OmaDrmAccessUnitFormatBox", "", "", "", "int"), 54);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setInitVectorLength", "com.coremedia.iso.boxes.OmaDrmAccessUnitFormatBox", "int", "initVectorLength", "", "void"), 58);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setKeyIndicatorLength", "com.coremedia.iso.boxes.OmaDrmAccessUnitFormatBox", "int", "keyIndicatorLength", "", "void"), 62);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setAllBits", "com.coremedia.iso.boxes.OmaDrmAccessUnitFormatBox", "byte", "allBits", "", "void"), 66);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      byte var2 = (byte)IsoTypeReader.readUInt8(var1);
      this.allBits = var2;
      boolean var3;
      if ((var2 & 128) == 128) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.selectiveEncryption = var3;
      this.keyIndicatorLength = IsoTypeReader.readUInt8(var1);
      this.initVectorLength = IsoTypeReader.readUInt8(var1);
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeUInt8(var1, this.allBits);
      IsoTypeWriter.writeUInt8(var1, this.keyIndicatorLength);
      IsoTypeWriter.writeUInt8(var1, this.initVectorLength);
   }

   protected long getContentSize() {
      return 7L;
   }

   public int getInitVectorLength() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.initVectorLength;
   }

   public int getKeyIndicatorLength() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_1, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.keyIndicatorLength;
   }

   public boolean isSelectiveEncryption() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.selectiveEncryption;
   }

   public void setAllBits(byte var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_5, this, this, Conversions.byteObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.allBits = var1;
      boolean var2;
      if ((var1 & 128) == 128) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.selectiveEncryption = var2;
   }

   public void setInitVectorLength(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.initVectorLength = var1;
   }

   public void setKeyIndicatorLength(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_4, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.keyIndicatorLength = var1;
   }
}
