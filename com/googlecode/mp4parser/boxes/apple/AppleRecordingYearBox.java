package com.googlecode.mp4parser.boxes.apple;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class AppleRecordingYearBox extends AppleDataBox {
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   Date date = new Date();
   DateFormat df;

   static {
      ajc$preClinit();
   }

   public AppleRecordingYearBox() {
      super("©day", 1);
      SimpleDateFormat var1 = new SimpleDateFormat("yyyy-MM-dd'T'kk:mm:ssZ");
      this.df = var1;
      var1.setTimeZone(TimeZone.getTimeZone("UTC"));
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("AppleRecordingYearBox.java", AppleRecordingYearBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getDate", "com.googlecode.mp4parser.boxes.apple.AppleRecordingYearBox", "", "", "", "java.util.Date"), 27);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setDate", "com.googlecode.mp4parser.boxes.apple.AppleRecordingYearBox", "java.util.Date", "date", "", "void"), 31);
   }

   protected static String iso8601toRfc822Date(String var0) {
      return var0.replaceAll("Z$", "+0000").replaceAll("([0-9][0-9]):([0-9][0-9])$", "$1$2");
   }

   protected static String rfc822toIso8601Date(String var0) {
      return var0.replaceAll("\\+0000$", "Z");
   }

   protected int getDataLength() {
      return Utf8.convert(rfc822toIso8601Date(this.df.format(this.date))).length;
   }

   public Date getDate() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.date;
   }

   protected void parseData(ByteBuffer var1) {
      String var3 = IsoTypeReader.readString(var1, var1.remaining());

      try {
         this.date = this.df.parse(iso8601toRfc822Date(var3));
      } catch (ParseException var2) {
         throw new RuntimeException(var2);
      }
   }

   public void setDate(Date var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.date = var1;
   }

   protected byte[] writeData() {
      return Utf8.convert(rfc822toIso8601Date(this.df.format(this.date)));
   }
}
