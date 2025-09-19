package com.coremedia.iso.boxes.threegpp26244;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.coremedia.iso.Utf8;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import java.nio.ByteBuffer;
import org.mp4parser.aspectj.lang.JoinPoint;
import org.mp4parser.aspectj.runtime.internal.Conversions;
import org.mp4parser.aspectj.runtime.reflect.Factory;

public class LocationInformationBox extends AbstractFullBox {
   public static final String TYPE = "loci";
   private static final JoinPoint.StaticPart ajc$tjp_0;
   private static final JoinPoint.StaticPart ajc$tjp_1;
   private static final JoinPoint.StaticPart ajc$tjp_10;
   private static final JoinPoint.StaticPart ajc$tjp_11;
   private static final JoinPoint.StaticPart ajc$tjp_12;
   private static final JoinPoint.StaticPart ajc$tjp_13;
   private static final JoinPoint.StaticPart ajc$tjp_14;
   private static final JoinPoint.StaticPart ajc$tjp_15;
   private static final JoinPoint.StaticPart ajc$tjp_2;
   private static final JoinPoint.StaticPart ajc$tjp_3;
   private static final JoinPoint.StaticPart ajc$tjp_4;
   private static final JoinPoint.StaticPart ajc$tjp_5;
   private static final JoinPoint.StaticPart ajc$tjp_6;
   private static final JoinPoint.StaticPart ajc$tjp_7;
   private static final JoinPoint.StaticPart ajc$tjp_8;
   private static final JoinPoint.StaticPart ajc$tjp_9;
   private String additionalNotes = "";
   private double altitude;
   private String astronomicalBody = "";
   private String language;
   private double latitude;
   private double longitude;
   private String name = "";
   private int role;

   static {
      ajc$preClinit();
   }

   public LocationInformationBox() {
      super("loci");
   }

   // $FF: synthetic method
   private static void ajc$preClinit() {
      Factory var0 = new Factory("LocationInformationBox.java", LocationInformationBox.class);
      ajc$tjp_0 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getLanguage", "com.coremedia.iso.boxes.threegpp26244.LocationInformationBox", "", "", "", "java.lang.String"), 30);
      ajc$tjp_1 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setLanguage", "com.coremedia.iso.boxes.threegpp26244.LocationInformationBox", "java.lang.String", "language", "", "void"), 34);
      ajc$tjp_10 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getAltitude", "com.coremedia.iso.boxes.threegpp26244.LocationInformationBox", "", "", "", "double"), 70);
      ajc$tjp_11 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setAltitude", "com.coremedia.iso.boxes.threegpp26244.LocationInformationBox", "double", "altitude", "", "void"), 74);
      ajc$tjp_12 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getAstronomicalBody", "com.coremedia.iso.boxes.threegpp26244.LocationInformationBox", "", "", "", "java.lang.String"), 78);
      ajc$tjp_13 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setAstronomicalBody", "com.coremedia.iso.boxes.threegpp26244.LocationInformationBox", "java.lang.String", "astronomicalBody", "", "void"), 82);
      ajc$tjp_14 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getAdditionalNotes", "com.coremedia.iso.boxes.threegpp26244.LocationInformationBox", "", "", "", "java.lang.String"), 86);
      ajc$tjp_15 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setAdditionalNotes", "com.coremedia.iso.boxes.threegpp26244.LocationInformationBox", "java.lang.String", "additionalNotes", "", "void"), 90);
      ajc$tjp_2 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getName", "com.coremedia.iso.boxes.threegpp26244.LocationInformationBox", "", "", "", "java.lang.String"), 38);
      ajc$tjp_3 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setName", "com.coremedia.iso.boxes.threegpp26244.LocationInformationBox", "java.lang.String", "name", "", "void"), 42);
      ajc$tjp_4 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getRole", "com.coremedia.iso.boxes.threegpp26244.LocationInformationBox", "", "", "", "int"), 46);
      ajc$tjp_5 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setRole", "com.coremedia.iso.boxes.threegpp26244.LocationInformationBox", "int", "role", "", "void"), 50);
      ajc$tjp_6 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getLongitude", "com.coremedia.iso.boxes.threegpp26244.LocationInformationBox", "", "", "", "double"), 54);
      ajc$tjp_7 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setLongitude", "com.coremedia.iso.boxes.threegpp26244.LocationInformationBox", "double", "longitude", "", "void"), 58);
      ajc$tjp_8 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "getLatitude", "com.coremedia.iso.boxes.threegpp26244.LocationInformationBox", "", "", "", "double"), 62);
      ajc$tjp_9 = var0.makeSJP("method-execution", var0.makeMethodSig("1", "setLatitude", "com.coremedia.iso.boxes.threegpp26244.LocationInformationBox", "double", "latitude", "", "void"), 66);
   }

   public void _parseDetails(ByteBuffer var1) {
      this.parseVersionAndFlags(var1);
      this.language = IsoTypeReader.readIso639(var1);
      this.name = IsoTypeReader.readString(var1);
      this.role = IsoTypeReader.readUInt8(var1);
      this.longitude = IsoTypeReader.readFixedPoint1616(var1);
      this.latitude = IsoTypeReader.readFixedPoint1616(var1);
      this.altitude = IsoTypeReader.readFixedPoint1616(var1);
      this.astronomicalBody = IsoTypeReader.readString(var1);
      this.additionalNotes = IsoTypeReader.readString(var1);
   }

   public String getAdditionalNotes() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_14, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.additionalNotes;
   }

   public double getAltitude() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_10, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.altitude;
   }

   public String getAstronomicalBody() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_12, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.astronomicalBody;
   }

   protected void getContent(ByteBuffer var1) {
      this.writeVersionAndFlags(var1);
      IsoTypeWriter.writeIso639(var1, this.language);
      var1.put(Utf8.convert(this.name));
      var1.put((byte)0);
      IsoTypeWriter.writeUInt8(var1, this.role);
      IsoTypeWriter.writeFixedPoint1616(var1, this.longitude);
      IsoTypeWriter.writeFixedPoint1616(var1, this.latitude);
      IsoTypeWriter.writeFixedPoint1616(var1, this.altitude);
      var1.put(Utf8.convert(this.astronomicalBody));
      var1.put((byte)0);
      var1.put(Utf8.convert(this.additionalNotes));
      var1.put((byte)0);
   }

   protected long getContentSize() {
      return (long)(Utf8.convert(this.name).length + 22 + Utf8.convert(this.astronomicalBody).length + Utf8.convert(this.additionalNotes).length);
   }

   public String getLanguage() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_0, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.language;
   }

   public double getLatitude() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_8, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.latitude;
   }

   public double getLongitude() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_6, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.longitude;
   }

   public String getName() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_2, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.name;
   }

   public int getRole() {
      JoinPoint var1 = Factory.makeJP(ajc$tjp_4, this, this);
      RequiresParseDetailAspect.aspectOf().before(var1);
      return this.role;
   }

   public void setAdditionalNotes(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_15, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.additionalNotes = var1;
   }

   public void setAltitude(double var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_11, this, this, Conversions.doubleObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.altitude = var1;
   }

   public void setAstronomicalBody(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_13, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.astronomicalBody = var1;
   }

   public void setLanguage(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_1, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.language = var1;
   }

   public void setLatitude(double var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_9, this, this, Conversions.doubleObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.latitude = var1;
   }

   public void setLongitude(double var1) {
      JoinPoint var3 = Factory.makeJP(ajc$tjp_7, this, this, Conversions.doubleObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var3);
      this.longitude = var1;
   }

   public void setName(String var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_3, this, this, var1);
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.name = var1;
   }

   public void setRole(int var1) {
      JoinPoint var2 = Factory.makeJP(ajc$tjp_5, this, this, Conversions.intObject(var1));
      RequiresParseDetailAspect.aspectOf().before(var2);
      this.role = var1;
   }
}
