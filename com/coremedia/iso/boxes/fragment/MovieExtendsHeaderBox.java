package com.coremedia.iso.boxes.fragment;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class MovieExtendsHeaderBox extends AbstractFullBox {
   public static final String TYPE = "mehd";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private long fragmentDuration;

   static {
      ajc$preClinit();
   }

   public MovieExtendsHeaderBox() {
      super("mehd");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("MovieExtendsHeaderBox.java", MovieExtendsHeaderBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getFragmentDuration", "com.coremedia.iso.boxes.fragment.MovieExtendsHeaderBox", "", "", "", "long"), 65);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setFragmentDuration", "com.coremedia.iso.boxes.fragment.MovieExtendsHeaderBox", "long", "fragmentDuration", "", "void"), 69);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      long var2;
      if (this.getVersion() == 1) {
         var2 = IsoTypeReader.readUInt64(var1);
      } else {
         var2 = IsoTypeReader.readUInt32(var1);
      }

      this.fragmentDuration = var2;
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      if (this.getVersion() == 1) {
         IsoTypeWriter.writeUInt64(var1, this.fragmentDuration);
      } else {
         IsoTypeWriter.writeUInt32(var1, this.fragmentDuration);
      }

   }

   protected long getContentSize() {
      byte var1;
      if (this.getVersion() == 1) {
         var1 = 12;
      } else {
         var1 = 8;
      }

      return (long)var1;
   }

   public long getFragmentDuration() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.fragmentDuration;
   }

   public void setFragmentDuration(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_1, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.fragmentDuration = var1;
   }
}
