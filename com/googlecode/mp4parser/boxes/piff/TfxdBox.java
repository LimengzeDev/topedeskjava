package com.googlecode.mp4parser.boxes.piff;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class TfxdBox extends AbstractFullBox {
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   public long fragmentAbsoluteDuration;
   public long fragmentAbsoluteTime;

   static {
      ajc$preClinit();
   }

   public TfxdBox() {
      super("uuid");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("TfxdBox.java", TfxdBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getFragmentAbsoluteTime", "com.googlecode.mp4parser.boxes.piff.TfxdBox", "", "", "", "long"), 79);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getFragmentAbsoluteDuration", "com.googlecode.mp4parser.boxes.piff.TfxdBox", "", "", "", "long"), 83);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      if (this.getVersion() == 1) {
         this.fragmentAbsoluteTime = IsoTypeReader.readUInt64(var1);
         this.fragmentAbsoluteDuration = IsoTypeReader.readUInt64(var1);
      } else {
         this.fragmentAbsoluteTime = IsoTypeReader.readUInt32(var1);
         this.fragmentAbsoluteDuration = IsoTypeReader.readUInt32(var1);
      }

   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      if (this.getVersion() == 1) {
         IsoTypeWriter.writeUInt64(var1, this.fragmentAbsoluteTime);
         IsoTypeWriter.writeUInt64(var1, this.fragmentAbsoluteDuration);
      } else {
         IsoTypeWriter.writeUInt32(var1, this.fragmentAbsoluteTime);
         IsoTypeWriter.writeUInt32(var1, this.fragmentAbsoluteDuration);
      }

   }

   protected long getContentSize() {
      byte var1;
      if (this.getVersion() == 1) {
         var1 = 20;
      } else {
         var1 = 12;
      }

      return (long)var1;
   }

   public long getFragmentAbsoluteDuration() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_1, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.fragmentAbsoluteDuration;
   }

   public long getFragmentAbsoluteTime() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.fragmentAbsoluteTime;
   }

   public byte[] getUserType() {
      return new byte[]{109, 29, -101, 5, 66, -43, 68, -26, -128, -30, 20, 29, -81, -9, 87, -78};
   }
}
