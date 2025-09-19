package com.coremedia.iso.boxes.fragment;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class TrackExtendsBox extends AbstractFullBox {
   public static final String TYPE = "trex";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_10;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private static final JoinPoint.StaticPart ajc$tjp_7;
   private static final JoinPoint.StaticPart ajc$tjp_8;
   private static final JoinPoint.StaticPart ajc$tjp_9;
   private long defaultSampleDescriptionIndex;
   private long defaultSampleDuration;
   private SampleFlags defaultSampleFlags;
   private long defaultSampleSize;
   private long trackId;

   static {
      ajc$preClinit();
   }

   public TrackExtendsBox() {
      super("trex");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("TrackExtendsBox.java", TrackExtendsBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getTrackId", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", "", "", "", "long"), 72);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getDefaultSampleDescriptionIndex", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", "", "", "", "long"), 76);
      ajc$tjp_10 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setDefaultSampleFlags", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", "com.coremedia.iso.boxes.fragment.SampleFlags", "defaultSampleFlags", "", "void"), 112);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getDefaultSampleDuration", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", "", "", "", "long"), 80);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getDefaultSampleSize", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", "", "", "", "long"), 84);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getDefaultSampleFlags", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", "", "", "", "com.coremedia.iso.boxes.fragment.SampleFlags"), 88);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getDefaultSampleFlagsStr", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", "", "", "", "java.lang.String"), 92);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setTrackId", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", "long", "trackId", "", "void"), 96);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setDefaultSampleDescriptionIndex", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", "long", "defaultSampleDescriptionIndex", "", "void"), 100);
      ajc$tjp_8 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setDefaultSampleDuration", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", "long", "defaultSampleDuration", "", "void"), 104);
      ajc$tjp_9 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setDefaultSampleSize", "com.coremedia.iso.boxes.fragment.TrackExtendsBox", "long", "defaultSampleSize", "", "void"), 108);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      this.trackId = IsoTypeReader.readUInt32(var1);
      this.defaultSampleDescriptionIndex = IsoTypeReader.readUInt32(var1);
      this.defaultSampleDuration = IsoTypeReader.readUInt32(var1);
      this.defaultSampleSize = IsoTypeReader.readUInt32(var1);
      this.defaultSampleFlags = new SampleFlags(var1);
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeUInt32(var1, this.trackId);
      IsoTypeWriter.writeUInt32(var1, this.defaultSampleDescriptionIndex);
      IsoTypeWriter.writeUInt32(var1, this.defaultSampleDuration);
      IsoTypeWriter.writeUInt32(var1, this.defaultSampleSize);
      this.defaultSampleFlags.getContent(var1);
   }

   protected long getContentSize() {
      return 24L;
   }

   public long getDefaultSampleDescriptionIndex() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_1, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.defaultSampleDescriptionIndex;
   }

   public long getDefaultSampleDuration() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.defaultSampleDuration;
   }

   public SampleFlags getDefaultSampleFlags() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.defaultSampleFlags;
   }

   public String getDefaultSampleFlagsStr() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_5, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.defaultSampleFlags.toString();
   }

   public long getDefaultSampleSize() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_3, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.defaultSampleSize;
   }

   public long getTrackId() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.trackId;
   }

   public void setDefaultSampleDescriptionIndex(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_7, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.defaultSampleDescriptionIndex = var1;
   }

   public void setDefaultSampleDuration(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_8, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.defaultSampleDuration = var1;
   }

   public void setDefaultSampleFlags(SampleFlags var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_10, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.defaultSampleFlags = var1;
   }

   public void setDefaultSampleSize(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_9, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.defaultSampleSize = var1;
   }

   public void setTrackId(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_6, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.trackId = var1;
   }
}
