package com.mp4parser.iso23009.part1;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class EventMessageBox extends AbstractFullBox {
   public static final String TYPE = "emsg";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_10;
   private static final JoinPoint.StaticPart ajc$tjp_11;
   private static final JoinPoint.StaticPart ajc$tjp_12;
   private static final JoinPoint.StaticPart ajc$tjp_13;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private static final JoinPoint.StaticPart ajc$tjp_7;
   private static final JoinPoint.StaticPart ajc$tjp_8;
   private static final JoinPoint.StaticPart ajc$tjp_9;
   long eventDuration;
   long id;
   byte[] messageData;
   long presentationTimeDelta;
   String schemeIdUri;
   long timescale;
   String value;

   static {
      ajc$preClinit();
   }

   public EventMessageBox() {
      super("emsg");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("EventMessageBox.java", EventMessageBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getSchemeIdUri", "com.mp4parser.iso23009.part1.EventMessageBox", "", "", "", "java.lang.String"), 59);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setSchemeIdUri", "com.mp4parser.iso23009.part1.EventMessageBox", "java.lang.String", "schemeIdUri", "", "void"), 63);
      ajc$tjp_10 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getId", "com.mp4parser.iso23009.part1.EventMessageBox", "", "", "", "long"), 99);
      ajc$tjp_11 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setId", "com.mp4parser.iso23009.part1.EventMessageBox", "long", "id", "", "void"), 103);
      ajc$tjp_12 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getMessageData", "com.mp4parser.iso23009.part1.EventMessageBox", "", "", "", "[B"), 107);
      ajc$tjp_13 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setMessageData", "com.mp4parser.iso23009.part1.EventMessageBox", "[B", "messageData", "", "void"), 111);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getValue", "com.mp4parser.iso23009.part1.EventMessageBox", "", "", "", "java.lang.String"), 67);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setValue", "com.mp4parser.iso23009.part1.EventMessageBox", "java.lang.String", "value", "", "void"), 71);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getTimescale", "com.mp4parser.iso23009.part1.EventMessageBox", "", "", "", "long"), 75);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setTimescale", "com.mp4parser.iso23009.part1.EventMessageBox", "long", "timescale", "", "void"), 79);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getPresentationTimeDelta", "com.mp4parser.iso23009.part1.EventMessageBox", "", "", "", "long"), 83);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setPresentationTimeDelta", "com.mp4parser.iso23009.part1.EventMessageBox", "long", "presentationTimeDelta", "", "void"), 87);
      ajc$tjp_8 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getEventDuration", "com.mp4parser.iso23009.part1.EventMessageBox", "", "", "", "long"), 91);
      ajc$tjp_9 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setEventDuration", "com.mp4parser.iso23009.part1.EventMessageBox", "long", "eventDuration", "", "void"), 95);
   }

   protected void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      this.schemeIdUri = IsoTypeReader.readString(var1);
      this.value = IsoTypeReader.readString(var1);
      this.timescale = IsoTypeReader.readUInt32(var1);
      this.presentationTimeDelta = IsoTypeReader.readUInt32(var1);
      this.eventDuration = IsoTypeReader.readUInt32(var1);
      this.id = IsoTypeReader.readUInt32(var1);
      byte[] var2 = new byte[var1.remaining()];
      this.messageData = var2;
      var1.get(var2);
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeUtf8String(var1, this.schemeIdUri);
      IsoTypeWriter.writeUtf8String(var1, this.value);
      IsoTypeWriter.writeUInt32(var1, this.timescale);
      IsoTypeWriter.writeUInt32(var1, this.presentationTimeDelta);
      IsoTypeWriter.writeUInt32(var1, this.eventDuration);
      IsoTypeWriter.writeUInt32(var1, this.id);
      var1.put(this.messageData);
   }

   protected long getContentSize() {
      return (long)(Utf8.utf8StringLengthInBytes(this.schemeIdUri) + 22 + Utf8.utf8StringLengthInBytes(this.value) + this.messageData.length);
   }

   public long getEventDuration() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_8, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.eventDuration;
   }

   public long getId() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_10, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.id;
   }

   public byte[] getMessageData() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_12, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.messageData;
   }

   public long getPresentationTimeDelta() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.presentationTimeDelta;
   }

   public String getSchemeIdUri() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.schemeIdUri;
   }

   public long getTimescale() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.timescale;
   }

   public String getValue() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.value;
   }

   public void setEventDuration(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_9, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.eventDuration = var1;
   }

   public void setId(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_11, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.id = var1;
   }

   public void setMessageData(byte[] var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_13, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.messageData = var1;
   }

   public void setPresentationTimeDelta(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_7, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.presentationTimeDelta = var1;
   }

   public void setSchemeIdUri(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.schemeIdUri = var1;
   }

   public void setTimescale(long var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_5, this, this, Conversions.longObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.timescale = var1;
   }

   public void setValue(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.value = var1;
   }
}
